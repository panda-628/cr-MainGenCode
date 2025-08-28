import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int timesCheckedOut;

    // Getters and setters
public Book() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public int getTimesCheckedOut() {
        return timesCheckedOut;
    }

    public void setTimesCheckedOut(int timesCheckedOut) {
        this.timesCheckedOut = timesCheckedOut;
    }

    /**
     * Records when a book is checked out by a user.
     * @param user The user checking out the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(User user, Date startDate, Date endDate) {
        user.checkoutBook(this, startDate, endDate);
        this.timesCheckedOut++;
    }
}

/**
 * Represents a user of the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private Map<Book, Date> borrowedBooks;

    // Getters and setters
public User() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Checks out a book from the library.
     * @param book The book to be checked out.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(Book book, Date startDate, Date endDate) {
        borrowedBooks.put(book, endDate);
    }

    /**
     * Counts the number of times a specific book has been checked out by the user.
     * @param book The book to be counted.
     * @return The number of times the book has been checked out.
     */
    public int countTimesBookCheckedOut(Book book) {
        int count = 0;
        for (Map.Entry<Book, Date> entry : borrowedBooks.entrySet()) {
            if (entry.getKey() == book) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines how many unique books the user has borrowed during a specified period.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @return The number of unique books borrowed during the period.
     */
    public int countUniqueBooksBorrowed(Date startDate, Date endDate) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (Map.Entry<Book, Date> entry : borrowedBooks.entrySet()) {
            if (entry.getValue().after(startDate) && entry.getValue().before(endDate)) {
                if (!uniqueBooks.contains(entry.getKey())) {
                    uniqueBooks.add(entry.getKey());
                }
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by the user.
     * @return The total number of unique books checked out.
     */
    public int calculateTotalUniqueBooksCheckedOut() {
        return borrowedBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books.
     */
    public double calculateAveragePageCountOfUniqueBooks() {
        int totalPageCount = 0;
        List<Book> uniqueBooks = new ArrayList<>();
        for (Map.Entry<Book, Date> entry : borrowedBooks.entrySet()) {
            if (!uniqueBooks.contains(entry.getKey())) {
                uniqueBooks.add(entry.getKey());
                totalPageCount += entry.getKey().getNumberOfPages();
            }
        }
        return (double) totalPageCount / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:50:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
