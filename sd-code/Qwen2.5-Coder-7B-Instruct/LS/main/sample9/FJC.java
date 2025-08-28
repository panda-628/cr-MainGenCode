import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a book with attributes such as title, barcode, ISBN, and number of pages.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int checkoutCount;

    /**
     * Constructor for the Book class.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param isbn The ISBN of the book.
     * @param pageCount The number of pages in the book.
     */
public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
        this.checkoutCount = 0;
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

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void setCheckoutCount(int checkoutCount) {
        this.checkoutCount = checkoutCount;
    }

    /**
     * Increments the checkout count.
     */
    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

/**
 * Represents a user with attributes such as name, email, address, and ID.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<BorrowedBook> borrowedBooks;

    /**
     * Constructor for the User class.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param id The ID of the user.
     */
public User() {
        this.borrowedBooks = new ArrayList<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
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

    public List<BorrowedBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowedBook> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    /**
     * Adds a borrowed book to the user's list.
     * @param borrowedBook The borrowed book to add.
     */
    public void addBorrowedBook(BorrowedBook borrowedBook) {
        this.borrowedBooks.add(borrowedBook);
    }

    /**
     * Determines how many unique books a user has borrowed during a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed within the period.
     */
    public int countUniqueBooksBorrowed(LocalDate startDate, LocalDate endDate) {
        return borrowedBooks.stream()
                .filter(book -> book.getStartDate().isAfter(startDate) && book.getEndDate().isBefore(endDate))
                .map(BorrowedBook::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculates the total number of unique books checked out by a user.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksBorrowed() {
        return borrowedBooks.stream()
                .map(BorrowedBook::getBook)
                .distinct()
                .count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a user.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averagePageCount() {
        List<Integer> pageCounts = borrowedBooks.stream()
                .map(BorrowedBook::getBook)
                .distinct()
                .mapToInt(Book::getPageCount)
                .boxed()
                .collect(Collectors.toList());
        return pageCounts.isEmpty() ? 0 : pageCounts.stream().mapToInt(Integer::intValue).average().orElse(0);
    }
}

/**
 * Represents a borrowed book with attributes such as the start date and end date.
 */
 class BorrowedBook {
    private Book book;
    private LocalDate startDate;
    private LocalDate endDate;

    /**
     * Constructor for the BorrowedBook class.
     * @param book The book that was borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
public BorrowedBook() {
    }
    public BorrowedBook(Book book, LocalDate startDate, LocalDate endDate) {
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

    /**
     * Calculates the duration of the loan in days.
     * @return The duration of the loan in days.
     */
    public int getLoanDuration() {
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
    }
}

/**
 * Manages a collection of books and users.
 */
 class Library {
    private List<Book> books;
    private List<User> users;

    /**
     * Constructor for the Library class.
     */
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
        this.books.add(book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        this.users.add(user);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample9\src\FJC.java:164: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample9\src\FJC.java:175: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample9\src\FJC.java:243: 错误: 程序包ChronoUnit不存在
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
                               ^
3 个错误
=== END COMPILE LOG ===*/
