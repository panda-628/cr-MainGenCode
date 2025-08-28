import java.util.*;
import java.util.Date;

enum UserType {
    MEMBER,
    GUEST
}

class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

    /**
     * Retrieves the title of the book.
     * @return The title of the book.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the book.
     * @param title The title of the book to set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the barcode of the book.
     * @return The barcode of the book.
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * Sets the barcode of the book.
     * @param barcode The barcode of the book to set.
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Retrieves the ISBN of the book.
     * @return The ISBN of the book.
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * Sets the ISBN of the book.
     * @param ISBN The ISBN of the book to set.
     */
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    /**
     * Retrieves the number of pages in the book.
     * @return The number of pages in the book.
     */
    public int getNumberOfPages() {
        return numberOfPages;
    }

    /**
     * Sets the number of pages in the book.
     * @param numberOfPages The number of pages in the book to set.
     */
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkouts;

    /**
     * Retrieves the name of the user.
     * @return The name of the user.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the user.
     * @param name The name of the user to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the user.
     * @param email The email of the user to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the address of the user.
     * @return The address of the user.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the user.
     * @param address The address of the user to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieves the ID of the user.
     * @return The ID of the user.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the user.
     * @param ID The ID of the user to set.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the type of the user.
     * @return The type of the user.
     */
    public UserType getType() {
        return type;
    }

    /**
     * Sets the type of the user.
     * @param type The type of the user to set.
     */
    public void setType(UserType type) {
        this.type = type;
    }

    /**
     * Retrieves the list of checkouts for the user.
     * @return The list of checkouts.
     */
    public List<CheckOut> getCheckouts() {
        return checkouts;
    }

    /**
     * Sets the list of checkouts for the user.
     * @param checkouts The list of checkouts to set.
     */
    public void setCheckouts(List<CheckOut> checkouts) {
        this.checkouts = checkouts;
    }
}

class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    /**
     * Retrieves the start date of the checkout.
     * @return The start date of the checkout.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the checkout.
     * @param startDate The start date of the checkout to set.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Retrieves the end date of the checkout.
     * @return The end date of the checkout.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the checkout.
     * @param endDate The end date of the checkout to set.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Retrieves the book being checked out.
     * @return The book being checked out.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book being checked out.
     * @param book The book being checked out to set.
     */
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

    /**
     * Counts the total number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The total number of checkouts for the book.
     */
    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (User user : users) {
            for (CheckOut checkout : user.getCheckouts()) {
                if (checkout.getBook().equals(book)) {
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
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getStartDate().after(start) && checkout.getEndDate().before(end)) {
                uniqueBooks.add(checkout.getBook());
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
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        int totalPages = 0;
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return (double) totalPages / uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }
}