import java.time.LocalDate;
import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member existingMember : members) {
            if (existingMember.getFirstName().equals(firstName) && existingMember.getSurname().equals(surname)) {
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

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Book book = findBook(bookTitle);
        if (book == null) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, book);
        borrowRecords.add(record);
        return true;
    }

    public boolean returnBook(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.getReturnDue().isAfter(today) || record.getReturnDue().equals(today)) {
                    borrowRecords.remove(record);
                    return true;
                }
            }
        }
        return false;
    }

    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.isBefore(record.getReturnDue()) || today.equals(record.getReturnDue())) {
                    LocalDate newDue = record.getReturnDue().plusDays(7);
                    record.setReturnDue(newDue);
                    return newDue;
                }
            }
        }
        return null;
    }

    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    private Book findBook(String title) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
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

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    public BorrowRecord(LocalDate borrowingDate, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = borrowingDate.plusDays(7);
        this.book = book;
    }

    public LocalDate extendDueDate(LocalDate today) {
        if (today.isBefore(returnDue) || today.equals(returnDue)) {
            returnDue = returnDue.plusDays(7);
            return returnDue;
        }
        return returnDue;
    }

    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(LocalDate returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

abstract class Document {
    private String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Journal extends Document {
    private LocalDate publicationDate;

    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

abstract class Volume extends Document {
    private String author;

    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {
    public Book(String title, String author) {
        super(title, author);
    }
}

class Dictionary extends Volume {
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

class Comic extends Volume {
    private String recipientName;

    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:11:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample3\src\FJC.java:100: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
1 个错误
=== END COMPILE LOG ===*/
