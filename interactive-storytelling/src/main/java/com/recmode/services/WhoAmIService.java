package com.recmode.services;

import com.recmode.views.WhoAmIView;

public class WhoAmIService {
    private final WhoAmIView whoAmIView;

    public WhoAmIService(WhoAmIView whoAmIView) {
        this.whoAmIView = whoAmIView;
    }

    public void printWhoAmI() {
        whoAmIView.display();
    }
}