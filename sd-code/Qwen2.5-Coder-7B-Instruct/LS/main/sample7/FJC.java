import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a book with details like title, barcode, ISBN, and number of pages.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int pages;
    private List<Loan> loans = new ArrayList<>();

    /**
     * Constructor to initialize a book.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param ISBN The ISBN of the book.
     * @param pages The number of pages in the book.
     */
public Book() {
    }
    public Book(String title, String barcode, String ISBN, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.pages = pages;
    }

    /**
     * Check out the book by a user.
     * @param user The user checking out the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkout(User user, Date startDate, Date endDate) {
        loans.add(new Loan(this, user, startDate, endDate));
        user.checkoutBook(this, startDate, endDate);
    }

    /**
     * Get the number of times the book has been checked out.
     * @return The count of times the book has been checked out.
     */
    public int getCheckedOutCount() {
        return loans.size();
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
}

/**
 * Represents a user with details like name, email, address, and ID.
 */
 class User {
    private String id;
    private String name;
    private String email;
    private String address;
    private List<Loan> loans = new ArrayList<>();

    /**
     * Constructor to initialize a user.
     * @param id The ID of the user.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     */
public User() {
    }
    public User(String id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    /**
     * Check out a book and add the loan to the user's list.
     * @param book The book to check out.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(Book book, Date startDate, Date endDate) {
        loans.add(new Loan(book, this, startDate, endDate));
    }

    /**
     * Get the count of unique books borrowed by the user within the specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The count of unique books borrowed.
     */
    public int getUniqueBooksBorrowed(Date startDate, Date endDate) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                if (!uniqueBooks.contains(loan.getBook())) {
                    uniqueBooks.add(loan.getBook());
                }
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Get the total count of unique books borrowed by the user.
     * @return The total count of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        List<Book> uniqueBooks = new ArrayList<>();
        for (Loan loan : loans) {
            if (!uniqueBooks.contains(loan.getBook())) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Get the average page count of the unique books borrowed by the user.
     * @return The average page count.
     */
    public double getAveragePageCount() {
        List<Book> uniqueBooks = new ArrayList<>();
        for (Loan loan : loans) {
            if (!uniqueBooks.contains(loan.getBook())) {
                uniqueBooks.add(loan.getBook());
            }
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }

    // Getters and Setters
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

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
}

/**
 * Represents a loan with details like the book, user, start date, and end date.
 */
 class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

    /**
     * Constructor to initialize a loan.
     * @param book The book borrowed.
     * @param user The user who borrowed the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
public Loan() {
    }
    public Loan(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /**
     * Get the book associated with the loan.
     * @return The book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Get the user associated with the loan.
     * @return The user.
     */
    public User getUser() {
        return user;
    }

    /**
     * Get the start date of the loan.
     * @return The start date.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Get the end date of the loan.
     * @return The end date.
     */
    public Date getEndDate() {
        return endDate;
    }

    // Getters and Setters
    public void setBook(Book book) {
        this.book = book;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:54:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
