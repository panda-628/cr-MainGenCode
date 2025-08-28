import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library system with members and documents.
 */
 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     *
     * @param firstName The first name of the member (must be non-null, non-empty, and not whitespace).
     * @param surname   The surname of the member (must be non-null, non-empty, and not whitespace).
     * @return true if the member is successfully registered, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Invalid input
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if ((member.getFirstName() + " " + member.getSurname()).equals(fullName)) {
                return false; // Duplicate member
            }
        }
        Member newMember = new Member(firstName.trim(), surname.trim());
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library.
     *
     * @param doc The document to be added (must be non-null).
     */
    public void addDocument(Document doc) {
        if (doc != null) {
            documents.add(doc);
        }
    }

    public Set<Member> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    public void setMembers(Set<Member> members) {
        this.members = new HashSet<>(members);
    }

    public Set<Document> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = new HashSet<>(documents);
    }

    /**
     * Finds a document by its title.
     *
     * @param title The title of the document to find.
     * @return The document if found, null otherwise.
     */
    public Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }
}

/**
 * Represents a member of the library.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Allows a member to borrow a book.
     *
     * @param bookTitle The title of the book to borrow.
     * @param today     The current date.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) {
            return false; // Borrowing limit reached
        }
        Library library = new Library(); // Assuming access to the library instance
        Document doc = library.findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) {
            return false; // Not a book
        }
        Book book = (Book) doc;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().equals(book)) {
                return false; // Already borrowed
            }
        }
        BorrowRecord record = new BorrowRecord(today, today.plusDays(7), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Allows a member to return a borrowed book.
     *
     * @param bookTitle The title of the book to return.
     * @param today     The current date.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        while (iterator.hasNext()) {
            BorrowRecord record = iterator.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false; // Overdue, cannot return
                }
                iterator.remove();
                return true;
            }
        }
        return false; // Book not borrowed
    }

    /**
     * Extends the return due date of a borrowed book.
     *
     * @param bookTitle The title of the book to extend.
     * @param today     The current date.
     * @return The new due date if the extension is successful, null otherwise.
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (!record.isOverdue(today)) {
                    return record.extendDueDate(today);
                }
                return record.getReturnDue(); // Extension denied
            }
        }
        return null; // Book not borrowed
    }

    /**
     * Lists all borrowed book titles for the member.
     *
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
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
        return Collections.unmodifiableList(borrowRecords);
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = new ArrayList<>(borrowRecords);
    }
}

/**
 * Represents a borrow record for a book.
 */
 class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    public BorrowRecord(LocalDate borrowingDate, LocalDate returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the return due date by seven days.
     *
     * @param today The current date.
     * @return The new return due date.
     */
    public LocalDate extendDueDate(LocalDate today) {
        returnDue = returnDue.plusDays(7);
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     *
     * @param today The current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(LocalDate returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

/**
 * Abstract base class for all documents.
 */
public abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a journal.
 */
 class Journal extends Document {
    private LocalDate publicationDate;

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Abstract base class for volumes.
 */
public abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a book.
 */
 class Book extends Volume {
}

/**
 * Represents a dictionary.
 */
 class Dictionary extends Volume {
}

/**
 * Represents a comic.
 */
 class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:39
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample12\src\FJC.java:258: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample12\src\FJC.java:288: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
