package com.recmode.services;

import com.recmode.models.ReadOnlyPlayerState;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

/**
 * Data-driven ending evaluation.
 *
 * Criteria are loaded from {@code endings.properties} on the classpath, so changing thresholds/weights
 * does not require code changes.
 */
public final class EndingEvaluator {
    private static final String DEFAULT_CONFIG_RESOURCE = "endings.properties";
    private static final String DEBUG_PROPERTY = "endings.debug";

    private final Map<String, EndingCriteria> criteriaByEndingId;
    private final String fallbackEndingId;

    public EndingEvaluator() {
        this(loadPropertiesFromClasspath(DEFAULT_CONFIG_RESOURCE));
    }

    public EndingEvaluator(Properties props) {
        Objects.requireNonNull(props, "props");
        this.fallbackEndingId = props.getProperty("endings.fallback", "ending_moderate").trim();
        this.criteriaByEndingId = loadCriteria(props);
    }

    public String evaluate(String hintedEndingId, ReadOnlyPlayerState ps) {
        if (ps == null || criteriaByEndingId.isEmpty()) return fallbackEndingId;

        int h = ps.getHumanity();
        int v = ps.getViolence();
        int t = ps.getTruth();

        // If the story node already implies an ending (player "aimed" for it),
        // prefer that ending when it satisfies its own hard rules.
        if (hintedEndingId != null) {
            EndingCriteria hintedCriteria = criteriaByEndingId.get(hintedEndingId);
            if (hintedCriteria != null) {
                EndingScore hintedScore = scoreEnding(hintedEndingId, hintedCriteria, hintedEndingId, h, v, t);
                if (hintedScore.passesHardRules()) {
                    if (Boolean.parseBoolean(System.getProperty(DEBUG_PROPERTY, "false"))) {
                        debugDump(hintedEndingId, h, v, t, hintedScore);
                    }
                    return hintedEndingId;
                }
            }
        }

        EndingScore best = criteriaByEndingId.entrySet().stream()
                .map(e -> scoreEnding(e.getKey(), e.getValue(), hintedEndingId, h, v, t))
                .filter(EndingScore::passesHardRules)
                .max(Comparator.comparingDouble(EndingScore::score))
                .orElse(null);

        if (Boolean.parseBoolean(System.getProperty(DEBUG_PROPERTY, "false"))) {
            debugDump(hintedEndingId, h, v, t, best);
        }

        return best != null ? best.endingId() : fallbackEndingId;
    }

    private void debugDump(String hintedEndingId, int h, int v, int t, EndingScore best) {
        int total = h + v + t;
        int corruption = v - h;
        int imbalance = Math.abs(h - v) + Math.abs(h - t) + Math.abs(v - t);

        System.out.println();
        System.out.println("[ending-eval] hinted=" + hintedEndingId +
                " h=" + h + " v=" + v + " t=" + t +
                " total=" + total +
                " corruption=" + corruption +
                " imbalance=" + imbalance);

        for (Map.Entry<String, EndingCriteria> e : criteriaByEndingId.entrySet()) {
            EndingScore s = scoreEnding(e.getKey(), e.getValue(), hintedEndingId, h, v, t);
            System.out.println("[ending-eval] candidate=" + s.endingId() +
                    " pass=" + s.passesHardRules() +
                    " score=" + String.format(java.util.Locale.ROOT, "%.2f", s.score()));
        }

        System.out.println("[ending-eval] chosen=" + (best != null ? best.endingId() : fallbackEndingId));
        System.out.println();
    }

    private EndingScore scoreEnding(String endingId, EndingCriteria c, String hintedEndingId, int h, int v, int t) {
        int total = h + v + t;
        int corruption = v - h; // positive means "more violent than humane"
        int imbalance = Math.abs(h - v) + Math.abs(h - t) + Math.abs(v - t);

        boolean passes = true;
        passes &= c.minHumanity == null || h >= c.minHumanity;
        passes &= c.maxHumanity == null || h <= c.maxHumanity;
        passes &= c.minViolence == null || v >= c.minViolence;
        passes &= c.maxViolence == null || v <= c.maxViolence;
        passes &= c.minTruth == null || t >= c.minTruth;
        passes &= c.maxTruth == null || t <= c.maxTruth;
        passes &= c.minTotal == null || total >= c.minTotal;
        passes &= c.maxTotal == null || total <= c.maxTotal;
        passes &= c.minCorruption == null || corruption >= c.minCorruption;
        passes &= c.maxCorruption == null || corruption <= c.maxCorruption;
        passes &= c.maxImbalance == null || imbalance <= c.maxImbalance;

        double score =
                c.weightHumanity * h +
                        c.weightViolence * v +
                        c.weightTruth * t +
                        c.weightTotal * total +
                        c.weightCorruption * corruption +
                        c.weightImbalance * (-imbalance);

        if (hintedEndingId != null && hintedEndingId.equals(endingId)) {
            score += c.hintBonus;
        }

        return new EndingScore(endingId, passes, score);
    }

    private static Map<String, EndingCriteria> loadCriteria(Properties props) {
        Map<String, EndingCriteria> map = new LinkedHashMap<>();

        // Any ending.*.key entry will be picked up. Endings without any keys are ignored.
        for (String key : props.stringPropertyNames()) {
            if (!key.startsWith("ending.")) continue;
            String remainder = key.substring("ending.".length());
            int dot = remainder.indexOf('.');
            if (dot <= 0) continue;
            String endingId = remainder.substring(0, dot).trim();
            if (endingId.isEmpty()) continue;
            map.putIfAbsent(endingId, new EndingCriteria());
        }

        for (Map.Entry<String, EndingCriteria> entry : map.entrySet()) {
            String id = entry.getKey();
            EndingCriteria c = entry.getValue();

            c.minHumanity = readInt(props, "ending." + id + ".minHumanity");
            c.maxHumanity = readInt(props, "ending." + id + ".maxHumanity");
            c.minViolence = readInt(props, "ending." + id + ".minViolence");
            c.maxViolence = readInt(props, "ending." + id + ".maxViolence");
            c.minTruth = readInt(props, "ending." + id + ".minTruth");
            c.maxTruth = readInt(props, "ending." + id + ".maxTruth");
            c.minTotal = readInt(props, "ending." + id + ".minTotal");
            c.maxTotal = readInt(props, "ending." + id + ".maxTotal");
            c.minCorruption = readInt(props, "ending." + id + ".minCorruption");
            c.maxCorruption = readInt(props, "ending." + id + ".maxCorruption");
            c.maxImbalance = readInt(props, "ending." + id + ".maxImbalance");

            c.weightHumanity = readDouble(props, "ending." + id + ".wHumanity", 0.0);
            c.weightViolence = readDouble(props, "ending." + id + ".wViolence", 0.0);
            c.weightTruth = readDouble(props, "ending." + id + ".wTruth", 0.0);
            c.weightTotal = readDouble(props, "ending." + id + ".wTotal", 0.0);
            c.weightCorruption = readDouble(props, "ending." + id + ".wCorruption", 0.0);
            c.weightImbalance = readDouble(props, "ending." + id + ".wImbalance", 0.0);
            c.hintBonus = readDouble(props, "ending." + id + ".hintBonus", 0.0);
        }

        return map;
    }

    private static Integer readInt(Properties props, String key) {
        String raw = props.getProperty(key);
        if (raw == null) return null;
        raw = raw.trim();
        if (raw.isEmpty()) return null;
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static double readDouble(Properties props, String key, double defaultValue) {
        String raw = props.getProperty(key);
        if (raw == null) return defaultValue;
        raw = raw.trim();
        if (raw.isEmpty()) return defaultValue;
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException ignored) {
            return defaultValue;
        }
    }

    private static Properties loadPropertiesFromClasspath(String resourceName) {
        Properties props = new Properties();
        // 1) Classpath (works when running via Maven/IDE with resources)
        try (InputStream in = EndingEvaluator.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (in != null) {
                try (Reader r = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                    props.load(r);
                }
            }
        } catch (IOException ignored) {
            // If config can't be loaded, we still run with empty properties and fall back.
        }

        // 2) Filesystem fallback (helps when running with plain `javac/java` without resources)
        if (!props.isEmpty()) return props;

        Path[] candidates = new Path[] {
                Paths.get(resourceName),
                Paths.get("src", "main", "resources", resourceName),
                Paths.get("interactive-storytelling", "src", "main", "resources", resourceName)
        };

        for (Path p : candidates) {
            try {
                if (!Files.exists(p)) continue;
                try (Reader r = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
                    props.load(r);
                }
                if (!props.isEmpty()) return props;
            } catch (IOException ignored) {
                // continue
            }
        }

        return props;
    }

    private static final class EndingCriteria {
        Integer minHumanity;
        Integer maxHumanity;
        Integer minViolence;
        Integer maxViolence;
        Integer minTruth;
        Integer maxTruth;
        Integer minTotal;
        Integer maxTotal;
        Integer minCorruption;
        Integer maxCorruption;
        Integer maxImbalance;

        double weightHumanity;
        double weightViolence;
        double weightTruth;
        double weightTotal;
        double weightCorruption;
        double weightImbalance;

        double hintBonus;
    }

    private record EndingScore(String endingId, boolean passesHardRules, double score) {}
}

