import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a library member.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Member() {
    }
    public boolean register(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        if (this.firstName != null && this.surname != null && this.firstName.equals(firstName) && this.surname.equals(surname)) {
            return false;
        }
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
        return true;
    }

    // Getters and setters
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

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

    /**
     * Gets the title of the document.
     * @return the title of the document.
     */
public Document() {
    }
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the document.
     * @param title the title of the document.
     */
    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private LocalDate publicationDate;

    /**
     * Gets the publication date of the journal.
     * @return the publication date of the journal.
     */
public Journal() {
    }
    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    /**
     * Sets the publication date of the journal.
     * @param publicationDate the publication date of the journal.
     */
    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    private String author;

    /**
     * Gets the author of the volume.
     * @return the author of the volume.
     */
public Volume() {
    }
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the volume.
     * @param author the author of the volume.
     */
    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a book in the library.
 */
class Book extends Volume {
    /**
     * Checks if the book can be borrowed.
     * @return true if the book can be borrowed, false otherwise.
     */
public Book() {
    }
    public boolean canBeBorrowed() {
        return true;
    }
}

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Volume {
    // No additional properties or methods
public Dictionary() {
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;

    /**
     * Gets the recipient name of the comic.
     * @return the recipient name of the comic.
     */
public Comic() {
    }
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Sets the recipient name of the comic.
     * @param recipientName the recipient name of the comic.
     */
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

/**
 * Represents a borrow record in the library.
 */
class BorrowRecord {
    private LocalDate borrowDate;
    private LocalDate dueDate;

    /**
     * Constructs a borrow record with the given borrow date and due date.
     * @param borrowDate the borrow date.
     * @param dueDate the due date.
     */
public BorrowRecord() {
    }
    public BorrowRecord(LocalDate borrowDate, LocalDate dueDate) {
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getters and setters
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
 * Represents the library system.
 */
 class Library {
    private Map<String, Document> documents;
    private Map<String, Member> members;
    private Map<String, BorrowRecord> borrowRecords;

    /**
     * Constructs an empty library system.
     */
    public Library() {
        this.documents = new HashMap<>();
        this.members = new HashMap<>();
        this.borrowRecords = new HashMap<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        Member member = new Member();
        return member.register(firstName, surname);
    }

    /**
     * Borrows a book and creates a record in the system.
     * @param title The title of the book.
     * @param member The member borrowing the book.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String title, Member member) {
        Document document = documents.get(title);
        if (document == null || !(document instanceof Book) || document instanceof Journal || document instanceof Volume) {
            return false;
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        Book book = (Book) document;
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);
        BorrowRecord record = new BorrowRecord(borrowDate, dueDate);
        borrowRecords.put(title, record);
        member.getBorrowedBooks().add(book);
        return true;
    }

    /**
     * Extends a borrowed record's return due date.
     * @param title The title of the book.
     * @return the new due date if the extension is successful, the original due date otherwise.
     */
    public LocalDate extendDueDate(String title) {
        BorrowRecord record = borrowRecords.get(title);
        if (record != null && record.getBorrowDate().isBefore(LocalDate.now())) {
            record.setDueDate(record.getDueDate().plusDays(7));
        }
        return record != null ? record.getDueDate() : null;
    }

    /**
     * Returns a book and deletes the record.
     * @param title The title of the book.
     * @param member The member returning the book.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String title, Member member) {
        BorrowRecord record = borrowRecords.get(title);
        if (record == null) {
            return false;
        }
        if (!member.getBorrowedBooks().contains(documents.get(title))) {
            return false;
        }
        member.getBorrowedBooks().remove(documents.get(title));
        borrowRecords.remove(title);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param member The member whose borrowed books are to be listed.
     * @return a list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(Member member) {
        List<String> titles = new ArrayList<>();
        for (Book book : member.getBorrowedBooks()) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    // Add documents to the library
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:48:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
