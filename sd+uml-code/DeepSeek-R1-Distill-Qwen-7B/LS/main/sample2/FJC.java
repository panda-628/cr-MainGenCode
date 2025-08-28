package librarySystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 enum UserType {
    MEMBER, GUEST;
}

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

    public List<Book> getCheckouts() {
        return checkouts;
    }

    public void addCheckout(Book book, Date startDate, Date endDate) {
        checkouts.add(new CheckOut(startDate, endDate, book));
    }
}

 class CheckOut {
    private Book book;
    private Date startDate;
    private Date endDate;

    public CheckOut(Book book, Date startDate, Date endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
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

 class LibrarySystem {
    private List<User> users;
    private List<Book> books;
    private List<CheckOut> checkouts;

    public LibrarySystem() {
        users = new ArrayList<>();
        books = new ArrayList<>();
        checkouts = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addCheckout(User user, Book book, Date startDate, Date endDate) {
        CheckOut checkout = new CheckOut(book, startDate, endDate);
        user.addCheckout(checkout);
        checkouts.add(checkout);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book the book to count checkouts for
     * @return the total number of checkouts for the book
     */
    public int countBookCheckouts(Book book) {
        int count = 0;
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user the user to count checkouts for
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the number of unique books borrowed during the period
     */
    public int uniqueBooksBorrowedByUser(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() != null &&
                checkout.getUser().getName().equalsIgnoreCase(user.getName()) &&
                checkout.getStartDate().between(startDate, endDate)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average number of pages of the unique books borrowed by a specific user.
     * @param user the user to calculate average for
     * @return the average page count, or 0 if no books are borrowed
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() != null &&
                checkout.getUser().getName().equalsIgnoreCase(user.getName()) &&
                uniqueBooks.contains(checkout.getBook())) {
                continue;
            }
            uniqueBooks.add(checkout.getBook());
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getNumberOfPages();
        }
        return (double) sum / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user the user to calculate checkouts for
     * @return the total number of unique checkouts
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() != null &&
                checkout.getUser().getName().equalsIgnoreCase(user.getName())) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }
}