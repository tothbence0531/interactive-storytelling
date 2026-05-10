package com.recmode.services;

import com.recmode.models.ReadOnlyPlayerState;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

/**
 * Chooses ending node id from morality stats using endings.properties
 */
public final class EndingEvaluator {

    private static final String CONFIG_FILE = "endings.properties";

    private static final Set<String> ATTR_NAMES = Set.of(
            "minHumanity", "maxHumanity",
            "minViolence", "maxViolence",
            "minTruth", "maxTruth",
            "minTotal", "maxTotal",
            "minCorruption", "maxCorruption",
            "maxImbalance",
            "wHumanity", "wViolence", "wTruth", "wTotal", "wCorruption", "wImbalance",
            "hintBonus");

    private static final String BRANCH_GOOD = "frag_eg.txt";
    private static final String BRANCH_VILLAIN = "frag_ev.txt";

    private final Map<String, EndingCriteria> byEndingId;
    private final String fallbackId;
    private final String downgradeId;

    public EndingEvaluator() {
        this(loadProperties(CONFIG_FILE));
    }

    public EndingEvaluator(Properties props) {
        Objects.requireNonNull(props, "props");
        fallbackId = trimOrDefault(props.getProperty("endings.fallback"), "frag_eb.txt");
        String downgradeRaw = props.getProperty("endings.downgradeFromMoralityBranch");
        downgradeId = downgradeRaw == null ? "frag_eb.txt" : trimOrEmpty(downgradeRaw);
        byEndingId = loadCriteria(props);
    }

    public String evaluate(String hintedEndingId, ReadOnlyPlayerState ps) {
        if (ps == null || byEndingId.isEmpty()) {
            return fallbackId;
        }

        int h = ps.getHumanity();
        int v = ps.getViolence();
        int t = ps.getTruth();

        if (hintedEndingId != null) {
            EndingCriteria hinted = byEndingId.get(hintedEndingId);
            if (hinted != null) {
                EndingScore hintedScore = score(hintedEndingId, hinted, hintedEndingId, h, v, t);
                if (hintedScore.passesHardRules()) {
                    return hintedEndingId;
                }
                if (shouldDowngradeGoodOrVillain(hintedEndingId)) {
                    return downgradeId;
                }
            }
        }

        EndingScore best = byEndingId.entrySet().stream()
                .map(e -> score(e.getKey(), e.getValue(), hintedEndingId, h, v, t))
                .filter(EndingScore::passesHardRules)
                .max(Comparator.comparingDouble(EndingScore::score))
                .orElse(null);

        return best != null ? best.endingId() : fallbackId;
    }

    private boolean shouldDowngradeGoodOrVillain(String hintedEndingId) {
        if (downgradeId == null || downgradeId.isBlank() || !byEndingId.containsKey(downgradeId)) {
            return false;
        }
        return BRANCH_GOOD.equals(hintedEndingId) || BRANCH_VILLAIN.equals(hintedEndingId);
    }

    private static EndingScore score(String endingId, EndingCriteria c, String hintedEndingId, int h, int v, int t) {
        Derived d = Derived.from(h, v, t);
        boolean passes = passesHard(c, h, v, t, d);

        double soft = c.weightHumanity * h
                + c.weightViolence * v
                + c.weightTruth * t
                + c.weightTotal * d.total
                + c.weightCorruption * d.corruption
                + c.weightImbalance * (-d.imbalance);

        if (hintedEndingId != null && hintedEndingId.equals(endingId)) {
            soft += c.hintBonus;
        }

        return new EndingScore(endingId, passes, soft);
    }

    private static boolean passesHard(EndingCriteria c, int h, int v, int t, Derived d) {
        if (c.minHumanity != null && h < c.minHumanity) return false;
        if (c.maxHumanity != null && h > c.maxHumanity) return false;
        if (c.minViolence != null && v < c.minViolence) return false;
        if (c.maxViolence != null && v > c.maxViolence) return false;
        if (c.minTruth != null && t < c.minTruth) return false;
        if (c.maxTruth != null && t > c.maxTruth) return false;
        if (c.minTotal != null && d.total < c.minTotal) return false;
        if (c.maxTotal != null && d.total > c.maxTotal) return false;
        if (c.minCorruption != null && d.corruption < c.minCorruption) return false;
        if (c.maxCorruption != null && d.corruption > c.maxCorruption) return false;
        if (c.maxImbalance != null && d.imbalance > c.maxImbalance) return false;
        return true;
    }

    private static Map<String, EndingCriteria> loadCriteria(Properties props) {
        Map<String, EndingCriteria> map = new LinkedHashMap<>();

        for (String key : props.stringPropertyNames()) {
            if (!key.startsWith("ending.")) continue;
            String tail = key.substring("ending.".length());
            int dot = tail.lastIndexOf('.');
            if (dot <= 0) continue;
            String attr = tail.substring(dot + 1);
            if (!ATTR_NAMES.contains(attr)) continue;
            String endingId = tail.substring(0, dot).trim();
            if (!endingId.isEmpty()) {
                map.putIfAbsent(endingId, new EndingCriteria());
            }
        }

        for (Map.Entry<String, EndingCriteria> e : map.entrySet()) {
            fillOneEnding(props, e.getKey(), e.getValue());
        }
        return map;
    }

    private static void fillOneEnding(Properties props, String id, EndingCriteria c) {
        String p = "ending." + id + ".";
        c.minHumanity = readInt(props, p + "minHumanity");
        c.maxHumanity = readInt(props, p + "maxHumanity");
        c.minViolence = readInt(props, p + "minViolence");
        c.maxViolence = readInt(props, p + "maxViolence");
        c.minTruth = readInt(props, p + "minTruth");
        c.maxTruth = readInt(props, p + "maxTruth");
        c.minTotal = readInt(props, p + "minTotal");
        c.maxTotal = readInt(props, p + "maxTotal");
        c.minCorruption = readInt(props, p + "minCorruption");
        c.maxCorruption = readInt(props, p + "maxCorruption");
        c.maxImbalance = readInt(props, p + "maxImbalance");

        c.weightHumanity = readDouble(props, p + "wHumanity", 0);
        c.weightViolence = readDouble(props, p + "wViolence", 0);
        c.weightTruth = readDouble(props, p + "wTruth", 0);
        c.weightTotal = readDouble(props, p + "wTotal", 0);
        c.weightCorruption = readDouble(props, p + "wCorruption", 0);
        c.weightImbalance = readDouble(props, p + "wImbalance", 0);
        c.hintBonus = readDouble(props, p + "hintBonus", 0);
    }

    private static Integer readInt(Properties props, String key) {
        String raw = props.getProperty(key);
        if (raw == null) return null;
        raw = raw.trim();
        if (raw.isEmpty()) return null;
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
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
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private static Properties loadProperties(String resourceName) {
        Properties props = new Properties();
        ClassLoader cl = EndingEvaluator.class.getClassLoader();
        if (cl != null) {
            try (InputStream in = cl.getResourceAsStream(resourceName)) {
                if (in != null) {
                    props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
                }
            } catch (IOException ignored) {
                // keep empty
            }
        }

        if (!props.isEmpty()) {
            return props;
        }

        Path[] tries = {
                Paths.get(resourceName),
                Paths.get("src", "main", "resources", resourceName),
                Paths.get("interactive-storytelling", "src", "main", "resources", resourceName)
        };
        for (Path path : tries) {
            try {
                if (!Files.exists(path)) continue;
                try (var reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                    props.load(reader);
                }
                if (!props.isEmpty()) return props;
            } catch (IOException ignored) {
                // try next path
            }
        }
        return props;
    }

    private static String trimOrDefault(String raw, String defaultVal) {
        if (raw == null || raw.isBlank()) return defaultVal;
        return raw.trim();
    }

    /** Empty string in config means “no downgrade”. */
    private static String trimOrEmpty(String raw) {
        if (raw == null || raw.isBlank()) return null;
        return raw.trim();
    }

    private record Derived(int total, int corruption, int imbalance) {
        static Derived from(int h, int v, int t) {
            int total = h + v + t;
            int corruption = v - h;
            int imbalance = Math.abs(h - v) + Math.abs(h - t) + Math.abs(v - t);
            return new Derived(total, corruption, imbalance);
        }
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