import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a user in the library system.
 */
enum UserType {
    MEMBER,
    GUEST
}

class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

    public Loan() {
        }
    public Loan(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}

class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private List<Loan> loans;

public Book() {
        this.loans = new ArrayList<>();
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.loans = new ArrayList<>();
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

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * Returns the number of times this book has been checked out.
     * @return The checkout count
     */
    public int getCheckoutCount() {
        return this.loans.size();
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;
    private List<Loan> loans;

public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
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

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
        loan.getBook().addLoan(loan);
    }

    /**
     * Determines how many unique books this user has borrowed during the specified period.
     * @param periodStart the start date of the period
     * @param periodEnd the end date of the period
     * @return the number of unique books borrowed in the period
     */
    public int countUniqueBooksInPeriod(Date periodStart, Date periodEnd) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : this.loans) {
            if (loan.getStartDate().after(periodStart) && loan.getStartDate().before(periodEnd)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by this user.
     * @return the total number of unique books
     */
    public int countTotalUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : this.loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by this user.
     * @return the average page count, or 0 if no books have been borrowed
     */
    public double calculateAveragePageCount() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : this.loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getPages();
        }
        return (double) sum / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:21:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
