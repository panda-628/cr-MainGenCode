import java.util.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Represents a library member
class Member {
    private String firstName;
    private String surname;
    private List<BorrowingRecord> borrowedBooks;

    public Member() {
        this.borrowedBooks = new ArrayList<>();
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

    public List<BorrowingRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowingRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public String getFullName() {
        return firstName + " " + surname;
    }
}

// Base class for all documents
abstract class Document {
    private String title;

public Document() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

// Represents a journal
class Journal extends Document {
    private Date publicationDate;

public Journal() {
    }
    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

// Base class for all volume types
abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

// Represents a book
class Book extends Volume {}
public Book() {
}

// Represents a dictionary
class Dictionary extends Volume {}
public Dictionary() {
}

// Represents a comic
class Comic extends Volume {
    private String recipient;

public Comic() {
    }
    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

// Represents a borrowing record
class BorrowingRecord {
    private Member member;
    private Book book;
    private Date borrowDate;
    private Date dueDate;

public BorrowingRecord() {
    }
    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

// Manages the library operations
 class Library {
    private Map<String, Document> documents;
    private Map<String, Member> members;
    private Map<Book, BorrowingRecord> currentBorrows;
    private List<BorrowingRecord> borrowingRecords;

    public Library() {
        this.documents = new HashMap<>();
        this.members = new HashMap<>();
        this.currentBorrows = new HashMap<>();
        this.borrowingRecords = new ArrayList<>();
    }

    /**
     * Registers a new member with the given first name and surname.
     * 
     * @param firstName The member's first name. Must not be null, empty, or whitespace.
     * @param surname The member's surname. Must not be null, empty, or whitespace.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName + " " + surname;
        if (members.containsKey(fullName)) {
            return false;
        }
        Member member = new Member();
        member.setFirstName(firstName);
        member.setSurname(surname);
        members.put(fullName, member);
        return true;
    }

    /**
     * Adds a document to the library.
     * 
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }

    /**
     * Allows a member to borrow a book if the conditions are met.
     * 
     * @param member The member attempting to borrow the book.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(Member member, String bookTitle) {
        if (member == null) {
            return false;
        }
        Document doc = documents.get(bookTitle);
        if (doc == null || !(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;
        if (currentBorrows.containsKey(book)) {
            return false;
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        BorrowingRecord record = new BorrowingRecord();
        record.setMember(member);
        record.setBook(book);
        Date today = new Date();
        record.setBorrowDate(today);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        Date dueDate = calendar.getTime();
        record.setDueDate(dueDate);
        currentBorrows.put(book, record);
        member.getBorrowedBooks().add(record);
        borrowingRecords.add(record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book by 7 days if the conditions are met.
     * 
     * @param member The member who borrowed the book.
     * @param bookTitle The title of the book.
     * @return The new due date as a string in "yyyy-MM-dd" format if successful, 
     * otherwise the original due date.
     */
    public String extendDueDate(Member member, String bookTitle) {
        if (member == null) {
            return null;
        }
        Document doc = documents.get(bookTitle);
        if (doc == null || !(doc instanceof Book)) {
            return null;
        }
        Book book = (Book) doc;
        BorrowingRecord record = currentBorrows.get(book);
        if (record == null || record.getMember() != member) {
            return null;
        }
        Date today = new Date();
        if (today.after(record.getDueDate())) {
            return new SimpleDateFormat("yyyy-MM-dd").format(record.getDueDate());
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(record.getDueDate());
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        Date newDueDate = calendar.getTime();
        record.setDueDate(newDueDate);
        return new SimpleDateFormat("yyyy-MM-dd").format(newDueDate);
    }

    /**
     * Allows a member to return a borrowed book if the conditions are met.
     * 
     * @param member The member returning the book.
     * @param bookTitle The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(Member member, String bookTitle) {
        if (member == null) {
            return false;
        }
        Document doc = documents.get(bookTitle);
        if (doc == null || !(doc instanceof Book)) {
            return false;
        }
        Book book = (Book) doc;
        BorrowingRecord record = currentBorrows.get(book);
        if (record == null || record.getMember() != member) {
            return false;
        }
        Date today = new Date();
        if (today.after(record.getDueDate())) {
            return false;
        }
        currentBorrows.remove(book);
        member.getBorrowedBooks().remove(record);
        return true;
    }

    /**
     * Retrieves a list of titles of books currently borrowed by the member.
     * 
     * @param member The member whose borrowed books are to be listed.
     * @return A list of book titles. If the member has no borrowed books, an empty list is returned.
     */
    public List<String> listBorrowedBooks(Member member) {
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> titles = new ArrayList<>();
        for (BorrowingRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:41:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
