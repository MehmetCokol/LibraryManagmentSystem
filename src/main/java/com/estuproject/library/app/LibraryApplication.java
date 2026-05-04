package com.estuproject.library.app;

import com.estuproject.library.repository.LibraryRepository;
import com.estuproject.library.service.BookService;
import com.estuproject.library.service.SearchService;
import com.estuproject.library.ui.ConsoleMenu;
import com.estuproject.library.service.BorrowService;
import com.estuproject.library.model.Member;
import com.estuproject.library.service.MemberService;

import java.util.List;

public class LibraryApplication {

    private final ConsoleMenu consoleMenu;

    public LibraryApplication() {
        LibraryRepository libraryRepository = new LibraryRepository();

        BookService bookService = new BookService(libraryRepository);
        SearchService searchService = new SearchService(libraryRepository);
        BorrowService borrowService = new BorrowService(libraryRepository);
        MemberService memberService = new MemberService(libraryRepository);

        loadSampleBooks(bookService);
        loadSampleMembers(libraryRepository);

        this.consoleMenu = new ConsoleMenu(bookService, searchService, borrowService, memberService);
    }

    public void run() {
        consoleMenu.display();
    }

    private void loadSampleBooks(BookService bookService) {
        bookService.createBook(
                "Clean Code",
                "Robert C. Martin",
                2008,
                "9780132350884",
                "Prentice Hall",
                "A handbook of agile software craftsmanship.",
                List.of("Programming", "Software"),
                List.of("Classic", "Bestseller")
        );

        bookService.createBook(
                "Design Patterns",
                "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides",
                1994,
                "9780201633610",
                "Addison-Wesley",
                "Elements of reusable object-oriented software.",
                List.of("Programming", "Architecture"),
                List.of("Classic", "Design")
        );

        bookService.createBook(
                "The Hobbit",
                "J.R.R. Tolkien",
                1937,
                "9780547928227",
                "George Allen & Unwin",
                "A fantasy novel about Bilbo Baggins and his journey.",
                List.of("Fantasy", "Fiction"),
                List.of("Classic", "Adventure")
        );

        bookService.createBook(
                "A Game of Thrones",
                "George R.R. Martin",
                1996,
                "9780553103540",
                "Bantam Books",
                "The first novel in A Song of Ice and Fire series.",
                List.of("Fantasy", "Fiction"),
                List.of("Epic", "Adventure", "Series")
        );

        bookService.createBook(
                "A Clash of Kings",
                "George R.R. Martin",
                1998,
                "9780553108033",
                "Bantam Books",
                "The second novel in A Song of Ice and Fire series.",
                List.of("Fantasy", "Fiction"),
                List.of("Epic", "Adventure", "Series")
        );

        bookService.createBook(
                "A Storm of Swords",
                "George R.R. Martin",
                2000,
                "9780553106633",
                "Bantam Books",
                "The third novel in A Song of Ice and Fire series.",
                List.of("Fantasy", "Fiction"),
                List.of("Epic", "Adventure", "Series")
        );

        bookService.createBook(
                "A Feast for Crows",
                "George R.R. Martin",
                2005,
                "9780553801507",
                "Bantam Books",
                "The fourth novel in A Song of Ice and Fire series.",
                List.of("Fantasy", "Fiction"),
                List.of("Epic", "Series")
        );

        bookService.createBook(
                "A Dance with Dragons",
                "George R.R. Martin",
                2011,
                "9780553801477",
                "Bantam Books",
                "The fifth novel in A Song of Ice and Fire series.",
                List.of("Fantasy", "Fiction"),
                List.of("Epic", "Adventure", "Series")
        );


    }
    private void loadSampleMembers(LibraryRepository libraryRepository) {
        libraryRepository.saveMember(new Member(0, "Arda Güler"));
        libraryRepository.saveMember(new Member(0, "Kenan Yıldız"));
        libraryRepository.saveMember(new Member(0, "Ferdi Kadıoğlu"));
        libraryRepository.saveMember(new Member(0, "Mehmet Çokol"));
        libraryRepository.saveMember(new Member(0, "Umut Kızıltoprak"));
    }
}