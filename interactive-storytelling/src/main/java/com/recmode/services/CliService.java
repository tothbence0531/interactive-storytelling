package com.recmode.services;

import com.recmode.models.PlayerState;
import com.recmode.scripts.ScriptManager;
import com.recmode.views.HelpView;
import com.recmode.views.NodeView;
import com.recmode.views.WhoAmIView;
import com.recmode.utils.TypeWriterEffect;

public class CliService {

    private final ScriptManager scriptManager;
    private final TypeWriterEffect typeWriterEffect;
    private final NodeEngineService nodeEngine;
    private final NodeView nodeView;
    private final ListService listService;  

    public CliService(TypeWriterEffect tWE) {
        typeWriterEffect = tWE;

        // Create PlayerState and NodeEngine
        PlayerState playerState = new PlayerState();
        nodeEngine = new NodeEngineService(playerState);

        // Create NodeView
        nodeView = new NodeView(typeWriterEffect);

        WhoAmIView whoAmIView = new WhoAmIView();

        // Connect services
        HelpView helpView     = new HelpView();
        ExitService exitService = new ExitService();
        HelpService helpService = new HelpService(helpView);
        WhoAmIService whoAmIService = new WhoAmIService(whoAmIView);
        listService = new ListService(nodeEngine);
        OpenService openService = new OpenService(nodeEngine, nodeView);

        scriptManager = new ScriptManager(exitService, helpService, whoAmIService, listService, openService);

        // At start open first node
        //openService.openNode(null);
    }

    public boolean isTWEPrinting() {
        return typeWriterEffect.isPrinting();
    }

    public void handleInput(String input) {

        if (input == null || input.isBlank()) {
            typeWriterEffect.print("Error: Empty command. Type 'help' to list available commands.");
            return;
        }

        String[] tokens  = input.trim().split("\\s+", 2);
        String command   = tokens[0].toLowerCase();
        String[] args    = tokens.length > 1 ? new String[]{tokens[1]} : new String[0];

        // If number is given as an answer choice is made
        if (command.matches("\\d+")) {
            handleChoiceInput(Integer.parseInt(command));
            return;
        }

        if (!scriptManager.hasCommand(command)) {
            typeWriterEffect.print("Error: Unknown command '" + command + "'. Type 'help' to list available commands.");
            return;
        }

        scriptManager.executeCommand(command, args);
    }

    // ── Private ──────────────────────────────────────────────────────────────

    private void handleChoiceInput(int choiceNumber) {
        if (nodeEngine.isGameOver()) {
            typeWriterEffect.print("The story has ended. Type 'exit' to leave.");
            return;
        }

        // If not viewing current node, show message
        if (!nodeEngine.isViewingCurrent()) {
            if (!nodeEngine.isGameStarted()) {
                typeWriterEffect.print("Type 'open' to start.");
            } else {
                typeWriterEffect.print("You have already made a choice here. Type 'open' to continue your journey.");
            }
            return;
        }


        boolean success = nodeEngine.makeChoice(choiceNumber);
        if (!success) {
            var cur = nodeEngine.getCurrentNode();
            if (cur == null) {
                typeWriterEffect.print("The story has ended. Type 'exit' to leave.");
                return;
            }
            int max = cur.getChoices().size();
            typeWriterEffect.print("Invalid choice. Please enter a number between 1 and " + max + ".");
            return;
        }

        // Show new node after successful choice
        //new OpenService(nodeEngine, nodeView).openNode(null); // ha ezt kikommentelem barmeddig lehet valasztgatni ugyanannal a node-nal
        listService.listNodes();
    }
}