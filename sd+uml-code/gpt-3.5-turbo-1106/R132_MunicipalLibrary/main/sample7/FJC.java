import java.util.*;

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        // Check for existing member with same full name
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

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    public boolean borrowBook(String bookTitle, Date today) {
        // Check if member already has 3 borrowed books
        if (borrowRecords.size() >= 3) {
            return false;
        }
        // Find the book in library
        for (Document doc : Library.getDocuments()) {
            if (doc.getTitle().equals(bookTitle) && doc instanceof Book) {
                Book book = (Book) doc;
                if (!book.isBorrowed()) {
                    BorrowRecord newRecord = new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), book);
                    borrowRecords.add(newRecord);
                    book.setBorrowed(true);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                borrowRecords.remove(record);
                record.getBook().setBorrowed(false);
                return true;
            }
        }
        return false;
    }

    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.before(record.getReturnDue())) {
                    Date newDueDate = new Date(record.getReturnDue().getTime() + 7 * 24 * 60 * 60 * 1000);
                    record.setReturnDue(newDueDate);
                    return newDueDate;
                }
            }
        }
        return null;
    }

    public List<String> listBorrowedBookTitles() {
        List<String> borrowedTitles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            borrowedTitles.add(record.getBook().getTitle());
        }
        return borrowedTitles;
    }

    // Getter and setter methods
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

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    public Date extendDueDate(Date today) {
        if (today.before(returnDue)) {
            returnDue = new Date(returnDue.getTime() + 7 * 24 * 60 * 60 * 1000);
            return returnDue;
        }
        return returnDue;
    }

    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getter and setter methods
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

abstract class Document {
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

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        author = a;
    }
}

class Book extends Volume {
    private boolean borrowed;

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean b) {
        borrowed = b;
    }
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
2025-06-29 04:07:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample7\src\FJC.java:60: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
