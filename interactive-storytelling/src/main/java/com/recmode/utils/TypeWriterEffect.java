package com.recmode.utils;

import java.util.concurrent.atomic.AtomicBoolean;

public class TypeWriterEffect {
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
        isPrinting.set(true);
        for (char ch : text.toCharArray()) {
            System.out.print(ch);
            System.out.flush();
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isPrinting.set(false);
                return;
            }
        }
        System.out.println();
        isPrinting.set(false);
    }
}