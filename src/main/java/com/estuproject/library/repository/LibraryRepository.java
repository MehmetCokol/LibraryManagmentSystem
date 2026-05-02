package com.estuproject.library.repository;

import com.estuproject.library.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibraryRepository {

    private final List<Book> books;
    private int nextBookId;

    public LibraryRepository() {
        this.books = new ArrayList<>();
        this.nextBookId = 1;
    }

    public Book save(Book book) {
        if (book.getId() == 0) {
            book.setId(nextBookId++);
            books.add(book);
            return book;
        }

        Optional<Book> existingBook = findById(book.getId());

        if (existingBook.isPresent()) {
            existingBook.get().copyFrom(book);
            return existingBook.get();
        }

        books.add(book);
        return book;
    }

    public Optional<Book> findById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst();
    }

    public Optional<Book> findByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public boolean existsByIsbn(String isbn) {
        return books.stream()
                .anyMatch(book -> book.getIsbn().equalsIgnoreCase(isbn));
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }
}