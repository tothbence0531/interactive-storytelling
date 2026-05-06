package com.recmode.models;

public class Choice {
    private final String text;
    private final String nextNodeId;
    private final int humanityDelta;
    private final int violenceDelta;
    private final int truthDelta;

    public Choice(String text, String nextNodeId, int humanityDelta, int violenceDelta, int truthDelta) {
        this.text = text;
        this.nextNodeId = nextNodeId;
        this.humanityDelta = humanityDelta;
        this.violenceDelta = violenceDelta;
        this.truthDelta = truthDelta;
    }

    public Choice(String text, String nextNodeId) {
        this(text, nextNodeId, 0, 0, 0);
    }

    public String getText() {
        return this.text;
    }

    public String getNextNodeId() {
        return this.nextNodeId;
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