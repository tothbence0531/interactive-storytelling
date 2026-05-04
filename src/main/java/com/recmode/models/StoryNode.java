package models;

import java.util.List;
import java.util.Collections;

public class StoryNode {
    private final String id;
    private final String title;
    private final String text;
    private final String asciiArt;
    private final List<Choice> choices;
    private final int humanityDelta;
    private final int violenceDelta;
    private final int truthDelta;

    public StoryNode(String id, String title, String text, String asciiArt, List<Choide> choices, int humanityDelta, int violenceDelta, int truthDelta) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.asciiArt = asciiArt;
        this.choices = Collections.unmodifiableList(choices);
        this. humanityDelta = humanityDelta;
        this.violenceDelta = violenceDelta;
        this.truthDelta = truthDelta;
    }

    public StoryNode(String id, String title, String text, List<Choice> choices) {
        this(id, title, text, null, choices, 0, 0, 0);
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getText() {
        return this.text;
    }

    public String getAsciiArt() {
        return this.asciiArt;
    }

    public List<Choice> getChoices() {
        return this.choices;
    }

    public boolean isEndingNode() {
        return this.choices.isEmpty();
    }

    public int getHumanityDelta() {
        return this.humanityDelta;
    }

    public int getViolenceDelta() {
        return this.violenceDelta;
    }

    public int get truthDelta() {
        return this.truthDelta;
    }
}