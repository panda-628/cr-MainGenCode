package librarySystem;

import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
import java.util.List;

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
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
        return isbn;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;
    private List<Book> checkouts;

    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
        this.checkouts = new ArrayList<>();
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

    public List<Book> getCheckouts() {
        return checkouts;
    }

    public void addCheckout(Book book) {
        checkouts.add(book);
    }
}

 class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date endDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook.Book(book) {
        this.book = book;
    }
}

 class LibrarySystem {
    private List<User> users;
    private List<Book> books;

    public LibrarySystem() {
        users = new ArrayList<>();
        books = new ArrayList<>();
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to count checkouts for
     * @return The total number of checkouts for the book
     */
    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (User user : users) {
            for (CheckOut checkout : user.getCheckouts()) {
                if (checkout.getBook().equals(book)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Determines the number of unique books a user has borrowed during a specified period.
     * @param user The user to check
     * @param startDate The start date of the period
     * @param endDate The end date of the period
     * @return The number of unique books borrowed during the period
     */
    public int uniqueBooksBorrowedByUser(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getStartDate().between(startDate, endDate)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average number of pages of the unique books borrowed by a user.
     * @param user The user to check
     * @param startDate The start date of the period
     * @param endDate The end date of the period
     * @return The average number of pages, or 0 if no books were borrowed
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getStartDate().between(startDate, endDate)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getNumberOfPages();
        }
        return sum / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a user.
     * @param user The user to check
     * @return The number of unique books checked out by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Adds a new user to the library system.
     * @param user The user to add
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Adds a new book to the library system.
     * @param book The book to add
     */
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Removes a book from the library system.
     * @param book The book to remove
     */
    public void removeBook(Book book) {
        books.remove(book);
    }

    /**
     * Removes a checkout from a user's list.
     * @param user The user whose checkout to remove
     * @param checkout The checkout to remove
     */
    public void removeCheckout(User user, CheckOut checkout) {
        user.checkouts.remove(checkout);
    }
}

/**
 * The enum defining user types
 */
enum UserType {
    MEMBER,
    GUEST
}