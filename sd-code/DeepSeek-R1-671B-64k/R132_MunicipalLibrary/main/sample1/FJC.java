import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a document in the library system.
 * Documents are uniquely identified by their title.
 */
public abstract class Document {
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

/**
 * Represents a journal document.
 */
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

/**
 * Represents a volume document (abstract base for books, comics, etc).
 */
public abstract class Volume extends Document {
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

/**
 * Represents a book that can be borrowed.
 */
 class Book extends Volume {
    private boolean borrowed;

public Book() {
        this.borrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.borrowed = false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}

/**
 * Represents a comic (BD) with a specific recipient.
 */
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

/**
 * Represents a dictionary volume.
 */
 class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a library member with borrowing capabilities.
 */
 class Member {
    private String firstName;
    private String lastName;
    private Map<String, BorrowRecord> borrowedBooks = new HashMap<>();

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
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

    public Map<String, BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(Map<String, BorrowRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    /**
     * Represents a book borrowing record.
     */
    public static class BorrowRecord {
        private String bookTitle;
        private LocalDate borrowDate;
        private LocalDate dueDate;

        public BorrowRecord(String bookTitle, LocalDate borrowDate, LocalDate dueDate) {
            this.bookTitle = bookTitle;
            this.borrowDate = borrowDate;
            this.dueDate = dueDate;
        }

        public String getBookTitle() {
            return bookTitle;
        }

        public void setBookTitle(String bookTitle) {
            this.bookTitle = bookTitle;
        }

        public LocalDate getBorrowDate() {
            return borrowDate;
        }

        public void setBorrowDate(LocalDate borrowDate) {
            this.borrowDate = borrowDate;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }
    }
}eDate = dueDate;
        }
    }
}

/**
 * Manages the library system including documents and members.
 */
 class Library {
    private Map<String, Document> documents = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

public Library() {
    }
    public Map<String, Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Map<String, Document> documents) {
        this.documents = documents;
    }

    public Map<String, Member> getMembers() {
        return members;
    }

    public void setMembers(Map<String, Member> members) {
        this.members = members;
    }

    /**
     * Register a new member in the library system.
     *
     * @param firstName First name of the member
     * @param lastName  Last name of the member
     * @return true if registration is successful, false if invalid names or duplicate member
     */
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || 
            lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        
        String fullName = firstName + " " + lastName;
        if (members.containsKey(fullName)) {
            return false;
        }
        
        members.put(fullName, new Member(firstName, lastName));
        return true;
    }

    /**
     * Borrow a book and create a borrowing record.
     *
     * @param memberFullName Full name of the member (first + " " + last)
     * @param bookTitle      Title of the book to borrow
     * @return true if borrow is successful, false on failure
     */
    public boolean borrowBook(String memberFullName, String bookTitle) {
        Member member = members.get(memberFullName);
        if (member == null) return false;
        
        Document doc = documents.get(bookTitle);
        if (!(doc instanceof Book)) return false;
        
        Book book = (Book) doc;
        if (book.isBorrowed()) return false;
        
        if (member.getBorrowedBooks().size() >= 3) return false;
        
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        Member.BorrowRecord record = new Member.BorrowRecord(bookTitle, today, dueDate);
        
        book.setBorrowed(true);
        member.getBorrowedBooks().put(bookTitle, record);
        return true;
    }

    /**
     * Extend the due date of a borrowed book.
     *
     * @param memberFullName Full name of the member (first + " " + last)
     * @param bookTitle      Title of the borrowed book
     * @return New due date (yyyy-MM-dd) if extended, original due date if not extended
     */
    public String extendDueDate(String memberFullName, String bookTitle) {
        Member member = members.get(memberFullName);
        if (member == null) return null;
        
        Member.BorrowRecord record = member.getBorrowedBooks().get(bookTitle);
        if (record == null) return null;
        
        LocalDate today = LocalDate.now();
        if (!today.isAfter(record.getDueDate())) {
            record.setDueDate(record.getDueDate().plusDays(7));
        }
        return record.getDueDate().format(DATE_FORMATTER);
    }

    /**
     * Return a borrowed book and remove its borrowing record.
     *
     * @param memberFullName Full name of the member (first + " " + last)
     * @param bookTitle      Title of the book to return
     * @return true if return is successful, false if member hasn't borrowed the book
     */
    public boolean returnBook(String memberFullName, String bookTitle) {
        Member member = members.get(memberFullName);
        if (member == null) return false;
        
        if (!member.getBorrowedBooks().containsKey(bookTitle)) return false;
        
        Document doc = documents.get(bookTitle);
        if (doc instanceof Book) {
            ((Book) doc).setBorrowed(false);
        }
        
        member.getBorrowedBooks().remove(bookTitle);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     *
     * @param memberFullName Full name of the member (first + " " + last)
     * @return List of borrowed book titles (empty list if none)
     */
    public List<String> listBorrowedBooks(String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) return new ArrayList<>();
        return new ArrayList<>(member.getBorrowedBooks().keySet());
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:11:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample1\src\FJC.java:12: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample1\src\FJC.java:51: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Document() {
}
public Volume() {
}
