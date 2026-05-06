package services;

import scripts.ScriptManager;
import views.HelpView;
import utils.TypeWriterEffect;

public class CliService {
    private final ScriptManager scriptManager;
    private final TypeWriterEffect typeWriterEffect;

    public CliService(TypeWriterEffect tWE) {
        typeWriterEffect = tWE;

        HelpView helpView = new HelpView();

        ExitService exitService = new ExitService();
        HelpService helpService = new HelpService(helpView);
        ListService listService = new ListService();
        OpenService openService = new OpenService();

        scriptManager = new ScriptManager(exitService, helpService, listService, openService);
    }

    public boolean isTWEPrinting() {
        return typeWriterEffect.isPrinting();
    }

    public void handleInput(String input) {
        if (input == null || input.isBlank()) {
            typeWriterEffect.print("Error: Empty command. Type 'help' to list available commands.");
            return;
        }

        String[] tokens = input.trim().split("\\s+", 2);
        String command = tokens[0].toLowerCase();
        String[] args = tokens.length > 1 ? new String[]{tokens[1]} : new String[0];

        if (!scriptManager.hasCommand(command)) {
            typeWriterEffect.print("Error: Unknown command '" + command + "'. Type 'help' to list available commands.");
            return;
        }

        scriptManager.executeCommand(command, args);
    }
}
