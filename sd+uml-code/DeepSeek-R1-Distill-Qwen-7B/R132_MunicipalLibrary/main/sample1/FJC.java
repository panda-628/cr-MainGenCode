import java.util.*;

class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    public void registerMember(Member member) {
        if (member.getFirstName() == null || member.getFirstName().trim().isEmpty() ||
            member.getSurname() == null || member.getSurname().trim().isEmpty()) {
            return false;
        }

        for (Member existing : members) {
            if (existing.getFirstName().trim().equals(member.getFirstName().trim()) &&
                    existing.getSurname().trim().equals(member.getSurname().trim())) {
                return false;
            }
        }

        members.add(member);
        return true;
    }

    public boolean addDocument(Document doc) {
        if (doc.getTitle().trim().isEmpty()) {
            return false;
        }
        if (documents.contains(doc)) {
            return false;
        }
        documents.add(doc);
        return true;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        borrowRecords = new ArrayList<>();
    }

    public String getFirstName() { return firstName; }
    public String getSurname() { return surname; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setFirstName(String fn) { firstName = fn; }
    public void setSurname(String sn) { surname = sn; }
    public void setBorrowRecords(List<BorrowRecord> br) { borrowRecords = br; }
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Document book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Document book) {
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    public Date getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(Date d) { borrowingDate = d; }
    public Date getReturnDue() { return returnDue; }
    public void setReturnDue(Date d) { returnDue = d; }
    public Date getBook() { return book; }
    public void setBook(Document book) { book = book; }

    @Override
    public boolean isOverdue(Date today) {
        return today.isAfter(returnDue);
    }
}

abstract class Document extends java.util.AbstractClass {
    private String title;
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

class Journal extends Document {
    private Date publicationDate;
    public String getPublicationDate() { return publicationDate; }
    public void setPublicationDate(Date publicationDate) { this.publicationDate = publicationDate; }
}

abstract class Volume extends Document {
    private String author;
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}

class Dictionary extends Volume {
    private String recipientName;
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
}

class Comic extends Volume {
    private String recipientName;
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
}

class BorrowRecord extends java.util.AbstractClass {
    public BorrowRecord(Date borrowingDate, Date returnDue, Document book) {
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    public Date getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(Date d) { borrowingDate = d; }
    public Date getReturnDue() { return returnDue; }
    public void setReturnDue(Date d) { returnDue = d; }
    public Document getBook() { return book; }
    public void setBook(Document book) { book = book; }
}

@Override
public java.util.List<String> listBorrowedBookTitles() {
    java.util.List<String> titles = new java.util.ArrayList<>();
    for (BorrowRecord record : getBorrowRecords()) {
        titles.add(record.getBook().getTitle());
    }
    return titles;
}
/*=== COMPILE LOG ===
2025-06-29 03:08:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample1\src\FJC.java:130: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public java.util.List<String> listBorrowedBookTitles() {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
