package services;

import models.StoryNode;

import java.util.List;

/**
 * Lists the story nodes with the player stats
 *
 * Output:
 *   [✓] 01 - introduction          (choice: "I stepped forward")
 *   [→] 02 - the crossroads        ← current
 *       03 - ???
 */
public class ListService {

    private static final String RESET  = "\u001B[0m";
    private static final String GREEN  = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String DIM    = "\u001B[2m";

    private final NodeEngine nodeEngine;

    public ListService(NodeEngine nodeEngine) {
        this.nodeEngine = nodeEngine;
    }

    public void listNodes() {
        List<String> allIds = nodeEngine.getAllNodeIds();
        String currentId = nodeEngine.getCurrentNode().getId();

        System.out.println();
        System.out.println("  Recoverable files:");
        System.out.println();

        int index = 1;
        for (String nodeId : allIds) {
            StoryNode node = nodeEngine.getNodeById(nodeId);
            boolean visited  = nodeEngine.isVisited(nodeId);
            boolean isCurrent = nodeId.equals(currentId);
            String choiceMade = nodeEngine.getChoiceMadeAt(nodeId);

            String prefix;
            String titleColor;

            if (isCurrent) {
                prefix = YELLOW + "[+]" + " (" + nodeId + ")" + RESET;
                titleColor = YELLOW;
            } else if (visited && choiceMade != null) {
                prefix = GREEN + "[-]"+ " (" + nodeId + ")" + RESET;
                titleColor = GREEN;
            // } else if (visited) {
            //     // Visited, no choice yet
            //     prefix = YELLOW + "[...]" + RESET;
            //     titleColor = YELLOW;
            } else {
                // Not yet visited
                // prefix = DIM + "   " + RESET;
                // titleColor = DIM;

                continue;
            }

            String indexStr = String.format("%02d", index);
            String title = node.getTitle();

            String line = String.format("  %s %s - %s%s%s",
                prefix, indexStr, titleColor, title, RESET);

            System.out.print(line);

            // If choice made show it next to it
            if (choiceMade != null) {
                System.out.print(DIM + "   (choice: \"" + choiceMade + "\")" + RESET);
            }

            if (isCurrent) {
                System.out.print(YELLOW + "   <- current" + RESET);
            }

            System.out.println();
            index++;
        }

        System.out.println();
    }
}