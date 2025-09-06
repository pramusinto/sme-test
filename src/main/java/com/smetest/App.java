package com.smetest;

import com.smetest.core.CommandHandler;
import com.smetest.core.SheetManager;
import com.smetest.command.*;

import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		SheetManager sheetManager = new SheetManager();
		CommandHandler registry = new CommandHandler();

		registry.register(new ShowCommand(registry));
		registry.register(new SaveSheetCommand(sheetManager));
		registry.register(new SwitchSheetCommand(sheetManager));
		registry.register(new ListSheetsCommand(sheetManager));
		registry.register(new ExitCommand());

		System.out.println("Welcome to SME CLI Test. Type 'show' to see available commands.");

		boolean keepRunning = true;
		while (keepRunning) {
			System.out.print("> ");
			String input = scanner.nextLine().trim();
			if (input.isEmpty()) continue;
			keepRunning = registry.execute(input);
		}

		scanner.close();
	}
}
