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
    private int totalCheckOutCount;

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

    public int getTotalCheckOutCount() {
        return totalCheckOutCount;
    }

    public void incrementCheckoutCount() {
        totalCheckOutCount++;
    }
}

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
        return Collections.unmodifiableList(checkOuts);
    }

    public void addCheckOut(CheckOut checkOut) {
        checkOuts.add(checkOut);
        checkOut.getBook().incrementCheckoutCount();
    }

    public void removeCheckOut(CheckOut checkOut) {
        checkOuts.remove(checkOut);
    }
}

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

class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to count checkouts for
     * @return Total number of checkouts for the specified book
     */
    public int countBookCheckOuts(Book book) {
        return book.getTotalCheckOutCount();
    }

    /**
     * Counts unique books borrowed by a user during a specified date range.
     * @param user The user to check borrowed books for
     * @param start Start date of the period (inclusive)
     * @param end End date of the period (inclusive)
     * @return Number of unique books borrowed during the specified period
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        return (int) user.getCheckOuts().stream()
            .filter(checkOut -> 
                !checkOut.getStartDate().before(start) && 
                !checkOut.getStartDate().after(end)
            )
            .map(checkOut -> checkOut.getBook())
            .distinct()
            .count();
    }

    /**
     * Calculates the average page count of unique books borrowed by a user.
     * @param user The user to calculate average for
     * @return Average page count of unique books borrowed, 0.0 if no books
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = user.getCheckOuts().stream()
            .map(CheckOut::getBook)
            .collect(Collectors.toSet());

        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }

        int totalPages = uniqueBooks.stream()
            .mapToInt(Book::getNumberOfPages)
            .sum();

        return (double) totalPages / uniqueBooks.size();
    }

    /**
     * Counts total unique books ever borrowed by a user.
     * @param user The user to count unique books for
     * @return Number of distinct books borrowed by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        return (int) user.getCheckOuts().stream()
            .map(CheckOut::getBook)
            .distinct()
            .count();
    }
}