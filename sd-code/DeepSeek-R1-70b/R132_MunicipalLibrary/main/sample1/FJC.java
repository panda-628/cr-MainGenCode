import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
}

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

    public String getRecipient() {
        return recipient;
    }
}

class BorrowRecord {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

class Member {
    private String firstName;
    private String lastName;
    private List<BorrowRecord> borrowedBooks;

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

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void addBorrowedBook(BorrowRecord record) {
        this.borrowedBooks.add(record);
    }

    public void removeBorrowedBook(BorrowRecord record) {
        this.borrowedBooks.remove(record);
    }
}

 class Library {
    private List<Document> documents;
    private List<Member> members;
    private List<BorrowRecord> borrowRecords;

    public Library() {
        this.documents = new ArrayList<>();
        this.members = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
    }

    /**
     * Registers a new member with the given first and last names.
     * @param firstName The member's first name.
     * @param lastName The member's last name.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, lastName);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        if (findDocumentByTitle(document.getTitle()) != null) {
            throw new IllegalArgumentException("Document with title already exists");
        }
        this.documents.add(document);
    }

    /**
     * Borrows a book for the specified member.
     * @param member The member borrowing the book.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(Member member, String bookTitle) {
        Document doc = findDocumentByTitle(bookTitle);
        if (doc == null || !(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return false;
            }
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowRecord record = new BorrowRecord(member, book, today, dueDate);
        borrowRecords.add(record);
        member.addBorrowedBook(record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param member The member who borrowed the book.
     * @param bookTitle The title of the book.
     * @return The new due date as a string in "yyyy-MM-dd" format, or null if extension is not possible.
     */
    public String extendDueDate(Member member, String bookTitle) {
        BorrowRecord record = findBorrowRecord(member, bookTitle);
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
     * Returns a borrowed book.
     * @param member The member returning the book.
     * @param bookTitle The title of the book.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(Member member, String bookTitle) {
        BorrowRecord record = findBorrowRecord(member, bookTitle);
        if (record == null) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }
        borrowRecords.remove(record);
        member.removeBorrowedBook(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for the specified member.
     * @param member The member to check.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(Member member) {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    private Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    private BorrowRecord findBorrowRecord(Member member, String bookTitle) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMember().equals(member) && record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:31:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
