import java.time.LocalDate;
import java.timeDuration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.ListStream;

 class Library {
    private final Set<Member> members;
    private final Set<Document> documents;

    public Library() {
        members = new LinkedHashSet<>();
        documents = new LinkedHashSet<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty() ||
            surname == null || surname.isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (Member m : members) {
            if (m.getFirstName().equals(firstName) && m.getSurname().equals(surname)) {
                return false;
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void getMembersAsList() {
        return members.stream().collect(Collectors.toList());
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public void getDocumentsAsList() {
        return documents.stream().collect(Collectors.toList());
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }
}

 class Member {
    private final String firstName;
    private final String surname;
    private final BorrowRecords borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        borrowRecords = new ArrayList<>();
    }

    public String getFirstName() { return firstName; }
    public String getSurname() { return surname; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> borrowRecords) { this.borrowRecords = borrowRecords; }
}

 interface Document {
    String getTitle();
    void setTitle(String title);
}

public abstract class Document extends Document {
    private String title;

    public Document(String title) {
        setTitle(title);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

 class Book extends Document {
    private Author author;

    public Book(String title, Author author) {
        super(title);
        this.author = author;
    }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}

 class Journal extends Document {
    private String publicationDate;

    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() { return publicationDate; }
    public void setPublicationDate(String publicationDate) { this.publicationDate = publicationDate; }
}

 class Volume extends Document {
    private Author author;

    public Volume(String title, Author author) {
        super(title);
        this.author = author;
    }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}

 class Book extends Volume {
    public Book(String title, Author author) {
        super(title, author);
    }
}

 class BorrowRecord {
    private final Book book;
    private final Date borrowingDate;
    private final Date returnDue;

    public BorrowRecord(Book book, Date borrowingDate, Date returnDue) {
        this.book = book;
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
    }

    @Override
    public boolean isOverdue(Date today) {
        return today > returnDue;
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    @Override
    public Date toString() {
        return String.format("BorrowRecord {borrowingDate=%s, returnDue=%s}", borrowingDate, returnDue);
    }
}

 class Library " extends java.util object {
    private final java.util Set<java.util member> members;
    private final java.util Set<java.util document> documents;

    public Library() {
        members = new java.util LinkedHashSet<>();
        documents = new java.util LinkedHashSet<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || firstName.trim().isEmpty() ||
            surname == null || surname.isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (java.util member m : members) {
            if (m.getFirstName().equals(firstName) && m.getSurname().equals(surname)) {
                return false;
            }
        }
        members.add(new java.util member(firstName, surname));
        return true;
    }

    public void addDocument(java.util document doc) {
        documents.add(doc);
    }

    public java.util Set<java.util member> getMembers() {
        return members;
    }

    public java.util Set<java.util document> getDocuments() {
        return documents;
    }

    public java.util Set<java.util member> getMembersAsList() {
        return java.util members.stream().collect(java.util List. stream().collect(Collectors.toList());
    }

    public void setMembers(java.util list members) {
        this.members = members;
    }

    public java.util Set<java.util document> getDocumentsAsList() {
        return java.util documents.stream().collect(java.util List. stream().collect(Collectors.toList());
    }

    public void setDocuments(java.util list documents) {
        this.documents = documents;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:174: 错误: 未结束的字符串文字
 class Library " extends java.util object {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:175: 错误: 需要 class、interface、enum 或 record
    private final java.util Set<java.util member> members;
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:176: 错误: 需要 class、interface、enum 或 record
    private final java.util Set<java.util document> documents;
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:178: 错误: 需要 class、interface、enum 或 record
    public Library() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:180: 错误: 需要 class、interface、enum 或 record
        documents = new java.util LinkedHashSet<>();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:181: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:188: 错误: 不是语句
        for (java.util member m : members) {
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:183: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
    public boolean registerMember(String firstName, String surname) {
           ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:188: 错误: 需要';'
        for (java.util member m : members) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:188: 错误: 需要';'
        for (java.util member m : members) {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:188: 错误: 非法的表达式开始
        for (java.util member m : members) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:188: 错误: 需要';'
        for (java.util member m : members) {
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:193: 错误: 需要'('或'['
        members.add(new java.util member(firstName, surname));
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:193: 错误: 需要';'
        members.add(new java.util member(firstName, surname));
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:197: 错误: 需要',', ')'或'['
    public void addDocument(java.util document doc) {
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:201: 错误: 需要 class、interface、enum 或 record
    public java.util Set<java.util member> getMembers() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:203: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:205: 错误: 需要 class、interface、enum 或 record
    public java.util Set<java.util document> getDocuments() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:207: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:209: 错误: 需要 class、interface、enum 或 record
    public java.util Set<java.util member> getMembersAsList() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:211: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:213: 错误: 需要',', ')'或'['
    public void setMembers(java.util list members) {
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:217: 错误: 需要 class、interface、enum 或 record
    public java.util Set<java.util document> getDocumentsAsList() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:219: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:221: 错误: 需要',', ')'或'['
    public void setDocuments(java.util list documents) {
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:224: 错误: 需要 class、interface、enum 或 record
}
^
26 个错误
=== END COMPILE LOG ===*/
