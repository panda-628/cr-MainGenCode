import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Library {
    private Map<String, Document> documentsByTitle = new HashMap<>();
    private List<Member> members = new ArrayList<>();

    /**
     * Adds a new document to the library.
     * @param doc The document to be added
     * @return true if added successfully, false if title already exists
     */
public Library() {
    }
    public boolean addDocument(Document doc) {
        if (documentsByTitle.containsKey(doc.getTitle())) {
            return false;
        }
        documentsByTitle.put(doc.getTitle(), doc);
        return true;
    }

    /**
     * Registers a new member in the library.
     * @param firstName First name of the member
     * @param lastName Last name of the member
     * @return true if registration successful, false if invalid name or duplicate member
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || 
            firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && 
                member.getLastName().equals(lastName)) {
                return false;
            }
        }
        
        members.add(new Member(firstName, lastName));
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param member The member borrowing the book
     * @param title Title of the book to borrow
     * @param borrowDate Date of borrowing in "yyyy-MM-dd" format
     * @return true if successful, false if conditions not met
     */
    public boolean borrowBook(Member member, String title, String borrowDate) {
        if (member.getBorrowedRecords().size() >= 3) {
            return false;
        }
        
        Document doc = documentsByTitle.get(title);
        if (!(doc instanceof Book)) {
            return false;
        }
        
        Book book = (Book) doc;
        if (book.isBorrowed()) {
            return false;
        }
        
        LocalDate borrowLocalDate = LocalDate.parse(borrowDate);
        LocalDate originalDueDate = borrowLocalDate.plusDays(7);
        
        BorrowRecord record = new BorrowRecord(
            book, 
            borrowDate, 
            originalDueDate.toString(), 
            originalDueDate.toString()
        );
        
        book.setBorrowed(true);
        member.addBorrowRecord(record);
        return true;
    }

    /**
     * Extends the due date for a borrowed book.
     * @param member Member requesting extension
     * @param title Title of the borrowed book
     * @param today Current date in "yyyy-MM-dd" format
     * @return New due date if extended, current due date if extension denied
     */
    public String extendDueDate(Member member, String title, String today) {
        BorrowRecord record = member.getBorrowedRecordByTitle(title);
        if (record == null) {
            return null;
        }
        
        LocalDate currentDueDate = LocalDate.parse(record.getCurrentDueDate());
        LocalDate todayDate = LocalDate.parse(today);
        LocalDate originalDueDate = LocalDate.parse(record.getOriginalDueDate());
        
        if (todayDate.isAfter(originalDueDate)) {
            return record.getCurrentDueDate();
        }
        
        LocalDate newDueDate = currentDueDate.plusDays(7);
        record.setCurrentDueDate(newDueDate.toString());
        return newDueDate.toString();
    }

    /**
     * Returns a borrowed book.
     * @param member Member returning the book
     * @param title Title of the book to return
     * @return true if successful, false if member didn't borrow this book
     */
    public boolean returnBook(Member member, String title) {
        BorrowRecord record = member.getBorrowedRecordByTitle(title);
        if (record == null) {
            return false;
        }
        
        record.getBook().setBorrowed(false);
        member.removeBorrowRecord(record);
        return true;
    }

    /**
     * Gets all borrowed book titles for a member.
     * @param member Member whose borrowed books are requested
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBookTitles(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : member.getBorrowedRecords()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Getters for testing
    public Map<String, Document> getDocumentsByTitle() {
        return documentsByTitle;
    }

    public List<Member> getMembers() {
        return members;
    }
}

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
    private String publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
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
    private boolean borrowed;

public Book() {
        this.borrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.borrowed = false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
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

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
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

    public void addBorrowRecord(BorrowRecord record) {
        borrowedRecords.add(record);
    }

    public boolean removeBorrowRecord(BorrowRecord record) {
        return borrowedRecords.remove(record);
    }

    public BorrowRecord getBorrowedRecordByTitle(String title) {
        for (BorrowRecord record : borrowedRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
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

    public List<BorrowRecord> getBorrowedRecords() {
        return borrowedRecords;
    }

    public void setBorrowedRecords(List<BorrowRecord> borrowedRecords) {
        this.borrowedRecords = borrowedRecords;
    }
}

class BorrowRecord {
    private Book book;
    private String borrowDate;
    private String originalDueDate;
    private String currentDueDate;

    public BorrowRecord(Book book, String borrowDate, 
                       String originalDueDate, String currentDueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.originalDueDate = originalDueDate;
        this.currentDueDate = currentDueDate;
    }

    // Getters and setters
public BorrowRecord() {
    }
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getOriginalDueDate() {
        return originalDueDate;
    }

    public void setOriginalDueDate(String originalDueDate) {
        this.originalDueDate = originalDueDate;
    }

    public String getCurrentDueDate() {
        return currentDueDate;
    }

    public void setCurrentDueDate(String currentDueDate) {
        this.currentDueDate = currentDueDate;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:37:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
