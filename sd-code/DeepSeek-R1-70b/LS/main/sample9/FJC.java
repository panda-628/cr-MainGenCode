import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a book in the library with title, barcode, ISBN, and number of pages.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int pages;
    
    public Book() {}
    
    public Book(String title, String barcode, String ISBN, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.pages = pages;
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

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return this.barcode.equals(book.barcode);
    }
}

/**
 * Enumerates the types of users: MEMBER or GUEST.
 */
enum UserType {
    MEMBER, GUEST
}

/**
 * Represents a user with name, email, address, ID, and user type.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;

public User() {
    }
    public User(String name, String email, String address, String id, UserType type) {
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

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return this.id.equals(user.id);
    }
}

/**
 * Represents a loan with user, book, start date, and end date.
 */
class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

public Loan() {
    }
    public Loan(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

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

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}

/**
 * Manages the library's collection of books, users, and loans, providing computational methods.
 */
 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void checkoutBook(User user, Book book, Date startDate, Date endDate) {
        Loan loan = new Loan(user, book, startDate, endDate);
        loans.add(loan);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start of the period.
     * @param endDate The end of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksInPeriod(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) 
                    && isDateWithinRange(loan.getStartDate(), startDate, endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The number of unique books borrowed by the user.
     */
    public int countTotalUniqueBooks(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average number of pages per unique book borrowed by the user.
     */
    public double calculateAveragePageCount(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                Book book = loan.getBook();
                if (uniqueBooks.add(book)) {
                    totalPages += book.getPages();
                }
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        return (double) totalPages / uniqueBooks.size();
    }

    private boolean isDateWithinRange(Date loanDate, Date startDate, Date endDate) {
        return loanDate.compareTo(startDate) >= 0 && loanDate.compareTo(endDate) <= 0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:26:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
