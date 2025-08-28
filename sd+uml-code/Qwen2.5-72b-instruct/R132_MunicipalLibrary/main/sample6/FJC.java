import java.util.*;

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
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Reject null or empty names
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
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Finds a member by their full name.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return The member object if found, null otherwise.
     */
    public Member findMemberByName(String firstName, String surname) {
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if ((member.getFirstName() + " " + member.getSurname()).equals(fullName)) {
                return member;
            }
        }
        return null;
    }

    /**
     * Finds a document by its title.
     * @param title The title of the document.
     * @return The document object if found, null otherwise.
     */
    public Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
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
     * Borrows a book from the library.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return True if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today, Library library) {
        if (borrowRecords.size() >= 3) {
            return false; // Member cannot borrow more than 3 books
        }
        Document doc = library.findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) {
            return false; // Only books can be borrowed
        }
        Book book = (Book) doc;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return false; // Book already borrowed
            }
        }
        // Create a new borrow record
        BorrowRecord record = new BorrowRecord(today, addDays(today, 7), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book to the library.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        while (iterator.hasNext()) {
            BorrowRecord record = iterator.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (!record.isOverdue(today)) {
                    iterator.remove(); // Remove the record if not overdue
                    return true;
                }
                return false; // Overdue books cannot be returned
            }
        }
        return false; // Book not found in borrow records
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new return due date if successful, the original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null; // Book not found in borrow records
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

    // Helper method to add days to a date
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
     * Extends the return due date for the book.
     * @param today The current date.
     * @return The new return due date if successful, the original due date otherwise.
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
     * @return True if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Helper method to add days to a date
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
 * Abstract base class for volumes.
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
2025-07-02 15:33:36
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample11\src\FJC.java:280: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample11\src\FJC.java:319: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
