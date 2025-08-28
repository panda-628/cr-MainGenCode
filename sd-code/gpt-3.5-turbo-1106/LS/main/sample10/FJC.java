import java.util.*;

/**
 * Class representing a Book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int timesCheckedOut;

    // Getter and setter methods for all properties

    /**
     * Get the number of times the book has been checked out.
     * @return The number of times the book has been checked out.
     */
public Book() {
    }
    public int getTimesCheckedOut() {
        return timesCheckedOut;
    }

    /**
     * Set the number of times the book has been checked out.
     * @param timesCheckedOut The number of times the book has been checked out.
     */
    public void setTimesCheckedOut(int timesCheckedOut) {
        this.timesCheckedOut = timesCheckedOut;
    }
}

/**
 * Class representing a User in the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;

    // Getter and setter methods for all properties
public User() {
    }
}

/**
 * Class representing a Loan of a book by a User.
 */
 class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

    // Getter and setter methods for all properties
public Loan() {
    }
}

/**
 * Class representing the automated library book borrowing system.
 */
 class LibrarySystem {
    private List<Book> bookCollection;
    private List<User> users;
    private List<Loan> loans;

    // Getter and setter methods for all properties

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book for which to count the number of checkouts.
     * @return The number of times the book has been checked out.
     */
public LibrarySystem() {
    }
    public int countCheckoutsForBook(Book book) {
        return book.getTimesCheckedOut();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user for whom to determine the number of unique books borrowed.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countUniqueBooksBorrowedByUserDuringPeriod(User user, Date startDate, Date endDate) {
        // Implementation logic to count unique books borrowed by the user during the specified period
        return 0;
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user for whom to calculate the total number of unique books checked out.
     * @return The total number of unique books checked out by the user.
     */
    public int calculateTotalUniqueBooksCheckedOutByUser(User user) {
        // Implementation logic to calculate the total number of unique books checked out by the user
        return 0;
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user for whom to calculate the average page count of unique books borrowed.
     * @return The average page count of the unique books borrowed by the user.
     */
    public int calculateAveragePageCountOfUniqueBooksBorrowedByUser(User user) {
        // Implementation logic to calculate the average page count of unique books borrowed by the user
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:45:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
