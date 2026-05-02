package com.estuproject.library.pattern.builder;

import com.estuproject.library.model.AvailabilityStatus;
import com.estuproject.library.model.Book;

import java.util.ArrayList;
import java.util.List;

public class BookBuilder {

    private int id;
    private String title;
    private String author;
    private int publicationYear;
    private String isbn;
    private String publisher;
    private String description;
    private List<String> categories = new ArrayList<>();
    private List<String> tags = new ArrayList<>();
    private AvailabilityStatus availabilityStatus = AvailabilityStatus.AVAILABLE;
    private int borrowCount = 0;

    public BookBuilder id(int id) {
        this.id = id;
        return this;
    }

    public BookBuilder title(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder author(String author) {
        this.author = author;
        return this;
    }

    public BookBuilder publicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
        return this;
    }

    public BookBuilder isbn(String isbn) {
        this.isbn = isbn;
        return this;
    }

    public BookBuilder publisher(String publisher) {
        this.publisher = publisher;
        return this;
    }

    public BookBuilder description(String description) {
        this.description = description;
        return this;
    }

    public BookBuilder categories(List<String> categories) {
        if (categories.size() > 3) {
            throw new IllegalArgumentException("A book can have at most 3 categories.");
        }

        this.categories = new ArrayList<>(categories);
        return this;
    }

    public BookBuilder tags(List<String> tags) {
        if (tags.size() > 3) {
            throw new IllegalArgumentException("A book can have at most 3 tags.");
        }

        this.tags = new ArrayList<>(tags);
        return this;
    }

    public BookBuilder availabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
        return this;
    }

    public BookBuilder borrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
        return this;
    }

    public Book build() {
        validateRequiredFields();

        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(publicationYear);
        book.setIsbn(isbn);
        book.setPublisher(publisher);
        book.setDescription(description);
        book.setCategories(categories);
        book.setTags(tags);
        book.setAvailabilityStatus(availabilityStatus);
        book.setBorrowCount(borrowCount);

        return book;
    }

    private void validateRequiredFields() {
        if (isBlank(title)) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }

        if (isBlank(author)) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        if (isBlank(isbn)) {
            throw new IllegalArgumentException("ISBN cannot be empty.");
        }

        if (publicationYear <= 0) {
            throw new IllegalArgumentException("Publication year must be greater than 0.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}