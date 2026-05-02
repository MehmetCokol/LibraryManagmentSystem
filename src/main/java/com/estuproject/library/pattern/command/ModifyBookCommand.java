package com.estuproject.library.pattern.command;

import com.estuproject.library.model.Book;
import com.estuproject.library.repository.LibraryRepository;

public class ModifyBookCommand implements Command {

    private final LibraryRepository libraryRepository;
    private final Book oldBookState;
    private final Book newBookState;

    public ModifyBookCommand(LibraryRepository libraryRepository, Book oldBookState, Book newBookState) {
        this.libraryRepository = libraryRepository;
        this.oldBookState = new Book(oldBookState);
        this.newBookState = new Book(newBookState);
    }

    @Override
    public void execute() {
        libraryRepository.save(newBookState);
    }

    @Override
    public void undo() {
        libraryRepository.save(oldBookState);
    }
}