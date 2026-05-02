package com.estuproject.library.service;

import com.estuproject.library.model.Book;
import com.estuproject.library.model.SearchType;
import com.estuproject.library.model.SortType;
import com.estuproject.library.pattern.strategy.AscendingTitleSortStrategy;
import com.estuproject.library.pattern.strategy.AuthorSearchStrategy;
import com.estuproject.library.pattern.strategy.CategorySearchStrategy;
import com.estuproject.library.pattern.strategy.DescendingTitleSortStrategy;
import com.estuproject.library.pattern.strategy.IsbnSearchStrategy;
import com.estuproject.library.pattern.strategy.SearchStrategy;
import com.estuproject.library.pattern.strategy.SortStrategy;
import com.estuproject.library.pattern.strategy.TagSearchStrategy;
import com.estuproject.library.pattern.strategy.TitleSearchStrategy;
import com.estuproject.library.repository.LibraryRepository;

import java.util.List;

public class SearchService {

    private final LibraryRepository libraryRepository;

    public SearchService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public List<Book> searchBooks(SearchType searchType, String keyword, SortType sortType) {
        SearchStrategy searchStrategy = createSearchStrategy(searchType);
        SortStrategy sortStrategy = createSortStrategy(sortType);

        List<Book> books = libraryRepository.findAll();
        List<Book> searchResults = searchStrategy.search(books, keyword);

        return sortStrategy.sort(searchResults);
    }

    private SearchStrategy createSearchStrategy(SearchType searchType) {
        return switch (searchType) {
            case TITLE -> new TitleSearchStrategy();
            case AUTHOR -> new AuthorSearchStrategy();
            case ISBN -> new IsbnSearchStrategy();
            case CATEGORY -> new CategorySearchStrategy();
            case TAG -> new TagSearchStrategy();
        };
    }

    private SortStrategy createSortStrategy(SortType sortType) {
        return switch (sortType) {
            case ASCENDING -> new AscendingTitleSortStrategy();
            case DESCENDING -> new DescendingTitleSortStrategy();
        };
    }
}