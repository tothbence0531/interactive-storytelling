package com.recmode.scripts;

import com.recmode.services.OpenService;

public class Open implements Script {
    private final OpenService openService;

    public Open(OpenService openService) {
        this.openService = openService;
    }

    @Override
    public void execute(String[] args) {
        String nodeId = args.length > 0 ? args[0] : "";
        openService.openNode(nodeId);
    }
}