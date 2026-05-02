package com.estuproject.library.pattern.strategy;

import com.estuproject.library.model.Book;

import java.util.List;

public class IsbnSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        String lowerKeyword = keyword.toLowerCase();

        return books.stream()
                .filter(book -> book.getIsbn().toLowerCase().contains(lowerKeyword))
                .toList();
    }
}