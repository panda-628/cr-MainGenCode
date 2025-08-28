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

    // Getter and Setter methods

    /**
     * Get the title of the book.
     * @return The title of the book.
     */
public Book() {
    }
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the book.
     * @param title The title of the book.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the barcode of the book.
     * @return The barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Set the barcode of the book.
     * @param barcode The barcode of the book.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Get the ISBN of the book.
     * @return The ISBN of the book.
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * Set the ISBN of the book.
     * @param ISBN The ISBN of the book.
     */
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    /**
     * Get the number of pages in the book.
     * @return The number of pages in the book.
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Set the number of pages in the book.
     * @param numberOfPages The number of pages in the book.
     */
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * Get the number of times the book has been checked out.
     * @return The number of times the book has been checked out.
     */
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
 * Represents a user in the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;

    // Getter and Setter methods

    /**
     * Get the name of the user.
     * @return The name of the user.
     */
public User() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the user.
     * @param name The name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the user.
     * @param email The email of the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the address of the user.
     * @return The address of the user.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the user.
     * @param address The address of the user.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the ID of the user.
     * @return The ID of the user.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the ID of the user.
     * @param ID The ID of the user.
     */
    public void setID(String ID) {
        this.ID = ID;
    }
}

/**
 * Represents a book loan in the library.
 */
 class BookLoan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

    // Getter and Setter methods

    /**
     * Get the user who borrowed the book.
     * @return The user who borrowed the book.
     */
public BookLoan() {
    }
    public User getUser() {
        return user;
    }

    /**
     * Set the user who borrowed the book.
     * @param user The user who borrowed the book.
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Get the book that was borrowed.
     * @return The book that was borrowed.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Set the book that was borrowed.
     * @param book The book that was borrowed.
     */
    public void setBook(Book book) {
        this.book = book;
    }

    /**
     * Get the start date of the loan.
     * @return The start date of the loan.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Set the start date of the loan.
     * @param startDate The start date of the loan.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Get the end date of the loan.
     * @return The end date of the loan.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Set the end date of the loan.
     * @param endDate The end date of the loan.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}

/**
 * Represents the automated library book borrowing system.
 */
 class LibrarySystem {
    private List<Book> books;
    private List<User> users;
    private List<BookLoan> bookLoans;

    // Getter and Setter methods

    /**
     * Get the list of books in the library.
     * @return The list of books in the library.
     */
public LibrarySystem() {
    }
    public List<Book> getBooks() {
        return books;
    }

    /**
     * Set the list of books in the library.
     * @param books The list of books in the library.
     */
    public void setBooks(List<Book> books) {
        this.books = books;
    }

    /**
     * Get the list of users in the library.
     * @return The list of users in the library.
     */
    public List<User> getUsers() {
        return users;
    }

    /**
     * Set the list of users in the library.
     * @param users The list of users in the library.
     */
    public void setUsers(List<User> users) {
        this.users = users;
    }

    /**
     * Get the list of book loans in the library.
     * @return The list of book loans in the library.
     */
    public List<BookLoan> getBookLoans() {
        return bookLoans;
    }

    /**
     * Set the list of book loans in the library.
     * @param bookLoans The list of book loans in the library.
     */
    public void setBookLoans(List<BookLoan> bookLoans) {
        this.bookLoans = bookLoans;
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count the checkouts for.
     * @return The number of times the book has been checked out.
     */
    public int countCheckouts(Book book) {
        int count = 0;
        for (BookLoan loan : bookLoans) {
            if (loan.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check for.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countUniqueBooksBorrowedByUser(User user, Date startDate, Date endDate) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (BookLoan loan : bookLoans) {
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                if (!uniqueBooks.contains(loan.getBook())) {
                    uniqueBooks.add(loan.getBook());
                }
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to calculate for.
     * @return The total number of unique books checked out by the user.
     */
    public int calculateTotalUniqueBooksCheckedOut(User user) {
        Map<String, Book> uniqueBooksMap = new HashMap<>();
        for (BookLoan loan : bookLoans) {
            if (loan.getUser().equals(user)) {
                uniqueBooksMap.put(loan.getBook().getBarcode(), loan.getBook());
            }
        }
        return uniqueBooksMap.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to calculate for.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountOfUniqueBooks(User user) {
        Map<String, Integer> pageCountMap = new HashMap<>();
        for (BookLoan loan : bookLoans) {
            if (loan.getUser().equals(user)) {
                pageCountMap.put(loan.getBook().getBarcode(), loan.getBook().getNumberOfPages());
            }
        }
        int totalPageCount = 0;
        for (int pageCount : pageCountMap.values()) {
            totalPageCount += pageCount;
        }
        return totalPageCount / pageCountMap.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:48:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
