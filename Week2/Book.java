
package library;

public class Book {

    // Private attributes (Encapsulation)
    private int bookId;
    private String bookName;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isAvailable = true;
    }

    // Getter methods
    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Setter method
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Display book details
    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
        System.out.println("-------------------------");
    }
}
