package com.recmode.services;

import com.recmode.utils.ClearTerminal;
import com.recmode.views.NodeView;

/**
 * Opens a story node by ID
 * If node doesn't exist it throws error
 * Getting choice is in NodeViewService
 */
public class OpenService {
    private final NodeEngineService nodeEngine;
    private final NodeView nodeView;

    public OpenService(NodeEngineService nodeEngine, NodeView nodeView) {
        this.nodeEngine = nodeEngine;
        this.nodeView = nodeView;
    }

    /**
     * Opens the given node
     * If nodeId is empty, it opens the current node
     */
    public void openNode(String nodeId) {
        ClearTerminal.run();
        if (nodeId == null || nodeId.isBlank()) {
            nodeEngine.resetViewing();
            nodeEngine.setCurrentNodeOpened(true); 
            nodeView.displayNode(nodeEngine.getCurrentNode(), true, null);
            return;
        }

        String id = nodeId.trim();

        if (!nodeEngine.nodeExists(id)) {
            nodeView.displayError("File not found: " + id);
            return;
        }

        if (!nodeEngine.isVisited(id)) {
            nodeView.displayError("Access denied: " + id);
            return;
        }

        boolean isCurrent = id.equals(nodeEngine.getCurrentNode().getId());
        nodeEngine.openNode(id);
        String choiceMade = nodeEngine.getChoiceMadeAt(id);
        nodeView.displayNode(nodeEngine.getViewingNode(), isCurrent, choiceMade);

        if (isCurrent) {
            nodeEngine.setCurrentNodeOpened(true);  
        }
    }   
}