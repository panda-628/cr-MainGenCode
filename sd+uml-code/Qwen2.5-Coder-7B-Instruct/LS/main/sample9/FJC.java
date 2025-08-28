import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a user in the library system.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts;

    /**
     * Constructor for User.
     * @param name Name of the user
     * @param email Email of the user
     * @param address Address of the user
     * @param ID ID of the user
     * @param type Type of the user (MEMBER or GUEST)
     */
    public User(String name, String email, String address, String ID, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.type = type;
        this.checkOuts = new ArrayList<>();
    }

    // Getters and setters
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

    public void setCheckOuts(List<CheckOut> checkOuts) {
        this.checkOuts = checkOuts;
    }

    public void addCheckOut(CheckOut checkOut) {
        this.checkOuts.add(checkOut);
    }

    public void removeCheckOut(CheckOut checkOut) {
        this.checkOuts.remove(checkOut);
    }
}

/**
 * Represents a book in the library system.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

    /**
     * Constructor for Book.
     * @param title Title of the book
     * @param barcode Barcode of the book
     * @param ISBN ISBN of the book
     * @param numberOfPages Number of pages in the book
     */
    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numberOfPages = numberOfPages;
    }

    // Getters and setters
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

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a checkout record of a book by a user.
 */
 class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Constructor for CheckOut.
     * @param startDate Start date of the checkout
     * @param endDate End date of the checkout
     * @param book Book being checked out
     */
    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    // Getters and setters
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
}

/**
 * Represents the library system.
 */
 class LibrarySystem {
    private List<User> users;
    private List<Book> books;
    private Map<Book, Integer> bookCheckOutCount;

    /**
     * Constructor for LibrarySystem.
     */
    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
        this.bookCheckOutCount = new HashMap<>();
    }

    // Getters and setters
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public void addBook(Book book) {
        this.books.add(book);
        this.bookCheckOutCount.put(book, 0);
    }

    public void addUser(User user) {
        this.users.add(user);
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to check
     * @return The number of times the book has been checked out
     */
    public int countBookCheckOuts(Book book) {
        return bookCheckOutCount.getOrDefault(book, 0);
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check
     * @param start Start date of the period
     * @param end End date of the period
     * @return The number of unique books borrowed by the user during the period
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        int count = 0;
        for (CheckOut checkout : user.getCheckOuts()) {
            if (checkout.getStartDate().after(start) && checkout.getEndDate().before(end)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to check
     * @return The average page count of the books borrowed by the user
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            if (!uniqueBooks.contains(checkout.getBook())) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return totalBooks > 0 ? (double) totalPages / uniqueBooks.size() : 0;
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to check
     * @return The total number of unique books checked out by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Map<Book, Integer> userCheckOuts = new HashMap<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            userCheckOuts.put(checkout.getBook(), 1);
        }
        return userCheckOuts.size();
    }
}