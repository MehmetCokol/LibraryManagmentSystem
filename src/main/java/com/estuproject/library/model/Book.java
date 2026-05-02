package com.estuproject.library.model;

import java.util.ArrayList;
import java.util.List;

public class Book {

    private int id;
    private String title;
    private String author;
    private int publicationYear;
    private String isbn;
    private String publisher;
    private String description;
    private List<String> categories;
    private List<String> tags;
    private AvailabilityStatus availabilityStatus;
    private int borrowCount;

    public Book() {
        this.categories = new ArrayList<>();
        this.tags = new ArrayList<>();
        this.availabilityStatus = AvailabilityStatus.AVAILABLE;
        this.borrowCount = 0;
    }

    public Book(Book other) {
        this.id = other.id;
        this.title = other.title;
        this.author = other.author;
        this.publicationYear = other.publicationYear;
        this.isbn = other.isbn;
        this.publisher = other.publisher;
        this.description = other.description;
        this.categories = new ArrayList<>(other.categories);
        this.tags = new ArrayList<>(other.tags);
        this.availabilityStatus = other.availabilityStatus;
        this.borrowCount = other.borrowCount;
    }

    public void copyFrom(Book other) {
        this.id = other.id;
        this.title = other.title;
        this.author = other.author;
        this.publicationYear = other.publicationYear;
        this.isbn = other.isbn;
        this.publisher = other.publisher;
        this.description = other.description;
        this.categories = new ArrayList<>(other.categories);
        this.tags = new ArrayList<>(other.tags);
        this.availabilityStatus = other.availabilityStatus;
        this.borrowCount = other.borrowCount;
    }

    public void borrow() {
        if (availabilityStatus == AvailabilityStatus.BORROWED) {
            throw new IllegalStateException("Book is already borrowed.");
        }

        availabilityStatus = AvailabilityStatus.BORROWED;
        borrowCount++;
    }

    public void returnBook() {
        if (availabilityStatus == AvailabilityStatus.AVAILABLE) {
            throw new IllegalStateException("Book is already available.");
        }

        availabilityStatus = AvailabilityStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return availabilityStatus == AvailabilityStatus.AVAILABLE;
    }

    public String getShortInfo() {
        return "[" + id + "] " + title + " by " + author + " | ISBN: " + isbn + " | Status: " + availabilityStatus;
    }

    public String getDetailedInfo() {
        return "Book ID: " + id + "\n"
                + "Title: " + title + "\n"
                + "Author: " + author + "\n"
                + "Publication Year: " + publicationYear + "\n"
                + "ISBN: " + isbn + "\n"
                + "Publisher: " + publisher + "\n"
                + "Description: " + description + "\n"
                + "Categories: " + categories + "\n"
                + "Tags: " + tags + "\n"
                + "Availability Status: " + availabilityStatus + "\n"
                + "Borrow Count: " + borrowCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }


    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }


    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }


    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public List<String> getCategories() {
        return categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = new ArrayList<>(categories);
    }


    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = new ArrayList<>(tags);
    }


    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }


    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }
}