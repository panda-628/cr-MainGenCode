import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library with members, documents, and borrowing records.
 */
 class Library {
    private Map<String, Member> members = new HashMap<>();
    private Map<String, Document> documents = new HashMap<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return true if registration is successful, false otherwise.
     * @throws IllegalArgumentException if the name is invalid or already exists.
     */
public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name and last name must not be null or empty.");
        }
        String fullName = firstName.trim() + " " + lastName.trim();
        if (members.containsKey(fullName)) {
            return false;
        }
        members.put(fullName, new Member(firstName, lastName));
        return true;
    }

    /**
     * Allows a member to borrow a book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        Document document = documents.get(bookTitle);

        if (member == null || document == null || !(document instanceof Book)) {
            return false;
        }

        Book book = (Book) document;
        if (!book.isAvailableForBorrowing() || member.getBorrowedBooks().size() >= 3) {
            return false;
        }

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);
        BorrowRecord record = new BorrowRecord(book, borrowDate, dueDate);
        member.addBorrowedBook(record);
        book.setAvailableForBorrowing(false);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return The new due date if extended, or the original due date if extension fails.
     */
    public LocalDate extendDueDate(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        if (member == null) {
            throw new IllegalArgumentException("Member not found.");
        }

        BorrowRecord record = member.getBorrowedBook(bookTitle);
        if (record == null) {
            throw new IllegalArgumentException("Book not borrowed by the member.");
        }

        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate();
        }

        record.extendDueDate();
        return record.getDueDate();
    }

    /**
     * Handles the return of a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        Document document = documents.get(bookTitle);

        if (member == null || document == null || !(document instanceof Book)) {
            return false;
        }

        BorrowRecord record = member.getBorrowedBook(bookTitle);
        if (record == null) {
            return false;
        }

        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }

        member.removeBorrowedBook(bookTitle);
        document.setAvailableForBorrowing(true);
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
        return member.getBorrowedBooks().stream()
                .map(record -> record.getBook().getTitle())
                .toList();
    }

    // Helper method to add documents to the library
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
    private List<BorrowRecord> borrowedBooks = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void addBorrowedBook(BorrowRecord record) {
        borrowedBooks.add(record);
    }

    public void removeBorrowedBook(String bookTitle) {
        borrowedBooks.removeIf(record -> record.getBook().getTitle().equals(bookTitle));
    }

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public BorrowRecord getBorrowedBook(String bookTitle) {
        return borrowedBooks.stream()
                .filter(record -> record.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
    }

    // Getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;
    private boolean availableForBorrowing;

public Document() {
        this.availableForBorrowing = true;
    }
    public Document(String title) {
        this.title = title;
        this.availableForBorrowing = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailableForBorrowing() {
        return availableForBorrowing;
    }

    public void setAvailableForBorrowing(boolean availableForBorrowing) {
        this.availableForBorrowing = availableForBorrowing;
    }
}

/**
 * Represents a volume in the library.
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

    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a book in the library.
 */
class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic in the library.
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

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

/**
 * Represents a journal in the library.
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

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents a borrowing record.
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

    public void extendDueDate() {
        this.dueDate = dueDate.plusDays(7);
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:27:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
