package com.estuproject.library.model;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private int id;
    private String fullName;
    private List<Integer> borrowedBookIds;

    public Member(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.borrowedBookIds = new ArrayList<>();
    }

    public void borrowBook(int bookId) {
        borrowedBookIds.add(bookId);
    }

    public void returnBook(int bookId) {
        borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    public boolean hasBorrowedBook(int bookId) {
        return borrowedBookIds.contains(bookId);
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public List<Integer> getBorrowedBookIds() {
        return new ArrayList<>(borrowedBookIds);
    }
}