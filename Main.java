import java.util.Scanner;

import controllers.CliController;
import services.CliService;

public class Main {
  public static void main(String[] args) {
    views.IntroSequence.run();
    
    CliController cliController = createController();
    cliController.start();
  }

  private static CliController createController() {
        Scanner scanner = new Scanner(System.in);
        CliService cliService = new CliService();

        return new CliController(scanner, cliService);
    }
}
