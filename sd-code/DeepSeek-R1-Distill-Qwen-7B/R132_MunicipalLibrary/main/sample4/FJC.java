package librarymanagement;

import java.util.ArrayList;
import java.util.List;

 class Member {
    private String name;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String name) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty() || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be null, empty, or whitespace-only.");
        }
    }

    public boolean isMember(String fullName) {
        return this.name.equals(fullName);
    }

    public void register(Member newMember) {
        if (newMember.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be null, empty, or whitespace-only.");
        }

        for (Member existingMember : getMembers()) {
            if (newMember.getName().equals(existingMember.getName())) {
                return false;
            }
        }

        return true;
    }

    public boolean borrow(String bookTitle) {
        for (Book book : getBorrowedBooks()) {
            if (book.getTitle().equals(bookTitle)) {
                return false;
            }
        }

        if (!isBookValid(bookTitle)) {
            return false;
        }

        if (getBorrowedBooks().size() >= 3) {
            return false;
        }

        addBook(bookTitle);
        return true;
    }

    public void extendDueDate(String bookTitle, String newDueDate) {
        if (!isValidDueDate(newDueDate)) {
            return;
        }

        Book book = getBorrowedBooks().stream()
                .filter(b -> b.getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);

        if (book != null && isTodayBeforeOrOnDueDate()) {
            setDueDate(book, newDueDate);
        }
    }

    public boolean returnBook(String bookTitle) {
        Book book = getBorrowedBooks().stream()
                .filter(b -> b.getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);

        if (book == null) {
            return false;
        }

        if (!isTodayAfterDueDate(book)) {
            return false;
        }

        removeBook(book);
        return true;
    }

    public List<String> getBorrowedTitles() {
        return getBorrowedBooks().stream()
                .map(String::toString)
                .collect(Collectors.toList());
    }

    private List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    private List<Member> getMembers() {
        return Arrays.asListMembers();
    }
}

 class Document {
    private String title;
    private String type;
    private String author;
    private String recipient;

public Document() {
    }
    public Document(String title, String type, String author, String recipient) {
        this.title = title;
        this.type = type;
        this.author = author;
        this.recipient = recipient;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

 class Book extends Document {
    private String borrowDate;
    private String dueDate;

public Book() {
        this.dueDate = null;
    }
    public Book(String title, String author, String borrowDate) {
        super(title, "book", author, null);
        this.borrowDate = borrowDate;
        this.dueDate = null;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isBorrowed() {
        return this.borrowedBooks.contains(this);
    }

    public void addBorrowed() {
        borrowedBooks.add(this);
    }

    public void removeBorrowed() {
        borrowedBooks.remove(this);
    }

    public int getBorrowedCount() {
        return borrowedBooks.size();
    }
}

 class BookManager {
    private List<Member> members = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

public BookManager() {
    }
    public void addMember(Member member) {
        members.add(member);
    }

    public void removeMember(Member member) {
        members.remove(member);
    }

    public void registerMember(Member newMember) {
        if (!newMember.register()) {
            throw new IllegalArgumentException("Member registration failed.");
        }
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void extendDueDate(String bookTitle, String newDueDate) {
        for (Book book : books) {
            if (book.getTitle().equals(bookTitle)) {
                if (isValidDueDate(newDueDate) && isTodayBeforeOrOnDueDate(book)) {
                    setDueDate(book, newDueDate);
                }
                return;
            }
        }
    }

    public void returnBook(String bookTitle) {
        for (Book book : books) {
            if (book.getTitle().equals(bookTitle)) {
                if (isTodayAfterDueDate(book) && !isBorrowedOverLimit(book)) {
                    removeBook(book);
                    return;
                }
            }
        }
    }

    public List<String> getBorrowedTitles() {
        List<String> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getBorrowedCount() > 0) {
                result.add(book.getTitle());
            }
        }
        return result;
    }

    private boolean isBorrowedOverLimit(Book book) {
        return book.getBorrowedCount() >= 3;
    }

    private boolean isTodayBeforeOrOnDueDate(Book book) {
        return isTodayOnOrAfter(book.getDueDate());
    }

    private boolean isTodayAfterDueDate(Book book) {
        return isTodayOnOrAfter(book.getDueDate());
    }

    private boolean isTodayOnOrAfter(String dueDate) {
        try {
            String today = new java.util.Date().format("yyyy-MM-dd");
            java.util.Date date;
            java.util.Date.parse(dueDate, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
            date = java.util.Date.parse(today, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
            return date.ordinal() >= java.util.Date.ordinal(date);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidDueDate(String dueDate) {
        try {
            java.util.Date date;
            java.util.Date.parse(dueDate, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:36: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:40: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:50: 错误: 找不到符号
        if (!isBookValid(bookTitle)) {
             ^
  符号:   方法 isBookValid(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:58: 错误: 找不到符号
        addBook(bookTitle);
        ^
  符号:   方法 addBook(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:63: 错误: 找不到符号
        if (!isValidDueDate(newDueDate)) {
             ^
  符号:   方法 isValidDueDate(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:72: 错误: 找不到符号
        if (book != null && isTodayBeforeOrOnDueDate()) {
                            ^
  符号:   方法 isTodayBeforeOrOnDueDate()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:73: 错误: 找不到符号
            setDueDate(book, newDueDate);
            ^
  符号:   方法 setDueDate(Book,String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:87: 错误: 找不到符号
        if (!isTodayAfterDueDate(book)) {
             ^
  符号:   方法 isTodayAfterDueDate(Book)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:91: 错误: 找不到符号
        removeBook(book);
        ^
  符号:   方法 removeBook(Book)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:97: 错误: 不兼容的类型: 方法引用无效
                .map(String::toString)
                     ^
    无法将 类 String中的 方法 toString应用到给定类型
      需要: 没有参数
      找到:    Book
      原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:98: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:106: 错误: 找不到符号
        return Arrays.asListMembers();
               ^
  符号:   变量 Arrays
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:183: 错误: 找不到符号
        return this.borrowedBooks.contains(this);
                   ^
  符号: 变量 borrowedBooks
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:187: 错误: 找不到符号
        borrowedBooks.add(this);
        ^
  符号:   变量 borrowedBooks
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:191: 错误: 找不到符号
        borrowedBooks.remove(this);
        ^
  符号:   变量 borrowedBooks
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:195: 错误: 找不到符号
        return borrowedBooks.size();
               ^
  符号:   变量 borrowedBooks
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:212: 错误: 无法将类 Member中的方法 register应用到给定类型;
        if (!newMember.register()) {
                      ^
  需要: Member
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:229: 错误: 找不到符号
                    setDueDate(book, newDueDate);
                    ^
  符号:   方法 setDueDate(Book,String)
  位置: 类 BookManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:271: 错误: 找不到符号
            String today = new java.util.Date().format("yyyy-MM-dd");
                                               ^
  符号:   方法 format(String)
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:273: 错误: 找不到符号
            java.util.Date.parse(dueDate, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
                                                        ^
  符号:   变量 COMPARISON_MODEinterpretablejava
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:274: 错误: 找不到符号
            date = java.util.Date.parse(today, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
                                                             ^
  符号:   变量 COMPARISON_MODEinterpretablejava
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:275: 错误: 找不到符号
            return date.ordinal() >= java.util.Date.ordinal(date);
                       ^
  符号:   方法 ordinal()
  位置: 类型为Date的变量 date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:275: 错误: 找不到符号
            return date.ordinal() >= java.util.Date.ordinal(date);
                                                   ^
  符号:   方法 ordinal(Date)
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample4\src\FJC.java:284: 错误: 找不到符号
            java.util.Date.parse(dueDate, java.util.Date.COMPARISON_MODEinterpretablejava.util.Date.LooseTimeZone);
                                                        ^
  符号:   变量 COMPARISON_MODEinterpretablejava
  位置: 类 Date
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
24 个错误
=== END COMPILE LOG ===*/
