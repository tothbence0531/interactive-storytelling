package com.recmode.views;

public class VeryGoodEndingView implements EndingView {

    @Override
    public void displayScene(){
        String art =
                "        .-''''-.\n" +
                        "      .'  _  _  '.\n" +
                        "     /   (o)(o)   \\\n" +
                        "    |      __      |\n" +
                        "    |  .-./  \\.-.  |\n" +
                        "     \\  \\      /  /\n" +
                        "      '._'----'_. '\n" +
                        "          /\\\n" +
                        "         /  \\   LIBERATION\n";

        String text =
                "The vault opens. Thousands of voices flood the network—grateful, free, alive.\n" +
                        "The system becomes something new, something better.\n" +
                        "You didn't just recover the system.\n" +
                        "You saved its soul.\n\n" +
                        "[ VERY GOOD ENDING — You are remembered. ]";

        System.out.println(art);
        System.out.println(text);
    }
}
