package com.smetest.core;

import java.util.*;

public class SheetManager {
    private final Map<String, Sheet> sheets = new HashMap<>();
    private Sheet currentSheet = new Sheet("default");

    public SheetManager() {
        sheets.put(currentSheet.getName(), currentSheet);
    }

    public void saveSheet(String name) {
        Sheet sheet = new Sheet(name);
        sheets.put(name, sheet);
        currentSheet = sheet;
        System.out.println("Saved and switched to sheet: " + name);
    }

    public void switchSheet(String name) {
        Sheet sheet = sheets.get(name);
        if (sheet == null) {
            System.out.println("Sheet not found: " + name);
            return;
        }
        currentSheet = sheet;
        System.out.println("Switched to sheet: " + name);
    }

    public List<String> listSheets() {
        return new ArrayList<>(sheets.keySet());
    }

    public Sheet getCurrentSheet() {
        return currentSheet;
    }
}
