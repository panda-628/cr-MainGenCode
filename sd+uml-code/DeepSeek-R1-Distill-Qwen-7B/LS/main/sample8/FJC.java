package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Represents a book with its attributes.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    /**
     * Gets the title of the book.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the book.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Sets the barcode of the book.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Gets the ISBN of the book.
     */
    public String getISBN() {
        return isbn;
    }

    /**
     * Sets the ISBN of the book.
     */
    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Gets the number of pages in the book.
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Sets the number of pages in the book.
     */
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a user with their personal information and borrowing history.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;
    private List<Book> checkouts;

    /**
     * Gets the name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email of the user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the address of the user.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the user.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the ID of the user.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the user.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the type of user.
     */
    public UserType getType() {
        return type;
    }

    /**
     * Sets the type of user.
     */
    public void setType(UserType type) {
        this.type = type;
    }

    /**
     * Gets the list of checkouts for the user.
     */
    public List<Book> getCheckouts() {
        return checkouts;
    }

    /**
     * Sets the list of checkouts for the user.
     */
    public void setCheckouts(List<Book> checkouts) {
        this.checkouts = checkouts;
    }
}

/**
 * Represents a check-out of a book by a user.
 */
 class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Gets the start date of the check-out.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the check-out.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the check-out.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the check-out.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the book that was checked out.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book that was checked out.
     */
    public void setBook(Book book) {
        this.book = book;
    }
}

/**
 * Manages the library system with users, books, and checkouts.
 */
 class LibrarySystem {
    private List<User> users;
    private List<Book> books;
    private List<CheckOut> checkouts;

    /**
     * Gets the list of users in the library.
     */
    public List<User> getUsers() {
        return users;
    }

    /**
     * Gets the list of books in the library.
     */
    public List<Book> getBooks() {
        return books;
    }

    /**
     * Gets the list of checkouts.
     */
    public List<CheckOut> getCheckouts() {
        return checkouts;
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book the book to count checkouts for
     * @return the count of checkouts for the book
     */
    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Determines the number of unique books a particular user has borrowed during a specified period.
     * @param user the user to check
     * @param startDate the start date of the period
     * @param endDate the end date of the period
     * @return the count of unique books borrowed during the period
     */
    public int uniqueBooksBorrowedByUser(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() == null) {
                continue;
            }
            if (checkout.getBook().getType() == user.getType() && 
                checkout.getBook().getName().equalsIgnoreCase(user.getName()) &&
                checkout.getBook().getEmail().equalsIgnoreCase(user.getEmail()) &&
                (checkout.getStartDate() >= startDate && checkout.getEndDate() <= endDate)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average number of pages of the unique books borrowed by a particular user.
     * @param user the user to check
     * @return the average number of pages of unique books, or 0 if none
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() == null) {
                continue;
            }
            if (checkout.getBook().getType() == user.getType() && 
                checkout.getBook().getName().equalsIgnoreCase(user.getName()) &&
                checkout.getBook().getEmail().equalsIgnoreCase(user.getEmail())) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getNumberOfPages();
        }
        return sum / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user the user to check
     * @return the total number of unique books checked out by the user
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook() == null) {
                continue;
            }
            if (checkout.getBook().getType() == user.getType() && 
                checkout.getBook().getName().equalsIgnoreCase(user.getName()) &&
                checkout.getBook().getEmail().equalsIgnoreCase(user.getEmail())) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }
}