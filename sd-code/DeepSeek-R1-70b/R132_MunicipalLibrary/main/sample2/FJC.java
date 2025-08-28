import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a member of the library.
 */
class Member {
    private String firstName;
    private String lastName;
    private List<BorrowingRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public List<BorrowingRecord> getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) { this.borrowedBooks = borrowedBooks; }

    public void addBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.add(record);
    }

    public void removeBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.remove(record);
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;
    private boolean isBorrowed;

public Document() {
        this.isBorrowed = false;
    }
    public Document(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }

    public abstract boolean canBeBorrowed();
}

/**
 * Represents a journal document.
 */
class Journal extends Document {
    private String publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean canBeBorrowed() {
        return false;
    }
}

/**
 * Represents a volume document.
 */
abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    // Getters and setters
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    @Override
    public boolean canBeBorrowed() {
        return true;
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

    // Getters and setters
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
}

/**
 * Represents a borrowing record.
 */
class BorrowingRecord {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowingRecord() {
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(7);
    }
    public BorrowingRecord(Member member, Book book) {
        this.member = member;
        this.book = book;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(7);
        this.book.setBorrowed(true);
        this.member.addBorrowedBook(this);
    }

    // Getters and setters
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public boolean isOverdue() {
        return LocalDate.now().isAfter(this.dueDate);
    }

    public LocalDate extendDueDate() {
        if (LocalDate.now().isAfter(this.dueDate)) {
            return this.dueDate;
        }
        this.dueDate = this.dueDate.plusDays(7);
        return this.dueDate;
    }
}

/**
 * Represents the library system.
 */
 class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    /**
     * Registers a new member.
     * @param firstName Member's first name
     * @param lastName Member's last name
     * @return true if registration succeeds, false otherwise
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }
        members.add(new Member(firstName, lastName));
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param document The document to add
     */
    public void addDocument(Document document) {
        this.documents.add(document);
    }

    /**
     * Borrows a book if possible.
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of the book to borrow
     * @return true if borrowing succeeds, false otherwise
     */
    public boolean borrowBook(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return false;

        Document document = findDocumentByTitle(bookTitle);
        if (!(document instanceof Book) || document.isBorrowed()) {
            return false;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }

        Book book = (Book) document;
        new BorrowingRecord(member, book);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of the book
     * @return The new due date or the original if extension isn't possible
     */
    public String extendDueDate(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return null;

        BorrowingRecord record = member.getBorrowedBooks().stream()
                .filter(r -> r.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);

        if (record == null || record.isOverdue()) {
            return record != null ? record.getDueDate().format(DateTimeFormatter.ISO_DATE) : null;
        }

        LocalDate newDueDate = record.extendDueDate();
        return newDueDate.format(DateTimeFormatter.ISO_DATE);
    }

    /**
     * Returns a borrowed book.
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of the book
     * @return true if return succeeds, false otherwise
     */
    public boolean returnBook(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return false;

        BorrowingRecord record = member.getBorrowedBooks().stream()
                .filter(r -> r.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);

        if (record == null) return false;

        if (record.isOverdue()) {
            return false;
        }

        record.getBook().setBorrowed(false);
        member.removeBorrowedBook(record);
        return true;
    }

    /**
     * Lists all borrowed books for a member.
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBooks(String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return new ArrayList<>();

        return member.getBorrowedBooks().stream()
                .map(r -> r.getBook().getTitle())
                .collect(Collectors.toList());
    }

    private Member findMember(String firstName, String lastName) {
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return member;
            }
        }
        return null;
    }

    private Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:21:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
