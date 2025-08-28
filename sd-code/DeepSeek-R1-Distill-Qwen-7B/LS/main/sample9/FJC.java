import java.util.AbstractClass;
import java.util.HashSet;
import java.util.Set;

public abstract class User {
    private String name;
    private String email;
    private String address;
    private int id;
    private boolean isMember;

public User() {
    }
    public User(String name, String email, String address, int id, boolean isMember) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.isMember = isMember;
    }

    public abstract void borrowBook(Book book, String startDate, String endDate);
    public abstract void returnBook(Book book);

    public Set<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public int getBorrowedBooksCount() {
        return borrowedBooks.size();
    }

    public double getAveragePageCount() {
        int sum = 0;
        int count = borrowedBooks.size();
        if (count == 0) {
            return 0.0;
        }
        for (Book book : borrowedBooks) {
            sum += book.pages;
        }
        return (double) sum / count;
    }
}

 class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, int id) {
        super(name, email, address, id, true);
    }

    public void borrowBook(Book book, String startDate, String endDate) {
        super.borrowBook(book, startDate, endDate);
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
}

 class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, int id) {
        super(name, email, address, id, false);
    }

    public void borrowBook(Book book, String startDate, String endDate) {
        super.borrowBook(book, startDate, endDate);
    }

    public void returnBook(Book book) {
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private int checkoutCount;
    private Set<User> borrowedBy;

public Book() {
        this.checkoutCount = 0;
        this.borrowedBy = new HashSet<>();
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.checkoutCount = 0;
        this.borrowedBy = new HashSet<>();
    }

    public void addCheckout(User user) {
        if (!borrowedBy.contains(user)) {
            borrowedBy.add(user);
            checkoutCount++;
        }
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public Set<User> getBorrowedBy() {
        return borrowedBy;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:5: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:1: 错误: 找不到符号
import java.util.AbstractClass;
                ^
  符号:   类 AbstractClass
  位置: 程序包 java.util
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:24: 错误: 找不到符号
        return borrowedBooks;
               ^
  符号:   变量 borrowedBooks
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:28: 错误: 找不到符号
        return borrowedBooks.size();
               ^
  符号:   变量 borrowedBooks
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:33: 错误: 找不到符号
        int count = borrowedBooks.size();
                    ^
  符号:   变量 borrowedBooks
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:37: 错误: 找不到符号
public User() {
        }
        for (Book book : borrowedBooks) {
                         ^
  符号:   变量 borrowedBooks
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:38: 错误: pages 在 Book 中是 private 访问控制
            sum += book.pages;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:50: 错误: 无法直接访问User中的抽象方法 borrowBook(Book,String,String)
        super.borrowBook(book, startDate, endDate);
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:51: 错误: 找不到符号
        borrowedBooks.add(book);
        ^
  符号:   变量 borrowedBooks
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:55: 错误: 找不到符号
        borrowedBooks.remove(book);
        ^
  符号:   变量 borrowedBooks
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample9\src\FJC.java:65: 错误: 无法直接访问User中的抽象方法 borrowBook(Book,String,String)
        super.borrowBook(book, startDate, endDate);
             ^
11 个错误
=== END COMPILE LOG ===*/
