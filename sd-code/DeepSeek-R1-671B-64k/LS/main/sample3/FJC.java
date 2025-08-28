import java.util.*;

/**
 * Represents a library book with attributes and associated loans.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numPages;
    private List<Loan> loans = new ArrayList<>();

public Book() {
    }
    public Book(String title, String barcode, String ISBN, int numPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numPages = numPages;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getISBN() { return ISBN; }
    public void setISBN(String ISBN) { this.ISBN = ISBN; }
    public int getNumPages() { return numPages; }
    public void setNumPages(int numPages) { this.numPages = numPages; }
    public List<Loan> getLoans() { return loans; }
    
    /**
     * Adds a loan record to this book and sets the back-reference.
     * @param loan The loan to associate with this book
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
     * Removes a loan record from this book and clears the back-reference.
     * @param loan The loan to disassociate from this book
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
     * Count the number of times this book has been checked out.
     * @return The total number of checkouts for this book
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

/**
 * Represents a library user (either MEMBER or GUEST).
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

    // Getters and Setters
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
     * Adds a loan record to this user and sets the back-reference.
     * @param loan The loan to associate with this user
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
     * Removes a loan record from this user and clears the back-reference.
     * @param loan The loan to disassociate from this user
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
     * Determine how many unique books this user has borrowed during a specified period.
     * @param start Start date of the period (inclusive)
     * @param end End date of the period (inclusive)
     * @return Number of unique books borrowed during the period
     */
    public int getUniqueBooksBorrowedDuringPeriod(Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            Date loanDate = loan.getStartDate();
            if (!loanDate.before(start) && !loanDate.after(end)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the total number of unique books checked out by this user.
     * @return Total number of unique books borrowed by this user
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by this user.
     * @return Average page count of unique books, or 0.0 if no books borrowed
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        
        for (Book book : uniqueBooks) {
            totalPages += book.getNumPages();
        }
        
        return uniqueBooks.isEmpty() ? 0.0 : (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a book loan transaction between a user and a book.
 */
 class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

public Loan() {
    }
    public Loan(Book book, User user, Date startDate, Date endDate) {
        setBook(book);
        setUser(user);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public Book getBook() { return book; }
    public void setBook(Book book) {
        if (this.book == book) return;
        Book previousBook = this.book;
        this.book = book;
        if (previousBook != null) previousBook.removeLoan(this);
        if (book != null) book.addLoan(this);
    }
    
    public User getUser() { return user; }
    public void setUser(User user) {
        if (this.user == user) return;
        User previousUser = this.user;
        this.user = user;
        if (previousUser != null) previousUser.removeLoan(this);
        if (user != null) user.addLoan(this);
    }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
}

/**
 * Enumerates possible user types in the library system.
 */
 enum UserType {
    MEMBER,
    GUEST
}
/*=== COMPILE LOG ===
2025-06-30 19:21:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
