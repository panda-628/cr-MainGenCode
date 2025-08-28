import java.util.*;

/**
 * Represents the type of user in the library system.
 */
enum UserType {
    MEMBER,
    GUEST
}

/**
 * Represents a book in the library system with unique barcode-based identity.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(barcode, book.barcode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(barcode);
    }

    // Getters and Setters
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
 * Represents a user in the library system with associated checkouts.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts = new ArrayList<>();

    // Getters and Setters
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
}

/**
 * Represents a book checkout transaction with associated dates.
 */
class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    // Getters and Setters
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
 * Manages library operations and implements computational requirements.
 */
class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    // Getters and Setters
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

    /**
     * Counts the total number of times a specific book has been checked out.
     * Iterates through all users and their checkouts to count occurrences of the book.
     * 
     * @param book The book to count checkouts for
     * @return Total checkout count for the specified book
     */
    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (User user : users) {
            for (CheckOut checkout : user.getCheckOuts()) {
                if (book.equals(checkout.getBook())) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Calculates unique books borrowed by a user during a specified date range.
     * Checks for checkouts that overlap with the given period and collects unique books.
     * 
     * @param user User to analyze
     * @param start Start date of period (inclusive)
     * @param end End date of period (inclusive)
     * @return Number of unique books borrowed during the period
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            Date checkoutStart = checkout.getStartDate();
            Date checkoutEnd = checkout.getEndDate();
            if (!checkoutEnd.before(start) && !checkoutStart.after(end)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a user (all time).
     * 
     * @param user User to analyze
     * @return Count of unique books borrowed by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates average page count of unique books borrowed by a user (all time).
     * Returns 0.0 if no books have been borrowed.
     * 
     * @param user User to analyze
     * @return Average page count of unique books, or 0.0 if none
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        
        for (CheckOut checkout : user.getCheckOuts()) {
            Book book = checkout.getBook();
            if (uniqueBooks.add(book)) {
                totalPages += book.getNumberOfPages();
            }
        }
        
        return uniqueBooks.isEmpty() ? 0.0 : (double) totalPages / uniqueBooks.size();
    }
}