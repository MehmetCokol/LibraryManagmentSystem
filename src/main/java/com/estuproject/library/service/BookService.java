package com.estuproject.library.service;

import com.estuproject.library.model.Book;
import com.estuproject.library.pattern.builder.BookBuilder;
import com.estuproject.library.repository.LibraryRepository;
import com.estuproject.library.model.AvailabilityStatus;
import com.estuproject.library.pattern.command.CommandHistory;
import com.estuproject.library.pattern.command.ModifyBookCommand;

import java.util.List;

public class BookService {

    private final LibraryRepository libraryRepository;
    private final CommandHistory commandHistory;

    public BookService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
        this.commandHistory = new CommandHistory();
    }

    public Book createBook(
            String title,
            String author,
            int publicationYear,
            String isbn,
            String publisher,
            String description,
            List<String> categories,
            List<String> tags
    ) {
        validateIsbnIsUnique(isbn);

        Book book = new BookBuilder()
                .title(title)
                .author(author)
                .publicationYear(publicationYear)
                .isbn(isbn)
                .publisher(publisher)
                .description(description)
                .categories(categories)
                .tags(tags)
                .build();

        return libraryRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return libraryRepository.findAll();
    }

    public Book getBookById(int id) {
        return libraryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + id));
    }

    public boolean hasAnyBook() {
        return !libraryRepository.isEmpty();
    }

    private void validateIsbnIsUnique(String isbn) {
        if (libraryRepository.existsByIsbn(isbn)) {
            throw new IllegalArgumentException("A book with this ISBN already exists.");
        }
    }

    public List<Book> getAvailableBooks() {
        return libraryRepository.findAll()
                .stream()
                .filter(book -> book.getAvailabilityStatus() == AvailabilityStatus.AVAILABLE)
                .toList();
    }

    public List<Book> getBorrowedBooks() {
        return libraryRepository.findAll()
                .stream()
                .filter(book -> book.getAvailabilityStatus() == AvailabilityStatus.BORROWED)
                .toList();
    }

    public Book modifyBook(
            int bookId,
            String title,
            String author,
            int publicationYear,
            String isbn,
            String publisher,
            String description,
            List<String> categories,
            List<String> tags
    ) {
        Book existingBook = getBookById(bookId);

        validateIsbnForModification(bookId, isbn);

        Book oldBookState = new Book(existingBook);

        Book newBookState = new Book(existingBook);
        newBookState.setAuthor(author);
        newBookState.setPublicationYear(publicationYear);
        newBookState.setIsbn(isbn);
        newBookState.setPublisher(publisher);
        newBookState.setDescription(description);
        newBookState.setCategories(categories);
        newBookState.setTags(tags);
        newBookState.setTitle(title);

        ModifyBookCommand command = new ModifyBookCommand(
                libraryRepository,
                oldBookState,
                newBookState
        );

        command.execute();
        commandHistory.push(command);

        return getBookById(bookId);
    }

    public void undoLastModification() {
        commandHistory.undoLast();
    }

    public boolean hasModificationHistory() {
        return !commandHistory.isEmpty();
    }

    private void validateIsbnForModification(int currentBookId, String isbn) {
        libraryRepository.findByIsbn(isbn)
                .ifPresent(book -> {
                    if (book.getId() != currentBookId) {
                        throw new IllegalArgumentException("A different book with this ISBN already exists.");
                    }
                });
    }
}