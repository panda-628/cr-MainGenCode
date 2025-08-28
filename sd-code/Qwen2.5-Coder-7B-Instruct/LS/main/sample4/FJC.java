import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a user in the library system.
 */
 class User {
    private String id;
    private String name;
    private String email;
    private String address;
    private List<Loan> loans;

public User() {
        this.loans = new ArrayList<>();
    }
    public User(String id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
}

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
        this.checkoutCount = 0;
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

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void setCheckoutCount(int checkoutCount) {
        this.checkoutCount = checkoutCount;
    }

    public void incrementCheckoutCount() {
        checkoutCount++;
    }
}

/**
 * Represents a loan transaction in the library system.
 */
 class Loan {
    private LocalDate startDate;
    private LocalDate endDate;

public Loan() {
    }
    public Loan(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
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
 * Manages the collection of books and user loans in the library system.
 */
 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count the checkouts for.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed during the period.
     */
    public int countUniqueBooksBorrowed(User user, LocalDate startDate, LocalDate endDate) {
        return user.getLoans().stream()
                .filter(loan -> !loan.getStartDate().isBefore(startDate) && !loan.getEndDate().isAfter(endDate))
                .map(loan -> loan.getStartDate().equals(loan.getEndDate()) ? 0 : 1)
                .reduce(0, Integer::sum);
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOut(User user) {
        return user.getLoans().stream()
                .map(loan -> loan.getStartDate().equals(loan.getEndDate()) ? 0 : 1)
                .reduce(0, Integer::sum);
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averagePageCountBorrowed(User user) {
        List<Book> borrowedBooks = user.getLoans().stream()
                .map(loan -> books.stream().filter(book -> book.getBarcode().equals(loan.getStartDate().toString())).findFirst().orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        if (borrowedBooks.isEmpty()) {
            return 0;
        }
        return borrowedBooks.stream()
                .mapToDouble(Book::getPageCount)
                .average()
                .orElse(0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:55:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
