
package library;

import java.util.ArrayList;

public class Library {

    // Store books using ArrayList
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<Book>();
    }

    // Add book to library
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getBookName() + " added successfully!");
    }

    // Display all books
    public void displayBooks() {

        System.out.println("\n===== LIBRARY BOOK LIST =====");

        if (books.isEmpty()) {
            System.out.println("No books available.");
        }
        else {
            for (Book book : books) {
                book.displayBook();
            }
        }
    }

    // Search book by ID
    public Book searchBook(int bookId) {

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }
}
