import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;

    // List of loans associated with this book
    private List<Loan> loans = new ArrayList<>();

public Book() {
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
    }

    /**
     * Get the title of the book.
     * @return The title of the book.
     */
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    /**
     * Add a loan record for this book.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Count the number of times this book has been checked out.
     * @return The checkout count of the book.
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

/**
 * Represents a user in the library system.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;

    // List of loans associated with this user
    private List<Loan> loans = new ArrayList<>();

public User() {
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Add a loan record for this user.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Get the number of unique books borrowed by the user within a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed within the period.
     */
    public int getUniqueBooksBorrowedInPeriod(LocalDate startDate, LocalDate endDate) {
        return (int) loans.stream()
                .filter(loan -> loan.isWithinPeriod(startDate, endDate))
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Get the total number of unique books borrowed by the user.
     * @return The total number of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        return (int) loans.stream()
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculate the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books borrowed.
     */
    public double getAveragePageCountOfUniqueBooksBorrowed() {
        List<Book> uniqueBooks = loans.stream()
                .map(Loan::getBook)
                .distinct()
                .collect(Collectors.toList());

        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }

        int totalPages = uniqueBooks.stream().mapToInt(Book::getPageCount).sum();
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a loan transaction in the library system.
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

        // Maintain back-references
        user.addLoan(this);
        book.addLoan(this);
    }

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

    /**
     * Check if the loan falls within the specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return True if the loan is within the period, false otherwise.
     */
    public boolean isWithinPeriod(LocalDate startDate, LocalDate endDate) {
        return !this.startDate.isAfter(endDate) && !this.endDate.isBefore(startDate);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:29:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
