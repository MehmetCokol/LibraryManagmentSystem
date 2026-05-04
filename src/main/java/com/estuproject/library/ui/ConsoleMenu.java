package com.estuproject.library.ui;

import com.estuproject.library.model.Book;
import com.estuproject.library.service.BookService;
import com.estuproject.library.model.SearchType;
import com.estuproject.library.model.SortType;
import com.estuproject.library.service.MemberService;
import com.estuproject.library.service.SearchService;
import com.estuproject.library.service.BorrowService;
import com.estuproject.library.model.Member;

import java.util.List;

public class ConsoleMenu {

    private final BookService bookService;
    private final InputHandler inputHandler;
    private final SearchService searchService;
    private final BorrowService borrowService;
    private final MemberService memberService;

    public ConsoleMenu(BookService bookService, SearchService searchService, BorrowService borrowService, MemberService memberService) {
        this.bookService = bookService;
        this.searchService = searchService;
        this.borrowService = borrowService;
        this.inputHandler = new InputHandler();
        this.memberService = memberService;
    }

    public void display() {
        boolean running = true;

        while (running) {
            printMainMenu();

            int choice = inputHandler.readMenuChoice("Choose an option: ");

            switch (choice) {
                case 1:
                    createBook();
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    modifyBook();
                    break;
                case 5:
                    listAllBooks();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    undoLastModification();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting Library Management System...");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a valid menu item.");
            }

            System.out.println();
        }
    }

    private void printMainMenu() {
        System.out.println("=================================");
        System.out.println(" Library Management System");
        System.out.println("=================================");
        System.out.println("1. Create Book");
        System.out.println("2. Search Book");
        System.out.println("3. Borrow Book");
        System.out.println("4. Modify Book");
        System.out.println("5. List All Books");
        System.out.println("6. Return Book");
        System.out.println("7. Undo Last Modification");
        System.out.println("0. Exit");
        System.out.println("******* This Project Developed By Mehmet Çokol & Umut Kızıltoprak *******");
        System.out.println("=================================");
    }
    private void createBook() {
        System.out.println("\n--- Create Book ---");

        try {
            String title = inputHandler.readString("Title: ");
            String author = inputHandler.readString("Author: ");
            int publicationYear = inputHandler.readInt("Publication Year: ");
            String isbn = inputHandler.readString("ISBN: ");
            String publisher = inputHandler.readString("Publisher: ");
            String description = inputHandler.readString("Description: ");

            List<String> categories = inputHandler.readLimitedStringList("Categories", 3);
            List<String> tags = inputHandler.readLimitedStringList("Tags", 3);

            String saveChoice = inputHandler.readString("Save Book? (Y/N): ");

            if (!saveChoice.equalsIgnoreCase("Y")) {
                System.out.println("Book creation cancelled.");
                return;
            }

            Book createdBook = bookService.createBook(
                    title,
                    author,
                    publicationYear,
                    isbn,
                    publisher,
                    description,
                    categories,
                    tags
            );

            System.out.println("\nBook created successfully.");
            System.out.println(createdBook.getDetailedInfo());

        } catch (IllegalArgumentException exception) {
            System.out.println("Book could not be created: " + exception.getMessage());
        }
    }

    private void listAllBooks() {
        System.out.println("\n--- All Books ---");

        List<Book> books = bookService.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found in the library.");
            return;
        }

        printBookList(books);
    }

    private void listAllMembers() {
        System.out.println("\n--- Members ---");

        List<Member> members = memberService.getAllMembers();

        if (members.isEmpty()) {
            System.out.println("No members found in the system.");
            return;
        }

        for (Member member : members) {
            System.out.println(member.getShortInfo());
        }
    }

    private void searchBook() {
        System.out.println("\n--- Search Book ---");

        if (!bookService.hasAnyBook()) {
            System.out.println("No books available for search.");
            return;
        }

        try {
            SearchType searchType = readSearchType();
            String keyword = inputHandler.readString("Enter keyword: ");
            SortType sortType = readSortType();

            List<Book> results = searchService.searchBooks(searchType, keyword, sortType);

            if (results.isEmpty()) {
                System.out.println("No matching books found.");
                return;
            }

            System.out.println("\n--- Search Results ---");
            for (Book book : results) {
                System.out.println(book.getShortInfo());
            }

        } catch (IllegalArgumentException exception) {
            System.out.println("Search failed: " + exception.getMessage());
        }
    }

    private SearchType readSearchType() {
        System.out.println("Search by:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. ISBN");
        System.out.println("4. Category");
        System.out.println("5. Tag");

        int choice = inputHandler.readInt("Choose search type: ");

        return switch (choice) {
            case 1 -> SearchType.TITLE;
            case 2 -> SearchType.AUTHOR;
            case 3 -> SearchType.ISBN;
            case 4 -> SearchType.CATEGORY;
            case 5 -> SearchType.TAG;
            default -> throw new IllegalArgumentException("Invalid search type.");
        };
    }

    private SortType readSortType() {
        System.out.println("Sort by book title:");
        System.out.println("1. Ascending");
        System.out.println("2. Descending");

        int choice = inputHandler.readInt("Choose sort type: ");

        return switch (choice) {
            case 1 -> SortType.ASCENDING;
            case 2 -> SortType.DESCENDING;
            default -> throw new IllegalArgumentException("Invalid sort type.");
        };
    }

    private void borrowBook() {
        System.out.println("\n--- Borrow Book ---");

        List<Book> availableBooks = bookService.getAvailableBooks();

        if (availableBooks.isEmpty()) {
            System.out.println("No available books to borrow.");
            return;
        }

        if (!memberService.hasAnyMember()) {
            System.out.println("No members found in the system.");
            return;
        }

        System.out.println("\n--- Available Books ---");
        printBookList(availableBooks);

        listAllMembers();

        try {
            int bookId = inputHandler.readInt("Enter book ID to borrow: ");
            int memberId = inputHandler.readInt("Enter member ID: ");

            Book borrowedBook = borrowService.borrowBook(bookId, memberId);

            System.out.println("\nBook borrowed successfully.");
            System.out.println(borrowedBook.getDetailedInfo());

        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Book could not be borrowed: " + exception.getMessage());
        }
    }

    private void returnBook() {
        System.out.println("\n--- Return Book ---");

        List<Book> borrowedBooks = bookService.getBorrowedBooks();

        if (borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books to return.");
            return;
        }

        if (!memberService.hasAnyMember()) {
            System.out.println("No members found in the system.");
            return;
        }

        System.out.println("\n--- Borrowed Books ---");
        printBookList(borrowedBooks);

        listAllMembers();

        try {
            int bookId = inputHandler.readInt("Enter book ID to return: ");
            int memberId = inputHandler.readInt("Enter member ID: ");

            Book returnedBook = borrowService.returnBook(bookId, memberId);

            System.out.println("\nBook returned successfully.");
            System.out.println(returnedBook.getDetailedInfo());

        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Book could not be returned: " + exception.getMessage());
        }
    }

    private void printBookList(List<Book> books) {
        for (Book book : books) {
            System.out.println(book.getShortInfo());
        }
    }

    private void modifyBook() {
        System.out.println("\n--- Modify Book ---");

        if (!bookService.hasAnyBook()) {
            System.out.println("No books available to modify.");
            return;
        }

        listAllBooks();

        try {
            int bookId = inputHandler.readInt("Enter book ID to modify: ");

            Book existingBook = bookService.getBookById(bookId);

            System.out.println("\nCurrent book details:");
            System.out.println(existingBook.getDetailedInfo());

            System.out.println("\nEnter new book details:");

            String title = inputHandler.readString("New Title: ");
            String author = inputHandler.readString("New Author: ");
            int publicationYear = inputHandler.readInt("New Publication Year: ");
            String isbn = inputHandler.readString("New ISBN: ");
            String publisher = inputHandler.readString("New Publisher: ");
            String description = inputHandler.readString("New Description: ");


            List<String> categories = inputHandler.readLimitedStringList("New Categories", 3);
            List<String> tags = inputHandler.readLimitedStringList("New Tags", 3);

            Book modifiedBook = bookService.modifyBook(
                    bookId,
                    title,
                    author,
                    publicationYear,
                    isbn,
                    publisher,
                    description,
                    categories,
                    tags
            );

            System.out.println("\nBook modified successfully.");
            System.out.println(modifiedBook.getDetailedInfo());

        } catch (IllegalArgumentException exception) {
            System.out.println("Book could not be modified: " + exception.getMessage());
        }
    }

    private void undoLastModification() {
        System.out.println("\n--- Undo Last Modification ---");

        try {
            bookService.undoLastModification();
            System.out.println("Last modification has been undone successfully.");

        } catch (IllegalStateException exception) {
            System.out.println("Undo failed: " + exception.getMessage());
        }
    }
}