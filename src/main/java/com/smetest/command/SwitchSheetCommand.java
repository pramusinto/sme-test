package com.smetest.command;

import com.smetest.core.SheetManager;

public class SwitchSheetCommand implements Command {
    private final SheetManager sheetManager;

    public SwitchSheetCommand(SheetManager sheetManager) {
        this.sheetManager = sheetManager;
    }

    @Override
    public String getName() {
        return "switch";
    }

    @Override
    public String getDescription() {
        return "Switch to an existing sheet (usage: switch <name>)";
    }

    @Override
    public boolean execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: switch <name>");
            return true;
        }
        sheetManager.switchSheet(args[0]);
        return true;
    }
}
