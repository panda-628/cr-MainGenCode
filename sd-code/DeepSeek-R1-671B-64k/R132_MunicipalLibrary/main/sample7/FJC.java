import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

    /**
     * Constructs a Document with the specified title.
     * @param title the title of the document
     */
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
abstract class Volume extends Document {
    private String author;

    /**
     * Constructs a Volume with the specified title and author.
     * @param title the title of the volume
     * @param author the author of the volume
     */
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
 * Represents a book, which is a type of volume that can be borrowed.
 */
class Book extends Volume {
    /**
     * Constructs a Book with the specified title and author.
     * @param title the title of the book
     * @param author the author of the book
     */
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic, which is a type of volume with a recipient name.
 */
class Comic extends Volume {
    private String recipient;

    /**
     * Constructs a Comic with the specified title, author, and recipient.
     * @param title the title of the comic
     * @param author the author of the comic
     * @param recipient the recipient of the comic
     */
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
 * Represents a dictionary, which is a type of volume.
 */
class Dictionary extends Volume {
    /**
     * Constructs a Dictionary with the specified title and author.
     * @param title the title of the dictionary
     * @param author the author of the dictionary
     */
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal, which is a type of document with a publication date.
 */
class Journal extends Document {
    private LocalDate publicationDate;

    /**
     * Constructs a Journal with the specified title and publication date.
     * @param title the title of the journal
     * @param publicationDate the publication date of the journal
     */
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

    /**
     * Constructs a BorrowRecord for the specified book with borrow and due dates.
     * @param book the book being borrowed
     * @param borrowDate the date the book was borrowed
     */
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

    public void setBook(Book book) {
        this.book = book;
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

    /**
     * Extends the due date by 7 days.
     */
    public void extendDueDate() {
        this.dueDate = dueDate.plusDays(7);
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private Map<String, BorrowRecord> currentBorrows;

    /**
     * Constructs a Member with the specified first name and surname.
     * @param firstName the first name of the member
     * @param surname the surname of the member
     */
public Member() {
        this.currentBorrows = new HashMap<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName.trim();
        this.surname = surname.trim();
        this.currentBorrows = new HashMap<>();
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

    public Map<String, BorrowRecord> getCurrentBorrows() {
        return currentBorrows;
    }

    public void setCurrentBorrows(Map<String, BorrowRecord> currentBorrows) {
        this.currentBorrows = currentBorrows;
    }

    /**
     * Gets the full name of the member.
     * @return the full name (first name + " " + surname)
     */
    public String getFullName() {
        return firstName + " " + surname;
    }
}

/**
 * Manages the library operations.
 */
class Library {
    private Map<String, Document> documents;
    private Map<String, Member> members;
    private Map<String, BorrowRecord> activeBorrowRecords;

    /**
     * Constructs a Library with empty collections.
     */
    public Library() {
        documents = new HashMap<>();
        members = new HashMap<>();
        activeBorrowRecords = new HashMap<>();
    }

    public Map<String, Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Map<String, Document> documents) {
        this.documents = documents;
    }

    public Map<String, Member> getMembers() {
        return members;
    }

    public void setMembers(Map<String, Member> members) {
        this.members = members;
    }

    public Map<String, BorrowRecord> getActiveBorrowRecords() {
        return activeBorrowRecords;
    }

    public void setActiveBorrowRecords(Map<String, BorrowRecord> activeBorrowRecords) {
        this.activeBorrowRecords = activeBorrowRecords;
    }

    /**
     * Adds a document to the library.
     * @param document the document to add
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }

    /**
     * Registers a new member in the library.
     * @param firstName the first name of the member
     * @param surname the surname of the member
     * @return true if registration is successful, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        String trimmedFirstName = firstName != null ? firstName.trim() : "";
        String trimmedSurname = surname != null ? surname.trim() : "";
        
        if (trimmedFirstName.isEmpty() || trimmedSurname.isEmpty()) {
            return false;
        }
        
        String fullName = trimmedFirstName + " " + trimmedSurname;
        if (members.containsKey(fullName)) {
            return false;
        }
        
        Member newMember = new Member(trimmedFirstName, trimmedSurname);
        members.put(fullName, newMember);
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param member the member borrowing the book
     * @param title the title of the book to borrow
     * @return true if the borrow operation is successful, false otherwise
     */
    public boolean borrowBook(Member member, String title) {
        if (member == null || title == null) {
            return false;
        }
        
        // Check if document exists and is a Book
        Document doc = documents.get(title);
        if (!(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;
        
        // Check if book is already borrowed
        if (activeBorrowRecords.containsKey(title)) {
            return false;
        }
        
        // Check if member has less than 3 current borrows
        if (member.getCurrentBorrows().size() >= 3) {
            return false;
        }
        
        // Create borrow record
        LocalDate today = LocalDate.now();
        BorrowRecord record = new BorrowRecord(book, today);
        
        // Update member and library records
        member.getCurrentBorrows().put(title, record);
        activeBorrowRecords.put(title, record);
        return true;
    }

    /**
     * Extends the due date for a borrowed book.
     * @param member the member extending the due date
     * @param title the title of the book to extend
     * @return the new due date as a string if extended, current due date if not extended, 
     *         or null if the book is not borrowed by the member
     */
    public String extendDueDate(Member member, String title) {
        if (member == null || title == null) {
            return null;
        }
        
        // Check if member has borrowed the book
        BorrowRecord record = member.getCurrentBorrows().get(title);
        if (record == null) {
            return null;
        }
        
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().toString();
        }
        
        record.extendDueDate();
        return record.getDueDate().toString();
    }

    /**
     * Returns a borrowed book.
     * @param member the member returning the book
     * @param title the title of the book to return
     * @return true if the return is successful, false otherwise
     */
    public boolean returnBook(Member member, String title) {
        if (member == null || title == null) {
            return false;
        }
        
        // Check if member has borrowed the book
        if (!member.getCurrentBorrows().containsKey(title)) {
            return false;
        }
        
        // Remove from member and library records
        member.getCurrentBorrows().remove(title);
        activeBorrowRecords.remove(title);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param member the member to list borrowed books for
     * @return a list of borrowed book titles, or an empty list if none
     */
    public List<String> listBorrowedBookTitles(Member member) {
        if (member == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(member.getCurrentBorrows().keySet());
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:30:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
