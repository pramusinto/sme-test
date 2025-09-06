package com.smetest.core;

import com.smetest.command.SaveSheetCommand;
import com.smetest.command.SwitchSheetCommand;
import com.smetest.command.ListSheetsCommand;
import com.smetest.command.ExitCommand;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandHandlerTest {
    private CommandHandler handler;
    private SheetManager sheetManager;

    @BeforeEach
    void setUp() {
        sheetManager = new SheetManager();
        handler = new CommandHandler();

        handler.register(new SaveSheetCommand(sheetManager));
        handler.register(new SwitchSheetCommand(sheetManager));
        handler.register(new ListSheetsCommand(sheetManager));
        handler.register(new ExitCommand());
    }

    @Test
    void testSaveAndSwitchSheet() {
        handler.execute("save TestSheet");
        assertTrue(sheetManager.listSheets().contains("TestSheet"));

        handler.execute("switch TestSheet");
        assertEquals("TestSheet", sheetManager.getCurrentSheet().getName());
    }

    @Test
    void testUnknownCommand() {
        boolean result = handler.execute("unknowncmd");
        assertTrue(result);
    }

    @Test
    void testExitCommand() {
        boolean keepRunning = handler.execute("exit");
        assertFalse(keepRunning);
    }
}