package com.recmode.utils;

public class ClearTerminal {
  /** Cross-platform terminal clear. */
  public static void run() {
    try {
      String os = System.getProperty("os.name").toLowerCase();
      ProcessBuilder pb;
      if (os.contains("win")) {
        pb = new ProcessBuilder("cmd", "/c", "cls");
      } else {
        pb = new ProcessBuilder("clear");
      }
      pb.inheritIO().start().waitFor();
    } catch (Exception e) {
      for (int i = 0; i < 50; i++) System.out.println();
    }
  }
}
