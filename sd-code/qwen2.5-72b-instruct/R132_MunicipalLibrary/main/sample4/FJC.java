import java.time.LocalDate;
import java.util.*;

/**
 * Represents a document in the library.
 */
class Document {
    private String title;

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
 * Represents a volume, which is a type of document with an author.
 */
class Volume extends Document {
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
 * Represents a book, which is a type of volume.
 */
class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal, which is a type of document with a publication date.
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
 * Represents a borrow record for a book.
 */
class BorrowRecord {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, LocalDate borrowDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(7);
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
     * @return The new due date.
     */
    public LocalDate extendDueDate() {
        this.dueDate = dueDate.plusDays(7);
        return dueDate;
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String lastName;
    private List<BorrowRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
    }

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

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    /**
     * Adds a borrow record to the member's list of borrowed books.
     * @param record The borrow record to add.
     */
    public void addBorrowedBook(BorrowRecord record) {
        borrowedBooks.add(record);
    }

    /**
     * Removes a borrow record from the member's list of borrowed books.
     * @param bookTitle The title of the book to remove.
     * @return True if the book was found and removed, false otherwise.
     */
    public boolean removeBorrowedBook(String bookTitle) {
        return borrowedBooks.removeIf(record -> record.getBook().getTitle().equals(bookTitle));
    }

    /**
     * Lists all borrowed book titles for the member.
     * @return A list of borrowed book titles.
     */
    public List<String> getBorrowedBookTitles() {
        return borrowedBooks.stream()
                .map(record -> record.getBook().getTitle())
                .toList();
    }
}

/**
 * Represents the library system.
 */
class Library {
    private Map<String, Document> documents;
    private Map<String, Member> members;

    public Library() {
        this.documents = new HashMap<>();
        this.members = new HashMap<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return True if the registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + lastName.trim();
        if (members.containsKey(fullName)) {
            return false;
        }
        members.put(fullName, new Member(firstName.trim(), lastName.trim()));
        return true;
    }

    /**
     * Borrows a book and creates a record in the system.
     * @param member The member borrowing the book.
     * @param bookTitle The title of the book to borrow.
     * @return True if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(Member member, String bookTitle) {
        Document document = documents.get(bookTitle);
        if (!(document instanceof Book)) {
            return false; // Not a book
        }
        Book book = (Book) document;
        if (member.getBorrowedBooks().size() >= 3) {
            return false; // Max limit reached
        }
        for (BorrowRecord record : member.getBorrowedBooks()) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return false; // Already borrowed
            }
        }
        BorrowRecord record = new BorrowRecord(book, LocalDate.now());
        member.addBorrowedBook(record);
        return true;
    }

    /**
     * Extends a borrowed record's return due date.
     * @param member The member requesting the extension.
     * @param bookTitle The title of the book to extend.
     * @return The new due date if successful, or the current due date if failed.
     */
    public LocalDate extendDueDate(Member member, String bookTitle) {
        for (BorrowRecord record : member.getBorrowedBooks()) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (LocalDate.now().isBefore(record.getDueDate()) || LocalDate.now().isEqual(record.getDueDate())) {
                    return record.extendDueDate();
                }
                return record.getDueDate(); // Extension denied
            }
        }
        return null; // Book not found
    }

    /**
     * Returns a borrowed book.
     * @param member The member returning the book.
     * @param bookTitle The title of the book to return.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(Member member, String bookTitle) {
        for (BorrowRecord record : member.getBorrowedBooks()) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (LocalDate.now().isAfter(record.getDueDate())) {
                    return false; // Late return
                }
                member.removeBorrowedBook(bookTitle);
                return true;
            }
        }
        return false; // Book not borrowed
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:36:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
