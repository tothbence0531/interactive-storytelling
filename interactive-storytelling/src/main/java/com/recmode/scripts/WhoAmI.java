package com.recmode.scripts;

import com.recmode.services.WhoAmIService;

public class WhoAmI implements Script {
    private final WhoAmIService whoAmIService;

    public WhoAmI(WhoAmIService whoAmIService) {
        this.whoAmIService = whoAmIService;
    }

    @Override
    public void execute(String[] args) {
        whoAmIService.printWhoAmI();
    }
}