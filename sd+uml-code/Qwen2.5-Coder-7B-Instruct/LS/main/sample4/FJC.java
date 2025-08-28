import java.util.*;

class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private List<CheckOut> checkouts = new ArrayList<>();

    /**
     * Constructor for Book class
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

    /**
     * Get title of the book
     * @return Title of the book
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set title of the book
     * @param title Title of the book
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get barcode of the book
     * @return Barcode of the book
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Set barcode of the book
     * @param barcode Barcode of the book
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Get ISBN of the book
     * @return ISBN of the book
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * Set ISBN of the book
     * @param ISBN ISBN of the book
     */
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    /**
     * Get number of pages in the book
     * @return Number of pages in the book
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Set number of pages in the book
     * @param numberOfPages Number of pages in the book
     */
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * Add a checkout to the book
     * @param checkout Checkout details
     */
    public void addCheckout(CheckOut checkout) {
        this.checkouts.add(checkout);
    }

    /**
     * Remove a checkout from the book
     * @param checkout Checkout details
     */
    public void removeCheckout(CheckOut checkout) {
        this.checkouts.remove(checkout);
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkouts = new ArrayList<>();

    /**
     * Constructor for User class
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
    }

    /**
     * Get name of the user
     * @return Name of the user
     */
    public String getName() {
        return name;
    }

    /**
     * Set name of the user
     * @param name Name of the user
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get email of the user
     * @return Email of the user
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set email of the user
     * @param email Email of the user
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get address of the user
     * @return Address of the user
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set address of the user
     * @param address Address of the user
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get ID of the user
     * @return ID of the user
     */
    public String getID() {
        return ID;
    }

    /**
     * Set ID of the user
     * @param ID ID of the user
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get type of the user
     * @return Type of the user (MEMBER or GUEST)
     */
    public UserType getType() {
        return type;
    }

    /**
     * Set type of the user
     * @param type Type of the user (MEMBER or GUEST)
     */
    public void setType(UserType type) {
        this.type = type;
    }

    /**
     * Add a checkout to the user
     * @param checkout Checkout details
     */
    public void addCheckout(CheckOut checkout) {
        this.checkouts.add(checkout);
    }

    /**
     * Remove a checkout from the user
     * @param checkout Checkout details
     */
    public void removeCheckout(CheckOut checkout) {
        this.checkouts.remove(checkout);
    }
}

class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Constructor for CheckOut class
     * @param startDate Start date of the checkout
     * @param endDate End date of the checkout
     * @param book Book being checked out
     */
    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    /**
     * Get start date of the checkout
     * @return Start date of the checkout
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Set start date of the checkout
     * @param startDate Start date of the checkout
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Get end date of the checkout
     * @return End date of the checkout
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Set end date of the checkout
     * @param endDate End date of the checkout
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Get book being checked out
     * @return Book being checked out
     */
    public Book getBook() {
        return book;
    }

    /**
     * Set book being checked out
     * @param book Book being checked out
     */
    public void setBook(Book book) {
        this.book = book;
    }
}

enum UserType {
    MEMBER,
    GUEST
}

class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    /**
     * Count the number of times a specific book has been checked out
     * @param book Book to check
     * @return Number of times the book has been checked out
     */
    public int countBookCheckOuts(Book book) {
        return book.getCheckouts().size();
    }

    /**
     * Determine the total number of unique books a particular user has borrowed
     * @param user User to check
     * @return Total number of unique books borrowed by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user
     * @param user User to check
     * @return Average page count of the unique books borrowed by the user
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period
     * @param user User to check
     * @param start Start date of the period
     * @param end End date of the period
     * @return Number of unique books borrowed by the user during the specified period
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getStartDate().after(start) && checkout.getEndDate().before(end)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }
}