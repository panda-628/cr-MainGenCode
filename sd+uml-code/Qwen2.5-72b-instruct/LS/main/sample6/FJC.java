import java.util.*;
import java.util.stream.Collectors;

enum UserType {
    MEMBER,
    GUEST
}

class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private List<CheckOut> checkOuts;

    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numberOfPages = numberOfPages;
        this.checkOuts = new ArrayList<>();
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

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int pages) {
        this.numberOfPages = pages;
    }

    public List<CheckOut> getCheckOuts() {
        return checkOuts;
    }

    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
    }

    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
    }

    /**
     * Count the number of times this book has been checked out.
     * @return The number of checkouts for this book.
     */
    public int countCheckOuts() {
        return checkOuts.size();
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts;

    public User(String name, String email, String address, String ID, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.type = type;
        this.checkOuts = new ArrayList<>();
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

    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
        checkOut.setUser(this);
        checkOut.getBook().addCheckOut(checkOut);
    }

    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
        checkOut.setUser(null);
        checkOut.getBook().removeCheckOut(checkOut);
    }
}

class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;
    private User user;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

class LibrarySystem {
    private List<User> users;
    private List<Book> books;

    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
    }

    public List<User> getUsers() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count checkouts for.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckOuts(Book book) {
        return book.countCheckOuts();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = user.getCheckOuts().stream()
                .filter(checkOut -> checkOut.getStartDate().before(end) && checkOut.getEndDate().after(start))
                .map(CheckOut::getBook)
                .collect(Collectors.toSet());
        return uniqueBooks.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to calculate the average for.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The average page count of the unique books borrowed by the user during the specified period.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = user.getCheckOuts().stream()
                .filter(checkOut -> checkOut.getStartDate().before(end) && checkOut.getEndDate().after(start))
                .map(CheckOut::getBook)
                .collect(Collectors.toSet());
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        double totalPages = uniqueBooks.stream()
                .mapToDouble(Book::getNumberOfPages)
                .sum();
        return totalPages / uniqueBooks.size();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = user.getCheckOuts().stream()
                .map(CheckOut::getBook)
                .collect(Collectors.toSet());
        return uniqueBooks.size();
    }
}