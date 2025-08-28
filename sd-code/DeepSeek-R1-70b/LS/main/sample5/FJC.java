import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a book in the library with properties and methods to manage loans.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int pages;
    private List<Loan> loans;

    public Book() {
            this.loans = new ArrayList<>();
        }
    public Book(String title, String barcode, String ISBN, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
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

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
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
}

/**
 * Represents a user of the library with properties and methods to manage loans.
 */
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
    }
}

/**
 * Represents an enumeration of user types.
 */
enum UserType {
    MEMBER,
    GUEST
}

/**
 * Represents a loan with properties for the book, user, start date, and end date.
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

/**
 * Manages the library operations including adding loans and providing computational methods.
 */
 class Library {
    /**
     * Adds a loan for the specified book and user with the given dates.
     * @param book The book being borrowed.
     * @param user The user borrowing the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
public Library() {
    }
    public void addLoan(Book book, User user, Date startDate, Date endDate) {
        Loan loan = new Loan(book, user, startDate, endDate);
        book.addLoan(loan);
        user.addLoan(loan);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of checkouts.
     */
    public static int countBookCheckouts(Book book) {
        if (book == null) {
            return 0;
        }
        return book.getLoans().size();
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start of the period.
     * @param endDate The end of the period.
     * @return The number of unique books borrowed in the period.
     */
    public static int countUniqueBooksByUserInPeriod(User user, Date startDate, Date endDate) {
        if (user == null || startDate == null || endDate == null) {
            return 0;
        }
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : user.getLoans()) {
            if (isDateWithinPeriod(loan.getStartDate(), startDate, endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    private static boolean isDateWithinPeriod(Date date, Date startDate, Date endDate) {
        return !date.before(startDate) && !date.after(endDate);
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books.
     */
    public static int countTotalUniqueBooks(User user) {
        if (user == null) {
            return 0;
        }
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : user.getLoans()) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count, or 0 if no books borrowed.
     */
    public static double averagePageCount(User user) {
        if (user == null) {
            return 0.0;
        }
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (Loan loan : user.getLoans()) {
            Book book = loan.getBook();
            if (uniqueBooks.add(book)) {
                totalPages += book.getPages();
            }
        }
        int count = uniqueBooks.size();
        return count == 0 ? 0.0 : (double) totalPages / count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:23:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
