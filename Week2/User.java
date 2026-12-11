
package library;

public class User extends LibraryUser {

    // Constructor
    public User(int userId, String userName) {
        super(userId, userName);
    }

    // Display user role
    @Override
    public void displayRole() {
        System.out.println("Role: Library Member");
    }

    // Borrow book
    public void borrowBook(Book book) {

        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(userName + " borrowed " + book.getBookName());
        } else {
            System.out.println("Book is not available.");
        }
    }

    // Return book
    public void returnBook(Book book) {

        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(userName + " returned " + book.getBookName());
        } else {
            System.out.println("Book was not borrowed.");
        }
    }
}
