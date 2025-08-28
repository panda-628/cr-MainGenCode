import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the type of user.
 */
enum UserType {
    MEMBER,
    GUEST
}

/**
 * Represents a book in the library system.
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

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a checkout record with start and end dates and the associated
 * book.
 */
class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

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
 * Represents a user of the library system, which can be a member or guest.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts;

    public User() {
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
        this.checkOuts.add(checkOut);
    }
}

/**
 * Represents the library system managing users and books.
 */
class LibrarySystem {
    private List<User> users;
    private List<Book> books;

    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
    }

    public void addUser(User user) {
        this.users.add(user);
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * 
     * @param book The book to count checkouts for.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (User user : users) {
            for (CheckOut checkOut : user.getCheckOuts()) {
                if (checkOut.getBook().getBarcode().equals(book.getBarcode())) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a
     * specified period.
     * 
     * @param user  The user to check.
     * @param start The start date of the period.
     * @param end   The end date of the period.
     * @return The number of unique books borrowed in the period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (checkOut.getStartDate().after(start) && checkOut.getStartDate().before(end)) {
                uniqueBooks.add(checkOut.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific
     * user.
     * 
     * @param user The user to calculate for.
     * @return The average number of pages of unique books borrowed.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (!uniqueBooks.contains(checkOut.getBook())) {
                uniqueBooks.add(checkOut.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        int total_pages = 0;
        for (Book book : uniqueBooks) {
            total_pages += book.getNumberOfPages();
        }
        return (double) total_pages / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * 
     * @param user The user to check.
     * @return The total number of unique books checked out.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (!uniqueBooks.contains(checkOut.getBook())) {
                uniqueBooks.add(checkOut.getBook());
            }
        }
        return uniqueBooks.size();
    }
}