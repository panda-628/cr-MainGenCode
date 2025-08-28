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

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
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
    private String type; // "MEMBER" or "GUEST"

    // Constructor
public User() {
    }
    public User(String name, String email, String address, String id, String type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a loan in the library system.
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
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    /**
     * Count the number of times a specific book has been checked out.
     * @param barcode The barcode of the book to check.
     * @return The number of times the book has been checked out.
     */
public LibrarySystem() {
    }
    public int countBookCheckouts(String barcode) {
        return (int) loans.stream()
                .filter(loan -> loan.getBook().getBarcode().equals(barcode))
                .count();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param userId The ID of the user.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksByUserDuringPeriod(String userId, LocalDate startDate, LocalDate endDate) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().getId().equals(userId))
                .filter(loan -> !loan.getStartDate().isAfter(endDate) && !loan.getEndDate().isBefore(startDate))
                .map(loan -> loan.getBook().getBarcode())
                .distinct()
                .count();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param userId The ID of the user.
     * @return The total number of unique books checked out by the user.
     */
    public int countTotalUniqueBooksByUser(String userId) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().getId().equals(userId))
                .map(loan -> loan.getBook().getBarcode())
                .distinct()
                .count();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param userId The ID of the user.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountByUser(String userId) {
        Set<String> uniqueBarcodes = loans.stream()
                .filter(loan -> loan.getUser().getId().equals(userId))
                .map(loan -> loan.getBook().getBarcode())
                .collect(Collectors.toSet());

        if (uniqueBarcodes.isEmpty()) {
            return 0.0;
        }

        int totalPages = uniqueBarcodes.stream()
                .map(barcode -> books.stream()
                        .filter(book -> book.getBarcode().equals(barcode))
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("Book not found")))
                .mapToInt(Book::getNumberOfPages)
                .sum();

        return (double) totalPages / uniqueBarcodes.size();
    }

    // Helper methods to add books, users, and loans
    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:36:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
