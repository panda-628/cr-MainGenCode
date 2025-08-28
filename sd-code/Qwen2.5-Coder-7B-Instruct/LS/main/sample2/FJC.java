import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a book with attributes like title, barcode, ISBN, and number of pages.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int checkoutCount;

public Book() {
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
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

    /**
     * Increment the checkout count.
     */
    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

/**
 * Represents a user with attributes like name, email, address, and ID.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<Loan> loans;

public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.loans = new ArrayList<>();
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

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    /**
     * Add a loan to the user's list of loans.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * Remove a loan from the user's list of loans.
     * @param loan The loan to remove.
     */
    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }
}

/**
 * Represents a loan of a book to a user with attributes like start date and end date.
 */
 class Loan {
    private LocalDate startDate;
    private LocalDate endDate;
    private Book book;
    private User user;

public Loan() {
    }
    public Loan(LocalDate startDate, LocalDate endDate, Book book, User user) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
        this.user = user;
        book.incrementCheckoutCount();
        user.addLoan(this);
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
}

/**
 * Represents the library with a collection of books and users.
 */
 class Library {
    private List<Book> books;
    private List<User> users;
    private Map<String, Integer> bookCheckoutCountMap;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.bookCheckoutCountMap = new HashMap<>();
    }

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

    public Map<String, Integer> getBookCheckoutCountMap() {
        return bookCheckoutCountMap;
    }

    public void setBookCheckoutCountMap(Map<String, Integer> bookCheckoutCountMap) {
        this.bookCheckoutCountMap = bookCheckoutCountMap;
    }

    /**
     * Determine the number of unique books borrowed by a user during a specified period.
     * @param userId The ID of the user.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countUniqueBooksBorrowedByUser(String userId, LocalDate startDate, LocalDate endDate) {
        int count = 0;
        for (Loan loan : getUser(userId).getLoans()) {
            if (loan.getStartDate().isAfter(startDate) && loan.getEndDate().isBefore(endDate)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the total number of unique books checked out by a user.
     * @param userId The ID of the user.
     * @return The total number of unique books checked out by the user.
     */
    public int countTotalUniqueBooksCheckedOutByUser(String userId) {
        return getUser(userId).getLoans().size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a user.
     * @param userId The ID of the user.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountOfUser(String userId) {
        int pageCountSum = 0;
        int bookCount = 0;
        for (Loan loan : getUser(userId).getLoans()) {
            pageCountSum += loan.getBook().getPageCount();
            bookCount++;
        }
        return bookCount > 0 ? (double) pageCountSum / bookCount : 0;
    }

    /**
     * Get a user by ID.
     * @param userId The ID of the user.
     * @return The user with the specified ID.
     */
    private User getUser(String userId) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        throw new IllegalArgumentException("User not found with ID: " + userId);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:49:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
