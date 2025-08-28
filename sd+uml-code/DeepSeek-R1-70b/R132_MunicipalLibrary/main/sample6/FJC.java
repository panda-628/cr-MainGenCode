import java.util.*;
import java.text.SimpleDateFormat;

/**
 * Represents a municipal library managing members and documents.
 */
class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Registers a new member if the provided details are valid.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return True if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty()) {
            return false;
        }
        Member newMember = new Member(firstName, surname);
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && 
                member.getSurname().equals(surname)) {
                return false;
            }
        }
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

    // Getters and Setters
    public Set<Member> getMembers() { return members; }
    public void setMembers(Set<Member> members) { this.members = members; }
    public Set<Document> getDocuments() { return documents; }
    public void setDocuments(Set<Document> documents) { this.documents = documents; }
}

/**
 * Represents a library member who can borrow books.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    /**
     * Attempts to borrow a book by title.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return True if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Book bookToBorrow = findAvailableBook(bookTitle);
        if (bookToBorrow == null) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, bookToBorrow);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Attempts to return a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return True if return is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord recordToRemove = null;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                recordToRemove = record;
                break;
            }
        }
        if (recordToRemove == null) {
            return false;
        }
        if (recordToRemove.isOverdue(today)) {
            return false;
        }
        borrowRecords.remove(recordToRemove);
        return true;
    }

    /**
     * Extends the due date of a borrowed book if possible.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date or the original due date if extension isn't possible.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists all titles of books currently borrowed by this member.
     * @return A list of book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper method to find an available book
    private Book findAvailableBook(String title) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc instanceof Book) {
                Book book = (Book) doc;
                if (book.getTitle().equals(title) && !isBookBorrowed(book)) {
                    return book;
                }
            }
        }
        return null;
    }

    // Helper method to check if a book is already borrowed
    private boolean isBookBorrowed(Book book) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook() == book) {
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> borrowRecords) { this.borrowRecords = borrowRecords; }
}

/**
 * Represents a record of a borrowed book.
 */
class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public BorrowRecord(Date borrowingDate, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = new Date(borrowingDate.getTime() + 7L * 24L * 60L * 60L * 1000L);
        this.book = book;
    }

    /**
     * Extends the return due date by 7 days if possible.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        if (today.before(returnDue) || today.equals(returnDue)) {
            return new Date(returnDue.getTime() + 7L * 24L * 60L * 60L * 1000L);
        }
        return returnDue;
    }

    /**
     * Checks if the record is overdue.
     * @param today The current date.
     * @return True if overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters and Setters
    public Date getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(Date borrowingDate) { this.borrowingDate = borrowingDate; }
    public Date getReturnDue() { return returnDue; }
    public void setReturnDue(Date returnDue) { this.returnDue = returnDue; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}

/**
 * Abstract class representing a document in the library.
 */
abstract class Document {
    protected String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

/**
 * Represents a journal document.
 */
class Journal extends Document {
    private Date publicationDate;

    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public Date getPublicationDate() { return publicationDate; }
    public void setPublicationDate(Date publicationDate) { this.publicationDate = publicationDate; }
}

/**
 * Abstract class representing a volume document.
 */
abstract class Volume extends Document {
    protected String author;

    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}

/**
 * Represents a book volume.
 */
class Book extends Volume {
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a dictionary volume.
 */
class Dictionary extends Volume {
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic volume.
 */
class Comic extends Volume {
    private String recipientName;

    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
}
/*=== COMPILE LOG ===
2025-06-28 16:11:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample6\src\FJC.java:139: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
1 个错误
=== END COMPILE LOG ===*/
