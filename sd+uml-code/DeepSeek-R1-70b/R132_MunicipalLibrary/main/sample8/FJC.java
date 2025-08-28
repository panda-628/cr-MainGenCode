import java.util.*;
import java.util.stream.Collectors;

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
    private Date publicationDate;

    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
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
        if (today.before(returnDue) || today.equals(returnDue)) {
            Date newDue = new Date(returnDue.getTime() + 7 * 24 * 60 * 60 * 1000);
            this.returnDue = newDue;
            return newDue;
        }
        return this.returnDue;
    }

    public boolean isOverdue(Date today) {
        return today.after(this.returnDue);
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowingDate = borrowingDate;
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

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;
    private Library library;

    public Member(String firstName, String surname, Library library) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
        this.library = library;
    }

    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }

        Document doc = findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;

        if (isBookBorrowed(bookTitle)) {
            return false;
        }

        BorrowRecord record = new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), book);
        borrowRecords.add(record);
        return true;
    }

    private Document findDocumentByTitle(String title) {
        for (Document doc : library.getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    private boolean isBookBorrowed(String bookTitle) {
        for (Member member : library.getMembers()) {
            for (BorrowRecord record : member.getBorrowRecords()) {
                if (record.getBook().getTitle().equals(bookTitle)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnBook(String bookTitle, Date today) {
        for (Iterator<BorrowRecord> it = borrowRecords.iterator(); it.hasNext(); ) {
            BorrowRecord record = it.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.after(record.getReturnDue())) {
                    return false;
                } else {
                    it.remove();
                    return true;
                }
            }
        }
        return false;
    }

    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
                .map(record -> record.getBook().getTitle())
                .collect(Collectors.toList());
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

class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() ||
                surname == null || surname.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) &&
                    member.getSurname().equals(surname)) {
                return false;
            }
        }

        Member newMember = new Member(firstName, surname, this);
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
/*=== COMPILE LOG ===
2025-06-28 16:33:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
