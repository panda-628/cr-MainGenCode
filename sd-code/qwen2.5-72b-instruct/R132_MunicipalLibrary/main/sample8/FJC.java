import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library system with members and documents.
 */
 class Library {
    private Map<String, Member> members = new HashMap<>();
    private Map<String, Document> documents = new HashMap<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return true if registration succeeds, false otherwise.
     * @throws IllegalArgumentException if the input strings are invalid.
     */
public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name and last name must not be null or empty.");
        }
        String fullName = firstName.trim() + " " + lastName.trim();
        if (members.containsKey(fullName)) {
            return false; // Duplicate member
        }
        members.put(fullName, new Member(firstName.trim(), lastName.trim()));
        return true;
    }

    /**
     * Allows a member to borrow a book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberName, String bookTitle) {
        if (!members.containsKey(memberName) || !documents.containsKey(bookTitle)) {
            return false; // Member or book does not exist
        }
        Document document = documents.get(bookTitle);
        if (!(document instanceof Book)) {
            return false; // Only books can be borrowed
        }
        Book book = (Book) document;
        if (!book.isAvailable()) {
            return false; // Book is already borrowed
        }
        Member member = members.get(memberName);
        if (member.getBorrowedBooks().size() >= 3) {
            return false; // Borrowing limit exceeded
        }
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);
        member.addBorrowedBook(book, borrowDate, dueDate);
        book.setAvailable(false);
        return true;
    }

    /**
     * Extends the due date for a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return The new due date if successful, or the original due date if the extension fails.
     */
    public LocalDate extendDueDate(String memberName, String bookTitle) {
        if (!members.containsKey(memberName)) {
            throw new IllegalArgumentException("Member does not exist.");
        }
        Member member = members.get(memberName);
        Map<String, BorrowRecord> borrowedBooks = member.getBorrowedBooks();
        if (!borrowedBooks.containsKey(bookTitle)) {
            throw new IllegalArgumentException("Book not borrowed by the member.");
        }
        BorrowRecord record = borrowedBooks.get(bookTitle);
        if (LocalDate.now().isAfter(record.getDueDate())) {
            return record.getDueDate(); // Extension refused
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate;
    }

    /**
     * Handles the return of a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberName, String bookTitle) {
        if (!members.containsKey(memberName)) {
            throw new IllegalArgumentException("Member does not exist.");
        }
        Member member = members.get(memberName);
        Map<String, BorrowRecord> borrowedBooks = member.getBorrowedBooks();
        if (!borrowedBooks.containsKey(bookTitle)) {
            return false; // Book not borrowed by the member
        }
        BorrowRecord record = borrowedBooks.get(bookTitle);
        if (LocalDate.now().isAfter(record.getDueDate())) {
            return false; // Return after due date
        }
        member.removeBorrowedBook(bookTitle);
        Book book = (Book) documents.get(bookTitle);
        book.setAvailable(true);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberName The full name of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(String memberName) {
        if (!members.containsKey(memberName)) {
            throw new IllegalArgumentException("Member does not exist.");
        }
        Member member = members.get(memberName);
        return new ArrayList<>(member.getBorrowedBooks().keySet());
    }

    /**
     * Adds a new document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String lastName;
    private Map<String, BorrowRecord> borrowedBooks = new HashMap<>();

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void addBorrowedBook(Book book, LocalDate borrowDate, LocalDate dueDate) {
        borrowedBooks.put(book.getTitle(), new BorrowRecord(book, borrowDate, dueDate));
    }

    public void removeBorrowedBook(String bookTitle) {
        borrowedBooks.remove(bookTitle);
    }

    public Map<String, BorrowRecord> getBorrowedBooks() {
        return Collections.unmodifiableMap(borrowedBooks);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

/**
 * Represents a volume, a type of document with an author.
 */
abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}

/**
 * Represents a book, a type of volume that can be borrowed.
 */
class Book extends Volume {
    private boolean available;

public Book() {
        this.available = true;
    }
    public Book(String title, String author) {
        super(title, author);
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

/**
 * Represents a comic, a type of volume.
 */
class Comic extends Volume {
    private String recipientName;

public Comic() {
    }
    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }
}

/**
 * Represents a dictionary, a type of volume.
 */
class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal, a type of document.
 */
class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }
}

/**
 * Represents a record of a borrowed book.
 */
class BorrowRecord {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:36:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
