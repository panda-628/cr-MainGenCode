import java.util.*;

 class User {
    private Map<Book, Integer> borrowCount;
    private Map<Book, Integer> totalPageSum;
    private Set<Book> allBorrows;
    private List<Borrowing> borrowings;

    public User() {
        borrowCount = new HashMap<>();
        totalPageSum = new HashMap<>();
        allBorrows = new HashSet<>();
        borrowings = new ArrayList<>();
    }

    public void borrow(Book book, Date startDate, Date endDate) {
        if (!borrowCount.containsKey(book)) {
            borrowCount.put(book, 1);
            totalPageSum.put(book, book.getTotalPages());
        } else {
            borrowCount.put(book, borrowCount.get(book) + 1);
        }
        borrowings.add(new Borrowing(user, book, startDate, endDate));
        if (!allBorrows.contains(book)) {
            allBorrows.add(book);
        }
    }

    public Map<Book, Integer> getBorrowCount() {
        return borrowCount;
    }

    public Map<Book, Integer> getPageSum() {
        return totalPageSum;
    }

    public Set<Book> getAllBorrows() {
        return allBorrows;
    }

    public int countUniqueBooksDuringPeriod(Date periodStart, Date periodEnd) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Borrowing borrow : borrowings) {
            if (borrow.getStartDate() >= periodStart && borrow.getEndDate() <= periodEnd) {
                uniqueBooks.add(borrow.getBook());
            }
        }
        return uniqueBooks.size();
    }

    public int getTotalUniqueBooks() {
        return allBorrows.size();
    }

    public double averagePageCount() {
        int totalPages = 0;
        for (Map.Entry<Book, Integer> entry : totalPageSum.entrySet()) {
            totalPages += entry.getValue();
        }
        if (allBorrows.isEmpty()) {
            return 0.0;
        }
        return (double) totalPages / allBorrows.size();
    }
}

 class Borrowing {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

public Borrowing() {
    }
    public Borrowing(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int totalPages;

public Book() {
    }
    public Book(String title, String barcode, String isbn, int totalPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.totalPages = totalPages;
    }

    public String getTitle() {
        return title;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getISBN() {
        return isbn;
    }

    public int getTotalPages() {
        return totalPages;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample6\src\FJC.java:23: 错误: 找不到符号
        borrowings.add(new Borrowing(user, book, startDate, endDate));
                                     ^
  符号:   变量 user
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample6\src\FJC.java:44: 错误: 二元运算符 '>=' 的操作数类型错误
            if (borrow.getStartDate() >= periodStart && borrow.getEndDate() <= periodEnd) {
                                      ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample6\src\FJC.java:44: 错误: 二元运算符 '<=' 的操作数类型错误
            if (borrow.getStartDate() >= periodStart && borrow.getEndDate() <= periodEnd) {
                                                                            ^
  第一个类型:  Date
  第二个类型: Date
3 个错误
=== END COMPILE LOG ===*/
