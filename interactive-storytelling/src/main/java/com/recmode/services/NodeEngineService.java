package com.recmode.services;

import com.recmode.daos.StoryNodeRepository;
import com.recmode.models.Choice;
import com.recmode.models.PlayerState;
import com.recmode.models.StoryNode;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NodeEngineService {
    private final Map<String, StoryNode> nodes;
    private final PlayerState playerState;
    private final EndingEvaluator endingEvaluator;

    private String currentNodeId;
    private String viewingNodeId;

    private final Map<String, String> visitHistory = new LinkedHashMap<>();

    private final RandomEventService randomEventService = new RandomEventService();

    private boolean currentNodeOpened = false;

    private boolean gameStarted = false;

    public NodeEngineService(PlayerState playerState) {
        this.nodes = StoryNodeRepository.loadNodes();
        this.playerState = playerState;
        this.endingEvaluator = new EndingEvaluator();
        this.currentNodeId = StoryNodeRepository.getStartNodeId();
        visitHistory.put(currentNodeId, null);
    }


    // ── Queries ────────────────────────────────────────────────────────

    public StoryNode getCurrentNode() {
        return nodes.get(currentNodeId);
    }

    public StoryNode getViewingNode() {
        return nodes.get(viewingNodeId != null ? viewingNodeId : currentNodeId);
    }

    public boolean isViewingCurrent() {
        if (!gameStarted) return false;
        if (!currentNodeOpened) return false;
        return viewingNodeId == null || viewingNodeId.equals(currentNodeId);
    }

    public void resetViewing() {
        viewingNodeId = null;
    }

    public StoryNode getNodeById(String id) {
        return nodes.get(id);
    }

    public boolean nodeExists(String id) {
        return nodes.containsKey(id);
    }

    public void setCurrentNodeOpened(boolean value) {
        currentNodeOpened = value;
        if (value) gameStarted = true; 
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    // In order
    public List<String> getAllNodeIds() {
        return new ArrayList<>(nodes.keySet());
    }

    public boolean isVisited(String nodeId) {
        return visitHistory.containsKey(nodeId);
    }

    public String getChoiceMadeAt(String nodeId) {
        return visitHistory.get(nodeId);
    }

    public boolean isGameOver() {
        StoryNode current = getCurrentNode();
        if (current == null) {
            return true;
        }
        return current.isEndingNode();
    }

    public PlayerState getPlayerState() {
        return playerState;
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Opens a node by ID
     * If it doesn't exist, it returns false
     * Only visited or current node can be reopened
     * Can't jump to unknown node
     */
    public boolean openNode(String nodeId) {
        if (!nodes.containsKey(nodeId)) return false;
        viewingNodeId = nodeId;
        return true;
    }

    /**
     * Makes a decision on the current node
     * @param choiceIndex 1-based index (what the player sees)
     * @return true if successful, false if index is invalid
     */
    public boolean makeChoice(int choiceIndex) {
        StoryNode current = getCurrentNode();
        if (current == null || current.isEndingNode()) return false;

        List<Choice> choices = current.getChoices();
        if (choiceIndex < 1 || choiceIndex > choices.size()) return false;

        Choice chosen = choices.get(choiceIndex - 1);

        // Player state update
        applyNodeDeltas(current);
        applyChoiceDeltas(chosen);

        // Save history
        visitHistory.put(currentNodeId, chosen.getText());

        // Step to next node
        String nextId = chosen.getNextNodeId();
        currentNodeId = nextId;
        if (!visitHistory.containsKey(nextId)) {
            visitHistory.put(nextId, null);
        }

        // If next node is the ending one, then we apply the delta values
        StoryNode next = nodes.get(nextId);
        if (next != null && next.isEndingNode()) {
            applyNodeDeltas(next);
            String resolvedEnding = resolveEnding(nextId, playerState);
            if (!nodes.containsKey(resolvedEnding)) {
                System.err.println(
                        "[NodeEngine] EndingEvaluator returned unknown node id \"" + resolvedEnding
                                + "\"; staying on \"" + nextId + "\". Check endings.properties.");
                resolvedEnding = nextId;
            }
            currentNodeId = resolvedEnding;
            if (!visitHistory.containsKey(resolvedEnding)) {
                visitHistory.put(resolvedEnding, null);
            }
        }

        // Reset viewing after choice
        viewingNodeId = null;

        // Fire random event after choice (before next node renders)
        randomEventService.trigger(playerState);

        currentNodeOpened = false;  
        return true;
    }

    // ── Private helper functions ───────────────────────────────────────────────────────

    private void applyNodeDeltas(StoryNode node) {
        playerState.incrementHumanity(node.getHumanityDelta());
        playerState.incrementViolence(node.getViolenceDelta());
        playerState.incrementTruth(node.getTruthDelta());
    }

    private void applyChoiceDeltas(Choice choice) {
        playerState.incrementHumanity(choice.getHumanityDelta());
        playerState.incrementViolence(choice.getViolenceDelta());
        playerState.incrementTruth(choice.getTruthDelta());
    }

    private String resolveEnding(String hintedEndingId, PlayerState ps) {
        return endingEvaluator.evaluate(hintedEndingId, ps);
    }
}