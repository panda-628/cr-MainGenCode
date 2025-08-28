import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;
    private int timesCheckedOut;

    // Getters and setters
    // ...

    /**
     * Get the number of times the book has been checked out.
     * @return The number of times the book has been checked out.
     */
public Book() {
    }
    public int getTimesCheckedOut() {
        return timesCheckedOut;
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private int ID;

    // Getters and setters
    // ...

    /**
     * Get the name of the user.
     * @return The name of the user.
     */
public User() {
    }
    public String getName() {
        return name;
    }
}

class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

    // Getters and setters
    // ...
public Loan() {
    }
}

class Library {
    private Map<Book, Integer> bookCheckoutCount = new HashMap<>();
    private Map<User, Map<Book, Date>> userBorrowedBooks = new HashMap<>();

    /**
     * Count the number of times a specific book has been checked out.
     * @param book The book to count checkouts for.
     * @return The number of times the book has been checked out.
     */
public Library() {
    }
    public int countCheckouts(Book book) {
        return book.getTimesCheckedOut();
    }

    /**
     * Determine how many unique books a particular user has borrowed during a specified period.
     * @param user The user to check for.
     * @param startDate The start date of the specified period.
     * @param endDate The end date of the specified period.
     * @return The number of unique books borrowed by the user during the specified period.
     */
    public int uniqueBooksBorrowed(User user, Date startDate, Date endDate) {
        Map<Book, Date> borrowedBooks = userBorrowedBooks.get(user);
        // Logic to count unique books within the specified period
        // ...
        return uniqueBooksCount;
    }

    /**
     * Calculate the total number of unique books checked out by a specific user.
     * @param user The user to calculate for.
     * @return The total number of unique books checked out by the user.
     */
    public int totalUniqueBooksCheckedOut(User user) {
        Map<Book, Date> borrowedBooks = userBorrowedBooks.get(user);
        // Logic to count total unique books checked out by the user
        // ...
        return totalUniqueBooks;
    }

    /**
     * Calculate the average page count of the unique books borrowed by a specific user.
     * @param user The user to calculate for.
     * @return The average page count of the unique books borrowed by the user.
     */
    public int averagePageCountOfUniqueBooks(User user) {
        Map<Book, Date> borrowedBooks = userBorrowedBooks.get(user);
        // Logic to calculate average page count of unique books borrowed by the user
        // ...
        return averagePageCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample6\src\FJC.java:76: 错误: 找不到符号
        return uniqueBooksCount;
               ^
  符号:   变量 uniqueBooksCount
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample6\src\FJC.java:88: 错误: 找不到符号
        return totalUniqueBooks;
               ^
  符号:   变量 totalUniqueBooks
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\LS_sample6\src\FJC.java:100: 错误: 找不到符号
        return averagePageCount;
               ^
  符号:   变量 averagePageCount
  位置: 类 Library
3 个错误
=== END COMPILE LOG ===*/
