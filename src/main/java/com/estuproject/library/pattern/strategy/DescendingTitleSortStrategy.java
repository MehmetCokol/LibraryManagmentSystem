package com.estuproject.library.pattern.strategy;

import com.estuproject.library.model.Book;

import java.util.Comparator;
import java.util.List;

public class DescendingTitleSortStrategy implements SortStrategy {

    @Override
    public List<Book> sort(List<Book> books) {
        return books.stream()
                .sorted(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER).reversed())
                .toList();
    }
}