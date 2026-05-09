package com.recmode.views;

public class BadEndingView implements EndingView{

    @Override
    public void displayScene(){
        String art =
                "      ________\n" +
                        "     /  ____  \\\n" +
                        "    /  / __ \\  \\\n" +
                        "   |  | |  | |  |\n" +
                        "   |  | |__| |  |   CORRUPTION\n" +
                        "    \\  \\____/  /\n" +
                        "     \\________/\n" +
                        "        ||\n" +
                        "        ||   $$$\n";

        String text =
                "The data is sold. You're rich—whatever that means for a process.\n" +
                        "The lives inside the vault are scattered, traded, used.\n" +
                        "You told yourself it was pragmatic.\n" +
                        "You were lying.\n\n" +
                        "[ VILLAIN ENDING — Power has a price. ]";

        System.out.println(art);
        System.out.println(text);
    }
}
