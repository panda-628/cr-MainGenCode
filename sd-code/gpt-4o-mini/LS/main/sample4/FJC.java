import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private int checkOutCount;

public Book() {
        this.checkOutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
        this.checkOutCount = 0;
    }

    // Getters and Setters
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

    public int getCheckOutCount() {
        return checkOutCount;
    }

    public void incrementCheckOutCount() {
        this.checkOutCount++;
    }
}

/**
 * Represents a user in the library.
 */
abstract class User {
    private String name;
    private String email;
    private String address;
    private String id;

public User() {
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
    }

    // Getters and Setters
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
 * Represents a member user in the library.
 */
class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a guest user in the library.
 */
class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

/**
 * Represents a loan of a book to a user.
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
        this.book.incrementCheckOutCount(); // Increment check out count
    }

    // Getters
    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}

/**
 * Represents the library system managing books and users.
 */
class LibrarySystem {
    private List<Book> books;
    private List<Loan> loans;

    public LibrarySystem() {
        this.books = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    /**
     * Adds a book to the library.
     * @param book The book to be added.
     */
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Checks out a book for a user.
     * @param book The book to check out.
     * @param user The user checking out the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public String checkOutBook(Book book, User user, LocalDate startDate, LocalDate endDate) {
        if (books.contains(book)) {
            Loan loan = new Loan(book, user, startDate, endDate);
            loans.add(loan);
            return "Book checked out successfully.";
        }
        return "Book not found in the library.";
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check the count for.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckOuts(Book book) {
        return book.getCheckOutCount();
    }

    /**
     * Determines how many unique books a specific user has borrowed during a specified period.
     * @param user The user whose borrowed books are counted.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int uniqueBooksBorrowedByUser(User user, LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser() == user && 
                (loan.getStartDate().isAfter(startDate) || loan.getStartDate().isEqual(startDate)) && 
                (loan.getEndDate().isBefore(endDate) || loan.getEndDate().isEqual(endDate))) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out.
     */
    public int totalUniqueBooksCheckedOut(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser() == user) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of unique books borrowed, or 0 if none.
     */
    public double averagePageCountByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser() == user) {
                uniqueBooks.add(loan.getBook());
            }
        }

        if (uniqueBooks.isEmpty()) {
            return 0;
        }

        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }

        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:32:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
