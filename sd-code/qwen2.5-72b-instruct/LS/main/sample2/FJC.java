import java.util.*;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    // Constructor
public Book() {
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getNumberOfPages() { return numberOfPages; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
}

/**
 * Represents a user in the library.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private String type; // MEMBER or GUEST
    private List<Loan> loans;

    // Constructor
public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String id, String type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    /**
     * Adds a loan to the user's list of loans.
     * @param loan The loan to add.
     */
    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * Removes a loan from the user's list of loans.
     * @param loan The loan to remove.
     */
    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }

    /**
     * Counts the number of unique books borrowed by the user within a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The count of unique books borrowed during the period.
     */
    public int countUniqueBooksBorrowedInPeriod(Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (!loan.getStartDate().before(startDate) && !loan.getEndDate().after(endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books borrowed by the user.
     * @return The total count of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books borrowed.
     */
    public double calculateAveragePageCountOfBorrowedBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        if (uniqueBooks.isEmpty()) return 0.0;
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents a loan of a book to a user.
 */
class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

    // Constructor
public Loan() {
    }
    public Loan(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
}

/**
 * Represents the library system.
 */
class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    // Constructor
    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }

    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        this.books.add(book);
    }

    /**
     * Removes a book from the library.
     * @param book The book to remove.
     */
    public void removeBook(Book book) {
        this.books.remove(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        this.users.add(user);
    }

    /**
     * Removes a user from the library.
     * @param user The user to remove.
     */
    public void removeUser(User user) {
        this.users.remove(user);
    }

    /**
     * Checks out a book to a user.
     * @param book The book to checkout.
     * @param user The user checking out the book.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void checkoutBook(Book book, User user, Date startDate, Date endDate) {
        Loan loan = new Loan(book, user, startDate, endDate);
        this.loans.add(loan);
        user.addLoan(loan);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to count checkouts for.
     * @return The number of times the book has been checked out.
     */
    public int countCheckoutsForBook(Book book) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:42:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
