import java.util.*;

enum UserType {
    MEMBER, GUEST
}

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

    public void setNumberOfPages(int pages) {
        this.numberOfPages = pages;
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
        return checkOuts;
    }

    public void setCheckOuts(List<CheckOut> checkOuts) {
        this.checkOuts = checkOuts;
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

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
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
     * Calculates the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<String> bookBarcodes = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            bookBarcodes.add(checkOut.getBook().getBarcode());
        }
        return bookBarcodes.size();
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<String> bookBarcodes = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            if (checkOut.getStartDate().after(start) && checkOut.getEndDate().before(end)) {
                bookBarcodes.add(checkOut.getBook().getBarcode());
            }
        }
        return bookBarcodes.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkOut : user.getCheckOuts()) {
            uniqueBooks.add(checkOut.getBook());
        }
        double totalPageCount = 0.0;
        for (Book book : uniqueBooks) {
            totalPageCount += book.getNumberOfPages();
        }
        return uniqueBooks.isEmpty() ? 0.0 : totalPageCount / uniqueBooks.size();
    }
}