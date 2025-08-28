import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a library member with a first name and surname, and tracks borrowed books.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowingRecord> borrowedBooks;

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

    public List<BorrowingRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public String getFullName() {
        return firstName + " " + surname;
    }

    /**
     * Adds a borrowing record to this member's list.
     * @param record the borrowing record to add
     */
    public void addBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.add(record);
    }

    /**
     * Removes a borrowing record from this member's list.
     * @param record the borrowing record to remove
     */
    public void removeBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.remove(record);
    }
}

/**
 * Abstract class representing a document in the library with a unique title.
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
 * Represents a journal document with a publication date.
 */
class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = LocalDate.parse(publicationDate);
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Abstract class representing a volume document with an author.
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
 * Represents a book volume that can be borrowed.
 */
class Book extends Volume {
    private BorrowingRecord borrowingRecord;

public Book() {
        this.borrowingRecord = null;
    }
    public Book(String title, String author) {
        super(title, author);
        this.borrowingRecord = null;
    }

    public BorrowingRecord getBorrowingRecord() {
        return borrowingRecord;
    }

    public void setBorrowingRecord(BorrowingRecord borrowingRecord) {
        this.borrowingRecord = borrowingRecord;
    }
}

/**
 * Represents a dictionary volume.
 */
class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic volume with a recipient name.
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
 * Represents a borrowing record with member, book, and dates.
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
 * Manages the library's members, documents, and borrowing operations.
 */
 class Library {
    private Map<String, Member> members;
    private Map<String, Document> documents;
    private List<BorrowingRecord> borrowingRecords;

    public Library() {
        this.members = new HashMap<>();
        this.documents = new HashMap<>();
        this.borrowingRecords = new ArrayList<>();
    }

    /**
     * Registers a new member.
     * @param firstName member's first name
     * @param surname member's surname
     * @return true if registration is successful, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.isEmpty() || surname == null || surname.isEmpty()) {
            return false;
        }
        String fullName = firstName + " " + surname;
        if (members.containsKey(fullName)) {
            return false;
        }
        Member member = new Member(firstName, surname);
        members.put(fullName, member);
        return true;
    }

    /**
     * Adds a document to the library.
     * @param document the document to add
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }

    /**
     * Borrows a book for a member.
     * @param memberFullName member's full name
     * @param bookTitle title of the book to borrow
     * @return true if borrowing is successful, false otherwise
     */
    public boolean borrowBook(String memberFullName, String bookTitle) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return false;
        }
        Document document = documents.get(bookTitle);
        if (!(document instanceof Book)) {
            return false;
        }
        Book book = (Book) document;
        if (book.getBorrowingRecord() != null) {
            return false;
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowingRecord record = new BorrowingRecord(member, book, today, dueDate);
        member.addBorrowedBook(record);
        book.setBorrowingRecord(record);
        borrowingRecords.add(record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param memberFullName member's full name
     * @param bookTitle title of the book
     * @return the new due date string if successful, original due date otherwise
     */
    public String extendDueDate(String memberFullName, String bookTitle) {
        BorrowingRecord record = findBorrowingRecord(memberFullName, bookTitle);
        if (record == null) {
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
     * Finds a borrowing record for a member and book.
     * @param memberFullName member's full name
     * @param bookTitle title of the book
     * @return the borrowing record or null
     */
    private BorrowingRecord findBorrowingRecord(String memberFullName, String bookTitle) {
        for (BorrowingRecord record : borrowingRecords) {
            if (record.getMember().getFullName().equals(memberFullName) &&
                record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    /**
     * Returns a book borrowed by a member.
     * @param memberFullName member's full name
     * @param bookTitle title of the book
     * @return true if return is successful, false otherwise
     */
    public boolean returnBook(String memberFullName, String bookTitle) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return false;
        }
        BorrowingRecord record = findBorrowingRecord(memberFullName, bookTitle);
        if (record == null) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }
        member.removeBorrowedBook(record);
        record.getBook().setBorrowingRecord(null);
        borrowingRecords.remove(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberFullName member's full name
     * @return list of borrowed book titles
     */
    public List<String> listBorrowedBooks(String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> titles = new ArrayList<>();
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    public static void main(String[] args) {
        // Example usage
        Library library = new Library();
        
        // Register members
        library.registerMember("John", "Doe");
        library.registerMember("Jane", "Smith");
        
        // Add books
        Book book1 = new Book("Book1", "Author1");
        Book book2 = new Book("Book2", "Author2");
        library.addDocument(book1);
        library.addDocument(book2);
        
        // Borrow books
        library.borrowBook("John Doe", "Book1");
        library.borrowBook("John Doe", "Book2");
        
        // List borrowed books
        System.out.println(library.listBorrowedBooks("John Doe"));  // Should print [Book1, Book2]
        
        // Extend due date
        library.extendDueDate("John Doe", "Book1");
        
        // Return a book
        library.returnBook("John Doe", "Book1");
        
        System.out.println(library.listBorrowedBooks("John Doe"));  // Should print [Book2]
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:26:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
