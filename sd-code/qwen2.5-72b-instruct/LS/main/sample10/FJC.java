import java.time.LocalDate;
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
    private String ID;
    private Set<Book> borrowedBooks;
    private List<Loan> loans;

public User() {
        this.borrowedBooks = new HashSet<>();
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String ID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.borrowedBooks = new HashSet<>();
        this.loans = new ArrayList<>();
    }

    /**
     * Borrows a book and creates a loan record.
     * @param book The book to borrow.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void borrowBook(Book book, LocalDate startDate, LocalDate endDate) {
        Loan loan = new Loan(this, book, startDate, endDate);
        this.loans.add(loan);
        this.borrowedBooks.add(book);
        book.incrementCheckoutCount();
    }

    /**
     * Gets unique books borrowed by the user within a specified period.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return A set of unique books borrowed within the period.
     */
    public Set<Book> getUniqueBooksBorrowedInPeriod(LocalDate start, LocalDate end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (!loan.getEndDate().isBefore(start) && !loan.getStartDate().isAfter(end)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks;
    }

    /**
     * Gets the total number of unique books borrowed by the user.
     * @return The total number of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        return borrowedBooks.size();
    }

    /**
     * Calculates the average page count of unique books borrowed by the user.
     * @return The average page count of unique books borrowed.
     */
    public double getAveragePageCountOfBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = borrowedBooks.stream().mapToInt(Book::getNumberOfPages).sum();
        return (double) totalPages / borrowedBooks.size();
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Set<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public List<Loan> getLoans() {
        return loans;
    }
}

/**
 * Represents a loan record.
 */
class Loan {
    private User user;
    private Book book;
    private LocalDate startDate;
    private LocalDate endDate;

public Loan() {
    }
    public Loan(User user, Book book, LocalDate startDate, LocalDate endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}

/**
 * Represents the library system.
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
        books.add(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Checks out a book for a user.
     * @param user The user borrowing the book.
     * @param book The book being borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(User user, Book book, LocalDate startDate, LocalDate endDate) {
        user.borrowBook(book, startDate, endDate);
        loans.add(new Loan(user, book, startDate, endDate));
    }

    /**
     * Gets the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int getCheckoutCountForBook(Book book) {
        return book.getCheckoutCount();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:36:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
