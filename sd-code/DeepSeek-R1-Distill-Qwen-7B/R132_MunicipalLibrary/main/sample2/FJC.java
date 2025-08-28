import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class Member {
    private String firstName;
    private String lastName;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowsBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowsBooks = new ArrayList<>();
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Book> getBorrowedBooks() {
        return new ArrayList<>(this.borrowsBooks);
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }
}

 class Document {
    private String title;
    private String author;
    private String recipient;
    private Date publicationDate;
    private List<Member> borrowedMembers;

public Document() {
        this.borrowedMembers = new ArrayList<>();
    }
    public Document(String title, String author, String recipient, Date publicationDate) {
        this.title = title;
        this.author = author;
        this.recipient = recipient;
        this.publicationDate = publicationDate;
        this.borrowedMembers = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getRecipient() {
        return recipient;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public List<Member> getBorrowedMembers() {
        return new ArrayList<>(this.borrowedMembers);
    }

    public void setBorrowedMembers(List<Member> members) {
        this.borrowedMembers = members;
    }

    public abstract void updateBorrowedMembers(List<Member> members);
}

 class Book extends Document {
public Book() {
    }
    public Book(String title, Date publicationDate) {
        super(title, null, null, publicationDate);
    }

    public String getAuthor() {
        return null;
    }
}

 class Volume extends Document {
public Volume() {
    }
    public Volume(String title, String author) {
        super(title, author, null, null);
    }

    public String getAuthor() {
        return author;
    }
}

 class Journal extends Document {
public Journal() {
    }
    public Journal(String title, Date publicationDate) {
        super(title, null, null, publicationDate);
    }

    public String getAuthor() {
        return null;
    }
}

 class BD extends Document {
public BD() {
    }
    public BD(String title, String recipient) {
        super(title, null, recipient, null);
    }

    public String getRecipient() {
        return recipient;
    }
}

 class BorrowedBooks {
public BorrowedBooks() {
    }
    public BorrowedBooks(Member member) {
        this.member = member;
    }

    public void removeBorrowedDocument(Document document) {
        document.borrowedMembers.clear();
    }

    public void clearBorrowedDocuments() {
        this.member.borrowedBooks.clear();
    }

    public Set<Document> getBorrowedDocuments() {
        return this.member.borrowedBooks.stream()
                .mapToObj(book -> new Document(book.getTitle()))
                .collect(Collectors.toSet());
    }
}

 class DueDateExtender {
public DueDateExtender() {
    }
    public DueDateExtender(Member member) {
        this.member = member;
    }

    public boolean extendDueDate(Date current) {
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
            return false;
        }
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
        return true;
    }
}

 class MemberBorrower {
public MemberBorrower() {
    }
    public MemberBorrower(Member member) {
        this.member = member;
    }

    public void borrowBook(String title) {
        if (member.borrowsBooks.size() >= 3) {
            return;
        }

        if (!documentExists(title)) {
            return;
        }

        if (!isDocumentABook(document)) {
            return;
        }

        for (Book book : member.borrowsBooks) {
            if (book.getTitle().equals(title)) {
                return;
            }
        }

        member.borrowsBooks.add(new Book(title, null, null));
        document.borrowedMembers.add(member);
        return true;
    }

    public boolean returnBook(Member member) {
        for (Book book : member.borrowsBooks) {
            if (book.getTitle().equals(title)) {
                for (Member m : document.borrowedMembers) {
                    if (m.getId() == member.getId()) {
                        document.borrowedMembers.remove(m);
                        break;
                    }
                }
                member.borrowsBooks.remove(book);
                return true;
            }
        }
        return false;
    }

    public boolean extendDueDate(Date current) {
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
            return false;
        }
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
        return true;
    }

    public String getBorrowedBooks() {
        return member.borrowsBooks.size();
    }

    private static void validate(Member member) {
        String fullName = member.getFirstName() + " " + member.getLastName();
        if (fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid member name: " + fullName);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:37:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:80: 错误: 找不到符号
    public Book(String title, Date publicationDate) {
                              ^
  符号:   类 Date
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:41: 错误: 找不到符号
    private Date publicationDate;
            ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:44: 错误: 找不到符号
    public Document(String title, String author, String recipient, Date publicationDate) {
                                                                   ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:64: 错误: 找不到符号
    public Date getPublicationDate() {
           ^
  符号:   类 Date
  位置: 类 Document
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:100: 错误: 找不到符号
    public Journal(String title, Date publicationDate) {
                                 ^
  符号:   类 Date
  位置: 类 Journal
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:144: 错误: 找不到符号
    public boolean extendDueDate(Date current) {
                                 ^
  符号:   类 Date
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:198: 错误: 找不到符号
    public boolean extendDueDate(Date current) {
                                 ^
  符号:   类 Date
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:13: 错误: 找不到符号
        this.borrowsBooks = new ArrayList<>();
            ^
  符号: 变量 borrowsBooks
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:25: 错误: 找不到符号
        return new ArrayList<>(this.borrowsBooks);
                                   ^
  符号: 变量 borrowsBooks
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:37: 错误: Document不是抽象的, 并且未覆盖Document中的抽象方法updateBorrowedMembers(List<Member>)
 class Document {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:95: 错误: author 在 Document 中是 private 访问控制
        return author;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:115: 错误: recipient 在 Document 中是 private 访问控制
        return recipient;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:121: 错误: 找不到符号
        this.member = member;
            ^
  符号: 变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:125: 错误: borrowedMembers 在 Document 中是 private 访问控制
        document.borrowedMembers.clear();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:129: 错误: 找不到符号
        this.member.borrowedBooks.clear();
            ^
  符号: 变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:133: 错误: 找不到符号
        return this.member.borrowedBooks.stream()
                   ^
  符号: 变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:135: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 BorrowedBooks
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:141: 错误: 找不到符号
        this.member = member;
            ^
  符号: 变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:145: 错误: 找不到符号
public Document() {
        }
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
                            ^
  符号:   变量 member
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:145: 错误: 找不到符号
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
                                                              ^
  符号:   变量 member
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:148: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
        ^
  符号:   变量 member
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:148: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
                                     ^
  符号:   变量 Calendar
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:148: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
                                                   ^
  符号:   变量 Calendar
  位置: 类 DueDateExtender
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:155: 错误: 找不到符号
        this.member = member;
            ^
  符号: 变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:159: 错误: 程序包member不存在
        if (member.borrowsBooks.size() >= 3) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:163: 错误: 找不到符号
        if (!documentExists(title)) {
             ^
  符号:   方法 documentExists(String)
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:167: 错误: 找不到符号
        if (!isDocumentABook(document)) {
                             ^
  符号:   变量 document
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:171: 错误: 找不到符号
        for (Book book : member.borrowsBooks) {
                         ^
  符号:   变量 member
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:177: 错误: 无法将类 Book中的构造器 Book应用到给定类型;
        member.borrowsBooks.add(new Book(title, null, null));
                                ^
  需要: String,Date
  找到:    String,<空值>,<空值>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:177: 错误: 程序包member不存在
        member.borrowsBooks.add(new Book(title, null, null));
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:178: 错误: 找不到符号
        document.borrowedMembers.add(member);
                                     ^
  符号:   变量 member
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:178: 错误: 程序包document不存在
        document.borrowedMembers.add(member);
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:179: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:183: 错误: 找不到符号
        for (Book book : member.borrowsBooks) {
                               ^
  符号:   变量 borrowsBooks
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:184: 错误: 找不到符号
            if (book.getTitle().equals(title)) {
                                       ^
  符号:   变量 title
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:185: 错误: 找不到符号
                for (Member m : document.borrowedMembers) {
                                ^
  符号:   变量 document
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:186: 错误: 找不到符号
                    if (m.getId() == member.getId()) {
                         ^
  符号:   方法 getId()
  位置: 类型为Member的变量 m
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:186: 错误: 找不到符号
                    if (m.getId() == member.getId()) {
                                           ^
  符号:   方法 getId()
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:187: 错误: 程序包document不存在
                        document.borrowedMembers.remove(m);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:191: 错误: 找不到符号
                member.borrowsBooks.remove(book);
                      ^
  符号:   变量 borrowsBooks
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:199: 错误: 找不到符号
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
                            ^
  符号:   变量 member
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:199: 错误: 找不到符号
        if (current.isAfter(member.dueDate) || current.equals(member.dueDate)) {
                                                              ^
  符号:   变量 member
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:202: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
        ^
  符号:   变量 member
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:202: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
                                     ^
  符号:   变量 Calendar
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:202: 错误: 找不到符号
        member.dueDate = current.add(Calendar.DAY, Calendar.WEEK);
                                                   ^
  符号:   变量 Calendar
  位置: 类 MemberBorrower
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:207: 错误: 程序包member不存在
        return member.borrowsBooks.size();
                     ^
46 个错误
=== END COMPILE LOG ===*/
