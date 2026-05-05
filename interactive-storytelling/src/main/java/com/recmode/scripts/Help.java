package com.recmode.scripts;

import com.recmode.services.HelpService;

public class Help implements Script {
    private final HelpService helpService;

    public Help(HelpService helpService) {
        this.helpService = helpService;
    }

    @Override
    public void execute(String[] args) {
        helpService.printHelp();
    }
}
