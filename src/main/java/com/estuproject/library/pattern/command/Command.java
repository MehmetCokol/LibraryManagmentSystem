package com.estuproject.library.pattern.command;

public interface Command {

    void execute();

    void undo();
}