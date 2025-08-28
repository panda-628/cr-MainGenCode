import java.time.LocalDate;
import java.util.*;

 enum UserType {
    MEMBER, GUEST
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numPages;
    private List<Loan> loans = new ArrayList<>();

    // Getters and Setters
public Book() {
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getNumPages() { return numPages; }
    public void setNumPages(int numPages) { this.numPages = numPages; }
    public List<Loan> getLoans() { return Collections.unmodifiableList(loans); }

    /**
     * Add a loan to this book's loan history and maintain bidirectional relationship.
     * @param loan The loan to add.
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
     * Remove a loan from this book's loan history and maintain bidirectional relationship.
     * @param loan The loan to remove.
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
     * Count the total number of times this book has been checked out.
     * @return The total checkout count.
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

    // Getters and Setters
public User() {
    }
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
    public List<Loan> getLoans() { return Collections.unmodifiableList(loans); }

    /**
     * Add a loan to this user's borrowing history and maintain bidirectional relationship.
     * @param loan The loan to add.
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
     * Remove a loan from this user's borrowing history and maintain bidirectional relationship.
     * @param loan The loan to remove.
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
     * Count unique books borrowed by this user during a specified period.
     * A loan is considered if its start date is within [start, end].
     * @param start Start date of the period (inclusive).
     * @param end End date of the period (inclusive).
     * @return Count of unique books borrowed in the period.
     */
    public int countUniqueBooksBorrowedDuring(LocalDate start, LocalDate end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            LocalDate loanStart = loan.getStartDate();
            if (!loanStart.isBefore(start) && !loanStart.isAfter(end)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the total number of unique books borrowed by this user (all time).
     * @return Count of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the average page count of unique books borrowed by this user.
     * @return Average page count, or 0 if no books borrowed.
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = uniqueBooks.stream().mapToInt(Book::getNumPages).sum();
        return (double) totalPages / uniqueBooks.size();
    }
}

 class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

public Loan() {
    }
    public Loan(Book book, User user, LocalDate startDate, LocalDate endDate) {
        setBook(book);
        setUser(user);
        this.startDate = startDate;
        this.endDate = endDate;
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
/*=== COMPILE LOG ===
2025-06-30 19:18:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
