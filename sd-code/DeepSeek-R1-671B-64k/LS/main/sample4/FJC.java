import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 enum UserType {
    MEMBER, GUEST
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numPages;
    private List<Loan> loans = new ArrayList<>();

    public Book() {}

    public Book(String title, String barcode, String isbn, int numPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numPages = numPages;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public int getNumPages() { return numPages; }
    public void setNumPages(int numPages) { this.numPages = numPages; }
    
    public List<Loan> getLoans() { return new ArrayList<>(loans); }
    
    /**
     * Add a loan record for this book.
     * @param loan The loan to be added
     */
    public void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
        }
    }
    
    /**
     * Remove a loan record from this book.
     * @param loan The loan to be removed
     */
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
    
    /**
     * Count the number of times this book has been checked out.
     * @return Total checkout count
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;
    private List<Loan> loans = new ArrayList<>();

    public User() {}

    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
    }

    // Getters and setters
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
    
    public List<Loan> getLoans() { return new ArrayList<>(loans); }
    
    /**
     * Add a loan record for this user.
     * @param loan The loan to be added
     */
    public void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
        }
    }
    
    /**
     * Remove a loan record from this user.
     * @param loan The loan to be removed
     */
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
    
    /**
     * Determine how many unique books this user has borrowed during a specified period.
     * @param startDate Start of period (inclusive)
     * @param endDate End of period (inclusive)
     * @return Number of unique books borrowed in date range
     */
    public int getUniqueBooksBorrowedDuring(LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            LocalDate loanStart = loan.getStartDate();
            if (!loanStart.isBefore(startDate) && !loanStart.isAfter(endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }
    
    /**
     * Calculate total unique books borrowed by this user (all-time).
     * @return Count of distinct books borrowed
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }
    
    /**
     * Calculate average page count of unique books borrowed by this user.
     * @return Average page count or 0.0 if no books borrowed
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}

 class Loan {
    private final Book book;
    private final User user;
    private LocalDate startDate;
    private LocalDate endDate;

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
    
    // Setters for dates
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    /**
     * Remove this loan from associated book and user.
     */
    public void delete() {
        book.removeLoan(this);
        user.removeLoan(this);
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:16:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
