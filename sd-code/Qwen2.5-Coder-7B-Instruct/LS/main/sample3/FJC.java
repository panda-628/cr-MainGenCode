import java.util.*;
import java.time.LocalDate;

/**
 * Represents a book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int checkoutCount;

public Book() {
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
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

    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

/**
 * Represents a user in the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<Book> borrowedBooks;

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

    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.incrementCheckoutCount();
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
}

/**
 * Represents a library system.
 */
 class LibrarySystem {
    private List<Book> books;
    private List<User> users;

    public LibrarySystem() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckout(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countBooksBorrowedDuringPeriod(User user, LocalDate startDate, LocalDate endDate) {
        return user.getBorrowedBooks().stream()
                .filter(book -> book.getBorrowedBooks().stream()
                        .anyMatch(b -> b.getStartDate().isAfter(startDate) && b.getEndDate().isBefore(endDate)))
                .distinct()
                .mapToInt(Book::getBarcode)
                .count();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to check.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOutByUser(User user) {
        return user.getBorrowedBooks().stream()
                .mapToInt(Book::getBarcode)
                .distinct()
                .count();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to check.
     * @return The average page count of the unique books borrowed by the user.
     */
    public double averagePageCountOfBooksBorrowedByUser(User user) {
        return user.getBorrowedBooks().stream()
                .mapToInt(Book::getPageCount)
                .average()
                .orElse(0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample3\src\FJC.java:172: 错误: 找不到符号
                .filter(book -> book.getBorrowedBooks().stream()
                                    ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Book的变量 book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample3\src\FJC.java:175: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Book::getBarcode)
                          ^
    String无法转换为int
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample3\src\FJC.java:186: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Book::getBarcode)
                          ^
    String无法转换为int
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
