import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

 class Library {
    private Map<String, Document> documentsByTitle = new HashMap<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowRecord> activeBorrowRecords = new ArrayList<>();

    /**
     * Register a new member with validation for name format and duplicates.
     * @param firstName Member's first name
     * @param surname Member's surname
     * @return true if registration succeeded, false otherwise
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        
        boolean duplicateExists = members.stream()
            .anyMatch(m -> m.getFirstName().equals(firstName) && m.getSurname().equals(surname));
        if (duplicateExists) {
            return false;
        }
        
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Borrow a book with validation for member status, book type, and availability.
     * @param member Borrowing member
     * @param title Title of book to borrow
     * @param currentDate Borrow date in "yyyy-MM-dd" format
     * @return true if borrow succeeded, false otherwise
     */
    public boolean borrowBook(Member member, String title, String currentDate) {
        if (!members.contains(member) || getBorrowedBookCountForMember(member) >= 3) {
            return false;
        }
        
        Document doc = documentsByTitle.get(title);
        if (doc == null || !(doc instanceof Book) || isBookBorrowed(title)) {
            return false;
        }
        
        try {
            LocalDate borrowDate = LocalDate.parse(currentDate);
            LocalDate dueDate = borrowDate.plusDays(7);
            activeBorrowRecords.add(new BorrowRecord((Book) doc, member, currentDate, dueDate.toString()));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Extend a book's due date if requested before/on original due date.
     * @param member Member extending loan
     * @param title Title of book to extend
     * @param currentDate Current date in "yyyy-MM-dd" format
     * @return New due date if extended, original due date otherwise
     */
    public String extendDueDate(Member member, String title, String currentDate) {
        BorrowRecord record = findBorrowRecord(member, title);
        if (record == null) {
            return null;
        }
        
        try {
            LocalDate current = LocalDate.parse(currentDate);
            LocalDate dueDate = LocalDate.parse(record.getDueDate());
            
            if (!current.isAfter(dueDate)) {
                dueDate = dueDate.plusDays(7);
                record.setDueDate(dueDate.toString());
            }
            return record.getDueDate();
        } catch (DateTimeParseException e) {
            return record.getDueDate();
        }
    }

    /**
     * Return a borrowed book.
     * @param member Returning member
     * @param title Title of book to return
     * @return true if return succeeded, false otherwise
     */
    public boolean returnBook(Member member, String title) {
        BorrowRecord record = findBorrowRecord(member, title);
        if (record == null) {
            return false;
        }
        activeBorrowRecords.remove(record);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @param member Member to query
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBookTitlesForMember(Member member) {
        return activeBorrowRecords.stream()
            .filter(record -> record.getMember().equals(member))
            .map(record -> record.getBook().getTitle())
            .collect(Collectors.toList());
    }

    // Helper methods
    private BorrowRecord findBorrowRecord(Member member, String title) {
        return activeBorrowRecords.stream()
            .filter(br -> br.getMember().equals(member) && br.getBook().getTitle().equals(title))
            .findFirst()
            .orElse(null);
    }

    public int getBorrowedBookCountForMember(Member member) {
        return (int) activeBorrowRecords.stream()
            .filter(br -> br.getMember().equals(member))
            .count();
    }

    public boolean isBookBorrowed(String title) {
        return activeBorrowRecords.stream()
            .anyMatch(br -> br.getBook().getTitle().equals(title));
    }

    public void addDocument(Document document) {
        documentsByTitle.putIfAbsent(document.getTitle(), document);
    }
    
    // Getters and setters
    public Map<String, Document> getDocumentsByTitle() {
        return documentsByTitle;
    }

    public void setDocumentsByTitle(Map<String, Document> documentsByTitle) {
        this.documentsByTitle = documentsByTitle;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public List<BorrowRecord> getActiveBorrowRecords() {
        return activeBorrowRecords;
    }

    public void setActiveBorrowRecords(List<BorrowRecord> activeBorrowRecords) {
        this.activeBorrowRecords = activeBorrowRecords;
    }
}

class Document {
    private String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    // Getters and setters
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

    // Getters and setters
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

    // Getters and setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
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

    // Getters and setters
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

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    // Getters and setters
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
}

class BorrowRecord {
    private Book book;
    private Member member;
    private String borrowDate;
    private String dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, Member member, String borrowDate, String dueDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getters and setters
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

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:37:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
