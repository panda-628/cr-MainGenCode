import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

 class Library {
    private List<Document> documents = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    /**
     * Register a new member.
     * Validates that first name and surname are non-empty and not whitespace only.
     * Ensures no existing member has the same full name.
     * @param firstName First name of the member
     * @param surname Surname of the member
     * @return true if registration succeeded, false if validation failed or duplicate found
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && 
                member.getSurname().equals(surname)) {
                return false;
            }
        }
        
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    /**
     * Borrow a book and create a record.
     * Validates book exists, is borrowable (Book type), not already borrowed.
     * Checks member has fewer than 3 books borrowed.
     * @param member Member borrowing the book
     * @param bookTitle Title of the book to borrow
     * @return true if borrow succeeded, false otherwise
     */
    public boolean borrowBook(Member member, String bookTitle) {
        // Validate member can borrow
        if (member == null || bookTitle == null || member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        
        // Find book by title
        Book book = findBookByTitle(bookTitle);
        if (book == null || isBookBorrowed(book)) {
            return false;
        }
        
        // Create borrow record
        String today = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
        String dueDate = LocalDate.parse(today).plusDays(7).toString();
        BorrowRecord record = new BorrowRecord(member, book, today, dueDate);
        
        // Update relationships
        borrowRecords.add(record);
        member.addBorrowRecord(record);
        return true;
    }

    /**
     * Extend return due date for a borrowed book.
     * Validates today is on or before current due date.
     * @param member Member extending the due date
     * @param bookTitle Title of the book to extend
     * @return New due date (if extended) or current due date (if not extended)
     * @throws IllegalArgumentException if book not currently borrowed by member
     */
    public String extendDueDate(Member member, String bookTitle) {
        BorrowRecord record = findBorrowRecord(member, bookTitle);
        if (record == null) {
            throw new IllegalArgumentException("Member hasn't borrowed this book");
        }
        
        String today = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
        String currentDueDate = record.getDueDate();
        
        if (LocalDate.parse(today).isAfter(LocalDate.parse(currentDueDate))) {
            return currentDueDate;
        }
        
        String newDueDate = LocalDate.parse(currentDueDate).plusDays(7).toString();
        record.setDueDate(newDueDate);
        return newDueDate;
    }

    /**
     * Return a borrowed book.
     * Removes borrow record only if member currently has the book.
     * @param member Member returning the book
     * @param bookTitle Title of the book to return
     * @return true if return succeeded, false if book wasn't borrowed by member
     */
    public boolean returnBook(Member member, String bookTitle) {
        BorrowRecord record = findBorrowRecord(member, bookTitle);
        if (record == null) {
            return false;
        }
        
        borrowRecords.remove(record);
        member.removeBorrowRecord(record);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @param member Member to list books for
     * @return List of borrowed book titles (empty list if none)
     */
    public List<String> listBorrowedBookTitles(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper methods
    private Book findBookByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title) && doc instanceof Book) {
                return (Book) doc;
            }
        }
        return null;
    }

    private boolean isBookBorrowed(Book book) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().equals(book)) {
                return true;
            }
        }
        return false;
    }

    private BorrowRecord findBorrowRecord(Member member, String bookTitle) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMember().equals(member) && 
                record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    // Getters and setters
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowedBooks = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    // Maintain bidirectional relationship
    public void addBorrowRecord(BorrowRecord record) {
        borrowedBooks.add(record);
    }

    public void removeBorrowRecord(BorrowRecord record) {
        borrowedBooks.remove(record);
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

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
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

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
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

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

class BorrowRecord {
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Member member, Book book, String borrowDate, String dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getters and setters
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
2025-07-01 16:42:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
