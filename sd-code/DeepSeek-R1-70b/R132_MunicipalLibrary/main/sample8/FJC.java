import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class BorrowingRecord {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowingRecord() {
    }
    public BorrowingRecord(Member member, Book book, LocalDate borrowDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(7);
    }

    // Getters and setters
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate newDueDate) { this.dueDate = newDueDate; }
}

abstract class Document {
    private String title;
    private boolean isAvailable;

public Document() {
        this.isAvailable = true;
    }
    public Document(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public abstract boolean isBook();
}

class Journal extends Document {
    private String publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean isBook() { return false; }
}

class Volume extends Document {
    protected String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    @Override
    public boolean isBook() { return true; }
}

class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

class Comic extends Volume {
    private String recipient;

public Comic() {
    }
    public Comic(String title, String author, String recipient) {
        super(title, author);
        this.recipient = recipient;
    }

    @Override
    public boolean isBook() { return false; }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }

    @Override
    public boolean isBook() { return false; }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowingRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public String getSurname() { return surname; }
    public List<BorrowingRecord> getBorrowedBooks() { return borrowedBooks; }
    public void addBorrowedBook(BorrowingRecord record) { borrowedBooks.add(record); }
    public void removeBorrowedBook(BorrowingRecord record) { borrowedBooks.remove(record); }
}

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Registers a new member if the name is valid and not duplicated.
     * @param firstName Member's first name
     * @param surname Member's surname
     * @return true if registration succeeded, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if (member.getFirstName().trim().equals(firstName.trim()) && 
                member.getSurname().trim().equals(surname.trim())) {
                return false;
            }
        }
        Member newMember = new Member(firstName, surname);
        return members.add(newMember);
    }

    /**
     * Adds a document to the library.
     * @param document The document to add
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Borrows a book if possible.
     * @param member The member borrowing
     * @param bookTitle Title of the book
     * @return true if successful, false otherwise
     */
    public boolean borrowBook(Member member, String bookTitle) {
        if (member == null || member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        Book book = findAvailableBook(bookTitle);
        if (book == null) {
            return false;
        }
        BorrowingRecord record = new BorrowingRecord(member, book, LocalDate.now());
        member.addBorrowedBook(record);
        book.setAvailable(false);
        return true;
    }

    private Book findAvailableBook(String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title) && doc.isAvailable()) {
                return (Book) doc;
            }
        }
        return null;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param member The member who borrowed
     * @param bookTitle Title of the book
     * @return The new due date or the original if extension wasn't possible
     */
    public LocalDate extendDueDate(Member member, String bookTitle) {
        BorrowingRecord record = findBorrowingRecord(member, bookTitle);
        if (record == null) {
            return null;
        }
        if (LocalDate.now().isAfter(record.getDueDate())) {
            return record.getDueDate();
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate;
    }

    private BorrowingRecord findBorrowingRecord(Member member, String bookTitle) {
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    /**
     * Returns a borrowed book.
     * @param member The member returning
     * @param bookTitle Title of the book
     * @return true if successful, false otherwise
     */
    public boolean returnBook(Member member, String bookTitle) {
        BorrowingRecord record = findBorrowingRecord(member, bookTitle);
        if (record == null) {
            return false;
        }
        if (LocalDate.now().isAfter(record.getDueDate())) {
            return false;
        }
        member.removeBorrowedBook(record);
        record.getBook().setAvailable(true);
        return true;
    }

    /**
     * Lists all borrowed books for a member.
     * @param member The member
     * @return List of book titles
     */
    public List<String> listBorrowedBooks(Member member) {
        return member.getBorrowedBooks().stream()
                .map(record -> record.getBook().getTitle())
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:21:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
