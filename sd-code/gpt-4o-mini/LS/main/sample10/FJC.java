import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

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

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void incrementCheckoutCount() {
        checkoutCount++;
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
 * Abstract class representing a user in the library.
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

    public void checkoutBook(Book book, Date startDate, Date endDate) {
        Loan loan = new Loan(book, this, startDate, endDate);
        loans.add(loan);
        book.incrementCheckoutCount();
    }

    public int getTotalUniqueBooksBorrowed() {
        HashSet<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    public double getAveragePageCount() {
        HashSet<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }

    public List<Book> getUniqueBooksBorrowed(Date startDate, Date endDate) {
        HashSet<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getStartDate().compareTo(startDate) >= 0 && loan.getEndDate().compareTo(endDate) <= 0) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return new ArrayList<>(uniqueBooks);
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
 * Class representing a member user in the library.
 */
class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Class representing a guest user in the library.
 */
class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Class representing a loan of a book to a user.
 */
class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

public Loan() {
    }
    public Loan(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public Book getBook() { return book; }
    public User getUser() { return user; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
}
/*=== COMPILE LOG ===
2025-06-30 08:40:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
