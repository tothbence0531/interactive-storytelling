package models;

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

    public int humanityDelta() {
        return this.humanityDelta;
    }

    public int violenceDelta() {
        return this.violenceDelta;
    }

    public truthDelta() {
        return this.truthDelta;
    }
}