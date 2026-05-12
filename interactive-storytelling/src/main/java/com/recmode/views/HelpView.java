package com.recmode.views;

import com.recmode.utils.TextStyles;

public class HelpView {
    public void showAvailableCommands() {
        System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
        System.out.println(TextStyles.BOLD + TextStyles.GREEN + "  Available commands:" + TextStyles.RESET);
        System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
        System.out.println();
        System.out.println(TextStyles.CYAN + "  help               " + TextStyles.RESET + "- prints available commands");
        System.out.println(TextStyles.CYAN + "  list               " + TextStyles.RESET + "- lists available files to recover");
        System.out.println(TextStyles.CYAN + "  open <file-name>   " + TextStyles.RESET + "- opens file with given name");
        System.out.println(TextStyles.CYAN + "  open               " + TextStyles.RESET + "- opens current file");
        System.out.println(TextStyles.CYAN + "  whoami             " + TextStyles.RESET + "- shows who you are");
        System.out.println(TextStyles.CYAN + "  exit               " + TextStyles.RESET + "- breaks connection with terminal");
    }
}
