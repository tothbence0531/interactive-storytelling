package com.recmode.views;
import java.util.Random;

public class GlitchEventView implements RandomEventView {
    @Override
    public void execute() {
        Random rand = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_+-=[]{}|;:,.<>?";
        for (int i = 0; i < 500; i++) {
            if (i == 250) {
                System.out.print(" My HeAd huRTs ");
            } else {
                System.out.print(chars.charAt(rand.nextInt(chars.length())));
            }
            try { Thread.sleep(5); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        System.out.println("\n[SYSTEM RESTORED]");
    }
}