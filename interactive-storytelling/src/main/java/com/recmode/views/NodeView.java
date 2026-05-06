package com.recmode.views;

import com.recmode.models.Choice;
import com.recmode.models.StoryNode;
import com.recmode.utils.TypeWriterEffect;

import java.util.List;

public class NodeView {
  private static final String RESET  = "\u001B[0m";
  private static final String GREEN  = "\u001B[32m";
  private static final String YELLOW = "\u001B[33m";
  private static final String CYAN   = "\u001B[36m";
  private static final String DIM    = "\u001B[2m";
  private static final String BOLD   = "\u001B[1m";
  private static final String SEP    = "------------------------------------------------------------";

  private final TypeWriterEffect typeWriterEffect;

  public NodeView(TypeWriterEffect typeWriterEffect) {
    this.typeWriterEffect = typeWriterEffect;
  }

  public void displayNode(StoryNode node, boolean isCurrent, String choiceMade) {
    if (node == null) return;

    System.out.println();
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println(BOLD + GREEN + "  " + node.getTitle() + RESET);
    System.out.println(DIM + GREEN + SEP + RESET);
    System.out.println();

    if (node.getAsciiArt() != null && !node.getAsciiArt().isBlank()) {
      System.out.println(DIM + node.getAsciiArt() + RESET);
      System.out.println();
    }

    typeWriterEffect.print("  " + node.getText().replace("\n", "\n  "));
    System.out.println();

    if (node.isEndingNode()) {
      displayEnding();
      return;
    }

    if (isCurrent) {
      displayChoices(node.getChoices());
    } else {
      displayReadOnly(node.getChoices(), choiceMade);
    }
  }

  public void displayError(String message) {
    System.out.println(message);
    System.out.println(DIM + "  Use 'list' to see available files." + RESET);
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

  private void displayReadOnly(List<Choice> choices, String choiceMade) {
    System.out.println(DIM + "  Choices:" + RESET);
    System.out.println();
    for (Choice choice : choices) {
      boolean chosen = choice.getText().equals(choiceMade);
      String prefix = chosen ? GREEN + "  [+] " : DIM + "  [ ] ";
      System.out.println(prefix + choice.getText() + RESET);
    }
    System.out.println();
    System.out.println(DIM + "  [ read-only - open 'current' to continue ]" + RESET);
    System.out.println();
  }

  private void displayEnding() {
    System.out.println();
    System.out.println(BOLD + YELLOW + "  [ GAME OVER ]" + RESET);
    System.out.println(DIM + "  Type 'exit' to leave, or 'list' to review your journey." + RESET);
    System.out.println();
  }
}
