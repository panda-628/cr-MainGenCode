import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a library book.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int pageCount;
    private int loanCount;

    /**
     * Constructor for the Book class.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param ISBN The ISBN of the book.
     * @param pageCount The number of pages in the book.
     */
public Book() {
    }
    public Book(String title, String barcode, String ISBN, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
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

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getLoanCount() {
        return loanCount;
    }

    public void setLoanCount(int loanCount) {
        this.loanCount = loanCount;
    }
}

/**
 * Represents a user of the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private List<Book> borrowedBooks;

    /**
     * Constructor for the User class.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param ID The ID of the user.
     */
public User() {
        this.borrowedBooks = new ArrayList<>();
    }
    public User(String name, String email, String address, String ID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.borrowedBooks = new ArrayList<>();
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    /**
     * Adds a book to the user's list of borrowed books.
     * @param book The book to be added.
     */
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.setLoanCount(book.getLoanCount() + 1);
    }

    /**
     * Removes a book from the user's list of borrowed books.
     * @param book The book to be removed.
     */
    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        book.setLoanCount(book.getLoanCount() - 1);
    }
}

/**
 * Represents a loaned book.
 */
 class LoanedBook {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

    /**
     * Constructor for the LoanedBook class.
     * @param book The book being loaned.
     * @param user The user borrowing the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
public LoanedBook() {
    }
    public LoanedBook(Book book, User user, LocalDate startDate, LocalDate endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        user.borrowBook(book);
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
2025-06-29 22:52:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
