import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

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

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int pages) {
        this.numberOfPages = pages;
    }
}

/**
 * Represents a user of the library, which can be a member or a guest.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts = new ArrayList<>();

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

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public List<CheckOut> getCheckOuts() {
        return checkOuts;
    }

    // Adds a checkout to the user and maintains the back-reference
    public void addCheckOut(CheckOut checkOut) {
        this.checkOuts.add(checkOut);
        checkOut.setUser(this); // Maintain bidirectional relationship
    }
}

/**
 * Represents a checkout of a book by a user.
 */
class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;
    private User user; // Back-reference to the user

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
}

/**
 * Represents the library system that manages users and books.
 */
class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckOuts(Book book) {
        return (int) users.stream()
                .flatMap(user -> user.getCheckOuts().stream())
                .filter(checkOut -> checkOut.getBook().equals(book))
                .count();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user whose checkouts are to be counted.
     * @return The total number of unique books checked out.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        return (int) user.getCheckOuts().stream()
                .map(CheckOut::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user whose books are to be considered.
     * @return The average page count of unique books borrowed.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        List<Book> uniqueBooks = user.getCheckOuts().stream()
                .map(CheckOut::getBook)
                .distinct()
                .collect(Collectors.toList());
        return uniqueBooks.stream()
                .mapToInt(Book::getNumberOfPages)
                .average()
                .orElse(0.0);
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user whose borrowed books are to be analyzed.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The number of unique books borrowed during the period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        return (int) user.getCheckOuts().stream()
                .filter(checkOut -> !checkOut.getStartDate().before(start) && !checkOut.getEndDate().after(end))
                .map(CheckOut::getBook)
                .distinct()
                .count();
    }
}

/**
 * Enum representing types of users in the library.
 */
enum UserType {
    MEMBER, GUEST
}