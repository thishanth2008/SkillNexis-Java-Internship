
package library;

public abstract class LibraryUser {

    protected int userId;
    protected String userName;

    public LibraryUser(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    public abstract void displayRole();

    public void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }
}
