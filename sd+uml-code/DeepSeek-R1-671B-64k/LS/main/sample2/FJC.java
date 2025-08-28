import java.util.*;

/**
 * Represents the type of a user (MEMBER or GUEST).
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(barcode, book.barcode) || 
               Objects.equals(ISBN, book.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(barcode, ISBN);
    }
}

/**
 * Represents a library user (member or guest).
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts = new ArrayList<>();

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

    /**
     * Adds a checkout to the user's history.
     * @param checkOut The checkout record to add
     */
    public void addCheckOut(CheckOut checkOut) {
        if (checkOut != null && !checkOuts.contains(checkOut)) {
            checkOuts.add(checkOut);
        }
    }

    /**
     * Removes a checkout from the user's history.
     * @param checkOut The checkout record to remove
     */
    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
    }
}

/**
 * Represents a book checkout record.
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
 * Manages library operations including book checkouts and user management.
 */
class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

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
     * Adds a user to the library system.
     * @param user The user to add
     */
    public void addUser(User user) {
        if (user != null && !users.contains(user)) {
            users.add(user);
        }
    }

    /**
     * Adds a book to the library system.
     * @param book The book to add
     */
    public void addBook(Book book) {
        if (book != null && !books.contains(book)) {
            books.add(book);
        }
    }

    /**
     * Counts how many times a specific book has been checked out.
     * @param book The book to count checkouts for
     * @return Total number of checkouts for the book
     * @throws NullPointerException if the book parameter is null
     */
    public int countBookCheckOuts(Book book) {
        if (book == null) {
            throw new NullPointerException("Book cannot be null");
        }
        int count = 0;
        for (User user : users) {
            for (CheckOut checkOut : user.getCheckOuts()) {
                if (book.equals(checkOut.getBook())) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Calculates the total number of unique books checked out by a user.
     * @param user The user to calculate for
     * @return Number of distinct books checked out
     * @throws NullPointerException if the user parameter is null
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        if (user == null) {
            throw new NullPointerException("User cannot be null");
        }
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            uniqueBooks.add(checkOut.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of unique books borrowed by a user.
     * @param user The user to calculate for
     * @return Average page count of distinct books, or 0 if no books borrowed
     * @throws NullPointerException if the user parameter is null
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        
        for (CheckOut checkOut : user.getCheckOuts()) {
            Book book = checkOut.getBook();
            if (uniqueBooks.add(book)) {
                totalPages += book.getNumberOfPages();
            }
        }
        
        return uniqueBooks.isEmpty() ? 0.0 : (double) totalPages / uniqueBooks.size();
    }

    /**
     * Counts unique books borrowed by a user during a specified date range.
     * @param user The user to check
     * @param start Start date of period (inclusive)
     * @param end End date of period (inclusive)
     * @return Number of distinct books borrowed in the date range
     * @throws NullPointerException if any parameter is null
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        if (user == null || start == null || end == null) {
            throw new NullPointerException("Parameters cannot be null");
        }
        Set<Book> booksInPeriod = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            Date checkoutDate = checkOut.getStartDate();
            if (!checkoutDate.before(start) && !checkoutDate.after(end)) {
                booksInPeriod.add(checkOut.getBook());
            }
        }
        return booksInPeriod.size();
    }
}