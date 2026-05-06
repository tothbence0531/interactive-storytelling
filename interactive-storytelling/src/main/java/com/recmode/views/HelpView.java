package com.recmode.views;

public class HelpView {
    public void showAvailableCommands() {
        System.out.println("Available commands:");
        System.out.println("  help               - prints available commands");
        System.out.println("  list               - lists available files to recover");
        System.out.println("  open <file-name>   - opens file with given name");
        System.out.println("  open               - opens current file");
        System.out.println("  exit               - breaks connection with terminal");
    }
}
