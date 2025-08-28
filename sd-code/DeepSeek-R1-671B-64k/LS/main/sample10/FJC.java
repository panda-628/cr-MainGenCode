import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int checkoutCount;

public Book() {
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

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * Gets the number of times this book has been checked out.
     * @return The checkout count for this book.
     */
    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void setCheckoutCount(int checkoutCount) {
        this.checkoutCount = checkoutCount;
    }
}

/**
 * Abstract class representing a user in the library system.
 */
public abstract class User {
    private String name;
    private String email;
    private String address;
    private String id;

public User() {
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
}

/**
 * Represents a member user in the library system.
 */
 class Member extends User {
    // No additional fields required for basic functionality
public Member() {
    }
}

/**
 * Represents a guest user in the library system.
 */
 class Guest extends User {
    // No additional fields required for basic functionality
public Guest() {
    }
}

/**
 * Represents a book loan transaction.
 */
 class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

public Loan() {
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

/**
 * Represents the library system managing books, users, and loans.
 */
 class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

public Library() {
    }
    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    /**
     * Checks out a book to a user for a specified loan period.
     * @param book The book to be checked out.
     * @param user The user borrowing the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(Book book, User user, LocalDate startDate, LocalDate endDate) {
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setUser(user);
        loan.setStartDate(startDate);
        loan.setEndDate(endDate);
        loans.add(loan);
        book.setCheckoutCount(book.getCheckoutCount() + 1);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check checkout count for.
     * @return The number of times the book has been checked out.
     */
    public int getCheckoutCountForBook(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determines how many unique books a user has borrowed during a specified period.
     * @param user The user to check borrowings for.
     * @param start The start date of the period (inclusive).
     * @param end The end date of the period (inclusive).
     * @return The number of unique books borrowed by the user in the period.
     */
    public int countUniqueBooksBorrowedByUserInPeriod(User user, LocalDate start, LocalDate end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) && 
                !loan.getStartDate().isAfter(end) && 
                !loan.getStartDate().isBefore(start)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to calculate unique books for.
     * @return The total number of unique books borrowed by the user.
     */
    public int countTotalUniqueBooksBorrowedByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of unique books borrowed by a specific user.
     * @param user The user to calculate average page count for.
     * @return The average page count of unique books borrowed, or 0.0 if none borrowed.
     */
    public double calculateAveragePageCountOfUniqueBooksBorrowed(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:05:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\LS_sample10\src\FJC.java:65: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
1 个错误
=== END COMPILE LOG ===*/
public User() {
}
