package com.recmode.views;
import java.util.Random;

import com.recmode.utils.ClearTerminal;
import com.recmode.utils.Sleep;
import com.recmode.utils.TextStyles;

public class GlitchEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println(TextStyles.RED);
        ClearTerminal.run();

        for (int i = 0; i < 150; i++) {
            printGlitchArt(5000);
            Sleep.run(1);
            ClearTerminal.run();
        }

        System.out.println(TextStyles.GREEN + "\n[SYSTEM RESTORED]" + TextStyles.RESET);
        Sleep.run(2000);

        ClearTerminal.run();
    }

    private void printGlitchArt(int charCount) {
        Random rand = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_+-=[]{}|;:,.<>?";
        for (int i = 0; i < charCount; i++) {
            if (i == 250) {
                System.out.print(" My HeAd huRTs ");
            } else {
                System.out.print(chars.charAt(rand.nextInt(chars.length())));
            }
        }
    }
}