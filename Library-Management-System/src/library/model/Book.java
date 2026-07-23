package library.model;

public class Book {
	private int bookId;
	private String title;
	private String author;
	private int quantity;
	private boolean available;
	
	public Book(int bookId, String title, String author, int quantity, boolean available) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.quantity = quantity;
		this.available = available;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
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

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", title=" + title + ", author=" + author + ", quantity=" + quantity
				+ ", available=" + available + "]";
	}
	
	
}
