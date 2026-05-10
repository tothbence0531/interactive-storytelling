package com.recmode.views;

/** Boot-up sequence that imitates an OS starting up. */
public class IntroSequenceView {

    private static final String PROP_SKIP_INTRO = "story.skipIntro";
    private static final String PROP_FAST_INTRO = "story.fastIntro";//delete this after testing


  // ANSI color codes
  private static final String RESET = "\u001B[0m";
  private static final String GREEN = "\u001B[32m";
  private static final String YELLOW = "\u001B[33m";
  private static final String RED = "\u001B[31m";
  private static final String DIM = "\u001B[2m";
  private static final String BOLD = "\u001B[1m";
  private static final String CYAN = "\u001B[36m";

  // ASCII separator
  private static final String SEP = "============================================================";

  // Boot log entries: {label, status, delay-after-print (ms)}
  private static final Object[][] BOOT_LINES = {
    {"BIOS version 2.7.1 -- SED Interactive Engine", "INFO", 300},
    {"Initializing memory subsystems", "OK", 250},
    {"Loading kernel modules", "OK", 200},
    {"Starting udev daemon", "OK", 150},
    {"Mounting virtual file systems", "OK", 200},
    {"Checking root filesystem integrity", "OK", 350},
    {"Loading story engine core", "OK", 200},
    {"Initialising player state manager", "OK", 180},
    {"Attaching narrative decision tree", "OK", 220},
    {"Loading ASCII art gallery assets", "OK", 200},
    {"Starting moral tracking service", "OK", 250},
    {"Verifying save-state integrity", "WARN", 300},
    {"Recovering corrupted node cache", "WARN", 400},
    {"Reloading narrative index", "FAIL", 300},     
    {"Attempting fallback boot sequence", "FAIL", 500}
  };

  // String padding for boot log labels
  private static final int LABEL_WIDTH = 52;

  public static void run() {

      if (Boolean.parseBoolean(System.getProperty(PROP_SKIP_INTRO, "false"))) {
          return;
      }//delete this after testing

    clearTerminal();
    printBootHeader();
    printBootLog();
    printFailureMessage();
    printHelp();
  }

  /** Cross-platform terminal clear. */
  private static void clearTerminal() {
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

   /** Print the BIOS/boot header banner. */
  private static void printBootHeader() {
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println(BOLD + GREEN + "  SED Interactive Story System v1.0.0" + RESET);
    System.out.println(DIM + GREEN + "  Copyright (C) 2026 SED Team. All rights reserved." + RESET);
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println();
    sleep(400);
  }

   /** Iterate through boot log lines and print each with a colored status tag. */
  private static void printBootLog() {
    for (Object[] entry : BOOT_LINES) {
      String label = (String) entry[0];
      String status = (String) entry[1];
      int delay = (int) entry[2];

      String paddedLabel = String.format("%-" + LABEL_WIDTH + "s", label);

      String statusTag;
      switch (status) {
        case "OK":
          statusTag = GREEN + "[  OK  ]" + RESET;
          break;
        case "WARN":
          statusTag = YELLOW + "[  WARN  ]" + RESET;
          break;
        case "FAIL":
          statusTag = RED + "[  FAIL  ]" + RESET;
          break;
        default:
          statusTag = DIM + "[  INFO  ]" + RESET;  
          break;
      }

      System.out.println("  " + paddedLabel + "  " + statusTag);
      sleep(delay);
    }
    System.out.println();
  }

  /** Print the final failure message. */
  private static void printFailureMessage() {
    System.out.println(BOLD + RED + SEP + RESET);
    System.out.println(BOLD + RED + "  System has failed to start properly, entering recovery mode..." + RESET);
    System.out.println(BOLD + RED + SEP + RESET);
    System.out.println();
    sleep(3000);
  }

  private static void printHelp() {
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println(BOLD + GREEN + "  Available commands:" + RESET);
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println();
    System.out.println(DIM + "  " + RESET + CYAN + "  open [file]" + RESET + "   - open a file with given name");
    System.out.println(DIM + "  " + RESET + CYAN + "  open" + RESET + "          - open the current file");
    System.out.println(DIM + "  " + RESET + CYAN + "  list" + RESET + "          - list all visited files");
    System.out.println(DIM + "  " + RESET + CYAN + "  help" + RESET + "          - show this help");
    System.out.println(DIM + "  " + RESET + CYAN + "  exit" + RESET + "          - exit the program");
    System.out.println();
    System.out.println(DIM + "  Type a number to make a choice when prompted." + RESET);
    System.out.println();
    sleep(2000);
  }

  /** Silent sleep helper. */
  private static void sleep(int ms) {

      if (Boolean.parseBoolean(System.getProperty(PROP_FAST_INTRO, "false"))) {
          return;
      }//delet this after testing

    try { 
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}