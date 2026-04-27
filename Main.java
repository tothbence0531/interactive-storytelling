import java.util.Scanner;

import controllers.CliController;
import services.CliService;
import utils.TypeWriterEffect;

public class Main {
  public static void main(String[] args) {
    views.IntroSequence.run();
    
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
