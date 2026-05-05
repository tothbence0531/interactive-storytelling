package com.recmode.scripts;

import com.recmode.services.ExitService;

public class Exit implements Script {
    private final ExitService exitService;

    public Exit(ExitService exitService) {
        this.exitService = exitService;
    }

    @Override
    public void execute(String[] args) {
        exitService.exit();
    }
}
