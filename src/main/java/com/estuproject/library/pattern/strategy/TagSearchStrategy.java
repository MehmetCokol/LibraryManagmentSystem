package com.estuproject.library.pattern.strategy;

import com.estuproject.library.model.Book;

import java.util.List;

public class TagSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        String lowerKeyword = keyword.toLowerCase();

        return books.stream()
                .filter(book -> book.getTags().stream()
                        .anyMatch(tag -> tag.toLowerCase().contains(lowerKeyword)))
                .toList();
    }
}