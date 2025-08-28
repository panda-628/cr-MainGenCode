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
    private List<Book> borrowedBooks;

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

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

/**
 * Abstract class representing a document in the library.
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

    public void setTitle(String title) {
        this.title = title;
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

    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a journal, which is a type of document.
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
 * Represents a book, which is a type of volume that can be borrowed.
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

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

/**
 * Represents the library managing members and documents.
 */
class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        members = new ArrayList<>();
        documents = new ArrayList<>();
    }

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getSurname().equalsIgnoreCase(surname)) {
                return false; // Duplicate member found
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Allows a member to borrow a book.
     * @param member The member borrowing the book.
     * @param title The title of the book to borrow.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(Member member, String title) {
        for (Document document : documents) {
            if (document instanceof Book && document.getTitle().equals(title)) {
                Book book = (Book) document;
                if (!book.isBorrowed() && member.getBorrowedBooks().size() < 3) {
                    book.setBorrowed(true);
                    member.getBorrowedBooks().add(book);
                    return true;
                }
                return false; // Book is already borrowed or member has max borrowed books
            }
        }
        return false; // Book not found
    }

    /**
     * Allows a member to return a borrowed book.
     * @param member The member returning the book.
     * @param title The title of the book to return.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(Member member, String title) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                book.setBorrowed(false);
                member.getBorrowedBooks().remove(book);
                return true;
            }
        }
        return false; // Book not borrowed by the member
    }

    /**
     * Extends the due date of a borrowed book.
     * @param member The member requesting the extension.
     * @param title The title of the book.
     * @return The new due date if successful, or the current due date if not.
     */
    public LocalDate extendDueDate(Member member, String title) {
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                // Example logic to extend due date
                // In a real implementation, you would store and manage due dates
                return LocalDate.now().plusDays(7); // Extend by 7 days
            }
        }
        return null; // Book not found in borrowed list
    }

    /**
     * Lists all borrowed book titles for a member.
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

    /**
     * Adds a document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:32:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
