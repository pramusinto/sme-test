package com.smetest.command;

import com.smetest.core.SheetManager;

public class SaveSheetCommand implements Command {
    private final SheetManager sheetManager;

    public SaveSheetCommand(SheetManager sheetManager) {
        this.sheetManager = sheetManager;
    }

    @Override
    public String getName() {
        return "save";
    }

    @Override
    public String getDescription() {
        return "Save and switch to a new sheet (usage: save <name>)";
    }

    @Override
    public boolean execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: save <name>");
            return true;
        }
        sheetManager.saveSheet(args[0]);
        return true;
    }
}
