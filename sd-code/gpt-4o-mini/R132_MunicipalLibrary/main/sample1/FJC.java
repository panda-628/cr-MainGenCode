import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a library that manages members and documents.
 */
class Library {
    private List<Member> members = new ArrayList<>();
    private List<Document> documents = new ArrayList<>();

    /**
     * Register a new member to the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Add a document to the library.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Borrow a book for a member.
     * @param member The member borrowing the book.
     * @param title The title of the book.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(Member member, String title) {
        for (Document document : documents) {
            if (document instanceof Book && document.getTitle().equals(title) && !document.isBorrowed()) {
                if (member.getBorrowedBooks().size() >= 3) {
                    return false; // Member already has 3 books
                }
                document.setBorrowed(true);
                member.borrowBook((Book) document);
                return true;
            }
        }
        return false; // Book not found or already borrowed
    }

    /**
     * Return a borrowed book.
     * @param member The member returning the book.
     * @param title The title of the book to return.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(Member member, String title) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                book.setBorrowed(false);
                member.returnBook(book);
                return true;
            }
        }
        return false; // Book wasn't borrowed by the member
    }

    /**
     * Extend the return due date for a borrowed book.
     * @param member The member requesting the extension.
     * @param title The title of the book.
     * @return The new due date if extended, or the current due date otherwise.
     */
    public String extendDueDate(Member member, String title) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                LocalDate newDueDate = book.getDueDate().plusDays(7);
                book.setDueDate(newDueDate);
                return newDueDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }
        }
        return ""; // Book not found
    }

    /**
     * List all borrowed book titles for a member.
     * @param member The member whose borrowed books are to be listed.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBooks(Member member) {
        List<String> titles = new ArrayList<>();
        for (Book book : member.getBorrowedBooks()) {
            titles.add(book.getTitle());
        }
        return titles;
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
}

/**
 * Base class for all documents.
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

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean isBorrowed) {
        this.isBorrowed = isBorrowed;
    }
}

/**
 * Represents a volume, which is a type of document.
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
 * Represents a book that can be borrowed.
 */
class Book extends Volume {
    private LocalDate borrowedDate;
    private LocalDate dueDate;

public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setBorrowedDate(LocalDate date) {
        this.borrowedDate = date;
        this.dueDate = date.plusDays(7); // Set due date
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents a journal.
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
 * Represents a comic book.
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
/*=== COMPILE LOG ===
2025-06-30 09:43:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
