import java.time.LocalDate;
import java.util.*;

/**
 * Represents a borrow record for a book.
 */
class BorrowRecord {
    private String bookTitle;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(String bookTitle, LocalDate borrowDate, LocalDate dueDate) {
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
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
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

public Member() {
        this.borrowRecords = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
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

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }

    /**
     * Lists all borrowed book titles for this member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        return borrowRecords.stream().map(BorrowRecord::getBookTitle).toList();
    }

    /**
     * Checks if the member has fewer than 3 borrowed books.
     * @return True if the member can borrow more books, false otherwise.
     */
    public boolean canBorrowMoreBooks() {
        return borrowRecords.size() < 3;
    }

    /**
     * Adds a borrow record to the member's list.
     * @param record The borrow record to add.
     */
    public void addBorrowRecord(BorrowRecord record) {
        borrowRecords.add(record);
    }

    /**
     * Removes a borrow record from the member's list.
     * @param bookTitle The title of the book to remove.
     * @return True if the record was removed, false otherwise.
     */
    public boolean removeBorrowRecord(String bookTitle) {
        return borrowRecords.removeIf(record -> record.getBookTitle().equals(bookTitle));
    }
}

/**
 * Base class for all library documents.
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
 * Represents a volume (book, dictionary, comic).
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
 * Represents a book that can be borrowed.
 */
class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal that cannot be borrowed.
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
 * Represents a comic that cannot be borrowed.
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
 * Represents the library system.
 */
class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        if (members.stream().anyMatch(m -> (m.getFirstName() + " " + m.getSurname()).equals(fullName))) {
            return false;
        }
        members.add(new Member(firstName.trim(), surname.trim()));
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param memberFullName The full name of the member.
     * @param bookTitle The title of the book to borrow.
     * @return True if borrowing succeeds, false otherwise.
     */
    public boolean borrowBook(String memberFullName, String bookTitle) {
        Member member = findMemberByFullName(memberFullName);
        if (member == null || !member.canBorrowMoreBooks()) {
            return false;
        }
        Document document = findDocumentByTitle(bookTitle);
        if (!(document instanceof Book) || isBookBorrowed(bookTitle)) {
            return false;
        }
        LocalDate today = LocalDate.now();
        BorrowRecord record = new BorrowRecord(bookTitle, today, today.plusDays(7));
        member.addBorrowRecord(record);
        return true;
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param memberFullName The full name of the member.
     * @param bookTitle The title of the book.
     * @return The new due date if extension succeeds, or the old due date otherwise.
     */
    public LocalDate extendDueDate(String memberFullName, String bookTitle) {
        Member member = findMemberByFullName(memberFullName);
        if (member == null) {
            return null;
        }
        Optional<BorrowRecord> record = member.getBorrowRecords().stream()
                .filter(r -> r.getBookTitle().equals(bookTitle)).findFirst();
        if (record.isEmpty()) {
            return null;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.get().getDueDate())) {
            return record.get().getDueDate();
        }
        LocalDate newDueDate = record.get().getDueDate().plusDays(7);
        record.get().setDueDate(newDueDate);
        return newDueDate;
    }

    /**
     * Returns a borrowed book.
     * @param memberFullName The full name of the member.
     * @param bookTitle The title of the book.
     * @return True if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String memberFullName, String bookTitle) {
        Member member = findMemberByFullName(memberFullName);
        if (member == null) {
            return false;
        }
        Optional<BorrowRecord> record = member.getBorrowRecords().stream()
                .filter(r -> r.getBookTitle().equals(bookTitle)).findFirst();
        if (record.isEmpty()) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.get().getDueDate())) {
            return false;
        }
        return member.removeBorrowRecord(bookTitle);
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberFullName The full name of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooksForMember(String memberFullName) {
        Member member = findMemberByFullName(memberFullName);
        if (member == null) {
            return Collections.emptyList();
        }
        return member.listBorrowedBooks();
    }

    private Member findMemberByFullName(String fullName) {
        return members.stream()
                .filter(m -> (m.getFirstName() + " " + m.getSurname()).equals(fullName))
                .findFirst().orElse(null);
    }

    private Document findDocumentByTitle(String title) {
        return documents.stream()
                .filter(d -> d.getTitle().equals(title))
                .findFirst().orElse(null);
    }

    private boolean isBookBorrowed(String bookTitle) {
        return members.stream()
                .flatMap(m -> m.getBorrowRecords().stream())
                .anyMatch(r -> r.getBookTitle().equals(bookTitle));
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:31:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
