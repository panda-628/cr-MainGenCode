import java.time.LocalDate;
import java.util.*;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    // Constructor
public Book() {
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getNumberOfPages() { return numberOfPages; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
}

/**
 * Represents a user in the library (either MEMBER or GUEST).
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private Set<Loan> loans;

    // Constructor
public User() {
        this.loans = new HashSet<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.loans = new HashSet<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    /**
     * Adds a loan to the user's record.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Removes a loan from the user's record.
     * @param loan The loan to remove.
     */
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    /**
     * Gets the unique books borrowed by the user within a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return A set of unique books borrowed during the period.
     */
    public Set<Book> getUniqueBooksBorrowedInPeriod(LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (!loan.getStartDate().isBefore(startDate) && !loan.getEndDate().isAfter(endDate)) {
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
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books borrowed.
     */
    public double getAveragePageCountOfBorrowedBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (Loan loan : loans) {
            Book book = loan.getBook();
            if (uniqueBooks.add(book)) {
                totalPages += book.getNumberOfPages();
            }
        }
        return uniqueBooks.isEmpty() ? 0 : (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a loan of a book by a user.
 */
class Loan {
    private User user;
    private Book book;
    private LocalDate startDate;
    private LocalDate endDate;

    // Constructor
public Loan() {
    }
    public Loan(User user, Book book, LocalDate startDate, LocalDate endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
        user.addLoan(this); // Maintain back-reference
    }

    // Getters
    public User getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}

/**
 * Represents the library system.
 */
class Library {
    private Map<Book, Integer> bookCheckoutCounts;
    private Set<User> users;
    private Set<Book> books;

    // Constructor
    public Library() {
        this.bookCheckoutCounts = new HashMap<>();
        this.users = new HashSet<>();
        this.books = new HashSet<>();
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
     * Records a loan in the library.
     * @param user The user borrowing the book.
     * @param book The book being borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void recordLoan(User user, Book book, LocalDate startDate, LocalDate endDate) {
        new Loan(user, book, startDate, endDate);
        bookCheckoutCounts.put(book, bookCheckoutCounts.getOrDefault(book, 0) + 1);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int getCheckoutCount(Book book) {
        return bookCheckoutCounts.getOrDefault(book, 0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:31:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
