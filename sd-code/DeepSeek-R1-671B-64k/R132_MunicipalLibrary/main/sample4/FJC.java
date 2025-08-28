import java.time.LocalDate;
import java.util.*;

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

class Book extends Volume {
    private BorrowRecord currentRecord;

public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }

    public BorrowRecord getCurrentRecord() {
        return currentRecord;
    }

    public void setCurrentRecord(BorrowRecord currentRecord) {
        this.currentRecord = currentRecord;
    }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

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

class Member {
    private String firstName;
    private String lastName;
    private List<BorrowRecord> borrowedRecords = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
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

    public List<BorrowRecord> getBorrowedRecords() {
        return borrowedRecords;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(firstName, member.firstName) && 
               Objects.equals(lastName, member.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}

class BorrowRecord {
    private Book book;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, Member member, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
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

 class Library {
    private Set<Member> members = new HashSet<>();
    private Map<String, Document> documentsByTitle = new HashMap<>();

    /**
     * Register a new member after validating name and uniqueness.
     * @param firstName First name of the member (non-blank)
     * @param lastName Last name of the member (non-blank)
     * @return true if registration succeeds, false if invalid name or duplicate member
     */
public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || 
            lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        String trimmedFirst = firstName.trim();
        String trimmedLast = lastName.trim();
        Member newMember = new Member(trimmedFirst, trimmedLast);
        return members.add(newMember); // Set handles uniqueness
    }

    /**
     * Add a new document to the library. Documents are uniquely identified by title.
     * @param document Document to be added
     */
    public void addDocument(Document document) {
        documentsByTitle.put(document.getTitle(), document);
    }

    /**
     * Borrow a book for a member after validating constraints.
     * @param bookTitle Title of the book to borrow
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return true if book is successfully borrowed, false otherwise
     */
    public boolean borrowBook(String bookTitle, String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return false;
        
        Document doc = documentsByTitle.get(bookTitle);
        if (!(doc instanceof Book)) return false; // Not a book
        
        Book book = (Book) doc;
        if (book.getCurrentRecord() != null) return false; // Already borrowed
        if (member.getBorrowedRecords().size() >= 3) return false; // Max books
        
        LocalDate today = LocalDate.now();
        BorrowRecord record = new BorrowRecord(book, member, today, today.plusDays(7));
        book.setCurrentRecord(record);
        member.getBorrowedRecords().add(record);
        return true;
    }

    /**
     * Extend the due date of a borrowed book if requested before/on the due date.
     * @param bookTitle Title of the borrowed book
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return New due date if extended, original due date if extension rejected
     */
    public LocalDate extendReturnDate(String bookTitle, String memberFirstName, String memberLastName) {
        BorrowRecord record = getActiveRecord(bookTitle, memberFirstName, memberLastName);
        if (record == null) return null;
        
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) return record.getDueDate();
        
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate;
    }

    /**
     * Return a borrowed book if not overdue and borrowed by the member.
     * @param bookTitle Title of the book to return
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return true if return succeeds, false if overdue or invalid return
     */
    public boolean returnBook(String bookTitle, String memberFirstName, String memberLastName) {
        BorrowRecord record = getActiveRecord(bookTitle, memberFirstName, memberLastName);
        if (record == null) return false;
        
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) return false; // Reject overdue return
        
        record.getBook().setCurrentRecord(null);
        record.getMember().getBorrowedRecords().remove(record);
        return true;
    }

    /**
     * List titles of all books currently borrowed by a member.
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return List of book titles (empty if none or member not found)
     */
    public List<String> listBorrowedBookTitles(String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return Collections.emptyList();
        
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : member.getBorrowedRecords()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper to find member by name
    private Member findMember(String firstName, String lastName) {
        return members.stream()
            .filter(m -> m.getFirstName().equals(firstName) && 
                         m.getLastName().equals(lastName))
            .findFirst()
            .orElse(null);
    }

    // Helper to fetch active borrow record for a book/member
    private BorrowRecord getActiveRecord(String bookTitle, String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) return null;
        
        Document doc = documentsByTitle.get(bookTitle);
        if (!(doc instanceof Book)) return null;
        
        Book book = (Book) doc;
        BorrowRecord record = book.getCurrentRecord();
        if (record == null || !record.getMember().equals(member)) return null;
        
        return record;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:26:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
