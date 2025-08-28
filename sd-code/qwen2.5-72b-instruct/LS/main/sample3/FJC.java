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
    private List<Loan> loans = new ArrayList<>();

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

    public List<Loan> getLoans() { return Collections.unmodifiableList(loans); }

    // Add a loan to the book
    public void addLoan(Loan loan) {
        if (!loans.contains(loan)) {
            loans.add(loan);
        }
    }

    /**
     * Counts the number of times this book has been checked out.
     * @return The total number of checkouts for this book.
     */
    public int countCheckouts() {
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
    private List<Loan> loans = new ArrayList<>();

    // Constructor
public User() {
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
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

    public List<Loan> getLoans() { return Collections.unmodifiableList(loans); }

    // Add a loan to the user
    public void addLoan(Loan loan) {
        if (!loans.contains(loan)) {
            loans.add(loan);
        }
    }

    /**
     * Determines the number of unique books borrowed by this user during a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The count of unique books borrowed during the period.
     */
    public int countUniqueBooksBorrowed(LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (!loan.getStartDate().isBefore(startDate) && !loan.getEndDate().isAfter(endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books borrowed by this user.
     * @return The count of unique books borrowed by the user.
     */
    public int countTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by this user.
     * @return The average page count of the unique books borrowed.
     */
    public double calculateAveragePageCountOfBorrowedBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = uniqueBooks.stream().mapToInt(Book::getNumberOfPages).sum();
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a loan event where a user borrows a book.
 */
class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

    // Constructor
public Loan() {
    }
    public Loan(Book book, User user, LocalDate startDate, LocalDate endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        book.addLoan(this);
        user.addLoan(this);
    }

    // Getters
    public Book getBook() { return book; }
    public User getUser() { return user; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}
/*=== COMPILE LOG ===
2025-06-29 08:32:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
