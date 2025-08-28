import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<BorrowingRecord> getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) { this.borrowedBooks = borrowedBooks; }

    public void addBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.add(record);
    }

    public void removeBorrowedBook(BorrowingRecord record) {
        this.borrowedBooks.remove(record);
    }

    public String getFullName() {
        return firstName + " " + surname;
    }
}

abstract class Document {
    protected String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate publicationDate) { this.publicationDate = publicationDate; }
}

abstract class Volume extends Document {
    protected String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}

class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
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

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
}

class BorrowingRecord {
    private Member member;
    private String bookTitle;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowingRecord() {
    }
    public BorrowingRecord(Member member, String bookTitle, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}

 class Library {
    private Map<String, Member> members;
    private Map<String, Document> documents;
    private Map<String, BorrowingRecord> borrowedBooks;

    public Library() {
        this.members = new HashMap<>();
        this.documents = new HashMap<>();
        this.borrowedBooks = new HashMap<>();
    }

    /**
     * Registers a new member with the library.
     * @param firstName The member's first name. Must not be null or empty.
     * @param surname The member's surname. Must not be null or empty.
     * @return true if the member was successfully registered, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        if (members.containsKey(fullName)) {
            return false;
        }
        Member member = new Member(firstName, surname);
        members.put(fullName, member);
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param document The document to add. Cannot be null.
     * @return true if the document was added successfully, false otherwise.
     */
    public boolean addDocument(Document document) {
        if (document == null) {
            return false;
        }
        String title = document.getTitle();
        if (documents.containsKey(title)) {
            return false;
        }
        documents.put(title, document);
        return true;
    }

    /**
     * Allows a member to borrow a book if possible.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book was borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String firstName, String surname, String bookTitle) {
        String fullName = firstName + " " + surname;
        Member member = members.get(fullName);
        if (member == null) {
            return false;
        }

        Document doc = documents.get(bookTitle);
        if (!(doc instanceof Book)) {
            return false;
        }

        if (borrowedBooks.containsKey(bookTitle)) {
            return false;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }

        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowingRecord record = new BorrowingRecord(member, bookTitle, today, dueDate);
        member.addBorrowedBook(record);
        borrowedBooks.put(bookTitle, record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book if possible.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @param bookTitle The title of the book.
     * @return The new due date as a string in "yyyy-MM-dd" format, or the original due date if extension was not possible.
     */
    public String extendDueDate(String firstName, String surname, String bookTitle) {
        String fullName = firstName + " " + surname;
        Member member = members.get(fullName);
        if (member == null) {
            return null;
        }

        BorrowingRecord record = borrowedBooks.get(bookTitle);
        if (record == null) {
            return null;
        }

        if (!record.getMember().getFullName().equals(fullName)) {
            return record.getDueDate().toString();
        }

        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().toString();
        } else {
            LocalDate newDueDate = record.getDueDate().plusDays(7);
            record.setDueDate(newDueDate);
            return newDueDate.toString();
        }
    }

    /**
     * Allows a member to return a borrowed book.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @param bookTitle The title of the book to return.
     * @return true if the book was returned successfully, false otherwise.
     */
    public boolean returnBook(String firstName, String surname, String bookTitle) {
        String fullName = firstName + " " + surname;
        Member member = members.get(fullName);
        if (member == null) {
            return false;
        }

        BorrowingRecord record = borrowedBooks.get(bookTitle);
        if (record == null) {
            return false;
        }

        if (!record.getMember().getFullName().equals(fullName)) {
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
     * Lists all books currently borrowed by a member.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return A list of book titles borrowed by the member.
     */
    public List<String> listBorrowedBooks(String firstName, String surname) {
        String fullName = firstName + " " + surname;
        Member member = members.get(fullName);
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> titles = new ArrayList<>();
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBookTitle());
        }
        return titles;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:27:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
