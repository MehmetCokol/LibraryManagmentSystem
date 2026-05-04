package com.estuproject.library.service;

import com.estuproject.library.model.Book;
import com.estuproject.library.model.Member;
import com.estuproject.library.repository.LibraryRepository;

public class BorrowService {

    private final LibraryRepository libraryRepository;

    public BorrowService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public Book borrowBook(int bookId, int memberId) {
        Book book = libraryRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));

        Member member = libraryRepository.findMemberById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with ID: " + memberId));

        if (member.hasBorrowedBook(bookId)) {
            throw new IllegalStateException("This member has already borrowed this book.");
        }

        book.borrow();
        member.borrowBook(bookId);

        libraryRepository.save(book);
        libraryRepository.saveMember(member);

        return book;
    }

    public Book returnBook(int bookId, int memberId) {
        Book book = libraryRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + bookId));

        Member member = libraryRepository.findMemberById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with ID: " + memberId));

        if (!member.hasBorrowedBook(bookId)) {
            throw new IllegalStateException("This member did not borrow this book.");
        }

        book.returnBook();
        member.returnBook(bookId);

        libraryRepository.save(book);
        libraryRepository.saveMember(member);

        return book;
    }
}