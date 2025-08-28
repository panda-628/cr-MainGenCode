import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a Book in the library.
 */
 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private int timesCheckedOut;

    // Getters and setters for all fields

    /**
     * Get the number of times the book has been checked out.
     * @return The number of times the book has been checked out.
     */
public Book() {
    }
    public int getTimesCheckedOut() {
        return timesCheckedOut;
    }

    /**
     * Increase the number of times the book has been checked out by 1.
     */
    public void incrementTimesCheckedOut() {
        this.timesCheckedOut++;
    }
}

/**
 * Represents a User in the library.
 */
 class User {
    private String name;
    private String email;
    private String address;
    private String id;

    // Getters and setters for all fields
public User() {
    }
}

/**
 * Represents a Loan of a book by a user.
 */
 class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

    // Getters and setters for all fields
public Loan() {
    }
}

/**
 * Represents the automated library book borrowing system.
 */
 class LibrarySystem {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    // Getters and setters for all fields

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count the checkouts for.
     * @return The number of times the book has been checked out.
     */
public LibrarySystem() {
    }
    public int countCheckoutsForBook(Book book) {
        return book.getTimesCheckedOut();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check for.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int countUniqueBooksBorrowed(User user, Date startDate, Date endDate) {
        Map<String, Book> uniqueBooksBorrowed = new HashMap<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
            }
        }
        return uniqueBooksBorrowed.size();
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to calculate for.
     * @return The total number of unique books checked out by the user.
     */
    public int calculateTotalUniqueBooksCheckedOut(User user) {
        Map<String, Book> uniqueBooksCheckedOut = new HashMap<>();
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooksCheckedOut.put(loan.getBook().getIsbn(), loan.getBook());
            }
        }
        return uniqueBooksCheckedOut.size();
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to calculate for.
     * @return The average page count of the unique books borrowed by the user.
     */
    public int calculateAveragePageCountOfUniqueBooks(User user) {
        Map<String, Book> uniqueBooksBorrowed = new HashMap<>();
        int totalPageCount = 0;
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
                totalPageCount += loan.getBook().getNumberOfPages();
            }
        }
        return totalPageCount / uniqueBooksBorrowed.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:88: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:88: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                                                   ^
  符号:   方法 getStartDate()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:88: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                                                                                           ^
  符号:   方法 getEndDate()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:89: 错误: 找不到符号
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
                                            ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:89: 错误: 找不到符号
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
                                                                      ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:103: 错误: 找不到符号
            if (loan.getUser().equals(user)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:104: 错误: 找不到符号
                uniqueBooksCheckedOut.put(loan.getBook().getIsbn(), loan.getBook());
                                              ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:104: 错误: 找不到符号
                uniqueBooksCheckedOut.put(loan.getBook().getIsbn(), loan.getBook());
                                                                        ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:119: 错误: 找不到符号
            if (loan.getUser().equals(user)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:120: 错误: 找不到符号
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
                                            ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:120: 错误: 找不到符号
                uniqueBooksBorrowed.put(loan.getBook().getIsbn(), loan.getBook());
                                                                      ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample4\src\FJC.java:121: 错误: 找不到符号
                totalPageCount += loan.getBook().getNumberOfPages();
                                      ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
12 个错误
=== END COMPILE LOG ===*/
