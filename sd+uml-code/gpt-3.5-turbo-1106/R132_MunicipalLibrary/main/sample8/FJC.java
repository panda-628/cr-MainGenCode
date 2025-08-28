import java.util.*;

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> m) {
        members = m;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public boolean borrowBook(String bookTitle, Date today) {
        // Logic to borrow a book
    }

    public boolean returnBook(String bookTitle, Date today) {
        // Logic to return a book
    }

    public Date extendReturnDueDate(String bookTitle, Date today) {
        // Logic to extend return due date
    }

    public List<String> listBorrowedBookTitles() {
        // Logic to list borrowed book titles
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String fn) {
        firstName = fn;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String sn) {
        surname = sn;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> br) {
        borrowRecords = br;
    }
}

 class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public Date extendDueDate(Date today) {
        // Logic to extend due date
    }

    public boolean isOverdue(Date today) {
        // Logic to check if book is overdue
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date d) {
        borrowingDate = d;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date d) {
        returnDue = d;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book b) {
        book = b;
    }
}

public abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String t) {
        title = t;
    }
}

 class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

public abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        author = a;
    }
}

 class Book extends Volume {
}

 class Dictionary extends Volume {
}

 class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String r) {
        recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-29 04:07:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample8\src\FJC.java:126: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample8\src\FJC.java:150: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample8\src\FJC.java:16: 错误: 无法将类 Member中的构造器 Member应用到给定类型;
        Member newMember = new Member(firstName, surname);
                           ^
  需要: 没有参数
  找到:    String,String
  原因: 实际参数列表和形式参数列表长度不同
3 个错误
=== END COMPILE LOG ===*/
