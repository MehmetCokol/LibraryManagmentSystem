package com.estuproject.library.service;

import com.estuproject.library.model.Book;
import com.estuproject.library.repository.LibraryRepository;

public class BorrowService {

    private final LibraryRepository libraryRepository;

    public BorrowService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public Book borrowBook(int bookId) {
        Book book = libraryRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));

        book.borrow();
        libraryRepository.save(book);

        return book;
    }

    public Book returnBook(int bookId) {
        Book book = libraryRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));

        book.returnBook();
        libraryRepository.save(book);

        return book;
    }
}