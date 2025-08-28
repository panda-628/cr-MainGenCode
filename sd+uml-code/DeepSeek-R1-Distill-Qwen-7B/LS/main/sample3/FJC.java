package librarySystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

 class LibrarySystem {
    private List<User> users;
    private List<Book> books;

    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     *
     * @param book the book to count checkouts for
     *
     * @return the total number of checkouts for the book
     */
    public int countBookCheckOuts(Book book) {
        return countBookCheckOuts(book, book);
    }

    /**
     * Counts the number of times a specific book has been checked out between two dates.
     *
     * @param book the book to count checkouts for
     * @param startDate the start date
     * @param endDate the end date
     *
     * @return the total number of checkouts for the book in the period
     */
    public int countBookCheckOuts(Book book, Date startDate, Date endDate) {
        int count = 0;
        for (CheckOut checkout : getCheckoutsForBook(book)) {
            if (checkout.getStartDate().between(startDate, endDate)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Gets all checkouts for a specific book.
     *
     * @param book the book to get checkouts for
     *
     * @return a list of checkouts for the book
     */
    private List<CheckOut> getCheckoutsForBook(Book book) {
        return users.stream()
                .filter(user -> user.checkouts.stream().anyMatch(checkout -> checkout.getBook().equals(book)))
                .map(user -> user.checkouts.stream().filter(checkout -> checkout.getBook().equals(book)))
                .collect(Collectors.toList());
    }

    /**
     * Returns the number of unique books a particular user has borrowed during a specified period.
     *
     * @param user the user to query
     * @param startDate the start date
     * @param endDate the end date
     *
     * @return the number of unique books borrowed during the period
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
     * Returns the total number of unique books checked out by a specific user.
     *
     * @param user the user to query
     *
     * @return the total number of unique books checked out by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Returns the average number of pages of the unique books borrowed by a specific user during a specified period.
     *
     * @param user the user to query
     * @param startDate the start date
     * @param endDate the end date
     *
     * @return the average number of pages of the unique books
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
}