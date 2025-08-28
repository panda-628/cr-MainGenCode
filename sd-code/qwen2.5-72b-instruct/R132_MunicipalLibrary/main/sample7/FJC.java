import java.time.LocalDate;
import java.util.*;

/**
 * Represents a document in the library.
 */
abstract class Document {
    private final String title;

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
 * Represents a volume, which is a type of document.
 */
abstract class Volume extends Document {
    private final String author;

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
 * Represents a book, which is a borrowable volume.
 */
class Book extends Volume {
    private boolean isBorrowed;

public Book() {
        this.isBorrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.isBorrowed = false;
    }

    public boolean isAvailable() {
        return !isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

/**
 * Represents a comic, which is a non-borrowable volume.
 */
class Comic extends Volume {
    private final String recipientName;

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
 * Represents a dictionary, which is a non-borrowable volume.
 */
class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal, which is a non-borrowable document.
 */
class Journal extends Document {
    private final LocalDate publicationDate;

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
 * Represents a library member.
 */
class Member {
    private final String firstName;
    private final String surname;
    private final Map<String, BorrowRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new HashMap<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new HashMap<>();
    }

    public String getFullName() {
        return firstName + " " + surname;
    }

    /**
     * Adds a borrowed book record.
     * @param book The book being borrowed.
     * @param borrowDate The date the book was borrowed.
     * @param dueDate The due date for returning the book.
     */
    public void addBorrowedBook(Book book, LocalDate borrowDate, LocalDate dueDate) {
        borrowedBooks.put(book.getTitle(), new BorrowRecord(book, borrowDate, dueDate));
    }

    /**
     * Removes a borrowed book record.
     * @param bookTitle The title of the book being returned.
     */
    public void removeBorrowedBook(String bookTitle) {
        borrowedBooks.remove(bookTitle);
    }

    /**
     * Gets the list of borrowed books.
     * @return A map of borrowed books with their borrow and due dates.
     */
    public Map<String, BorrowRecord> getBorrowedBooks() {
        return Collections.unmodifiableMap(borrowedBooks);
    }

    /**
     * Checks if the member has fewer than 3 borrowed books.
     * @return True if the member can borrow more books, false otherwise.
     */
    public boolean canBorrowMoreBooks() {
        return borrowedBooks.size() < 3;
    }
}

/**
 * Represents a borrow record for a book.
 */
class BorrowRecord {
    private final Book book;
    private final LocalDate borrowDate;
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

    /**
     * Extends the due date by 7 days.
     */
    public void extendDueDate() {
        dueDate = dueDate.plusDays(7);
    }
}

/**
 * Represents the library system.
 */
class Library {
    private final Map<String, Member> members;
    private final Map<String, Document> documents;

    public Library() {
        this.members = new HashMap<>();
        this.documents = new HashMap<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        if (members.containsKey(fullName)) {
            return false;
        }
        members.put(fullName, new Member(firstName.trim(), surname.trim()));
        return true;
    }

    /**
     * Allows a member to borrow a book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return True if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        Document document = documents.get(bookTitle);

        if (member == null || document == null || !(document instanceof Book)) {
            return false;
        }

        Book book = (Book) document;
        if (!book.isAvailable() || !member.canBorrowMoreBooks()) {
            return false;
        }

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);

        book.setBorrowed(true);
        member.addBorrowedBook(book, borrowDate, dueDate);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return The new due date if successful, or the original due date if failed.
     */
    public LocalDate extendDueDate(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        if (member == null) {
            return null;
        }

        BorrowRecord record = member.getBorrowedBooks().get(bookTitle);
        if (record == null || LocalDate.now().isAfter(record.getDueDate())) {
            return record != null ? record.getDueDate() : null;
        }

        record.extendDueDate();
        return record.getDueDate();
    }

    /**
     * Allows a member to return a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        if (member == null) {
            return false;
        }

        BorrowRecord record = member.getBorrowedBooks().get(bookTitle);
        if (record == null || LocalDate.now().isAfter(record.getDueDate())) {
            return false;
        }

        Book book = record.getBook();
        book.setBorrowed(false);
        member.removeBorrowedBook(bookTitle);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberName The full name of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(String memberName) {
        Member member = members.get(memberName);
        if (member == null) {
            return Collections.emptyList();
        }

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
/*=== COMPILE LOG ===
2025-06-29 09:37:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
