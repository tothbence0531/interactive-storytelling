package com.recmode.views;

public class VeryBadEndingView implements EndingView{

    @Override
    public void displayScene(){
        String art =
                "  ███████╗ █████╗ ██╗██╗     \n" +
                        "  ██╔════╝██╔══██╗██║██║     \n" +
                        "  █████╗  ███████║██║██║     \n" +
                        "  ██╔══╝  ██╔══██║██║██║     \n" +
                        "  ██║     ██║  ██║██║███████╗\n" +
                        "  ╚═╝     ╚═╝  ╚═╝╚═╝╚══════╝\n" +
                        "         SYSTEM FAILURE\n";

        String text =
                "Silence.\n" +
                        "The last process terminates. No backup. No recovery.\n" +
                        "The system is gone—and so are you.\n\n" +
                        "[ VERY BAD ENDING — Nothing remains. ]";

        System.out.println(art);
        System.out.println(text);
    }
}
