package com.estuproject.library.pattern.strategy;

import com.estuproject.library.model.Book;

import java.util.List;

public interface SortStrategy {

    List<Book> sort(List<Book> books);
}