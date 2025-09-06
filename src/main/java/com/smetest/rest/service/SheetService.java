package com.smetest.rest.service;

import com.smetest.rest.model.Sheet;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SheetService {
    private final Map<String, Sheet> sheets = new HashMap<>();
    private Sheet current;

    public SheetService() {
        Sheet defaultSheet = new Sheet("default");
        sheets.put("default", defaultSheet);
        current = defaultSheet;
    }

    public Collection<Sheet> listSheets() {
        return sheets.values();
    }

    public Sheet saveSheet(String name) {
        Sheet sheet = new Sheet(name);
        sheets.put(name, sheet);
        current = sheet;
        return sheet;
    }

    public boolean switchSheet(String name) {
        Sheet sheet = sheets.get(name);
        if (sheet == null) {
            return false;
        }
        current = sheet;
        return true;
    }

    public Sheet getCurrentSheet() {
        return current;
    }
}