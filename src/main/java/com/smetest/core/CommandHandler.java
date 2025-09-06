package com.smetest.core;

import com.smetest.command.Command;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class CommandHandler {
    private final Map<String, Command> commands = new HashMap<>();

    public void register(Command command) {
        commands.put(command.getName(), command);
    }

    public boolean execute(String input) {
        String[] parts = input.split("\\s+");
        String commandName = parts[0];
        String[] args = java.util.Arrays.copyOfRange(parts, 1, parts.length);

        Command command = commands.get(commandName);
        if (command == null) {
            System.out.println("Unknown command: " + commandName);
            return true;
        }
        return command.execute(args);
    }

    public Collection<Command> getCommands() {
        return commands.values();
    }
}
