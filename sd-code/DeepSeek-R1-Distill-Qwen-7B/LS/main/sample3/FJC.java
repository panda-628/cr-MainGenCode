import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class User {
    private final int id;
    private final String name;
    private final String email;
    private final String address;
    private final boolean member;
    private final String memberID;
    private List<BorrowedBook> allBorrows = new ArrayList<>();
    private Set<Book> uniqueBooksBorrowed = new HashSet<>();

public User() {
    }
    public User(int id, String name, String email, String address, boolean member, String memberID) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.member = member;
        this.memberID = memberID;
    }

    public void setActiveId(int id) {
        this.id = id;
    }

    public void setUserId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setizedName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMember(boolean member) {
        this.member = member;
    }

    public void setIsMember(boolean member) {
        this.member = member;
    }

    public void setMemberId(String memberID) {
        this.memberID = memberID;
    }

    public void setMemberId(String memberID) {
        this.memberID = memberID;
    }

    public int getUserId() {
        return id;
    }

    public void addBorrow(BorrowedBook bookBorrow) {
        allBorrows.add(bookBorrow);
        if (!uniqueBooksBorrowed.contains(bookBorrow.book)) {
            uniqueBooksBorrowed.add(bookBorrow.book);
        }
        bookBorrow.addBorrowToUser();
    }

    public void removeBorrow(BorrowedBook bookBorrow) {
        allBorrows.remove(bookBorrow);
        if (uniqueBooksBorrowed.contains(bookBorrow.book)) {
            uniqueBooksBorrowed.remove(bookBorrow.book);
        }
        bookBorrow.removeBorrowFromUser();
    }

    public int countUniqueBooks() {
        return uniqueBooksBorrowed.size();
    }

    public int countBorrows(Book book) {
        return book.getBorrowCount();
    }

    public int countUniqueBooksDuringPeriod(Date startDate, Date endDate) {
        Set<Book> activeBooks = new HashSet<>();
        for (BorrowedBook bookBorrow : allBorrows) {
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                if (endDate < bookBorrow.startDate) {
                    continue;
                }
                if (startDate <= bookBorrow.endDate) {
                    activeBooks.add(bookBorrow.book);
                }
            }
        }
        return activeBooks.size();
    }

    public double averagePageCountDuringPeriod(Date startDate, Date endDate) {
        Set<Book> activeBooks = new HashSet<>();
        int totalPages = 0;
        for (BorrowedBook bookBorrow : allBorrows) {
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                if (startDate <= bookBorrow.endDate) {
                    activeBooks.add(bookBorrow.book);
                    totalPages += bookBorrow.book.pages;
                }
            }
        }
        if (activeBooks.isEmpty()) {
            return 0.0;
        }
        return (double) totalPages / activeBooks.size();
    }
}

 class Book {
    private final String title;
    private final String barcode;
    private final String isbn;
    private final int pages;
    private int borrowCount;

public Book() {
        this.borrowCount = 0;
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.borrowCount = 0;
    }

    public void incrementBorrowCount() {
        borrowCount++;
    }

    public int getBorrowCount() {
        return borrowCount;
    }
}

 class BorrowedBook {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

public BorrowedBook() {
    }
    public BorrowedBook(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void addBorrowToUser() {
        user.addBorrow(this);
        book.incrementBorrowCount();
    }

    public void removeBorrowFromUser() {
        user.removeBorrow(this);
        book.decrementBorrowCount();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:15:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:44: 错误: 已在类 User中定义了方法 setEmail(String)
    public void setEmail(String email) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:52: 错误: 已在类 User中定义了方法 setAddress(String)
    public void setAddress(String address) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:68: 错误: 已在类 User中定义了方法 setMemberId(String)
    public void setMemberId(String memberID) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:100: 错误: 找不到符号
    public int countUniqueBooksDuringPeriod(Date startDate, Date endDate) {
                                            ^
  符号:   类 Date
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:100: 错误: 找不到符号
    public int countUniqueBooksDuringPeriod(Date startDate, Date endDate) {
                                                            ^
  符号:   类 Date
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:115: 错误: 找不到符号
    public double averagePageCountDuringPeriod(Date startDate, Date endDate) {
                                               ^
  符号:   类 Date
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:115: 错误: 找不到符号
    public double averagePageCountDuringPeriod(Date startDate, Date endDate) {
                                                               ^
  符号:   类 Date
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:160: 错误: 找不到符号
    private Date startDate;
            ^
  符号:   类 Date
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:161: 错误: 找不到符号
    private Date endDate;
            ^
  符号:   类 Date
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:163: 错误: 找不到符号
    public BorrowedBook(User user, Book book, Date startDate, Date endDate) {
                                              ^
  符号:   类 Date
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:163: 错误: 找不到符号
    public BorrowedBook(User user, Book book, Date startDate, Date endDate) {
                                                              ^
  符号:   类 Date
  位置: 类 BorrowedBook
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:13: 错误: 找不到符号
    private Set<Book> uniqueBooksBorrowed = new HashSet<>();
                                                ^
  符号:   类 HashSet
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:25: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:29: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:33: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:37: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:41: 错误: 无法为 final 变量 email 分配值
        this.email = email;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:45: 错误: 无法为 final 变量 email 分配值
        this.email = email;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:49: 错误: 无法为 final 变量 address 分配值
        this.address = address;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:53: 错误: 无法为 final 变量 address 分配值
        this.address = address;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:57: 错误: 无法为 final 变量 member 分配值
        this.member = member;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:61: 错误: 无法为 final 变量 member 分配值
        this.member = member;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:65: 错误: 无法为 final 变量 memberID 分配值
        this.memberID = memberID;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:69: 错误: 无法为 final 变量 memberID 分配值
        this.memberID = memberID;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:78: 错误: book 在 BorrowedBook 中是 private 访问控制
        if (!uniqueBooksBorrowed.contains(bookBorrow.book)) {
                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:79: 错误: book 在 BorrowedBook 中是 private 访问控制
            uniqueBooksBorrowed.add(bookBorrow.book);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:86: 错误: book 在 BorrowedBook 中是 private 访问控制
        if (uniqueBooksBorrowed.contains(bookBorrow.book)) {
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:87: 错误: book 在 BorrowedBook 中是 private 访问控制
            uniqueBooksBorrowed.remove(bookBorrow.book);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:101: 错误: 找不到符号
        Set<Book> activeBooks = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:103: 错误: startDate 在 BorrowedBook 中是 private 访问控制
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:103: 错误: endDate 在 BorrowedBook 中是 private 访问控制
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:104: 错误: startDate 在 BorrowedBook 中是 private 访问控制
                if (endDate < bookBorrow.startDate) {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:107: 错误: endDate 在 BorrowedBook 中是 private 访问控制
                if (startDate <= bookBorrow.endDate) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:108: 错误: book 在 BorrowedBook 中是 private 访问控制
                    activeBooks.add(bookBorrow.book);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:116: 错误: 找不到符号
        Set<Book> activeBooks = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:119: 错误: startDate 在 BorrowedBook 中是 private 访问控制
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:119: 错误: endDate 在 BorrowedBook 中是 private 访问控制
            if (bookBorrow.startDate != null && bookBorrow.endDate != null) {
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:120: 错误: endDate 在 BorrowedBook 中是 private 访问控制
                if (startDate <= bookBorrow.endDate) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:121: 错误: book 在 BorrowedBook 中是 private 访问控制
                    activeBooks.add(bookBorrow.book);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:122: 错误: book 在 BorrowedBook 中是 private 访问控制
                    totalPages += bookBorrow.book.pages;
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:122: 错误: pages 在 Book 中是 private 访问控制
                    totalPages += bookBorrow.book.pages;
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample3\src\FJC.java:177: 错误: 找不到符号
        book.decrementBorrowCount();
            ^
  符号:   方法 decrementBorrowCount()
  位置: 类型为Book的变量 book
42 个错误
=== END COMPILE LOG ===*/
