
package library;

public class LibraryManagement {

    public static void main(String[] args) {

        System.out.println("LIBRARY MANAGEMENT SYSTEM");

        Book book1 = new Book(101, "Java Programming", "James Gosling");

        Library library = new Library();

        library.addBook(book1);

        User user1 = new User(1, "Thishanth");

        System.out.println("\n--- USER DETAILS ---");
        user1.displayUserDetails();
        user1.displayRole();

        System.out.println("\n--- BORROW BOOK ---");
        user1.borrowBook(book1);

        System.out.println("\n--- RETURN BOOK ---");
        user1.returnBook(book1);

        System.out.println("\n--- FINAL BOOK DETAILS ---");
        book1.displayBook();

        System.out.println("PROGRAM COMPLETED");
    }
}
