package com.recmode.views;

public class WhisperEventView implements RandomEventView {
    @Override
    public void execute() {
        String whisper = "I   C A N   S E E   Y O U R   H A N D S   O N   T H E   K E Y B O A R D . . .";
        for (char c : whisper.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(150); } catch (InterruptedException e) {}
        }
        System.out.println();
    }
}