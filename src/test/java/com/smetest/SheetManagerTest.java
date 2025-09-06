package com.smetest.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SheetManagerTest {

    private SheetManager sheetManager;

    @BeforeEach
    void setUp() {
        sheetManager = new SheetManager();
    }

    @Test
    void testSaveSheet() {
        sheetManager.saveSheet("Sheet1");
        assertTrue(sheetManager.listSheets().contains("Sheet1"));
    }

    @Test
    void testSwitchSheet() {
        sheetManager.saveSheet("SheetA");
        sheetManager.switchSheet("SheetA");
        assertEquals("SheetA", sheetManager.getCurrentSheet().getName());
    }

    @Test
    void testSwitchToNonExistingSheet() {
        sheetManager.switchSheet("NotExist");
        assertEquals("default", sheetManager.getCurrentSheet().getName());
    }
}