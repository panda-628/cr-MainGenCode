import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the borrowing system for a library.
 */
 class LibrarySystem {
    private List<User> users;
    private List<Book> books;
    private Map<Book, Integer> bookCheckOutCount;

    /**
     * Constructs a new LibrarySystem with empty lists of users and books.
     */
    public LibrarySystem() {
        users = new ArrayList<>();
        books = new ArrayList<>();
        bookCheckOutCount = new HashMap<>();
    }

    /**
     * Adds a book to the library system.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Adds a user to the library system.
     * @param user The user to add.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The count of checkouts for the book.
     */
    public int countBookCheckOuts(Book book) {
        return bookCheckOutCount.getOrDefault(book, 0);
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The count of unique books borrowed by the user during the period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        return user.getCheckOuts().stream()
                .filter(checkOut -> checkOut.getStartDate().after(start) && checkOut.getEndDate().before(end))
                .map(checkOut -> checkOut.getBook())
                .distinct()
                .count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        List<Book> uniqueBooks = user.getCheckOuts().stream()
                .map(checkOut -> checkOut.getBook())
                .distinct()
                .collect(Collectors.toList());
        double totalPages = uniqueBooks.stream()
                .mapToDouble(Book::getNumberOfPages)
                .sum();
        return totalBooks / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The count of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        return user.getCheckOuts().stream()
                .map(checkOut -> checkOut.getBook())
                .distinct()
                .count();
    }
}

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
     * Constructs a new User with the specified properties.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param ID The ID of the user.
     * @param type The type of the user.
     */
    public User(String name, String email, String address, String ID, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.type = type;
        this.checkOuts = new ArrayList<>();
    }

    /**
     * Adds a checkout record for this user.
     * @param checkOut The checkout record to add.
     */
    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
        checkOut.getBook().addCheckOut(this);
    }

    /**
     * Removes a checkout record for this user.
     * @param checkOut The checkout record to remove.
     */
    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
        checkOut.getBook().removeCheckOut(this);
    }

    /**
     * Retrieves the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * @param name The new name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the user.
     * @param email The new email of the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the address of the user.
     * @return The address of the user.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the user.
     * @param address The new address of the user.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieves the ID of the user.
     * @return The ID of the user.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the user.
     * @param ID The new ID of the user.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the type of the user.
     * @return The type of the user.
     */
    public UserType getType() {
        return type;
    }

    /**
     * Sets the type of the user.
     * @param type The new type of the user.
     */
    public void setType(UserType type) {
        this.type = type;
    }

    /**
     * Retrieves the list of checkout records for this user.
     * @return The list of checkout records for this user.
     */
    public List<CheckOut> getCheckOuts() {
        return checkOuts;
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
    private List<User> checkOuts;

    /**
     * Constructs a new Book with the specified properties.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param ISBN The ISBN of the book.
     * @param numberOfPages The number of pages in the book.
     */
    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numberOfPages = numberOfPages;
        this.checkOuts = new ArrayList<>();
    }

    /**
     * Adds a checkout record for this book.
     * @param user The user who checked out the book.
     */
    public void addCheckOut(User user) {
        checkOuts.add(user);
        LibrarySystem.getBookCheckOutCount().put(this, LibrarySystem.getBookCheckOutCount().getOrDefault(this, 0) + 1);
    }

    /**
     * Removes a checkout record for this book.
     * @param user The user who checked out the book.
     */
    public void removeCheckOut(User user) {
        checkOuts.remove(user);
        LibrarySystem.getBookCheckOutCount().put(this, LibrarySystem.getBookCheckOutCount().getOrDefault(this, 0) - 1);
    }

    /**
     * Retrieves the title of the book.
     * @return The title of the book.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the book.
     * @param title The new title of the book.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the barcode of the book.
     * @return The barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Sets the barcode of the book.
     * @param barcode The new barcode of the book.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Retrieves the ISBN of the book.
     * @return The ISBN of the book.
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * Sets the ISBN of the book.
     * @param ISBN The new ISBN of the book.
     */
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    /**
     * Retrieves the number of pages in the book.
     * @return The number of pages in the book.
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Sets the number of pages in the book.
     * @param pages The new number of pages in the book.
     */
    public void setNumberOfPages(int pages) {
        this.numberOfPages = pages;
    }

    /**
     * Retrieves the list of checkout records for this book.
     * @return The list of checkout records for this book.
     */
    public List<User> getCheckOuts() {
        return checkOuts;
    }

    /**
     * Retrieves a map of book check out counts.
     * @return The map of book check out counts.
     */
    public static Map<Book, Integer> getBookCheckOutCount() {
        return LibrarySystem.getBookCheckOutCount();
    }
}

/**
 * Represents a checkout record in the library system.
 */
 class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Constructs a new CheckOut with the specified properties.
     * @param startDate The start date of the checkout.
     * @param endDate The end date of the checkout.
     * @param book The book that was checked out.
     */
    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    /**
     * Retrieves the start date of the checkout.
     * @return The start date of the checkout.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the checkout.
     * @param startDate The new start date of the checkout.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Retrieves the end date of the checkout.
     * @return The end date of the checkout.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the checkout.
     * @param endDate The new end date of the checkout.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Retrieves the book that was checked out.
     * @return The book that was checked out.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book that was checked out.
     * @param book The new book that was checked out.
     */
    public void setBook(Book book) {
        this.book = book;
    }
}