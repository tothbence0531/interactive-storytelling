package com.recmode.models;

import java.util.List;

import com.recmode.views.EndingView;

import java.util.Collections;

public class StoryNode {
    private final String id;
    private final String title;
    private final String text;
    private final String asciiArt;
    private final EndingView endingView;
    private final List<Choice> choices;
    private final int humanityDelta;
    private final int violenceDelta;
    private final int truthDelta;

    public StoryNode(String id, String title, String text, EndingView endingView, String asciiArt, List<Choice> choices, int humanityDelta, int violenceDelta, int truthDelta) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.asciiArt = asciiArt == null ? "" : asciiArt;
        this.endingView = endingView;
        this.choices = Collections.unmodifiableList(choices);
        this.humanityDelta = humanityDelta;
        this.violenceDelta = violenceDelta;
        this.truthDelta = truthDelta;
    }

    public StoryNode(String id, String title, String text, List<Choice> choices) {
        this(id, title, text, null, null, choices, 0, 0, 0);
    }

    public StoryNode(String id, String title, String text, String asciiArt, List<Choice> choices) {
        this(id, title, text, null, asciiArt, choices, 0, 0, 0);
    }

    public StoryNode(String id, String title, String text, EndingView endingView, List<Choice> choices) {
        this(id, title, text, endingView, null, choices, 0, 0, 0);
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

    public EndingView getEndingView() {
        return this.endingView;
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

    public int getTruthDelta() {
        return this.truthDelta;
    }
}