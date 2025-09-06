package com.smetest.command;

public class ExitCommand implements Command {
    @Override
    public String getName() {
        return "exit";
    }

    @Override
    public String getDescription() {
        return "Exit the program";
    }

    @Override
    public boolean execute(String[] args) {
        System.out.println("thank you, shutdown . . .");
        return false;
    }
}
