import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class Member {
    private String first;
    private String surname;
    private Set<String> fullNames;
    private List<BorrowedBook> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String first, String surname) {
        this.first = first;
        this.surname = surname;
        this.fullNames.add(first + " " + surname);
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean isDueToReturnBooks() {
        return fullNames.size() == 0;
    }

    public boolean register(String fullName) {
        if (fullName.isEmpty()) {
            return false;
        }
        String[] parts = fullName.split(" ");
        if (parts.length != 2) {
            return false;
        }
        String first = parts[0];
        String surname = parts[1];
        if (first.isEmpty() || surname.isEmpty() || parts.length != 2) {
            return false;
        }
        for (String full : fullNames) {
            if (fullName.equals(first + " " + surname)) {
                return false;
            }
        }
        return true;
    }

    public boolean borrow(Book book) {
        if (!library.isBookAvailable(book)) {
            return false;
        }
        if (borrowedBooks.size() >= 3) {
            return false;
        }
        BorrowedBook borrowed = new BorrowedBook();
        borrowed.member = this;
        borrowed.title = book.getTitle();
        borrowed.borrowDate = new Date(getToday());
        borrowed.dueDate = new Date(getToday() + 7);
        library.allBooks.remove(book);
        library.allBooks.add(book);
        borrowedBooks.add(borrowed);
        return true;
    }

    public boolean extendDueDate(Member member, BorrowedBook borrowed) {
        if (!member.isBorrowed(borrowed)) {
            return false;
        }
        if (getToday() > borrowed.dueDate) {
            return false;
        }
        borrowed.dueDate = new Date(getToday() + 7);
        return true;
    }

    public boolean returnBook(Member member, BorrowedBook borrowed) {
        if (!member.isBorrowed(borrowed)) {
            return false;
        }
        if (getToday() > borrowed.dueDate) {
            return false;
        }
        member.borrowedBooks.remove(borrowed);
        library.allBooks.add(borrowed.book);
        return true;
    }

    public List<BorrowedBook> listBorrowedBooks() {
        return borrowedBooks;
    }
}

 class BorrowedBook {
    private Member member;
    private String title;
    private Date borrowDate;
    private Date dueDate;

public BorrowedBook() {
    }
    public BorrowedBook(Member member, String title, Date borrowDate, Date dueDate) {
        this.member = member;
        this.title = title;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public String getTitle() {
        return title;
    }

    public String getBorrowDate() {
        return borrowDate.toString();
    }

    public String getDueDate() {
        return dueDate.toString();
    }

    public String getDueDateAsDateString() {
        return dueDate.format("yyyy-MM-dd");
    }
}

 class Book {
    private String title;
    private String author;
    private String publicationDate;
    private String volumeNumber;

public Book() {
    }
    public Book(String title, String author, String publicationDate, String volumeNumber) {
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.volumeNumber = volumeNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getVolumeNumber() {
        return volumeNumber;
    }

    public String getReturnDate() {
        return null; // Not relevant for this problem
    }
}

 class Library {
    private final Set<Book> allBooks;

public Library() {
    }
    public Library(Set<Book> allBooks) {
        this.allBooks = allBooks;
    }

    public boolean isBookAvailable(Book book) {
        return allBooks.contains(book);
    }

    public boolean borrow(Book book, Member member) {
        if (!isBookAvailable(book)) {
            return false;
        }
        if (member.borrowedBooks.size() >= 3) {
            return false;
        }
        BorrowedBook borrowed = new BorrowedBook();
        borrowed.member = member;
        borrowed.title = book.getTitle();
        borrowed.borrowDate = new Date(getToday());
        borrowed.dueDate = new Date(getToday() + 7);
        allBooks.remove(book);
        allBooks.add(book);
        member.borrowedBooks.add(borrowed);
        return true;
    }

    public boolean extendDueDate(Member member, BorrowedBook borrowed) {
        if (!member.isBorrowed(borrowed)) {
            return false;
        }
        if (getToday() > borrowed.dueDate) {
            return false;
        }
        borrowed.dueDate = new Date(getToday() + 7);
        return true;
    }

    public boolean returnBook(Member member, BorrowedBook borrowed) {
        if (!member.isBorrowed(borrowed)) {
            return false;
        }
        if (getToday() > borrowed.dueDate) {
            return false;
        }
        member.borrowedBooks.remove(borrowed);
        allBooks.add(borrowed.book);
        return true;
    }

    public List<BorrowedBook> listBorrowedBooks(Member member) {
        return member.borrowedBooks;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:37:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:47: 错误: 找不到符号
        if (!library.isBookAvailable(book)) {
             ^
  符号:   变量 library
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:53: 错误: 无法将类 BorrowedBook中的构造器 BorrowedBook应用到给定类型;
        BorrowedBook borrowed = new BorrowedBook();
                                ^
  需要: Member,String,Date,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:54: 错误: member 在 BorrowedBook 中是 private 访问控制
        borrowed.member = this;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:55: 错误: title 在 BorrowedBook 中是 private 访问控制
        borrowed.title = book.getTitle();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:56: 错误: borrowDate 在 BorrowedBook 中是 private 访问控制
        borrowed.borrowDate = new Date(getToday());
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:56: 错误: 找不到符号
        borrowed.borrowDate = new Date(getToday());
                                       ^
  符号:   方法 getToday()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:57: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        borrowed.dueDate = new Date(getToday() + 7);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:57: 错误: 找不到符号
        borrowed.dueDate = new Date(getToday() + 7);
                                    ^
  符号:   方法 getToday()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:58: 错误: 程序包library不存在
        library.allBooks.remove(book);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:59: 错误: 程序包library不存在
        library.allBooks.add(book);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:65: 错误: 找不到符号
        if (!member.isBorrowed(borrowed)) {
                   ^
  符号:   方法 isBorrowed(BorrowedBook)
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:68: 错误: 找不到符号
        if (getToday() > borrowed.dueDate) {
            ^
  符号:   方法 getToday()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:68: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        if (getToday() > borrowed.dueDate) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:71: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        borrowed.dueDate = new Date(getToday() + 7);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:71: 错误: 找不到符号
        borrowed.dueDate = new Date(getToday() + 7);
                                    ^
  符号:   方法 getToday()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:76: 错误: 找不到符号
        if (!member.isBorrowed(borrowed)) {
                   ^
  符号:   方法 isBorrowed(BorrowedBook)
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:79: 错误: 找不到符号
        if (getToday() > borrowed.dueDate) {
            ^
  符号:   方法 getToday()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:79: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        if (getToday() > borrowed.dueDate) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:83: 错误: 找不到符号
        library.allBooks.add(borrowed.book);
                                     ^
  符号:   变量 book
  位置: 类型为BorrowedBook的变量 borrowed
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:83: 错误: 程序包library不存在
        library.allBooks.add(borrowed.book);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:122: 错误: 找不到符号
        return dueDate.format("yyyy-MM-dd");
                      ^
  符号:   方法 format(String)
  位置: 类型为Date的变量 dueDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:171: 错误: borrowedBooks 在 Member 中是 private 访问控制
        if (member.borrowedBooks.size() >= 3) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:174: 错误: 无法将类 BorrowedBook中的构造器 BorrowedBook应用到给定类型;
        BorrowedBook borrowed = new BorrowedBook();
                                ^
  需要: Member,String,Date,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:175: 错误: member 在 BorrowedBook 中是 private 访问控制
        borrowed.member = member;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:176: 错误: title 在 BorrowedBook 中是 private 访问控制
        borrowed.title = book.getTitle();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:177: 错误: borrowDate 在 BorrowedBook 中是 private 访问控制
        borrowed.borrowDate = new Date(getToday());
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:177: 错误: 找不到符号
        borrowed.borrowDate = new Date(getToday());
                                       ^
  符号:   方法 getToday()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:178: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        borrowed.dueDate = new Date(getToday() + 7);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:178: 错误: 找不到符号
        borrowed.dueDate = new Date(getToday() + 7);
                                    ^
  符号:   方法 getToday()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:181: 错误: borrowedBooks 在 Member 中是 private 访问控制
        member.borrowedBooks.add(borrowed);
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:186: 错误: 找不到符号
        if (!member.isBorrowed(borrowed)) {
                   ^
  符号:   方法 isBorrowed(BorrowedBook)
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:189: 错误: 找不到符号
        if (getToday() > borrowed.dueDate) {
            ^
  符号:   方法 getToday()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:189: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        if (getToday() > borrowed.dueDate) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:192: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        borrowed.dueDate = new Date(getToday() + 7);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:192: 错误: 找不到符号
        borrowed.dueDate = new Date(getToday() + 7);
                                    ^
  符号:   方法 getToday()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:197: 错误: 找不到符号
        if (!member.isBorrowed(borrowed)) {
                   ^
  符号:   方法 isBorrowed(BorrowedBook)
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:200: 错误: 找不到符号
        if (getToday() > borrowed.dueDate) {
            ^
  符号:   方法 getToday()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:200: 错误: dueDate 在 BorrowedBook 中是 private 访问控制
        if (getToday() > borrowed.dueDate) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:203: 错误: borrowedBooks 在 Member 中是 private 访问控制
        member.borrowedBooks.remove(borrowed);
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:204: 错误: 找不到符号
        allBooks.add(borrowed.book);
                             ^
  符号:   变量 book
  位置: 类型为BorrowedBook的变量 borrowed
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:209: 错误: borrowedBooks 在 Member 中是 private 访问控制
        return member.borrowedBooks;
                     ^
41 个错误
=== END COMPILE LOG ===*/
