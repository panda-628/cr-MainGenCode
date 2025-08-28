import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

    /**
     * Constructor to initialize a book.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param ISBN The ISBN of the book.
     * @param numberOfPages The number of pages in the book.
     */
public Book() {
    }
    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
        this.numberOfPages = numberOfPages;
    }

    // Getters and Setters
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
        return numberOfPages == book.numberOfPages &&
                title.equals(book.title) &&
                barcode.equals(book.barcode) &&
                ISBN.equals(book.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, barcode, ISBN, numberOfPages);
    }
}

/**
 * Represents a user of the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private List<Loan> loans;

    /**
     * Constructor to initialize a user.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param ID The ID of the user.
     */
public User() {
        this.loans = new ArrayList<>();
    }
    public User(String name, String email, String address, String ID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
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

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return name.equals(user.name) &&
                email.equals(user.email) &&
                address.equals(user.address) &&
                ID.equals(user.ID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, email, address, ID);
    }
}

/**
 * Represents a loan of a book to a user.
 */
 class Loan {
    private LocalDate startDate;
    private LocalDate endDate;
    private User user;
    private Book book;

    /**
     * Constructor to initialize a loan.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     * @param user The user who borrowed the book.
     * @param book The book borrowed.
     */
public Loan() {
    }
    public Loan(LocalDate startDate, LocalDate endDate, User user, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.user = user;
        this.book = book;
    }

    // Getters and Setters
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Loan loan = (Loan) o;
        return startDate.equals(loan.startDate) &&
                endDate.equals(loan.endDate) &&
                user.equals(loan.user) &&
                book.equals(loan.book);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startDate, endDate, user, book);
    }
}

/**
 * Represents the library system.
 */
 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    /**
     * Constructor to initialize the library.
     */
    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // Getters and Setters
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
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(Book book) {
        return (int) loans.stream()
                .filter(loan -> loan.getBook().equals(book))
                .count();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksBorrowed(User user, LocalDate startDate, LocalDate endDate) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().equals(user) && loan.getStartDate().isAfter(startDate) && loan.getEndDate().isBefore(endDate))
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int countTotalUniqueBooksCheckedOut(User user) {
        return (int) loans.stream()
                .filter(loan -> loan.getUser().equals(user))
                .map(Loan::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double calculateAveragePageCount(User user) {
        List<Book> uniqueBooks = loans.stream()
                .filter(loan -> loan.getUser().equals(user))
                .map(Loan::getBook)
                .distinct()
                .toList();
        if (uniqueBooks.isEmpty()) {
            return 0;
        }
        int totalPages = uniqueBooks.stream()
                .mapToInt(Book::getNumberOfPages)
                .sum();
        return (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample5\src\FJC.java:76: 错误: 找不到符号
        return Objects.hash(title, barcode, ISBN, numberOfPages);
               ^
  符号:   变量 Objects
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample5\src\FJC.java:167: 错误: 找不到符号
        return Objects.hash(name, email, address, ID);
               ^
  符号:   变量 Objects
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample5\src\FJC.java:240: 错误: 找不到符号
        return Objects.hash(startDate, endDate, user, book);
               ^
  符号:   变量 Objects
  位置: 类 Loan
3 个错误
=== END COMPILE LOG ===*/
