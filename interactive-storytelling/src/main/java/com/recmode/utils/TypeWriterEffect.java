package com.recmode.utils;

import java.util.concurrent.atomic.AtomicBoolean;

public class TypeWriterEffect {

    private static final String PROP_FAST = "story.fast";
    private static final String PROP_DELAY_MS = "story.typewriterDelayMs";


    private static final int DEFAULT_DELAY_MS = 50;
    private final AtomicBoolean isPrinting = new AtomicBoolean(false);

    public boolean isPrinting() {
        return isPrinting.get();
    }

    public void print(String text) {
        print(text, DEFAULT_DELAY_MS);
    }

    public void print(String text, int delayMs) {
        if (text == null) return;
        int ms = resolveDelayMs(delayMs);
        if (ms <= 0) {
            isPrinting.set(true);
            System.out.println(text);
            isPrinting.set(false);
            return;
        }
        isPrinting.set(true);
        for (char ch : text.toCharArray()) {
            System.out.print(ch);
            System.out.flush();
            try {
                Thread.sleep(ms);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isPrinting.set(false);
                return;
            }
        }
        System.out.println();
        isPrinting.set(false);
    }

    private static int resolveDelayMs(int requestedDelayMs) {
        if (Boolean.parseBoolean(System.getProperty(PROP_FAST, "false"))) {
            return parseDelayPropertyOrDefault(0);
        }
        Integer override = parseDelayProperty();
        if (override != null) {
            return override;
        }
        return requestedDelayMs;
    }

    /** When {@code story.fast} is true and {@code story.typewriterDelayMs} is set, uses that value (e.g. 1 for near-instant). */
    private static int parseDelayPropertyOrDefault(int defaultWhenUnset) {
        Integer override = parseDelayProperty();
        return override != null ? override : defaultWhenUnset;
    }

    private static Integer parseDelayProperty() {
        String raw = System.getProperty(PROP_DELAY_MS);
        if (raw == null || raw.isBlank()) return null;
        try {
            return Math.max(0, Integer.parseInt(raw.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}