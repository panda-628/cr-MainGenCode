import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Date;
import java.util.Calendar;

 class Library {
    private Set<Member> members = new LinkedHashSet<>();
    private Set<Document> documents = new LinkedHashSet<>();

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty() ||
            (firstName.length() > 0 && firstName.trim().matches("\\s+"))) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        members.add(new Member(firstName, surname, new ArrayList<>, new ArrayList<>()));
        return true;
    }

    public void addDocument<Document> addDocument(Document doc) {
        if (doc == null) {
            return;
        }
        documents.add(doc);
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }

    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        for (Document doc : documents) {
            if (doc.getTitle().equals(bookTitle)) {
                Document foundDoc = doc;
                if (foundDoc instanceof Book) {
                    BorrowRecord newBorrow = new BorrowRecord();
                    newBorrow.setBorrowingDate(today);
                    newBorrow.setReturnDue(newBorrow.getBorrowingDate().add(Calendar.DAY_OF_MONTH, 7));
                    newBorrow.setBook(foundDoc);
                    member.borrowRecords.add(newBorrow);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().getTitle().equals(bookTitle)) {
                borrowRecords.remove(br);
                return true;
            }
        }
        return false;
    }

    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().getTitle().equals(bookTitle)) {
                if (today <= br.getReturnDue()) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(Calendar.DAY_OF_MONTH, 7);
                    return calendar.toDate();
                }
            }
        }
        return null;
    }

    public boolean isOverdue(Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (today <= br.getReturnDue()) {
                return true;
            }
        }
        return false;
    }
}

 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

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
}

public abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

 class Journal extends Document {
    private String publicationDate;

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String date) {
        this.publicationDate = date;
    }
}

 class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume {
    // No additional fields needed as it extends Volume
}

 class Dictionary extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String name) {
        this.recipientName = name;
    }
}

 class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String name) {
        this.recipientName = name;
    }
}

 class BorrowRecord {
    private BorrowingDate borrowingDate;
    private ReturnDue returnDue;
    private Book book;

    public BorrowRecord(BorrowingDate borrowingDate, ReturnDue returnDue, Book book) {
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    public BorrowingDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(BorrowingDate borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public ReturnDue getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(ReturnDue returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public boolean isOverdue(Date today) {
        return today <= returnDue;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void extendDueDate(Date today) {
        if (today <= returnDue) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            return calendar.toDate();
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:22: 错误: 需要'('或'['
        members.add(new Member(firstName, surname, new ArrayList<>, new ArrayList<>()));
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:26: 错误: 需要'('
    public void addDocument<Document> addDocument(Document doc) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample8\src\FJC.java:26: 错误: 方法声明无效; 需要返回类型
    public void addDocument<Document> addDocument(Document doc) {
                                      ^
3 个错误
=== END COMPILE LOG ===*/
