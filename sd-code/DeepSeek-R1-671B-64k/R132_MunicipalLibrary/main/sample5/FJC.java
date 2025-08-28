import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Library {
    private Map<String, Document> documentsMap = new HashMap<>();
    private Map<String, Member> membersMap = new HashMap<>();
    
    /**
     * Register a new member.
     * @param firstName the first name of the member
     * @param surname the surname of the member
     * @return true if the member is successfully registered, false if registration is rejected (due to blank name or duplicate full name)
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        String fName = firstName.trim();
        String sName = surname.trim();
        String fullName = fName + " " + sName;
        if (membersMap.containsKey(fullName)) {
            return false;
        }
        membersMap.put(fullName, new Member(fName, sName));
        return true;
    }
    
    /**
     * Borrow a book for a member.
     * @param member the member who wants to borrow the book
     * @param bookTitle the title of the book to borrow
     * @return true if the book is borrowed successfully, false otherwise (if book not found, not borrowable, already borrowed, or member has 3 books)
     */
    public boolean borrowBook(Member member, String bookTitle) {
        Document doc = documentsMap.get(bookTitle);
        if (!(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;
        if (book.isBorrowed() || member.getBorrowedCount() >= 3) {
            return false;
        }
        LocalDate today = LocalDate.now();
        BorrowRecord record = new BorrowRecord(book, today, today.plusDays(7));
        member.addBorrowRecord(record);
        book.setBorrowed(true);
        return true;
    }
    
    /**
     * Extend the due date of a borrowed book for a member.
     * @param member the member who wants to extend
     * @param bookTitle the title of the book to extend
     * @return the new due date in "yyyy-MM-dd" format if extended, the current due date if extension is refused (today is after due date), or null if book not borrowed by member
     */
    public String extendDueDate(Member member, String bookTitle) {
        BorrowRecord record = member.getBorrowRecordByTitle(bookTitle);
        if (record == null) {
            return null;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }
    
    /**
     * Return a borrowed book by a member.
     * @param member the member returning the book
     * @param bookTitle the title of the book
     * @return true if the book is returned successfully (on time), false if return is rejected (member hasn't borrowed or returning after due date)
     */
    public boolean returnBook(Member member, String bookTitle) {
        BorrowRecord record = member.getBorrowRecordByTitle(bookTitle);
        if (record == null) {
            return false;
        }
        if (LocalDate.now().isAfter(record.getDueDate())) {
            return false;
        }
        record.getBook().setBorrowed(false);
        member.removeBorrowRecord(record);
        return true;
    }
    
    /**
     * List all borrowed book titles for a member.
     * @param member the member
     * @return a list of book titles that the member is currently borrowing (empty list if none)
     */
    public List<String> listBorrowedBooks(Member member) {
        return member.getBorrowedBookTitles();
    }
    
    public void addDocument(Document doc) {
        if (doc != null) {
            documentsMap.put(doc.getTitle(), doc);
        }
    }
    
    public Member getMember(String fullName) {
        return membersMap.get(fullName);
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
    private String surname;
    private List<BorrowRecord> borrowedRecords = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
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

    public void addBorrowRecord(BorrowRecord record) {
        borrowedRecords.add(record);
    }

    public boolean removeBorrowRecord(BorrowRecord record) {
        return borrowedRecords.remove(record);
    }

    public BorrowRecord getBorrowRecordByTitle(String title) {
        for (BorrowRecord record : borrowedRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }

    public List<String> getBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowedRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    public int getBorrowedCount() {
        return borrowedRecords.size();
    }
}

class BorrowRecord {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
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
/*=== COMPILE LOG ===
2025-07-01 16:41:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
