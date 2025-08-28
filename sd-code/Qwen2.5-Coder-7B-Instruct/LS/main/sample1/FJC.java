import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int checkoutCount;

    /**
     * Constructs a new book with the given details.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param isbn The ISBN of the book.
     * @param pageCount The number of pages in the book.
     */
public Book() {
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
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

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void checkout() {
        checkoutCount++;
    }
}

/**
 * Represents a user in the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private int id;
    private List<Loan> loans;

    /**
     * Constructs a new user with the given details.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param id The ID of the user.
     */
public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, int id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.loans = new ArrayList<>();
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    /**
     * Checks out a book to the user and records the loan.
     * @param book The book to be checked out.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(Book book, LocalDate startDate, LocalDate endDate) {
        book.checkout();
        loans.add(new Loan(book, this, startDate, endDate));
    }

    /**
     * Returns a list of books borrowed by the user within the specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return A list of books borrowed by the user within the period.
     */
    public List<Book> getBorrowedBooksPeriod(LocalDate startDate, LocalDate endDate) {
        List<Book> books = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getStartDate().isAfter(startDate) && loan.getEndDate().isBefore(endDate)) {
                books.add(loan.getBook());
            }
        }
        return books;
    }

    /**
     * Returns the total number of unique books borrowed by the user.
     * @return The total number of unique books borrowed by the user.
     */
    public int getTotalUniqueBooksBorrowed() {
        return (int) loans.stream().map(Loan::getBook).distinct().count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double getAveragePageCount() {
        List<Book> uniqueBooks = loans.stream().map(Loan::getBook).distinct().toList();
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        return uniqueBooks.stream().mapToInt(Book::getPageCount).average().orElse(0);
    }
}

/**
 * Represents a loan record in the library.
 */
 class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

    /**
     * Constructs a new loan record with the given details.
     * @param book The book being loaned.
     * @param user The user borrowing the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
public Loan() {
    }
    public Loan(Book book, User user, LocalDate startDate, LocalDate endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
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
/*=== COMPILE LOG ===
2025-06-29 22:47:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
