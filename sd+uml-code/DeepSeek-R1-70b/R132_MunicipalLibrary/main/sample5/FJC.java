package librarysystem;

import java.time.LocalDate;
import java.util.*;

/**
 * This class represents a Library in the municipal library system.
 * It manages members and documents.
 */
class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Registers a new member with the given first name and surname.
     * 
     * @param firstName The member's first name
     * @param surname   The member's surname
     * @return true if registration is successful, false otherwise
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

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }
}

/**
 * Represents a Member of the library who can borrow books.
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

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Attempts to borrow a book by title.
     * 
     * @param bookTitle The title of the book to borrow
     * @param today     The current date
     * @return true if borrowing is successful, false otherwise
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        
        Book bookToBorrow = findAvailableBook(bookTitle, today);
        if (bookToBorrow == null) {
            return false;
        }
        
        BorrowRecord record = new BorrowRecord(today, bookToBorrow);
        borrowRecords.add(record);
        return true;
    }

    private Book findAvailableBook(String bookTitle, LocalDate today) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc instanceof Book) {
                Book book = (Book) doc;
                if (book.getTitle().equals(bookTitle) && !book.isBorrowed()) {
                    return book;
                }
            }
        }
        return null;
    }

    /**
     * Attempts to return a borrowed book by title.
     * 
     * @param bookTitle The title of the book to return
     * @param today     The current date
     * @return true if return is successful, false otherwise
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.getReturnDue().isAfter(today)) {
                    borrowRecords.remove(record);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Extends the due date for a borrowed book.
     * 
     * @param bookTitle The title of the book
     * @param today     The current date
     * @return The new due date if extension is allowed, otherwise the original due date
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (!record.getReturnDue().isAfter(today)) {
                    return record.getReturnDue();
                }
                LocalDate newDueDate = record.getReturnDue().plusDays(7);
                record.setReturnDue(newDueDate);
                return newDueDate;
            }
        }
        return null;
    }

    /**
     * Lists all borrowed book titles by this member.
     * 
     * @return A list of book titles
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }
}

/**
 * Represents a borrowing record for a book.
 */
class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    public BorrowRecord(LocalDate borrowingDate, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = borrowingDate.plusDays(7);
        this.book = book;
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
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
}

/**
 * Abstract base class for all documents in the library.
 */
abstract class Document {
    protected String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

/**
 * Represents a Journal document.
 */
class Journal extends Document {
    private LocalDate publicationDate;

    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }
}

/**
 * Abstract base class for all Volume documents.
 */
abstract class Volume extends Document {
    protected String author;

    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}

/**
 * Represents a Book document.
 */
class Book extends Volume {
    private boolean isBorrowed;

    public Book(String title, String author) {
        super(title, author);
        this.isBorrowed = false;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:11:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample5\src\FJC.java:104: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
1 个错误
=== END COMPILE LOG ===*/
