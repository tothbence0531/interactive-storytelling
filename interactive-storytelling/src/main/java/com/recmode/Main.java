package com.recmode;

import java.util.Scanner;

import com.recmode.controllers.CliController;
import com.recmode.services.CliService;
import com.recmode.utils.TypeWriterEffect;

public class Main {
  public static void main(String[] args) {
    com.recmode.views.IntroSequenceView.run();
    
    CliController cliController = createController();
    cliController.start();
  }

  private static CliController createController() {
    Scanner scanner = new Scanner(System.in);
    TypeWriterEffect typeWriterEffect = new TypeWriterEffect();
    CliService cliService = new CliService(typeWriterEffect);

    return new CliController(scanner, cliService);
  }
}
