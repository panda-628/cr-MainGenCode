import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

 class Library {
    private final Set<Member> members;
    private final Set<Document> documents;

    public Library() {
        members = new LinkedHashSet<>();
        documents = new LinkedHashSet<>();
    }

    public void registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid first name.");
        }
        if (surname == null || surname.isEmpty() || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid surname.");
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                throw new IllegalArgumentException("Member with this name already exists.");
            }
        }
        members.add(new Member(firstName, surname));
    }

    public void addDocument(Document doc) {
        for (Document existing : documents) {
            if (existing.getTitle().equals(doc.getTitle())) {
                throw new IllegalArgumentException("Document with this title already exists.");
            }
        }
        documents.add(doc);
    }

    public List<String> getMembers() {
        return members.toArray(new Member[0]);
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public List<Document> getDocuments() {
        return documents.toArray(new Document[0]);
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }
}

public abstract class Document {
    private final String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

public abstract class Volume extends Document {
    private final String author;

    public Volume(String title) {
        super(title);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume {
    public Book(String title) {
        super(title);
    }
}

 class Dictionary extends Volume {
    private final String recipientName;

    public Dictionary(String title) {
        super(title);
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

 class Comic extends Volume {
    private final String recipientName;

    public Comic(String title) {
        super(title);
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

 class Journal extends Document {
    private final Date publicationDate;

    public Journal(String title) {
        super(title);
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

 class Member {
    private final String firstName;
    private final String surname;
    private final List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setFirstName(String newFirstName) {
        this.firstName = newFirstName;
    }

    public void setSurname(String newSurname) {
        this.surname = newSurname;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> newBorrowRecords) {
        this.borrowRecords = newBorrowRecords;
    }
}

 class BorrowRecord {
    private final BorrowingDate borrowingDate;
    private final ReturnDueDate returnDue;
    private final Book book;

    public BorrowRecord() {
        this.borrowningDate = null;
        this.returnDue = null;
        this.book = null;
    }

    public void extendDueDate(Date newDue) {
        if (borrowingDate != null) {
            returnDue = new Date(newDue.getTime() + 7 * 24 * 60 * 60 * 1000);
        }
    }

    public BorrowingDate getBorrowingDate() {
        return borrowingDate;
    }

    public ReturnDueDate getReturnDue() {
        return returnDue;
    }

    public void setBorrowingDate(BorrowingDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public void setReturnDue(ReturnDueDate returnDue) {
        this.returnDue = returnDue;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

 interface BorrowingDate {
    public Date getDate();
}

 interface ReturnDueDate {
    public Date getDate();
}

 class IsOverdueHelper {
    public static boolean isOverdue(Date today, Date dueDate) {
        return today.getTime() >= dueDate.getTime();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:57: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:69: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:7: 错误: 找不到符号
    private final Set<Member> members;
                  ^
  符号:   类 Set
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:8: 错误: 找不到符号
    private final Set<Document> documents;
                  ^
  符号:   类 Set
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:186: 错误: 找不到符号
    public void extendDueDate(Date newDue) {
                              ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:218: 错误: 找不到符号
    public Date getDate();
           ^
  符号:   类 Date
  位置: 接口 ReturnDueDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:214: 错误: 找不到符号
    public Date getDate();
           ^
  符号:   类 Date
  位置: 接口 BorrowingDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:124: 错误: 找不到符号
    private final Date publicationDate;
                  ^
  符号:   类 Date
  位置: 类 Journal
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:130: 错误: 找不到符号
    public Date getPublicationDate() {
           ^
  符号:   类 Date
  位置: 类 Journal
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:134: 错误: 找不到符号
    public void setPublicationDate(Date publicationDate) {
                                   ^
  符号:   类 Date
  位置: 类 Journal
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:222: 错误: 找不到符号
    public static boolean isOverdue(Date today, Date dueDate) {
                                    ^
  符号:   类 Date
  位置: 类 IsOverdueHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:222: 错误: 找不到符号
    public static boolean isOverdue(Date today, Date dueDate) {
                                                ^
  符号:   类 Date
  位置: 类 IsOverdueHelper
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:11: 错误: 找不到符号
        members = new LinkedHashSet<>();
                      ^
  符号:   类 LinkedHashSet
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:12: 错误: 找不到符号
        documents = new LinkedHashSet<>();
                        ^
  符号:   类 LinkedHashSet
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:45: 错误: 无法为 final 变量 members 分配值
        this.members = members;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:53: 错误: 无法为 final 变量 documents 分配值
        this.documents = documents;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:159: 错误: 无法为 final 变量 firstName 分配值
        this.firstName = newFirstName;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:163: 错误: 无法为 final 变量 surname 分配值
        this.surname = newSurname;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:171: 错误: 无法为 final 变量 borrowRecords 分配值
        this.borrowRecords = newBorrowRecords;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:65: 错误: 无法为 final 变量 title 分配值
        this.title = title;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:181: 错误: 找不到符号
        this.borrowningDate = null;
            ^
  符号: 变量 borrowningDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:188: 错误: 无法为 final 变量 returnDue 分配值
            returnDue = new Date(newDue.getTime() + 7 * 24 * 60 * 60 * 1000);
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:188: 错误: 找不到符号
            returnDue = new Date(newDue.getTime() + 7 * 24 * 60 * 60 * 1000);
                            ^
  符号:   类 Date
  位置: 类 BorrowRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:201: 错误: 无法为 final 变量 borrowingDate 分配值
        this.borrowingDate = borrowingDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:205: 错误: 无法为 final 变量 returnDue 分配值
        this.returnDue = returnDue;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:209: 错误: 无法为 final 变量 book 分配值
        this.book = book;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:73: 错误: 无法将类 Document中的构造器 Document应用到给定类型;
        super(title);
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:81: 错误: 无法为 final 变量 author 分配值
        this.author = author;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:103: 错误: 无法为 final 变量 recipientName 分配值
        this.recipientName = recipientName;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:119: 错误: 无法为 final 变量 recipientName 分配值
        this.recipientName = recipientName;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:127: 错误: 无法将类 Document中的构造器 Document应用到给定类型;
        super(title);
        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample6\src\FJC.java:135: 错误: 无法为 final 变量 publicationDate 分配值
        this.publicationDate = publicationDate;
            ^
32 个错误
=== END COMPILE LOG ===*/
