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

    public List<BorrowingRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void addBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.add(record);
    }

    public void removeBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.remove(record);
    }
}

/**
 * Represents a borrowing record containing details about a borrowed book.
 */
class BorrowingRecord {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowingRecord() {
    }
    public BorrowingRecord(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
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
}

/**
 * Abstract class representing a document in the library.
 */
abstract class Document {
    protected String title;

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
 * Represents a journal document.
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
 * Abstract class representing a volume document.
 */
abstract class Volume extends Document {
    protected String author;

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

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

/**
 * Manages the operations of a library, including member registration and document borrowing.
 */
 class Library {
    private List<Member> members;
    private List<Document> documents;
    private Map<String, BorrowingRecord> borrowedBooks;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
        this.borrowedBooks = new HashMap<>();
    }

    /**
     * Registers a new member with the given first and last names.
     * @param firstName The member's first name.
     * @param lastName The member's last name.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() ||
            lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        String targetFullName = firstName.trim() + " " + lastName.trim();
        for (Member member : members) {
            String currentFullName = member.getFirstName().trim() + " " + member.getLastName().trim();
            if (currentFullName.equals(targetFullName)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, lastName);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library's collection.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Allows a member to borrow a book if the conditions are met.
     * @param memberFirstName The member's first name.
     * @param memberLastName The member's last name.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return false;
        }
        Document document = findDocumentByTitle(bookTitle);
        if (!(document instanceof Book)) {
            return false;
        }
        Book book = (Book) document;
        if (borrowedBooks.containsKey(bookTitle)) {
            return false;
        }
        int borrowedCount = 0;
        for (BorrowingRecord record : borrowedBooks.values()) {
            if (record.getMember().equals(member)) {
                borrowedCount++;
            }
        }
        if (borrowedCount >= 3) {
            return false;
        }
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowingRecord record = new BorrowingRecord(member, book, today, dueDate);
        borrowedBooks.put(bookTitle, record);
        member.addBorrowedBook(record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book if the conditions are met.
     * @param memberFirstName The member's first name.
     * @param memberLastName The member's last name.
     * @param bookTitle The title of the book to extend.
     * @return The new due date as a string if extension is successful, 
     *         otherwise the original due date as a string.
     */
    public String extendDueDate(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return null;
        }
        if (!borrowedBooks.containsKey(bookTitle)) {
            return null;
        }
        BorrowingRecord record = borrowedBooks.get(bookTitle);
        if (!record.getMember().equals(member)) {
            return null;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().toString();
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate.toString();
    }

    /**
     * Allows a member to return a borrowed book.
     * @param memberFirstName The member's first name.
     * @param memberLastName The member's last name.
     * @param bookTitle The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return false;
        }
        if (!borrowedBooks.containsKey(bookTitle)) {
            return false;
        }
        BorrowingRecord record = borrowedBooks.get(bookTitle);
        if (!record.getMember().equals(member)) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }
        borrowedBooks.remove(bookTitle);
        member.removeBorrowedBook(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberFirstName The member's first name.
     * @param memberLastName The member's last name.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> titles = new ArrayList<>();
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    private Member findMember(String firstName, String lastName) {
        String target = firstName.trim() + " " + lastName.trim();
        for (Member member : members) {
            String name = member.getFirstName().trim() + " " + member.getLastName().trim();
            if (name.equals(target)) {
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
2025-06-29 20:31:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
