import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * Represents a book in the library with title, barcode, ISBN, and number of pages.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private List<Loan> loans;

    public Book() {
            this.loans = new ArrayList<>();
        }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public String getBarcode() { return barcode; }
    public String getIsbn() { return isbn; }
    public int getPages() { return pages; }
    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }
}

/**
 * Represents a user in the library who can be a MEMBER or GUEST.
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

    // Getters and Setters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getId() { return id; }
    public UserType getType() { return type; }
    public List<Loan> getLoans() { return loans; }
    public void setLoans(List<Loan> loans) { this.loans = loans; }

    /**
     * Determines how many unique books this user has borrowed during a specified period.
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the number of unique books borrowed
     */
    public int countUniqueBooks(Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (isWithinPeriod(loan, startDate, endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Checks if a loan falls within the specified date range.
     * @param loan the loan to check
     * @param startDate the start date
     * @param endDate the end date
     * @return true if the loan is within the period, false otherwise
     */
    private boolean isWithinPeriod(Loan loan, Date startDate, Date endDate) {
        Date loanStart = loan.getStartDate();
        Date loanEnd = loan.getEndDate();
        return (loanStart.compareTo(endDate) <= 0 && loanEnd.compareTo(startDate) >= 0);
    }

    /**
     * Calculates the total number of unique books checked out by this user.
     * @return the total number of unique books
     */
    public int countTotalUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by this user.
     * @return the average page count
     */
    public double calculateAveragePageCount() {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (Loan loan : loans) {
            Book book = loan.getBook();
            if (uniqueBooks.add(book)) {
                totalPages += book.getPages();
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        return (double) totalPages / uniqueBooks.size();
    }
}

enum UserType {
    MEMBER, GUEST
}

/**
 * Represents a loan with start and end dates, and references to the book and user.
 */
class Loan {
    private Date startDate;
    private Date endDate;
    private Book book;
    private User user;

public Loan() {
    }
    public Loan(Date startDate, Date endDate, Book book, User user) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
        this.user = user;
    }

    // Getters and Setters
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
    public Book getBook() { return book; }
    public User getUser() { return user; }
}

/**
 * Manages the library's collection of books, users, and loans.
 */
 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
    public List<Book> getBooks() { return books; }
    public List<User> getUsers() { return users; }
    public List<Loan> getLoans() { return loans; }

    /**
     * Adds a new book to the library.
     * @param book the book to add
     */
    public void addBook(Book book) {
        this.books.add(book);
    }

    /**
     * Adds a new user to the library.
     * @param user the user to add
     */
    public void addUser(User user) {
        this.users.add(user);
    }

    /**
     * Processes a new loan and updates the book and user's loan lists.
     * @param startDate the start date of the loan
     * @param endDate the end date of the loan
     * @param book the book being loaned
     * @param user the user borrowing the book
     */
    public void addLoan(Date startDate, Date endDate, Book book, User user) {
        Loan loan = new Loan(startDate, endDate, book, user);
        this.loans.add(loan);
        book.getLoans().add(loan);
        user.getLoans().add(loan);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book the book to check
     * @return the number of checkouts
     */
    public int countBookCheckouts(Book book) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getBook().getBarcode().equals(book.getBarcode())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user the user to check
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the number of unique books
     */
    public int countUniqueBooks(User user, Date startDate, Date endDate) {
        return user.countUniqueBooks(startDate, endDate);
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user the user to check
     * @return the total number of unique books
     */
    public int countTotalUniqueBooks(User user) {
        return user.countTotalUniqueBooks();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user the user to check
     * @return the average page count
     */
    public double calculateAveragePageCount(User user) {
        return user.calculateAveragePageCount();
    }

    public static void main(String[] args) throws ParseException {
        // Example usage:
        Library library = new Library();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Create books
        Book book1 = new Book("Book1", "12345", "123-456", 200);
        Book book2 = new Book("Book2", "67890", "789-012", 300);
        library.addBook(book1);
        library.addBook(book2);

        // Create users
        User user1 = new User("John Doe", "john@example.com", "123 Street", "U123", UserType.MEMBER);
        User user2 = new User("Jane Smith", "jane@example.com", "456 Ave", "U456", UserType.GUEST);
        library.addUser(user1);
        library.addUser(user2);

        // Create loans
        Date startDate1 = sdf.parse("2023-01-01");
        Date endDate1 = sdf.parse("2023-01-15");
        library.addLoan(startDate1, endDate1, book1, user1);

        Date startDate2 = sdf.parse("2023-02-01");
        Date endDate2 = sdf.parse("2023-02-14");
        library.addLoan(startDate2, endDate2, book1, user2);

        Date startDate3 = sdf.parse("2023-03-01");
        Date endDate3 = sdf.parse("2023-03-10");
        library.addLoan(startDate3, endDate3, book2, user1);

        // Example computations
        System.out.println("Book1 checkouts: " + library.countBookCheckouts(book1));
        System.out.println("User1 unique books in Jan-Feb 2023: " + 
                library.countUniqueBooks(user1, sdf.parse("2023-01-01"), sdf.parse("2023-02-28")));
        System.out.println("User1 total unique books: " + library.countTotalUniqueBooks(user1));
        System.out.println("User1 average page count: " + library.calculateAveragePageCount(user1));
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:20:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
