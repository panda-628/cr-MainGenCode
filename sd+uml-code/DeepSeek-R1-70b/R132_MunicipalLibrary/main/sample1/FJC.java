import java.time.LocalDate;
import java.util.*;

class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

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
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Book bookToBorrow = findBookInLibrary(bookTitle);
        if (bookToBorrow == null) {
            return false;
        }
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return false;
            }
        }
        BorrowRecord newRecord = new BorrowRecord(today, bookToBorrow);
        borrowRecords.add(newRecord);
        return true;
    }

    private Book findBookInLibrary(String title) {
        for (Document doc : ((Library) this.getLibrary()).getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    public boolean returnBook(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(record.getReturnDue())) {
                    return false;
                }
                borrowRecords.remove(record);
                return true;
            }
        }
        return false;
    }

    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(record.getReturnDue())) {
                    return record.getReturnDue();
                }
                LocalDate newDueDate = record.getReturnDue().plusDays(7);
                record.setReturnDue(newDueDate);
                return newDueDate;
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

    // Getters and Setters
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

    public Library getLibrary() {
        // Assuming the library is accessible, this would need proper implementation
        return new Library();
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
        if (today.isAfter(returnDue)) {
            return returnDue;
        }
        LocalDate newDue = returnDue.plusDays(7);
        this.returnDue = newDue;
        return newDue;
    }

    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    // Getters and Setters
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
    protected String title;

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
    protected String author;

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
2025-06-28 16:37:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
