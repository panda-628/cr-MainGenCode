import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a member of the library.
 */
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

    public List<BorrowingRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

/**
 * Represents a borrowing record containing details of a borrowed book.
 */
class BorrowingRecord {
    private Member member;
    private Document document;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowingRecord() {
    }
    public BorrowingRecord(Member member, Document document, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.document = document;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Base class for all documents in the library.
 */
abstract class Document {
    protected String title;

public Document() {
    }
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

/**
 * Represents a journal document.
 */
class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = LocalDate.parse(publicationDate);
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Base class for all volume documents.
 */
abstract class Volume extends Document {
    protected String author;

public Volume() {
    }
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

/**
 * Represents a book document.
 */
class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic document.
 */
class Comic extends Volume {
    private String recipient;

public Comic() {
    }
    public Comic(String title, String author, String recipient) {
        super(title, author);
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

/**
 * Represents a dictionary document.
 */
class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Manages the library's operations, including member registration and book borrowing.
 */
 class Library {
    private Map<String, Member> members;
    private Map<String, Document> documents;
    private Map<String, BorrowingRecord> borrowedBooks;

    public Library() {
        this.members = new HashMap<>();
        this.documents = new HashMap<>();
        this.borrowedBooks = new HashMap<>();
    }

    /**
     * Registers a new member with the given first name and surname.
     *
     * @param firstName The member's first name. Must not be null, empty, or whitespace.
     * @param surname  The member's surname. Must not be null, empty, or whitespace.
     * @return true if the registration is successful, false otherwise. Registration fails if:
     *         - Either name is invalid (null, empty, whitespace)
     *         - A member with the same full name already exists.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isBlank() || surname == null || surname.isBlank()) {
            return false;
        }
        String fullName = firstName + " " + surname;
        if (members.containsKey(fullName)) {
            return false;
        }
        Member member = new Member(firstName, surname);
        members.put(fullName, member);
        return true;
    }

    /**
     * Allows a member to borrow a book by title if the book is available and the member has fewer than 3 borrowed books.
     *
     * @param member  The member borrowing the book.
     * @param title   The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(Member member, String title) {
        if (title == null || title.isBlank()) {
            return false;
        }
        Document doc = documents.get(title);
        if (doc == null) {
            return false;
        }
        if (!(doc instanceof Book)) {
            return false;
        }
        if (borrowedBooks.containsKey(title)) {
            return false;
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);
        BorrowingRecord record = new BorrowingRecord(member, (Book) doc, borrowDate, dueDate);
        member.getBorrowedBooks().add(record);
        borrowedBooks.put(title, record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book by 7 days if the current date is on or before the original due date.
     *
     * @param member The member who borrowed the book.
     * @param title  The title of the book.
     * @return The new due date as a string if extended, otherwise the original due date.
     */
    public String extendDueDate(Member member, String title) {
        BorrowingRecord record = borrowedBooks.get(title);
        if (record == null || !record.getMember().equals(member)) {
            return null;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().toString();
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate.toString();
    }

    /**
     * Returns a borrowed book by a member if the return date is on or before the due date.
     *
     * @param member The member returning the book.
     * @param title  The title of the book.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(Member member, String title) {
        BorrowingRecord record = borrowedBooks.get(title);
        if (record == null || !record.getMember().equals(member)) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }
        borrowedBooks.remove(title);
        member.getBorrowedBooks().remove(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for a given member.
     *
     * @param member The member to list borrowed books for.
     * @return A list of borrowed book titles. Empty list if none.
     */
    public List<String> listBorrowedBooks(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            titles.add(record.getDocument().getTitle());
        }
        return titles;
    }

    // Helper method to add a document to the library
    public void addDocument(Document document) {
        if (!documents.containsKey(document.getTitle())) {
            documents.put(document.getTitle(), document);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:30:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
