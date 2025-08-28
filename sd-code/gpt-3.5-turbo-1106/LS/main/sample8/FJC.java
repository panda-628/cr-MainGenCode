import java.util.*;

 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    
    // Getter and setter methods for the private properties
public Book() {
    }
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

 class User {
    private String name;
    private String email;
    private String address;
    private int ID;
    
    // Getter and setter methods for the private properties
public User() {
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
    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        this.ID = ID;
    }
}

 class Loan {
    private Date startDate;
    private Date endDate;
    private Book book;
    private User user;
    
    // Getter and setter methods for the private properties
public Loan() {
    }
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

 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;
    
    // Getter and setter methods for the private properties
public Library() {
    }
    public List<Book> getBooks() {
        return books;
    }
    public void setBooks(List<Book> books) {
        this.books = books;
    }
    public List<User> getUsers() {
        return users;
    }
    public void setUsers(List<User> users) {
        this.users = users;
    }
    public List<Loan> getLoans() {
        return loans;
    }
    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
    
    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count checkouts for
     * @return The number of times the book has been checked out
     */
    public int countCheckouts(Book book) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check for
     * @param startDate The start date of the specified period
     * @param endDate The end date of the specified period
     * @return The number of unique books borrowed by the user during the specified period
     */
    public int countUniqueBooksBorrowed(User user, Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }
    
    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to calculate for
     * @return The total number of unique books checked out by the user
     */
    public int totalUniqueBooksCheckedOut(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }
    
    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to calculate for
     * @return The average page count of the unique books borrowed by the user
     */
    public double averagePageCountOfUniqueBooks(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPageCount = 0;
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
                totalPageCount += loan.getBook().getNumberOfPages();
            }
        }
        return (double) totalPageCount / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:44:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
