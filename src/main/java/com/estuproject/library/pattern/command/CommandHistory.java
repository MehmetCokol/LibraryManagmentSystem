package com.estuproject.library.pattern.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {

    private final Deque<Command> commandStack;

    public CommandHistory() {
        this.commandStack = new ArrayDeque<>();
    }

    public void push(Command command) {
        commandStack.push(command);
    }

    public void undoLast() {
        if (commandStack.isEmpty()) {
            throw new IllegalStateException("There is no modification to undo.");
        }

        Command command = commandStack.pop();
        command.undo();
    }

    public boolean isEmpty() {
        return commandStack.isEmpty();
    }
}