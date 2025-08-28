import java.util.*;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numberOfPages = numberOfPages;
        this.checkoutCount = 0;
    }

    /**
     * Increments the checkout count for the book.
     */
    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }

    /**
     * @return The number of times this book has been checked out.
     */
    public int getCheckoutCount() {
        return checkoutCount;
    }

    // Getters and Setters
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
}

/**
 * Represents a user in the library.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String userID;
    private List<Loan> loans;

public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String userID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.userID = userID;
        this.loans = new ArrayList<>();
    }

    /**
     * Adds a loan to the user's borrowing history.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * @return The list of loans associated with this user.
     */
    public List<Loan> getLoans() {
        return loans;
    }

    // Getters and Setters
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

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }
}

/**
 * Represents a loan of a book by a user.
 */
class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

public Loan() {
    }
    public Loan(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        book.incrementCheckoutCount(); // Increment book's checkout count
        user.addLoan(this); // Add loan to user's history
    }

    // Getters and Setters
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}

/**
 * Manages the library system, including books, users, and loans.
 */
class LibrarySystem {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    public LibrarySystem() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        this.books.add(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        this.users.add(user);
    }

    /**
     * Records a loan of a book by a user.
     * @param book The book being borrowed.
     * @param user The user borrowing the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void recordLoan(Book book, User user, Date startDate, Date endDate) {
        Loan loan = new Loan(book, user, startDate, endDate);
        this.loans.add(loan);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determines the number of unique books a user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksBorrowedDuringPeriod(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) && !loan.getStartDate().after(endDate) && !loan.getEndDate().before(startDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books borrowed by the user.
     */
    public int countTotalUniqueBooksBorrowedByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountOfBorrowedBooks(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:40:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
