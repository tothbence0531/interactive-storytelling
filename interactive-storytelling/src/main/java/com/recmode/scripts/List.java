package com.recmode.scripts;

import com.recmode.services.ListService;

public class List implements Script {
    private final ListService listService;

    public List(ListService listService) {
        this.listService = listService;
    }

    @Override
    public void execute(String[] args) {
        listService.listNodes();
    }
}