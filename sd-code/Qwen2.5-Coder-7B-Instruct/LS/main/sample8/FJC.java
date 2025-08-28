import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.checkoutCount = 0;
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

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void setCheckoutCount(int checkoutCount) {
        this.checkoutCount = checkoutCount;
    }

    public void incrementCheckoutCount() {
        this.checkoutCount++;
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

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
}

/**
 * Represents a loan record in the library system.
 */
 class Loan {
    private Book book;
    private User user;
    private String startDate;
    private String endDate;

public Loan() {
    }
    public Loan(Book book, User user, String startDate, String endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        book.incrementCheckoutCount();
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

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}

/**
 * Library system to manage books and user loans.
 */
 class LibrarySystem {
    private Map<String, Book> books;
    private Map<String, User> users;

    public LibrarySystem() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }

    public void addBook(Book book) {
        books.put(book.getBarcode(), book);
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public void checkoutBook(String userId, String bookBarcode, String startDate, String endDate) {
        User user = users.get(userId);
        Book book = books.get(bookBarcode);
        if (user != null && book != null) {
            user.addLoan(new Loan(book, user, startDate, endDate));
        }
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param bookBarcode The barcode of the book.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(String bookBarcode) {
        Book book = books.get(bookBarcode);
        return book != null ? book.getCheckoutCount() : 0;
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param userId The user ID.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksBorrowedByUser(String userId, String startDate, String endDate) {
        User user = users.get(userId);
        if (user != null) {
            Set<String> uniqueBooks = new HashSet<>();
            for (Loan loan : user.getLoans()) {
                if (loan.getStartDate().compareTo(startDate) >= 0 && loan.getEndDate().compareTo(endDate) <= 0) {
                    uniqueBooks.add(loan.getBook().getBarcode());
                }
            }
            return uniqueBooks.size();
        }
        return 0;
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param userId The user ID.
     * @return The total number of unique books checked out by the user.
     */
    public int calculateTotalUniqueBooksCheckedOutByUser(String userId) {
        User user = users.get(userId);
        return user != null ? user.getLoans().size() : 0;
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param userId The user ID.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountByUser(String userId) {
        User user = users.get(userId);
        if (user != null && !user.getLoans().isEmpty()) {
            int totalPages = 0;
            for (Loan loan : user.getLoans()) {
                totalPages += loan.getBook().getPages();
            }
            return (double) totalPages / user.getLoans().size();
        }
        return 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
