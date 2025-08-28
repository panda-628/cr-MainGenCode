import java.util.*;

/**
 * Enum representing the type of user.
 */
enum UserType {
    MEMBER,
    GUEST
}

/**
 * Represents a book with title, barcode, ISBN, and number of pages.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

    /**
     * Constructs a new Book with the specified title, barcode, ISBN, and number of pages.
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
    }

    /**
     * Getter for the title of the book.
     * @return The title of the book.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Setter for the title of the book.
     * @param title The new title of the book.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for the barcode of the book.
     * @return The barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for the barcode of the book.
     * @param barcode The new barcode of the book.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for the ISBN of the book.
     * @return The ISBN of the book.
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * Setter for the ISBN of the book.
     * @param ISBN The new ISBN of the book.
     */
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    /**
     * Getter for the number of pages in the book.
     * @return The number of pages in the book.
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Setter for the number of pages in the book.
     * @param numberOfPages The new number of pages in the book.
     */
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    /**
     * Checks if the book is borrowed by a user.
     * @return true if the book is borrowed, false otherwise.
     */
    public boolean isBorrowed() {
        return checkOuts != null && !checkOuts.isEmpty();
    }

    private List<CheckOut> checkOuts = new ArrayList<>();

    /**
     * Adds a check-out record for this book.
     * @param checkOut The check-out record to add.
     */
    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
    }

    /**
     * Removes a check-out record for this book.
     * @param checkOut The check-out record to remove.
     */
    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
    }
}

/**
 * Represents a user with a name, email, address, ID, and user type.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts = new ArrayList<>();

    /**
     * Constructs a new User with the specified name, email, address, ID, and user type.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param ID The ID of the user.
     * @param type The user type.
     */
    public User(String name, String email, String address, String ID, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Getter for the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the user.
     * @param name The new name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Setter for the email of the user.
     * @param email The new email of the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter for the address of the user.
     * @return The address of the user.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Setter for the address of the user.
     * @param address The new address of the user.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Getter for the ID of the user.
     * @return The ID of the user.
     */
    public String getID() {
        return ID;
    }

    /**
     * Setter for the ID of the user.
     * @param ID The new ID of the user.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Getter for the user type.
     * @return The user type.
     */
    public UserType getType() {
        return type;
    }

    /**
     * Setter for the user type.
     * @param type The new user type.
     */
    public void setType(UserType type) {
        this.type = type;
    }

    /**
     * Adds a check-out record for this user.
     * @param checkOut The check-out record to add.
     */
    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
    }

    /**
     * Removes a check-out record for this user.
     * @param checkOut The check-out record to remove.
     */
    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
    }

    /**
     * Counts the number of unique books borrowed by this user.
     * @return The number of unique books borrowed by this user.
     */
    public int countUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : checkOuts) {
            uniqueBooks.add(checkOut.getBook());
        }
        return uniqueBooks.size();
    }
}

/**
 * Represents a check-out record with a start date, end date, and associated book.
 */
class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Constructs a new CheckOut with the specified start date, end date, and book.
     * @param startDate The start date of the check-out.
     * @param endDate The end date of the check-out.
     * @param book The book associated with this check-out.
     */
    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    /**
     * Getter for the start date of the check-out.
     * @return The start date of the check-out.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Setter for the start date of the check-out.
     * @param startDate The new start date of the check-out.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Getter for the end date of the check-out.
     * @return The end date of the check-out.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Setter for the end date of the check-out.
     * @param endDate The new end date of the check-out.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Getter for the associated book.
     * @return The associated book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Setter for the associated book.
     * @param book The new associated book.
     */
    public void setBook(Book book) {
        this.book = book;
    }
}

/**
 * Represents the library system with a collection of users and books.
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
        int count = 0;
        for (User user : users) {
            for (CheckOut checkOut : user.getCheckOuts()) {
                if (checkOut.getBook().equals(book)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (checkOut.getStartDate().after(start) && checkOut.getEndDate().before(end)) {
                uniqueBooks.add(checkOut.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        int totalPages = 0;
        int count = 0;
        for (CheckOut checkOut : user.getCheckOuts()) {
            totalPages += checkOut.getBook().getNumberOfPages();
            count++;
        }
        return count > 0 ? (double) totalPages / count : 0;
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            uniqueBooks.add(checkOut.getBook());
        }
        return uniqueBooks.size();
    }
}