package library.service;

import java.util.ArrayList;
import library.model.Book;
import library.exception.BookNotFoundException;
import library.exception.DuplicateBookException;
import library.exception.BookNotAvailableException;

public class LibraryService {
	private ArrayList<Book> books=new ArrayList<>();
	
	public void addBook(Book newBook)
	        throws DuplicateBookException {

	    for (Book book : books) {

	        if (book.getBookId() == newBook.getBookId()) {

	            throw new DuplicateBookException(
	                    "Book with ID "
	                    + newBook.getBookId()
	                    + " already exists.");
	        }
	    }

	    books.add(newBook);

	    System.out.println("Book added successfully.");
	}
	
	public void displayBooks() {

	    if (books.isEmpty()) {
	        System.out.println("No books available.");
	        return;
	    }

	    for (Book book : books) {
	        System.out.println(book);
	    }
	}
	
	public Book searchBook(int bookId) throws BookNotFoundException {

	    for (Book book : books) {

	        if (book.getBookId() == bookId) {
	            return book;
	        }
	    }

	    throw new BookNotFoundException(
	            "Book with ID " + bookId + " not found.");
	}
	
	public void issueBook(int bookId)
	        throws BookNotFoundException,
	               BookNotAvailableException {

	    Book book = searchBook(bookId);

	    if (book.getQuantity() <= 0) {

	        throw new BookNotAvailableException(
	                "Book is not available.");
	    }

	    book.setQuantity(book.getQuantity() - 1);

	    if (book.getQuantity() == 0) {
	        book.setAvailable(false);
	    }

	    System.out.println("Book issued successfully.");
	    System.out.println("Remaining quantity: "
	            + book.getQuantity());
	}
	
	public void returnBook(int bookId)
	        throws BookNotFoundException {

	    Book book = searchBook(bookId);

	    book.setQuantity(book.getQuantity() + 1);

	    if (book.getQuantity() > 0) {
	        book.setAvailable(true);
	    }

	    System.out.println("Book returned successfully.");
	    System.out.println("Current quantity: "
	            + book.getQuantity());
	}
	public void deleteBook(int bookId)
	        throws BookNotFoundException {

	    Book book = searchBook(bookId);

	    books.remove(book);

	    System.out.println("Book deleted successfully.");
	}
	
}
