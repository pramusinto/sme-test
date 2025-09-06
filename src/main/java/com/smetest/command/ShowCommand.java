package com.smetest.command;

import com.smetest.core.CommandHandler;

public class ShowCommand implements Command {
    private final CommandHandler registry;

    public ShowCommand(CommandHandler registry) {
        this.registry = registry;
    }

    @Override
    public String getName() {
        return "show";
    }

    @Override
    public String getDescription() {
        return "Show all available commands";
    }

    @Override
    public boolean execute(String[] args) {
        System.out.println("Available commands:");
        registry.getCommands().forEach(c ->
                System.out.println("- " + c.getName() + " : " + c.getDescription())
        );
        return true;
    }
}
