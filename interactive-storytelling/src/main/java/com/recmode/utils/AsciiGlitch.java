package com.recmode.utils;

import java.util.Random;

public class AsciiGlitch {

    private static final String GLITCH_CHARS = "!@#$%^&*<>?/\\|~`[]{}";
    private static final Random random = new Random();

    /**
     * Glitches an ASCII art.
     *
     * @param asciiArt  original ASCII art
     * @param maxShift  maximum number of characters to shift
     * @param glitchPct percentile if characters should be glitched
     * @param noisePct  percentile if characters should be replaced with random characters
     */
    public static String glitch(String asciiArt, int maxShift, double glitchPct, double noisePct) {
        String[] lines = asciiArt.split("\n");
        StringBuilder sb = new StringBuilder();

        for (String line : lines) {
            String result = line;

            // horizontal shift
            if (maxShift > 0 && random.nextDouble() * 100 < glitchPct) {
                int shift = random.nextInt(maxShift);
                result = " ".repeat(shift) + result;
            }

            // character noise
            if (noisePct > 0) {
                StringBuilder noisy = new StringBuilder();
                for (char c : result.toCharArray()) {
                    if (random.nextDouble() * 100 < noisePct) {
                        noisy.append(GLITCH_CHARS.charAt(random.nextInt(GLITCH_CHARS.length())));
                    } else {
                        noisy.append(c);
                    }
                }
                result = noisy.toString();
            }

            sb.append(result).append("\n");
        }

        return sb.toString();
    }
}