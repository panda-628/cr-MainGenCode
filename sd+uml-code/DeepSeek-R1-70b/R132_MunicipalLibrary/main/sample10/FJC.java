import java.time.LocalDate;
import java.util.*;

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

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    public BorrowRecord(LocalDate borrowingDate, LocalDate returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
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

    public LocalDate extendDueDate(LocalDate today) {
        if (today.isBefore(returnDue) || today.equals(returnDue)) {
            return returnDue.plusDays(7);
        }
        return returnDue;
    }

    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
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

    public boolean borrowBook(String bookTitle, LocalDate today, Library library) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Book book = library.findBookByTitle(bookTitle);
        if (book == null) {
            return false;
        }
        if (!library.isBookAvailable(book)) {
            return false;
        }
        LocalDate dueDate = today.plusDays(7);
        BorrowRecord record = new BorrowRecord(today, dueDate, book);
        borrowRecords.add(record);
        library.borrowBook(book);
        return true;
    }

    public boolean returnBook(String bookTitle, LocalDate today, Library library) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.getReturnDue().isAfter(today) || record.getReturnDue().equals(today)) {
                    borrowRecords.remove(record);
                    library.returnBook(record.getBook());
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                LocalDate newDue = record.extendDueDate(today);
                record.setReturnDue(newDue);
                return newDue;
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
}

class Library {
    private Set<Member> members;
    private Set<Document> documents;
    private Set<Book> availableBooks;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
        this.availableBooks = new HashSet<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        Member newMember = new Member(firstName, surname);
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        members.add(newMember);
        return true;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
        if (doc instanceof Book) {
            availableBooks.add((Book) doc);
        }
    }

    public Book findBookByTitle(String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    public boolean isBookAvailable(Book book) {
        return availableBooks.contains(book);
    }

    public void borrowBook(Book book) {
        availableBooks.remove(book);
    }

    public void returnBook(Book book) {
        availableBooks.add(book);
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
2025-06-28 16:25:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
