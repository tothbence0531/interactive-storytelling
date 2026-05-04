package services;

import models.Choice;
import models.StoryNode;
import utils.TypeWriterEffect;

import java.util.List;

/**
 * Opens a story node by ID
 * If node doesn't exist it throws error
 * Getting choice is in NodeViewService
 */
public class OpenService {

    private static final String RESET  = "\u001B[0m";
    private static final String GREEN  = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN   = "\u001B[36m";
    private static final String DIM    = "\u001B[2m";
    private static final String BOLD   = "\u001B[1m";
    private static final String SEP    = "------------------------------------------------------------";

    private final NodeEngine nodeEngine;
    private final TypeWriterEffect typeWriterEffect;

    public OpenService(NodeEngine nodeEngine, TypeWriterEffect typeWriterEffect) {
        this.nodeEngine = nodeEngine;
        this.typeWriterEffect = typeWriterEffect;
    }

    /**
     * Opens the given node
     * If nodeId is empty, it opens the current node
     */
    public void openNode(String nodeId) {
        // If ID is not given, current node is shown
        if (nodeId == null || nodeId.isBlank()) {
            displayNode(nodeEngine.getCurrentNode());
            return;
        }

        String id = nodeId.trim();

        if (!nodeEngine.nodeExists(id)) {
            System.out.println("File not found: " + id);
            System.out.println(DIM + "  Use 'list' to see available files." + RESET);
            return;
        }

        // Open Node
        nodeEngine.openNode(id);
        displayNode(nodeEngine.getCurrentNode());
    }

    // ── Display ────────────────────────────────────────────────────────

    private void displayNode(StoryNode node) {
        if (node == null) return;

        System.out.println();
        System.out.println(DIM + GREEN + SEP + RESET);
        System.out.println(BOLD + GREEN + "  " + node.getTitle() + RESET);
        System.out.println(DIM + GREEN + SEP + RESET);
        System.out.println();

        // ASCII art, if exists
        if (node.getAsciiArt() != null && !node.getAsciiArt().isBlank()) {
            System.out.println(DIM + node.getAsciiArt() + RESET);
            System.out.println();
        }

        // Main text with typewriter effect
        typeWriterEffect.print("  " + node.getText().replace("\n", "\n  "));
        System.out.println();

        if (node.isEndingNode()) {
            displayEnding();
            return;
        }

        // List choices
        displayChoices(node.getChoices());
    }

    private void displayChoices(List<Choice> choices) {
        System.out.println(DIM + "  What do you do?" + RESET);
        System.out.println();

        int i = 1;
        for (Choice choice : choices) {
            System.out.println(CYAN + "  [" + i + "]" + RESET + " " + choice.getText());
            i++;
        }

        System.out.println();
        System.out.println(DIM + "  Type a number to choose, or 'list' to see all files." + RESET);
        System.out.println();
    }

    private void displayEnding() {
        System.out.println();
        System.out.println(BOLD + YELLOW + "  [ GAME OVER ]" + RESET);
        System.out.println(DIM + "  Type 'exit' to leave, or 'list' to review your journey." + RESET);
        System.out.println();
    }
}