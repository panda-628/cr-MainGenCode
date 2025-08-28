import java.util.*;

 class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int checkoutCount;

    // Getter and setter methods for all properties

    /**
     * Increase the checkout count of the book by 1.
     * @param
     * @logic Increase the checkout count of the book by 1.
     * @return Message indicating successful update.
     */
public Book() {
    }
    public String increaseCheckoutCount() {
        this.checkoutCount++;
        return "Checkout count updated successfully";
    }
}

 class User {
    private String name;
    private String email;
    private String address;
    private String ID;

    // Getter and setter methods for all properties
public User() {
    }
}

 class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

    // Getter and setter methods for all properties
public Loan() {
    }
}

 class Library {
    private List<Book> books;
    private List<User> users;
    private List<Loan> loans;

    // Getter and setter methods for all properties

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to be checked.
     * @logic Iterate through the loans and count the occurrences of the specified book.
     * @return The number of times the book has been checked out.
     */
public Library() {
    }
    public int countCheckoutTimes(Book book) {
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
     * @param user The user for whom the unique books are to be calculated.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @logic Iterate through the loans within the specified period and count the unique books borrowed by the user.
     * @return The number of unique books borrowed by the user during the specified period.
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
     * @param user The user for whom the unique books are to be calculated.
     * @logic Iterate through the loans and count the unique books borrowed by the user.
     * @return The total number of unique books checked out by the user.
     */
    public int calculateTotalUniqueBooks(User user) {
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
     * @param user The user for whom the average page count is to be calculated.
     * @logic Iterate through the loans, calculate the total page count of unique books, and then find the average.
     * @return The average page count of the unique books borrowed by the user.
     */
    public int calculateAveragePageCount(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPageCount = 0;
        for (Loan loan : loans) {
            if (loan.getUser().equals(user)) {
                uniqueBooks.add(loan.getBook());
                totalPageCount += loan.getBook().getNumberOfPages();
            }
        }
        return totalPageCount / uniqueBooks.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:58: 错误: 找不到符号
            if (loan.getBook().equals(book)) {
                    ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:76: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:76: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                                                   ^
  符号:   方法 getStartDate()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:76: 错误: 找不到符号
            if (loan.getUser().equals(user) && loan.getStartDate().after(startDate) && loan.getEndDate().before(endDate)) {
                                                                                           ^
  符号:   方法 getEndDate()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:77: 错误: 找不到符号
                uniqueBooks.add(loan.getBook());
                                    ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:92: 错误: 找不到符号
            if (loan.getUser().equals(user)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:93: 错误: 找不到符号
                uniqueBooks.add(loan.getBook());
                                    ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:109: 错误: 找不到符号
            if (loan.getUser().equals(user)) {
                    ^
  符号:   方法 getUser()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:110: 错误: 找不到符号
                uniqueBooks.add(loan.getBook());
                                    ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample2\src\FJC.java:111: 错误: 找不到符号
                totalPageCount += loan.getBook().getNumberOfPages();
                                      ^
  符号:   方法 getBook()
  位置: 类型为Loan的变量 loan
10 个错误
=== END COMPILE LOG ===*/
