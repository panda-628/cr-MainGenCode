import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
        this.checkoutCount = 0;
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

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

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

class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

class Loan {
    private User user;
    private Book book;
    private String startDate;
    private String endDate;

public Loan() {
    }
    public Loan(User user, Book book, String startDate, String endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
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

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    /**
     * Adds a book to the library collection.
     * @param book The book to be added.
     */
public Library() {
    }
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Allows a user to check out a book, incrementing the checkout count.
     * @param user The user checking out the book.
     * @param book The book to be checked out.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public String checkoutBook(User user, Book book, String startDate, String endDate) {
        if (!books.contains(book)) {
            return "Book not available in the library.";
        }
        book.incrementCheckoutCount();
        Loan loan = new Loan(user, book, startDate, endDate);
        loans.add(loan);
        return "Book checked out successfully.";
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user in question.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countUniqueBooksBorrowed(User user, String startDate, String endDate) {
        HashSet<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) &&
                loan.getStartDate().compareTo(startDate) >= 0 &&
                loan.getEndDate().compareTo(endDate) <= 0) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user in question.
     * @return The total number of unique books checked out by the user.
     */
    public int countTotalUniqueBooksCheckedOut(User user) {
        HashSet<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user in question.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCount(User user) {
        HashSet<Book> uniqueBooks = new HashSet<>();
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
2025-06-30 08:31:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
