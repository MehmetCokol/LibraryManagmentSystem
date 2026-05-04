package com.estuproject.library.repository;

import com.estuproject.library.model.Book;
import com.estuproject.library.model.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibraryRepository {

    private final List<Book> books;
    private final List<Member> members;
    private int nextBookId;
    private int nextMemberId;

    public LibraryRepository() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.nextBookId = 1;
        this.nextMemberId = 1;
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

    public Member saveMember(Member member) {
        if (member.getId() == 0) {
            member.setId(nextMemberId++);
            members.add(member);
            return member;
        }

        Optional<Member> existingMember = findMemberById(member.getId());

        if (existingMember.isPresent()) {
            return existingMember.get();
        }

        members.add(member);
        return member;
    }

    public Optional<Member> findMemberById(int id) {
        return members.stream()
                .filter(member -> member.getId() == id)
                .findFirst();
    }

    public List<Member> findAllMembers() {
        return new ArrayList<>(members);
    }

    public boolean hasAnyMember() {
        return !members.isEmpty();
    }
}