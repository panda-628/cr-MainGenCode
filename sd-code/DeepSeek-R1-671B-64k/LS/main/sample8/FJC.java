import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numPages;
    private int checkoutCount;

    /**
     * Gets the title of the book.
     * @return The title of the book.
     */
public Book() {
    }
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the book.
     * @param title The title to set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the barcode of the book.
     * @return The barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Sets the barcode of the book.
     * @param barcode The barcode to set.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Gets the ISBN of the book.
     * @return The ISBN of the book.
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the book.
     * @param isbn The ISBN to set.
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Gets the number of pages in the book.
     * @return The number of pages.
     */
    public int getNumPages() {
        return numPages;
    }

    /**
     * Sets the number of pages in the book.
     * @param numPages The number of pages to set.
     */
    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }

    /**
     * Gets the total number of times this book has been checked out.
     * @return The total checkout count.
     */
    public int getCheckoutCount() {
        return checkoutCount;
    }

    /**
     * Increments the checkout count when this book is checked out.
     */
    public void incrementCheckoutCount() {
        checkoutCount++;
    }
}

/**
 * Represents a loan transaction of a book to a user.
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
    }

    /**
     * Gets the book associated with this loan.
     * @return The book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book associated with this loan.
     * @param book The book to set.
     */
    public void setBook(Book book) {
        this.book = book;
    }

    /**
     * Gets the user associated with this loan.
     * @return The user.
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user associated with this loan.
     * @param user The user to set.
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the start date of the loan.
     * @return The start date.
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the loan.
     * @param startDate The start date to set.
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the loan.
     * @return The end date.
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the loan.
     * @param endDate The end date to set.
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}

/**
 * Abstract base class representing a library user.
 */
public abstract class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<Loan> loans = new ArrayList<>();

    /**
     * Gets the name of the user.
     * @return The user's name.
     */
public User() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email of the user.
     * @return The user's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the user.
     * @param email The email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the address of the user.
     * @return The user's address.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the user.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the ID of the user.
     * @return The user's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the user.
     * @param id The ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the list of loans associated with this user.
     * @return The list of loans.
     */
    public List<Loan> getLoans() {
        return loans;
    }

    /**
     * Adds a loan to this user's history and updates book checkout count.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
        loan.getBook().incrementCheckoutCount();
    }

    /**
     * Removes a loan from this user's history.
     * @param loan The loan to remove.
     */
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    /**
     * Counts the number of unique books borrowed during a specified period.
     * The period is defined by a start and end date (inclusive). 
     * A book is considered borrowed during the period if the loan started within the period.
     *
     * @param start The start date of the period (inclusive).
     * @param end The end date of the period (inclusive).
     * @return The number of unique books borrowed during the period.
     */
    public int countUniqueBooksBorrowedDuringPeriod(LocalDate start, LocalDate end) {
        return (int) loans.stream()
                .filter(loan -> !loan.getStartDate().isBefore(start) && !loan.getStartDate().isAfter(end))
                .map(loan -> loan.getBook())
                .distinct()
                .count();
    }

    /**
     * Calculates the total number of unique books borrowed by this user (across all loans).
     *
     * @return The total number of unique books borrowed.
     */
    public int countTotalUniqueBooksBorrowed() {
        return (int) loans.stream()
                .map(loan -> loan.getBook())
                .distinct()
                .count();
    }

    /**
     * Calculates the average number of pages of the unique books borrowed by this user.
     * If the user has not borrowed any books, returns 0.0.
     *
     * @return The average page count of unique books borrowed, or 0.0 if no books have been borrowed.
     */
    public double calculateAveragePageCountOfUniqueBooks() {
        List<Book> distinctBooks = loans.stream()
                .map(Loan::getBook)
                .distinct()
                .collect(Collectors.toList());

        if (distinctBooks.isEmpty()) {
            return 0.0;
        }

        int totalPages = distinctBooks.stream()
                .mapToInt(Book::getNumPages)
                .sum();

        return (double) totalPages / distinctBooks.size();
    }
}

/**
 * Represents a member user in the library system.
 */
 class Member extends User {
    // Additional member-specific attributes/methods could be added here
public Member() {
    }
}

/**
 * Represents a guest user in the library system.
 */
 class Guest extends User {
    // Additional guest-specific attributes/methods could be added here
public Guest() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:10:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\LS_sample8\src\FJC.java:180: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
1 个错误
=== END COMPILE LOG ===*/
public User() {
}
