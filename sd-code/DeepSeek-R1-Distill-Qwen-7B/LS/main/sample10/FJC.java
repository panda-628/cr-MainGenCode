import java.util.*;

/**
 * Represents a book with its details and checkout records.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private int checkoutCount;
    private List<Loan> loans;

    /**
     * Gets the title of the book.
     */
public Book() {
    }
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
    public int getPages() {
        return pages;
    }

    /**
     * Sets the number of pages in the book.
     */
    public void setPages(int pages) {
        this.pages = pages;
    }

    /**
     * Gets the checkout count of the book.
     */
    public int getCheckoutCount() {
        return checkoutCount;
    }

    /**
     * Sets the checkout count of the book.
     */
    public void setCheckoutCount(int checkoutCount) {
        this.checkoutCount = checkoutCount;
    }

    /**
     * Adds a new loan for this book.
     */
    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * Removes a loan for this book.
     */
    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }
}

/**
 * Represents a user with their details and borrowing history.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private boolean isMember;
    private List<Loan> loans;

    /**
     * Gets the name of the user.
     */
public User() {
    }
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
     * Gets the membership status of the user.
     */
    public boolean isMember() {
        return isMember;
    }

    /**
     * Sets the membership status of the user.
     */
    public void setIsMember(boolean isMember) {
        this.isMember = isMember;
    }

    /**
     * Adds a new loan to the user's list.
     */
    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    /**
     * Removes a loan from the user's list.
     */
    public void removeLoan(Loan loan) {
        this.loans.remove(loan);
    }
}

/**
 * Represents a loan of a book to a user.
 */
 class Loan {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

    /**
     * Gets the book that was borrowed.
     */
public Loan() {
    }
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book that was borrowed.
     */
    public void setBook(Book book) {
        this.book = book;
    }

    /**
     * Gets the user who borrowed the book.
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user who borrowed the book.
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the start date of the loan.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the loan.
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the loan.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the loan.
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Constructs a new loan with the given book, user, start date, and end date.
     */
    public Loan(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}

/**
 * Computes the number of times a specific book has been checked out.
 */
 class ComputationalMethods {
    /**
     * Computes the number of times a specific book has been checked out.
     */
public ComputationalMethods() {
    }
    public static int computeBookCheckouts(Book book) {
        return book.getCheckoutCount();
    }

    /**
     * Computes the number of unique books a specific user has borrowed during a period.
     */
    public static int computeUniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : user.loans) {
            if (loan(startDate >= start && endDate <= end)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    /**
     * Computes the average page count of the unique books borrowed by a specific user during a period.
     */
    public static double computeAveragePageCountBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        int sum = 0;
        for (Loan loan : user.loans) {
            if (loan(startDate >= start && endDate <= end)) {
                uniqueBooks.add(loan.getBook());
                sum += loan.getBook().getPages();
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        return (double) sum / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:287: 错误: loans 在 User 中是 private 访问控制
        for (Loan loan : user.loans) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:288: 错误: 找不到符号
            if (loan(startDate >= start && endDate <= end)) {
                     ^
  符号:   变量 startDate
  位置: 类 ComputationalMethods
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:288: 错误: 找不到符号
            if (loan(startDate >= start && endDate <= end)) {
                                           ^
  符号:   变量 endDate
  位置: 类 ComputationalMethods
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:301: 错误: loans 在 User 中是 private 访问控制
        for (Loan loan : user.loans) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:302: 错误: 找不到符号
            if (loan(startDate >= start && endDate <= end)) {
                     ^
  符号:   变量 startDate
  位置: 类 ComputationalMethods
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample10\src\FJC.java:302: 错误: 找不到符号
            if (loan(startDate >= start && endDate <= end)) {
                                           ^
  符号:   变量 endDate
  位置: 类 ComputationalMethods
6 个错误
=== END COMPILE LOG ===*/
