package com.recmode.views;

import com.recmode.models.Choice;
import com.recmode.models.StoryNode;
import com.recmode.utils.TypeWriterEffect;
import com.recmode.utils.TextStyles;

import java.util.List;

public class NodeView {

  private final TypeWriterEffect typeWriterEffect;

  public NodeView(TypeWriterEffect typeWriterEffect) {
    this.typeWriterEffect = typeWriterEffect;
  }

  public void displayNode(StoryNode node, boolean isCurrent, String choiceMade) {
    if (node == null) return;

    System.out.println();
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println(TextStyles.BOLD + TextStyles.GREEN + "  " + node.getTitle() + TextStyles.RESET);
    System.out.println(TextStyles.DIM + TextStyles.GREEN + TextStyles.SEP + TextStyles.RESET);
    System.out.println();

      boolean ending = node.isEndingNode();
      String ascii = node.getAsciiArt() == null ? null : node.getAsciiArt().strip();

      // mid-story nodes: art above body. Ending nodes: art after body so it stays visible at the end.
      if (!ending && ascii != null && !ascii.isBlank()) {
          System.out.println(TextStyles.DIM + ascii + TextStyles.RESET);

      System.out.println();
    }

    typeWriterEffect.print("  " + node.getText().replace("\n", "\n  "), 25);
    System.out.println();

      if (ending && ascii != null && !ascii.isBlank()) {
          System.out.println(TextStyles.DIM + TextStyles.CYAN + ascii.replace("\n", "\n  ") + TextStyles.RESET);
          System.out.println();
      }

      if (ending) {
      displayEnding(node);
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
    System.out.println(TextStyles.DIM + "  Use 'list' to see available files." + TextStyles.RESET);
  }

  private void displayChoices(List<Choice> choices) {
    System.out.println(TextStyles.DIM + "  What do you do?" + TextStyles.RESET);
    System.out.println();
    int i = 1;
    for (Choice choice : choices) {
      System.out.println(TextStyles.CYAN + "  [" + i + "]" + TextStyles.RESET + " " + choice.getText());
      i++;
    }
    System.out.println();
    System.out.println(TextStyles.DIM + "  Type a number to choose, or 'list' to see all files." + TextStyles.RESET);
    System.out.println();
  }

  private void displayReadOnly(List<Choice> choices, String choiceMade) {
    System.out.println(TextStyles.DIM + "  Choices:" + TextStyles.RESET);
    System.out.println();
    for (Choice choice : choices) {
      boolean chosen = choice.getText().equals(choiceMade);
      String prefix = chosen ? TextStyles.GREEN + "  [+] " : TextStyles.DIM + "  [ ] ";
      System.out.println(prefix + choice.getText() + TextStyles.RESET);
    }
    System.out.println();
    System.out.println(TextStyles.DIM + "  [ read-only - enter 'open' to continue ]" + TextStyles.RESET);
    System.out.println();
  }

  private void displayEnding(StoryNode node) {
    System.out.println();

    node.getEndingView().displayScene();

    System.out.println(TextStyles.BOLD + TextStyles.YELLOW + "  [ GAME OVER ]" + TextStyles.RESET);
    System.out.println(TextStyles.DIM + "  Type 'exit' to leave, or 'list' to review your journey." + TextStyles.RESET);
    System.out.println();
  }
}
