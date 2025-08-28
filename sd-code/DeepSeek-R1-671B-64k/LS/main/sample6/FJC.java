import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numPages;
    private List<Loan> loans = new ArrayList<>();

public Book() {
    }
    public Book(String title, String barcode, String isbn, int numPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numPages = numPages;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getNumPages() { return numPages; }
    public void setNumPages(int numPages) { this.numPages = numPages; }
    public List<Loan> getLoans() { return loans; }

    /**
     * Adds a loan record for this book and maintains bidirectional relationship.
     * @param loan The loan to be added
     */
    public void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
            if (loan.getBook() != this) {
                loan.setBook(this);
            }
        }
    }

    /**
     * Removes a loan record from this book and maintains bidirectional relationship.
     * @param loan The loan to be removed
     */
    public void removeLoan(Loan loan) {
        if (loan != null && loans.contains(loan)) {
            loans.remove(loan);
            if (loan.getBook() == this) {
                loan.setBook(null);
            }
        }
    }

    /**
     * Counts the total number of times this book has been checked out.
     * @return The number of times this book has been checked out
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

/**
 * Represents a library user with borrowing capabilities.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;
    private List<Loan> loans = new ArrayList<>();

public User() {
    }
    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public UserType getType() { return type; }
    public void setType(UserType type) { this.type = type; }
    public List<Loan> getLoans() { return loans; }

    /**
     * Adds a loan record for this user and maintains bidirectional relationship.
     * @param loan The loan to be added
     */
    public void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
            if (loan.getUser() != this) {
                loan.setUser(this);
            }
        }
    }

    /**
     * Removes a loan record from this user and maintains bidirectional relationship.
     * @param loan The loan to be removed
     */
    public void removeLoan(Loan loan) {
        if (loan != null && loans.contains(loan)) {
            loans.remove(loan);
            if (loan.getUser() == this) {
                loan.setUser(null);
            }
        }
    }

    /**
     * Counts unique books borrowed during a specified date range.
     * @param periodStart Start date of the period (inclusive)
     * @param periodEnd End date of the period (inclusive)
     * @return Number of unique books borrowed during the specified period
     */
    public int countUniqueBooksBorrowedDuringPeriod(LocalDate periodStart, LocalDate periodEnd) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            LocalDate loanDate = loan.getStartDate();
            if (!loanDate.isBefore(periodStart) && !loanDate.isAfter(periodEnd)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates total unique books borrowed by this user across all time.
     * @return Total number of unique books borrowed
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates average page count of unique books borrowed by this user.
     * @return Average page count of unique books (0 if no books borrowed)
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) return 0.0;
        
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a book loan transaction.
 */
 class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

public Loan() {
    }
    public Loan(Book book, User user, LocalDate startDate, LocalDate endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        if (book != null) book.addLoan(this);
        if (user != null) user.addLoan(this);
    }

    // Getters and setters with bidirectional maintenance
    public Book getBook() { return book; }
    public void setBook(Book book) {
        if (this.book != null) this.book.removeLoan(this);
        this.book = book;
        if (book != null) book.addLoan(this);
    }

    public User getUser() { return user; }
    public void setUser(User user) {
        if (this.user != null) this.user.removeLoan(this);
        this.user = user;
        if (user != null) user.addLoan(this);
    }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}

/**
 * Enumerates possible user types in the library system.
 */
 enum UserType {
    MEMBER,
    GUEST
}
/*=== COMPILE LOG ===
2025-06-30 19:19:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
