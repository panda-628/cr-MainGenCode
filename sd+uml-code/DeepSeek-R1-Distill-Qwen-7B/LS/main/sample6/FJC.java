import java.util.*;

class Book {
    private String title;
    private String barcode;
    private ISBN isbn;
    private String numberOfPages;

    public Book(String title, String barcode, String isbn, integer numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = String.valueOf(numberOfPages);
    }

    public String getTitle() { return title; }
    public String getBarcode() { return barcode; }
    public String getISBN() { return isbn; }
    public String getNumberOfPages() { return numberOfPages; }
}

class User {
    private String name;
    private email;
    private address;
    private ID type;
    private List<CheckOut> checkouts;

    public User(String name, String email, String address, String ID, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.type = type;
        this.checkouts = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String ID() { return ID; }
    public setType(UserType type) { this.type = type; }
    public List<CheckOut> getCheckouts() { return checkouts; }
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

    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
    public Book getBook() { return book; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public void setBook(Book book) { this.book = book; }
}

class LibrarySystem {
    private List<Book> books;
    private List<CheckOut> checkouts;

    public LibrarySystem(List<Book> books, List<Checkouts> checkouts) {
        this.books = books;
        this.checkouts = checkouts;
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The Book object to check out.
     * @return The count of checkouts for that book.
     * @throws IllegalArgumentException if the book is null.
     */
    public int countBookCheckOuts(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }
        int count = 0;
        for (CheckOut checkout : checkouts) {
            if (checkout != null && checkout.getBook() != null && checkout.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of unique books a user has checked out.
     * @param user The User object.
     * @return The count of unique books checked out by the user.
     * @throws IllegalArgumentException if the user is null.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.checkouts) {
            if (checkout != null && !uniqueBooks.contains(checkout.getBook())) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Returns the number of unique books a user has checked out within a specified date range.
     * @param user The User object.
     * @param start The start date.
     * @param end The end date.
     * @return The count of unique books checked out within the date range.
     * @throws IllegalArgumentException if user, start, or end is null.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        if (user == null || start == null || end == null) {
            throw new IllegalArgumentException("Arguments cannot be null.");
        }
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.checkouts) {
            if (checkout != null && !uniqueBooks.contains(checkout.getBook())) {
                Book book = checkout.getBook();
                Date startDate = book.getStartDate();
                Date endDate = book.getEndDate();
                if (startDate >= start && endDate <= end) {
                    uniqueBooks.add(book);
                }
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Returns the average number of pages of unique books checked out by a user.
     * @param user The User object.
     * @return The average number of pages.
     * @throws IllegalArgumentException if the user is null or has no unique books.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        Set<Book> uniqueBooks = new HashSet<>();
        int sum = 0;
        for (CheckOut checkout : user.checkouts) {
            if (checkout != null && !uniqueBooks.contains(checkout.getBook())) {
                sum += checkout.getBook().getNumberOfPages();
                uniqueBooks.add(checkout.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        return (double) sum / uniqueBooks.size();
    }
}