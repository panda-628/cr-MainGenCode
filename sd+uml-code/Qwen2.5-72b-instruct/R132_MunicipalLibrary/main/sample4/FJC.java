import java.util.*;

/**
 * Represents a library that manages members and documents.
 */
 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member (must not be null, empty, or whitespace).
     * @param surname The surname of the member (must not be null, empty, or whitespace).
     * @return true if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if ((member.getFirstName() + " " + member.getSurname()).equals(fullName)) {
                return false;
            }
        }
        Member newMember = new Member(firstName.trim(), surname.trim());
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param doc The document to add (must not be null).
     */
    public void addDocument(Document doc) {
        if (doc != null) {
            documents.add(doc);
        }
    }

    // Getters and setters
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
}

/**
 * Represents a library member.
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
        Document doc = findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) {
            return false; // Only books can be borrowed
        }
        Book book = (Book) doc;
        if (isBookBorrowed(book)) {
            return false; // Book is already borrowed
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        Date returnDue = calendar.getTime();
        BorrowRecord record = new BorrowRecord(today, returnDue, book);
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
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return false; // Book not borrowed or overdue
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new return due date if successful, or the original due date if not.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record.getReturnDue(); // Extension not allowed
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
    private Document findDocumentByTitle(String title) {
        for (Document doc : Library.this.getDocuments()) {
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

    private BorrowRecord findBorrowRecordByTitle(String title) {
        for (BorrowRecord record : borrowRecords) {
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
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the return due date by 7 days.
     * @param today The current date.
     * @return The new return due date.
     */
    public Date extendDueDate(Date today) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(returnDue);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        returnDue = calendar.getTime();
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today The current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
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
 * Represents a document in the library.
 */
public abstract class Document {
    private String title;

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
 * Represents a journal.
 */
 class Journal extends Document {
    private Date publicationDate;

    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents a volume (abstract class).
 */
public abstract class Volume extends Document {
    private String author;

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
 * Represents a book.
 */
 class Book extends Volume {
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a dictionary.
 */
 class Dictionary extends Volume {
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic.
 */
 class Comic extends Volume {
    private String recipientName;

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
/*=== COMPILE LOG ===
2025-07-02 15:33:52
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample9\src\FJC.java:259: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample9\src\FJC.java:298: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample9\src\FJC.java:142: 错误: 不是封闭类: Library
        for (Document doc : Library.this.getDocuments()) {
                                   ^
3 个错误
=== END COMPILE LOG ===*/
