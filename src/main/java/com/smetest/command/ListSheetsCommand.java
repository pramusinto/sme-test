package com.smetest.command;

import com.smetest.core.SheetManager;

public class ListSheetsCommand implements Command {
    private final SheetManager sheetManager;

    public ListSheetsCommand(SheetManager sheetManager) {
        this.sheetManager = sheetManager;
    }

    @Override
    public String getName() {
        return "list";
    }

    @Override
    public String getDescription() {
        return "List all saved sheets";
    }

    @Override
    public boolean execute(String[] args) {
        System.out.println("Sheets:");
        sheetManager.listSheets().forEach(s -> System.out.println("- " + s));
        return true;
    }
}
