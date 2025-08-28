import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a book with properties like title, barcode, ISBN, and number of pages.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;

    /**
     * Constructor for Book.
     * @param title The title of the book.
     * @param barcode The barcode of the book.
     * @param isbn The ISBN of the book.
     * @param pageCount The number of pages in the book.
     */
public Book() {
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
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
}

/**
 * Represents a user with properties like name, email, address, ID, and a collection of books checked out.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<BorrowingRecord> borrowingRecords;

    /**
     * Constructor for User.
     * @param name The name of the user.
     * @param email The email of the user.
     * @param address The address of the user.
     * @param id The ID of the user.
     */
public User() {
        this.borrowingRecords = new ArrayList<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.borrowingRecords = new ArrayList<>();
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

    public List<BorrowingRecord> getBorrowingRecords() {
        return borrowingRecords;
    }

    public void setBorrowingRecords(List<BorrowingRecord> borrowingRecords) {
        this.borrowingRecords = borrowingRecords;
    }

    /**
     * Adds a borrowing record to the user.
     * @param record The borrowing record to add.
     */
    public void addBorrowingRecord(BorrowingRecord record) {
        this.borrowingRecords.add(record);
    }

    /**
     * Removes a borrowing record from the user.
     * @param record The borrowing record to remove.
     */
    public void removeBorrowingRecord(BorrowingRecord record) {
        this.borrowingRecords.remove(record);
    }
}

/**
 * Represents a borrowing record with properties like start date, end date, and a reference to the book and user.
 */
 class BorrowingRecord {
    private LocalDate startDate;
    private LocalDate endDate;
    private Book book;
    private User user;

    /**
     * Constructor for BorrowingRecord.
     * @param startDate The start date of the borrowing.
     * @param endDate The end date of the borrowing.
     * @param book The book borrowed.
     * @param user The user borrowing the book.
     */
public BorrowingRecord() {
    }
    public BorrowingRecord(LocalDate startDate, LocalDate endDate, Book book, User user) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
        this.user = user;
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

/**
 * Represents the library book borrowing system.
 */
 class LibrarySystem {
    private Map<String, Book> books;
    private Map<String, User> users;

    /**
     * Constructor for LibrarySystem.
     */
    public LibrarySystem() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        this.books.put(book.getBarcode(), book);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        this.users.put(user.getId(), user);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param barcode The barcode of the book.
     * @return The number of times the book has been checked out.
     */
    public int countBookCheckouts(String barcode) {
        int count = 0;
        for (User user : users.values()) {
            for (BorrowingRecord record : user.getBorrowingRecords()) {
                if (record.getBook().getBarcode().equals(barcode)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Determines how many unique books a particular user has borrowed during a specified period.
     * @param userId The ID of the user.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed by the user during the period.
     */
    public int countUniqueBooksBorrowed(String userId, LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (BorrowingRecord record : users.get(userId).getBorrowingRecords()) {
            if (record.getStartDate().isAfter(startDate) && record.getEndDate().isBefore(endDate)) {
                uniqueBooks.add(record.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the total number of unique books checked out by a specific user.
     * @param userId The ID of the user.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOut(String userId) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (BorrowingRecord record : users.get(userId).getBorrowingRecords()) {
            uniqueBooks.add(record.getBook());
        }
        return uniqueBooks.size();
    }

    /**
     * Calculates the average page count of the unique books borrowed by a specific user.
     * @param userId The ID of the user.
     * @return The average page count of the unique books.
     */
    public double averagePageCountBorrowed(String userId) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (BorrowingRecord record : users.get(userId).getBorrowingRecords()) {
            uniqueBooks.add(record.getBook());
            totalPages += record.getBook().getPageCount();
        }
        return uniqueBooks.isEmpty() ? 0 : (double) totalPages / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:260: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:260: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:275: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:275: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:288: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 LibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\LS_sample10\src\FJC.java:288: 错误: 找不到符号
        Set<Book> uniqueBooks = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 LibrarySystem
6 个错误
=== END COMPILE LOG ===*/
