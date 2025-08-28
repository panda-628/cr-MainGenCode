package library;

import java.util.Date;
import java.util.List;
import java.util.Set;

 class Library {
    private final Set<Member> members;
    private final Set<Document> documents;

    public Library() {
        this.members = new java.util.TreeSet<>();
        this.documents = new java.util.TreeSet<>();
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }

    public List<BorrowRecord> getBorrowedBookTitles() {
        return members.stream()
                .filter(member -> member.getBorrowRecords().size() > 0)
                .flatMap(member -> member.getBorrowRecords().stream())
                .map(borrowRecord -> borrowRecord.getBook().getTitle())
                .collect(Collectors.toList());
    }
}

 class Member {
    private final String firstName;
    private final String surname;
    private final List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this(firstName, surname, Collections.emptyList());
    }

    public Member(String firstName, String surname, List<BorrowRecord> borrowRecords) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = borrowRecords;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }

    public void borrowBook(String bookTitle, Date today) {
        if (!isValidName(bookTitle) || getBorrowRecords().size() >= 3) {
            return;
        }

        if (!findDocument(bookTitle)) {
            return;
        }

        BorrowRecord record = new BorrowRecord();
        record.setBorrowingDate(today);
        record.setReturnDue(today.addDays(7));
        record.setBook(new Book());
        record.setBook(getDocumentByTitle(bookTitle));
        addBorrowing(record);
    }

    public boolean extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (isOverdue(today)) {
            return false;
        }

        record.setReturnDue(record.getReturnDue().addDays(7));
        return true;
    }

    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (isOverdue(today)) {
            return false;
        }

        removeBorrowing(record);
        return true;
    }

    private boolean isOverdue(Date today) {
        return today > getReturnDue();
    }

    private static boolean isValidName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        return !name.matches("[a-zA-Z0-9\\s]+");
    }

    private List<BorrowRecord> addBorrowing(BorrowRecord record) {
        this.borrowRecords.add(record);
        return this.borrowRecords;
    }

    private void removeBorrowing(BorrowRecord record) {
        this.borrowRecords.remove(record);
    }

    private BorrowRecord findBorrowRecord(String title) {
        for (BorrowRecord record : getBorrowRecords()) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }

    private Document findDocument(String title) {
        for (Document doc : getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    public static Date createDocumentDate(String dateStr) {
        return java.util.Date.parse(dateStr);
    }
}

 class BorrowRecord {
    private final Date borrowingDate;
    private final Date returnDue;
    private final Book book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    public void extendDueDate(Date today) {
        if (isOverdue(today)) {
            return;
        }
        returnDue = returnDue.addDays(7);
        return;
    }

    public boolean isOverdue(Date today) {
        return today > returnDue;
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

 interface Document {
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        title = new String(title);
    }

    public abstract Class<?> getClassName() { throw new UnsupportedOperationException(); }
}

public abstract class Volume extends Document {
    private final String author;

    public Volume() {
        author = "";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume {
    public Book(String title, Date publicationDate) {
        super(publicationDate);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getClassName() {
        return Book.class.getSimpleName();
    }
}

 class Dictionary extends Volume {
    public Dictionary(String title, String recipientName) {
        super(title);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getClassName() {
        return Dictionary.class.getSimpleName();
    }
}

 class Comic extends Volume {
    public Comic(String title, String recipientName) {
        super(title);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getClassName() {
        return Comic.class.getSimpleName();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:220: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:220: 错误: 此处不需要接口
public abstract class Volume extends Document {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:21: 错误: 无法为 final 变量 members 分配值
        this.members = members;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:29: 错误: 无法为 final 变量 documents 分配值
        this.documents = documents;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:37: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:47: 错误: 找不到符号
        this(firstName, surname, Collections.emptyList());
                                 ^
  符号:   变量 Collections
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:61: 错误: 无法为 final 变量 firstName 分配值
        this.firstName = firstName;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:69: 错误: 无法为 final 变量 surname 分配值
        this.surname = surname;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:77: 错误: 无法为 final 变量 borrowRecords 分配值
        this.borrowRecords = borrowRecords;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:85: 错误: 一元运算符 '!' 的操作数类型Document错误
        if (!findDocument(bookTitle)) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:89: 错误: 无法将类 BorrowRecord中的构造器 BorrowRecord应用到给定类型;
        BorrowRecord record = new BorrowRecord();
                              ^
  需要: Date,Date,Book
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:91: 错误: 找不到符号
        record.setReturnDue(today.addDays(7));
                                 ^
  符号:   方法 addDays(int)
  位置: 类型为Date的变量 today
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:92: 错误: 无法将类 Book中的构造器 Book应用到给定类型;
        record.setBook(new Book());
                       ^
  需要: String,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:93: 错误: 找不到符号
        record.setBook(getDocumentByTitle(bookTitle));
                       ^
  符号:   方法 getDocumentByTitle(String)
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:103: 错误: 找不到符号
        record.setReturnDue(record.getReturnDue().addDays(7));
                                                 ^
  符号:   方法 addDays(int)
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:118: 错误: 找不到符号
        return today > getReturnDue();
                       ^
  符号:   方法 getReturnDue()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:147: 错误: 找不到符号
        for (Document doc : getDocuments()) {
                            ^
  符号:   方法 getDocuments()
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:156: 错误: 不兼容的类型: long无法转换为Date
        return java.util.Date.parse(dateStr);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:209: 错误: 接口抽象方法不能带有主体
    public String getTitle() {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:210: 错误: 找不到符号
        return title;
               ^
  符号:   变量 title
  位置: 接口 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:213: 错误: 接口抽象方法不能带有主体
    public void setTitle(String title) {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:217: 错误: 接口抽象方法不能带有主体
    public abstract Class<?> getClassName() { throw new UnsupportedOperationException(); }
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:166: 错误: 找不到符号
        this.borrowningDate = borrowingDate;
            ^
  符号: 变量 borrowningDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:175: 错误: 无法为 final 变量 returnDue 分配值
        returnDue = returnDue.addDays(7);
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:175: 错误: 找不到符号
        returnDue = returnDue.addDays(7);
                             ^
  符号:   方法 addDays(int)
  位置: 类型为Date的变量 returnDue
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:180: 错误: 二元运算符 '>' 的操作数类型错误
        return today > returnDue;
                     ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:188: 错误: 找不到符号
        this.borrowningDate = borrowingDate;
            ^
  符号: 变量 borrowningDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:196: 错误: 无法为 final 变量 returnDue 分配值
        this.returnDue = returnDue;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:204: 错误: 无法为 final 变量 book 分配值
        this.book = book;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:232: 错误: 无法为 final 变量 author 分配值
        this.author = author;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:238: 错误: 无法将类 Volume中的构造器 Volume应用到给定类型;
        super(publicationDate);
        ^
  需要: 没有参数
  找到:    Date
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:239: 错误: 找不到符号
        this.title = title;
            ^
  符号: 变量 title
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:243: 错误: 找不到符号
        return title;
               ^
  符号:   变量 title
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:247: 错误: 找不到符号
        this.title = title;
            ^
  符号: 变量 title
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:257: 错误: 无法将类 Volume中的构造器 Volume应用到给定类型;
        super(title);
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:258: 错误: 找不到符号
        this.recipientName = recipientName;
            ^
  符号: 变量 recipientName
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:262: 错误: 找不到符号
        return recipientName;
               ^
  符号:   变量 recipientName
  位置: 类 Dictionary
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:266: 错误: 找不到符号
        this.recipientName = recipientName;
            ^
  符号: 变量 recipientName
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:276: 错误: 无法将类 Volume中的构造器 Volume应用到给定类型;
        super(title);
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:277: 错误: 找不到符号
        this.recipientName = recipientName;
            ^
  符号: 变量 recipientName
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:281: 错误: 找不到符号
        return recipientName;
               ^
  符号:   变量 recipientName
  位置: 类 Comic
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java:285: 错误: 找不到符号
        this.recipientName = recipientName;
            ^
  符号: 变量 recipientName
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample9\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
42 个错误
=== END COMPILE LOG ===*/
