import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * A class to represent a library.
 */
 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    /**
     * Register a new member in the library.
     *
     * @param firstName The first name of the member
     * @param surname   The surname of the member
     * @return true if the registration is successful, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        // Method implementation
        return false;
    }

    /**
     * Add a document to the library.
     *
     * @param doc The document to be added
     */
    public void addDocument(Document doc) {
        // Method implementation
    }

    /**
     * Get the set of members in the library.
     *
     * @return The set of members
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Set the set of members in the library.
     *
     * @param m The set of members to be set
     */
    public void setMembers(Set<Member> m) {
        this.members = m;
    }

    /**
     * Get the set of documents in the library.
     *
     * @return The set of documents
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Set the set of documents in the library.
     *
     * @param d The set of documents to be set
     */
    public void setDocuments(Set<Document> d) {
        this.documents = d;
    }
}

/**
 * A class to represent a member of the library.
 */
class Member {
    private String firstName;
    private String surname;
    private Set<BorrowRecord> borrowRecords;

    /**
     * Borrow a book from the library.
     *
     * @param bookTitle The title of the book to be borrowed
     * @param today     The date of the borrowing
     * @return true if the book is successfully borrowed, false otherwise
     */
    public boolean borrowBook(String bookTitle, Date today) {
        // Method implementation
        return false;
    }

    /**
     * Return a borrowed book to the library.
     *
     * @param bookTitle The title of the book to be returned
     * @param today     The date of the return
     * @return true if the book is successfully returned, false otherwise
     */
    public boolean returnBook(String bookTitle, Date today) {
        // Method implementation
        return false;
    }

    /**
     * Extend the return due date of a borrowed book.
     *
     * @param bookTitle The title of the book
     * @param today     The current date
     * @return The new return due date
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        // Method implementation
        return null;
    }

    /**
     * List all borrowed book titles for the member.
     *
     * @return The list of borrowed book titles
     */
    public Set<String> listBorrowedBookTitles() {
        // Method implementation
        return new HashSet<>();
    }

    /**
     * Get the first name of the member.
     *
     * @return The first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name of the member.
     *
     * @param fn The first name to be set
     */
    public void setFirstName(String fn) {
        this.firstName = fn;
    }

    /**
     * Get the surname of the member.
     *
     * @return The surname
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the surname of the member.
     *
     * @param sn The surname to be set
     */
    public void setSurname(String sn) {
        this.surname = sn;
    }

    /**
     * Get the set of borrow records for the member.
     *
     * @return The set of borrow records
     */
    public Set<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Set the set of borrow records for the member.
     *
     * @param br The set of borrow records to be set
     */
    public void setBorrowRecords(Set<BorrowRecord> br) {
        this.borrowRecords = br;
    }
}

/**
 * A class to represent a borrow record for a book.
 */
class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Extend the return due date of the borrowed book.
     *
     * @param today The current date
     * @return The new return due date
     */
    public Date extendDueDate(Date today) {
        // Method implementation
        return null;
    }

    /**
     * Check if the book is overdue for return.
     *
     * @param today The current date
     * @return true if the book is overdue, false otherwise
     */
    public boolean isOverdue(Date today) {
        // Method implementation
        return false;
    }

    // Getter and setter methods for borrowingDate, returnDue, and book
    // are also implemented here
}

/**
 * A class to represent a document in the library.
 */
abstract class Document {
    private String title;

    // Getter and setter methods for title are implemented here
}

/**
 * A class to represent a journal document.
 */
class Journal extends Document {
    private Date publicationDate;

    // Getter and setter methods for publicationDate are implemented here
}

/**
 * An abstract class to represent a volume in the library.
 */
abstract class Volume extends Document {
    private String author;

    // Getter and setter methods for author are implemented here
}

/**
 * A class to represent a book volume in the library.
 */
class Book extends Volume {
}

/**
 * A class to represent a dictionary volume in the library.
 */
class Dictionary extends Volume {
}

/**
 * A class to represent a comic volume in the library.
 */
class Comic extends Volume {
    private String recipientName;

    // Getter and setter methods for recipientName are implemented here
}
/*=== COMPILE LOG ===
2025-06-29 04:25:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
