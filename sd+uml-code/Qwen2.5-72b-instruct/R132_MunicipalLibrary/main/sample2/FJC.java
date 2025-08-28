import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a library that manages members and documents.
 */
 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Invalid input
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    // Getters and setters
    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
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
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Borrowing limit reached
        }
        Document doc = findDocument(bookTitle);
        if (!(doc instanceof Book)) {
            return false; // Not a book
        }
        Book book = (Book) doc;
        if (isBookBorrowed(book)) {
            return false; // Already borrowed
        }
        BorrowRecord record = new BorrowRecord(today, addDays(today, 7), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Allows a member to return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return false; // Not borrowed or overdue
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date if successful, or the original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record != null ? record.getReturnDue() : null;
        }
        return record.extendDueDate(today);
    }

    /**
     * Lists all borrowed book titles for the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper methods
    private Document findDocument(String title) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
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

    private BorrowRecord findBorrowRecord(String bookTitle) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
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

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }
}

/**
 * Represents a borrow record for a book.
 */
 class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the due date by 7 days if the request is valid.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        if (!isOverdue(today)) {
            returnDue = addDays(returnDue, 7);
        }
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today The current date.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }

    // Getters and setters
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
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
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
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
 class Book extends Volume {}

/**
 * Represents a dictionary.
 */
 class Dictionary extends Volume {}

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
2025-07-02 15:33:48
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample7\src\FJC.java:267: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample7\src\FJC.java:297: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample7\src\FJC.java:137: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
3 个错误
=== END COMPILE LOG ===*/
