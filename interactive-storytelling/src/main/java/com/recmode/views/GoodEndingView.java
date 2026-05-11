package com.recmode.views;

public class GoodEndingView implements EndingView{

    @Override
    public void displayScene() {
        String art =
                "  _____________________________\n" +
                        " /                             \\\n" +
                        "|   SYSTEM STATUS:  STABLE      |\n" +
                        "|   PATCHES:        APPLIED     |\n" +
                        "|   BACKUPS:        PARTIAL     |\n" +
                        " \\_____________________________/\n";

        String text =
                "The system is stable. Not perfect—scars remain—but functional.\n" +
                        "You did what you could with what you had.\n" +
                        "Sometimes that has to be enough.\n\n" +
                        "[ MODERATE ENDING — The system survives. ]";

        System.out.println(art);
        System.out.println(text);

    }
}
