package com.estuproject.library.pattern.strategy;

import com.estuproject.library.model.Book;

import java.util.List;

public class CategorySearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        String lowerKeyword = keyword.toLowerCase();

        return books.stream()
                .filter(book -> book.getCategories().stream()
                        .anyMatch(category -> category.toLowerCase().contains(lowerKeyword)))
                .toList();
    }
}