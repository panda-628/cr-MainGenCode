import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

public Book() {
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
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

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a user in the library.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private String type; // "MEMBER" or "GUEST"

public User() {
    }
    public User(String name, String email, String address, String id, String type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a loan in the library.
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
 * Represents the library system.
 */
class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
public Library() {
    }
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Checks out a book to a user.
     * @param user The user checking out the book.
     * @param book The book being checked out.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(User user, Book book, LocalDate startDate, LocalDate endDate) {
        loans.add(new Loan(book, user, startDate, endDate));
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countCheckoutsForBook(Book book) {
        return (int) loans.stream()
                .filter(loan -> loan.getBook().equals(book))
                .count();
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user in the specified period.
     */
    public int countUniqueBooksBorrowedByUserInPeriod(User user, LocalDate startDate, LocalDate endDate) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().equals(user))
                .filter(loan -> !loan.getStartDate().isAfter(endDate) && !loan.getEndDate().isBefore(startDate))
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books borrowed by the user.
     */
    public int countTotalUniqueBooksBorrowedByUser(User user) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().equals(user))
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCountOfUniqueBooksBorrowedByUser(User user) {
        List<Book> uniqueBooks = loans.stream()
                .filter(loan -> loan.getUser().equals(user))
                .map(Loan::getBook)
                .distinct()
                .collect(Collectors.toList());

        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }

        int totalPages = uniqueBooks.stream()
                .mapToInt(Book::getNumberOfPages)
                .sum();

        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:37:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
