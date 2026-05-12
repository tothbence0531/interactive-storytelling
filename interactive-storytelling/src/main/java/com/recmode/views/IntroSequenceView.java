package com.recmode.views;

import com.recmode.utils.Sleep;
import com.recmode.utils.TextStyles;
import com.recmode.utils.ClearTerminal;

/** Boot-up sequence that imitates an OS starting up. */
public class IntroSequenceView {

    private static final String PROP_SKIP_INTRO = "story.skipIntro";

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

    ClearTerminal.run();
    printBootHeader();
    printBootLog();
    printFailureMessage();
    printHelp();
  }

   /** Print the BIOS/boot header banner. */
  private static void printBootHeader() {
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.GREEN + "  SED Interactive Story System v1.0.0" + TextStyles.RESET);
    System.out.println(TextStyles.DIM + TextStyles.GREEN + "  Copyright (C) 2026 SED Team. All rights reserved." + TextStyles.RESET);
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println();
    Sleep.run(400);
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
          statusTag = TextStyles.GREEN + "[  OK  ]" + TextStyles.RESET;
          break;
        case "WARN":
          statusTag = TextStyles.YELLOW + "[  WARN  ]" + TextStyles.RESET;
          break;
        case "FAIL":
          statusTag = TextStyles.RED + "[  FAIL  ]" + TextStyles.RESET;
          break;
        default:
          statusTag = TextStyles.DIM + "[  INFO  ]" + TextStyles.RESET;  
          break;
      }

      System.out.println("  " + paddedLabel + "  " + statusTag);
      Sleep.run(delay);
    }
    System.out.println();
  }

  /** Print the final failure message. */
  private static void printFailureMessage() {
    System.out.println(TextStyles.BOLD + TextStyles.RED + TextStyles.SEP + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.RED + "  System has failed to start properly, entering recovery mode..." + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.RED + TextStyles.SEP + TextStyles.RESET);
    System.out.println();
    Sleep.run(3000);
  }

  private static void printHelp() {
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.GREEN + "  Available commands:" + TextStyles.RESET);
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println();
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  whoami" + TextStyles.RESET + "             - show who you are");
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  open <file-name>" + TextStyles.RESET + "   - open a file with given name");
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  open" + TextStyles.RESET + "               - open the current file");
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  list" + TextStyles.RESET + "               - list all visited files");
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  help" + TextStyles.RESET + "               - show this help");
    System.out.println(TextStyles.DIM + "  " + TextStyles.RESET + TextStyles.CYAN + "  exit" + TextStyles.RESET + "               - exit the program");
    System.out.println();
    System.out.println(TextStyles.DIM + TextStyles.YELLOW + TextStyles.SEP + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.YELLOW + "  Fullscreen recommended for best experience." + TextStyles.RESET);
    System.out.println(TextStyles.DIM + TextStyles.YELLOW + TextStyles.SEP + TextStyles.RESET);
    System.out.println();
  }
}