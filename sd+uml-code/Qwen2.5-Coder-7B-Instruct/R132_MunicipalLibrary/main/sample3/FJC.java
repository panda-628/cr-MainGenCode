import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a library system.
 */
 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member.
     * @param firstName First name of the member.
     * @param surname Surname of the member.
     * @return true if registration successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        Member existingMember = null;
        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getSurname().equalsIgnoreCase(surname)) {
                existingMember = member;
                break;
            }
        }
        if (existingMember != null) {
            return false;
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Adds a document to the library.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Gets the set of members.
     * @return Set of members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Sets the set of members.
     * @param m Set of members.
     */
    public void setMembers(Set<Member> m) {
        members = m;
    }

    /**
     * Gets the set of documents.
     * @return Set of documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Sets the set of documents.
     * @param d Set of documents.
     */
    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    /**
     * Constructs a new member.
     * @param firstName First name of the member.
     * @param surname Surname of the member.
     */
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Borrows a book.
     * @param bookTitle Title of the book to borrow.
     * @param today Current date.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Document document = null;
        for (Document doc : Library.this.getDocuments()) {
            if (doc.getTitle().equalsIgnoreCase(bookTitle)) {
                document = doc;
                break;
            }
        }
        if (document == null || document instanceof Dictionary || document instanceof Comic) {
            return false;
        }
        if (document instanceof Book) {
            for (BorrowRecord record : borrowRecords) {
                if (record.getBook() instanceof Book && record.getBook().getTitle().equalsIgnoreCase(bookTitle)) {
                    return false;
                }
            }
            Book book = (Book) document;
            borrowRecords.add(new BorrowRecord(today, new Date(today.getTime() + ChronoUnit.DAYS.toMillis(7)), book));
            return true;
        }
        return false;
    }

    /**
     * Returns a borrowed book.
     * @param bookTitle Title of the book to return.
     * @param today Current date.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equalsIgnoreCase(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false;
                }
                record.getBook().getLibrary().getDocuments().remove(record.getBook());
                borrowRecords.remove(record);
                return true;
            }
        }
        return false;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle Title of the book.
     * @param today Current date.
     * @return New return due date or current due date if extension is not possible.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equalsIgnoreCase(bookTitle) && !record.isOverdue(today)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists all borrowed book titles.
     * @return List of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    /**
     * Gets the first name of the member.
     * @return First name of the member.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of the member.
     * @param fn First name of the member.
     */
    public void setFirstName(String fn) {
        firstName = fn;
    }

    /**
     * Gets the surname of the member.
     * @return Surname of the member.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the surname of the member.
     * @param sn Surname of the member.
     */
    public void setSurname(String sn) {
        surname = sn;
    }

    /**
     * Gets the list of borrow records.
     * @return List of borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Sets the list of borrow records.
     * @param br List of borrow records.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        borrowRecords = br;
    }
}

/**
 * Represents a borrow record.
 */
class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Constructs a new borrow record.
     * @param borrowingDate Date the book was borrowed.
     * @param returnDue Due return date.
     * @param book Book borrowed.
     */
    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the due date by 7 days.
     * @param today Current date.
     * @return New due date.
     */
    public Date extendDueDate(Date today) {
        returnDue = new Date(today.getTime() + ChronoUnit.DAYS.toMillis(7));
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today Current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    /**
     * Gets the borrowing date.
     * @return Borrowing date.
     */
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    /**
     * Sets the borrowing date.
     * @param d Borrowing date.
     */
    public void setBorrowingDate(Date d) {
        borrowingDate = d;
    }

    /**
     * Gets the return due date.
     * @return Return due date.
     */
    public Date getReturnDue() {
        return returnDue;
    }

    /**
     * Sets the return due date.
     * @param d Return due date.
     */
    public void setReturnDue(Date d) {
        returnDue = d;
    }

    /**
     * Gets the book.
     * @return Book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book.
     * @param b Book.
     */
    public void setBook(Book b) {
        book = b;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

    /**
     * Constructs a new document.
     * @param title Title of the document.
     */
    public Document(String title) {
        this.title = title;
    }

    /**
     * Gets the title of the document.
     * @return Title of the document.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the document.
     * @param t Title of the document.
     */
    public void setTitle(String t) {
        title = t;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private Date publicationDate;

    /**
     * Constructs a new journal.
     * @param title Title of the journal.
     * @param publicationDate Date of publication.
     */
    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    /**
     * Gets the date of publication.
     * @return Date of publication.
     */
    public Date getPublicationDate() {
        return publicationDate;
    }

    /**
     * Sets the date of publication.
     * @param d Date of publication.
     */
    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    private String author;

    /**
     * Constructs a new volume.
     * @param title Title of the volume.
     * @param author Author of the volume.
     */
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    /**
     * Gets the author of the volume.
     * @return Author of the volume.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the volume.
     * @param a Author of the volume.
     */
    public void setAuthor(String a) {
        author = a;
    }
}

/**
 * Represents a book in the library.
 */
class Book extends Volume {
    private Library library;

    /**
     * Constructs a new book.
     * @param title Title of the book.
     * @param author Author of the book.
     * @param library Library that holds the book.
     */
    public Book(String title, String author, Library library) {
        super(title, author);
        this.library = library;
    }
}

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Volume {
    private Library library;

    /**
     * Constructs a new dictionary.
     * @param title Title of the dictionary.
     * @param author Author of the dictionary.
     * @param library Library that holds the dictionary.
     */
    public Dictionary(String title, String author, Library library) {
        super(title, author);
        this.library = library;
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;
    private Library library;

    /**
     * Constructs a new comic.
     * @param title Title of the comic.
     * @param author Author of the comic.
     * @param recipientName Recipient of the comic.
     * @param library Library that holds the comic.
     */
    public Comic(String title, String author, String recipientName, Library library) {
        super(title, author);
        this.recipientName = recipientName;
        this.library = library;
    }

    /**
     * Gets the recipient name of the comic.
     * @return Recipient name of the comic.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Sets the recipient name of the comic.
     * @param r Recipient name of the comic.
     */
    public void setRecipientName(String r) {
        recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:108: 错误: 不是封闭类: Library
        for (Document doc : Library.this.getDocuments()) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:124: 错误: 找不到符号
            borrowRecords.add(new BorrowRecord(today, new Date(today.getTime() + ChronoUnit.DAYS.toMillis(7)), book));
                                                                                                ^
  符号:   方法 toMillis(int)
  位置: 类型为ChronoUnit的变量 DAYS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:142: 错误: 找不到符号
                record.getBook().getLibrary().getDocuments().remove(record.getBook());
                                ^
  符号:   方法 getLibrary()
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:252: 错误: 找不到符号
        returnDue = new Date(today.getTime() + ChronoUnit.DAYS.toMillis(7));
                                                              ^
  符号:   方法 toMillis(int)
  位置: 类型为ChronoUnit的变量 DAYS
4 个错误
=== END COMPILE LOG ===*/
