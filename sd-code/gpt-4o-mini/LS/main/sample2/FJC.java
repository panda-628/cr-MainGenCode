import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
        this.checkoutCount = 0;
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
    
    public int getCheckoutCount() { return checkoutCount; }
    
    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

/**
 * Represents a user in the library system.
 */
abstract class User {
    protected String name;
    protected String email;
    protected String address;
    protected String id;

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
}

/**
 * Represents a member user in the library system.
 */
class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a guest user in the library system.
 */
class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a loan transaction for a book.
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

    public User getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}

/**
 * Represents the library system that manages books and users.
 */
class LibrarySystem {
    private List<Book> books = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    /**
     * Adds a book to the library.
     * @param book The book to be added.
     */
public LibrarySystem() {
    }
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Processes a loan for a book to a user.
     * @param user The user borrowing the book.
     * @param book The book being borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public String borrowBook(User user, Book book, LocalDate startDate, LocalDate endDate) {
        if (!books.contains(book)) {
            return "Book not found in the library.";
        }
        book.incrementCheckoutCount();
        Loan loan = new Loan(user, book, startDate, endDate);
        loans.add(loan);
        return "Book borrowed successfully.";
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check the checkout count for.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user whose borrow history is checked.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user in the specified period.
     */
    public int countUniqueBooksBorrowed(User user, LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) && 
                (loan.getStartDate().isAfter(startDate) || loan.getStartDate().isEqual(startDate)) && 
                (loan.getEndDate().isBefore(endDate) || loan.getEndDate().isEqual(endDate))) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user whose total unique books are calculated.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOut(User user) {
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
     * @param user The user whose average page count is calculated.
     * @return The average number of pages of unique books borrowed by the user.
     */
    public double averagePageCountOfUniqueBooks(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0; // No books borrowed
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:41:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
