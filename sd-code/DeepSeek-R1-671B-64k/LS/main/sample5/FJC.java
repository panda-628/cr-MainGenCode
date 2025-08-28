import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

enum UserType {
    MEMBER,
    GUEST
}

class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numPages;
    private List<Loan> loans = new ArrayList<>();

public Book() {
    }
    public Book(String title, String barcode, String isbn, int numPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numPages = numPages;
    }

    // Getters and setters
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

    public int getNumPages() {
        return numPages;
    }

    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }

    /**
     * Counts the total number of times this book has been checked out.
     * @return The total number of checkouts for this book.
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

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

    // Getters and setters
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

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }

    /**
     * Counts the number of unique books borrowed by this user during a specified date range.
     * @param startDate Start date of the period (inclusive)
     * @param endDate End date of the period (inclusive)
     * @return Number of unique books borrowed during the period
     */
    public int getUniqueBooksCountInPeriod(LocalDate startDate, LocalDate endDate) {
        return (int) loans.stream()
                .filter(loan -> !loan.getStartDate().isAfter(endDate) && !loan.getEndDate().isBefore(startDate))
                .map(loan -> loan.getBook())
                .distinct()
                .count();
    }

    /**
     * Calculates the total number of unique books ever borrowed by this user.
     * @return Number of unique books borrowed by the user
     */
    public int getTotalUniqueBooksCount() {
        return (int) loans.stream()
                .map(loan -> loan.getBook())
                .distinct()
                .count();
    }

    /**
     * Calculates the average page count of unique books borrowed by this user.
     * @return Average page count of unique books, or 0 if no books borrowed
     */
    public double getAveragePageCountOfUniqueBooks() {
        Set<Book> uniqueBooks = loans.stream()
                .map(Loan::getBook)
                .collect(Collectors.toSet());
        
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        
        int totalPages = uniqueBooks.stream()
                .mapToInt(Book::getNumPages)
                .sum();
        
        return (double) totalPages / uniqueBooks.size();
    }
}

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
        user.addLoan(this);
        book.addLoan(this);
    }

    // Getters and setters
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        if (this.user != null) {
            this.user.removeLoan(this);
        }
        this.user = user;
        if (user != null) {
            user.addLoan(this);
        }
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        if (this.book != null) {
            this.book.removeLoan(this);
        }
        this.book = book;
        if (book != null) {
            book.addLoan(this);
        }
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
}
/*=== COMPILE LOG ===
2025-06-30 19:17:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
