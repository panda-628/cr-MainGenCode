import java.time.LocalDate;
import java.util.*;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    // Constructor
public Book() {
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a loan of a book by a user.
 */
class BookLoan {
    private Book book;
    private LocalDate startDate;
    private LocalDate endDate;

    // Constructor
public BookLoan() {
    }
    public BookLoan(Book book, LocalDate startDate, LocalDate endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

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
}

/**
 * Represents a user of the library system.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private String type; // "MEMBER" or "GUEST"
    private List<BookLoan> borrowedBooks;

    // Constructor
public User() {
        this.borrowedBooks = new ArrayList<>();
    }
    public User(String name, String email, String address, String id, String type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
        this.borrowedBooks = new ArrayList<>();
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<BookLoan> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BookLoan> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    /**
     * Allows a user to borrow a book.
     * @param book The book being borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void borrowBook(Book book, LocalDate startDate, LocalDate endDate) {
        borrowedBooks.add(new BookLoan(book, startDate, endDate));
    }

    /**
     * Retrieves the unique books borrowed by the user.
     * @return A set of unique books borrowed by the user.
     */
    public Set<Book> getUniqueBooksBorrowed() {
        return borrowedBooks.stream()
                .map(BookLoan::getBook)
                .collect(Collectors.toSet());
    }

    /**
     * Retrieves the unique books borrowed by the user within a specified period.
     * @param start The start date of the period.
     * @param end The end date of the period.
     * @return A set of unique books borrowed within the specified period.
     */
    public Set<Book> getUniqueBooksBorrowedInPeriod(LocalDate start, LocalDate end) {
        return borrowedBooks.stream()
                .filter(loan -> !loan.getStartDate().isAfter(end) && !loan.getEndDate().isBefore(start))
                .map(BookLoan::getBook)
                .collect(Collectors.toSet());
    }

    /**
     * Counts the total number of unique books borrowed by the user.
     * @return The total number of unique books borrowed.
     */
    public int countUniqueBooksBorrowed() {
        return getUniqueBooksBorrowed().size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by the user.
     * @return The average page count of the unique books borrowed.
     */
    public double calculateAveragePageCountOfBorrowedBooks() {
        Set<Book> uniqueBooks = getUniqueBooksBorrowed();
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int totalPages = uniqueBooks.stream()
                .mapToInt(Book::getNumberOfPages)
                .sum();
        return (double) totalPages / uniqueBooks.size();
    }
}

/**
 * Represents the library system.
 */
class Library {
    private List<Book> books;
    private List<User> users;

    // Constructor
    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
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

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countCheckoutsForBook(Book book) {
        return users.stream()
                .flatMap(user -> user.getBorrowedBooks().stream())
                .map(BookLoan::getBook)
                .filter(b -> b.getBarcode().equals(book.getBarcode()))
                .count();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:17:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\LS_sample8\src\FJC.java:183: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\LS_sample8\src\FJC.java:196: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\LS_sample8\src\FJC.java:279: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
3 个错误
=== END COMPILE LOG ===*/
