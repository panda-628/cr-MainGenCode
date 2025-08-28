import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Enum to represent the UserType
enum UserType {
    MEMBER,
    GUEST
}

// Class to represent a Book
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

// Class to represent a User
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

    public void addCheckOut(CheckOut checkOut) {
        this.checkOuts.add(checkOut);
        checkOut.setUser(this); // Maintain back-reference
    }

    public void removeCheckOut(CheckOut checkOut) {
        this.checkOuts.remove(checkOut);
        checkOut.setUser(null); // Remove back-reference
    }
}

// Class to represent a CheckOut
class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;
    private User user;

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

// Class to manage the Library System
class LibrarySystem {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    /**
     * Count the total number of unique books checked out by a specific user.
     * @param user The user for whom to count unique checked out books.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            uniqueBooks.add(checkOut.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user for whom to calculate the average page count.
     * @return The average number of pages of unique books borrowed by the user.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            uniqueBooks.add(checkOut.getBook());
        }
        if (uniqueBooks.isEmpty()) return 0.0;

        int totalPages = uniqueBooks.stream().mapToInt(Book::getNumberOfPages).sum();
        return (double) totalPages / uniqueBooks.size();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user for whom to determine the unique book count.
     * @param start The start date of the borrowing period.
     * @param end The end date of the borrowing period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (!checkOut.getStartDate().before(start) && !checkOut.getEndDate().after(end)) {
                uniqueBooks.add(checkOut.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to check for checkouts.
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

    // Additional methods to manage users and books can be added here
}