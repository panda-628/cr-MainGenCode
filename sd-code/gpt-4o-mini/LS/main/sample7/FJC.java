import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a Book in the library.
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

    /**
     * Increments the checkout count for this book.
     */
    public void incrementCheckoutCount() {
        checkoutCount++;
    }
}

/**
 * Base class representing a User in the library system.
 */
abstract class User {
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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<Loan> getLoans() { return loans; }

    /**
     * Adds a loan to the user's record.
     * @param loan Loan object to be added
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Calculates the total number of unique books borrowed by this user.
     * @return the number of unique books borrowed.
     */
    public int totalUniqueBooksBorrowed() {
        Map<String, Boolean> uniqueBooks = new HashMap<>();
        for (Loan loan : loans) {
            uniqueBooks.put(loan.getBook().getBarcode(), true);
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of unique books borrowed by this user.
     * @return the average page count of unique books.
     */
    public double averagePageCount() {
        Map<String, Book> uniqueBooks = new HashMap<>();
        for (Loan loan : loans) {
            uniqueBooks.put(loan.getBook().getBarcode(), loan.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        int totalPages = 0;
        for (Book book : uniqueBooks.values()) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a Member user in the library.
 */
class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a Guest user in the library.
 */
class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a Loan of a book to a user.
 */
class Loan {
    private Book book;
    private String startDate;
    private String endDate;

public Loan() {
    }
    public Loan(Book book, String startDate, String endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
        book.incrementCheckoutCount();  // Increment the checkout count for the book
    }

    // Getters and Setters
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
}
/*=== COMPILE LOG ===
2025-06-30 08:35:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
