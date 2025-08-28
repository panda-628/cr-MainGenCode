import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a user of the library system, either MEMBER or GUEST.
 */
class User {
    private String id;
    private String name;
    private String email;
    private String address;
    private UserType userType;
    private List<Loan> loans = new ArrayList<>();

public User() {
    }
    public User(String id, String name, String email, String address, UserType userType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.userType = userType;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public UserType getUserType() { return userType; }
    public void setUserType(UserType userType) { this.userType = userType; }
    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    /**
     * Adds a loan to this user and sets the back-reference.
     * @param loan The loan to be added.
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
     * Removes a loan from this user and clears the back-reference.
     * @param loan The loan to be removed.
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
     * Determines how many unique books this user has borrowed during a specified period.
     * 
     * @param start The start date of the period (inclusive)
     * @param end The end date of the period (inclusive)
     * @return The number of unique books borrowed during the specified period.
     */
    public int countUniqueBooksBorrowedDuringPeriod(LocalDate start, LocalDate end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            LocalDate loanStart = loan.getStartDate();
            LocalDate loanEnd = loan.getEndDate();
            if ((!loanStart.isAfter(end)) && (!loanEnd.isBefore(start))) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books ever borrowed by this user.
     * 
     * @return The count of unique books borrowed by this user.
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by this user.
     * 
     * @return The average page count of unique books borrowed, or 0 if no books were borrowed.
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        
        return uniqueBooks.isEmpty() ? 0.0 : (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a book in the library system.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private List<Loan> loans = new ArrayList<>();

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
    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    /**
     * Adds a loan to this book and sets the back-reference.
     * @param loan The loan to be added.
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
     * Removes a loan from this book and clears the back-reference.
     * @param loan The loan to be removed.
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
     * Counts the number of times this book has been checked out.
     * 
     * @return The total number of loans associated with this book.
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

/**
 * Represents a loan transaction where a user borrows a book.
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
        
        if (book != null) {
            book.addLoan(this);
        }
        if (user != null) {
            user.addLoan(this);
        }
    }

    // Getters and Setters
    public Book getBook() { return book; }
    public void setBook(Book book) {
        if (this.book != null) {
            this.book.removeLoan(this);
        }
        this.book = book;
        if (book != null) {
            book.addLoan(this);
        }
    }
    public User getUser() { return user; }
    public void setUser(User user) {
        if (this.user != null) {
            this.user.removeLoan(this);
        }
        this.user = user;
        if (user != null) {
            user.addLoan(this);
        }
    }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}

/**
 * Enumeration for user types.
 */
enum UserType {
    MEMBER,
    GUEST
}
/*=== COMPILE LOG ===
2025-06-30 19:14:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
