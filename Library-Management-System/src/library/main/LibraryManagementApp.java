package library.main;

import library.exception.BookNotAvailableException;
import library.exception.BookNotFoundException;
import library.exception.DuplicateBookException;
import library.model.Book;
import library.service.LibraryService;

public class LibraryManagementApp {

    public static void main(String[] args) {

        // Create Library Service object
        LibraryService library = new LibraryService();

        // ==========================
        // ADD BOOKS
        // ==========================
        System.out.println("===== ADD BOOKS =====");

        try {

            library.addBook(
                    new Book(
                            101,
                            "Java Programming",
                            "James Gosling",
                            5,
                            true));

            library.addBook(
                    new Book(
                            102,
                            "Python Programming",
                            "Guido van Rossum",
                            3,
                            true));

            library.addBook(
                    new Book(
                            103,
                            "C Programming",
                            "Dennis Ritchie",
                            2,
                            true));

            // Duplicate book
            library.addBook(
                    new Book(
                            101,
                            "Spring Framework",
                            "Rod Johnson",
                            4,
                            true));

        }
        catch (DuplicateBookException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Add operation completed.");

        }

        // ==========================
        // DISPLAY BOOKS
        // ==========================
        System.out.println("\n===== DISPLAY ALL BOOKS =====");

        library.displayBooks();

        // ==========================
        // SEARCH EXISTING BOOK
        // ==========================
        System.out.println("\n===== SEARCH EXISTING BOOK =====");

        try {

            Book book = library.searchBook(102);

            System.out.println("Book Found:");
            System.out.println(book);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Search operation completed.");

        }

        // ==========================
        // SEARCH NON-EXISTING BOOK
        // ==========================
        System.out.println("\n===== SEARCH NON-EXISTING BOOK =====");

        try {

            Book book = library.searchBook(999);

            System.out.println("Book Found:");
            System.out.println(book);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Search operation completed.");

        }

        // ==========================
        // ISSUE BOOK
        // ==========================
        System.out.println("\n===== ISSUE BOOK =====");

        try {

            library.issueBook(101);
            library.issueBook(101);
            library.issueBook(101);
            library.issueBook(101);
            library.issueBook(101);
            library.issueBook(101);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        catch (BookNotAvailableException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Issue operation completed.");

        }

        // ==========================
        // RETURN BOOK
        // ==========================
        System.out.println("\n===== RETURN BOOK =====");

        try {

            library.returnBook(101);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Return operation completed.");

        }

        // ==========================
        // DELETE BOOK
        // ==========================
        System.out.println("\n===== DELETE BOOK =====");

        try {

            library.deleteBook(102);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Delete operation completed.");

        }

        // ==========================
        // DISPLAY AFTER DELETE
        // ==========================
        System.out.println("\n===== BOOKS AFTER DELETE =====");

        library.displayBooks();

        // ==========================
        // SEARCH DELETED BOOK
        // ==========================
        System.out.println("\n===== SEARCH DELETED BOOK =====");

        try {

            Book book = library.searchBook(102);

            System.out.println(book);

        }
        catch (BookNotFoundException e) {

            System.out.println(e.getMessage());

        }
        finally {

            System.out.println("Final search operation completed.");

        }

        System.out.println("\n===== PROGRAM EXECUTION COMPLETED =====");
    }
}