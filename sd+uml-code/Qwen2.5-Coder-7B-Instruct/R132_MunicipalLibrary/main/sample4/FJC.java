import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Library class to manage library operations.
 */
 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member if the name is valid and no duplicate exists.
     * @param firstName First name of the member.
     * @param surname Surname of the member.
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Adds a document to the library.
     * @param doc Document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Returns the set of members.
     * @return Set of members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Sets the set of members.
     * @param m Set of members to be set.
     */
    public void setMembers(Set<Member> m) {
        members = m;
    }

    /**
     * Returns the set of documents.
     * @return Set of documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Sets the set of documents.
     * @param d Set of documents to be set.
     */
    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

/**
 * Member class representing a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    /**
     * Constructor for Member.
     * @param firstName First name of the member.
     * @param surname Surname of the member.
     */
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Borrows a book if the book is available and the member has fewer than 3 books.
     * @param bookTitle Title of the book to be borrowed.
     * @param today Current date.
     * @return True if borrowing succeeds, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Book book = findBook(bookTitle);
        if (book == null || book.getBorrowRecord() != null || borrowRecords.size() >= 3) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, calculateReturnDue(today, book), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a book and deletes the corresponding borrow record.
     * @param bookTitle Title of the book to be returned.
     * @param today Current date.
     * @return True if returning succeeds, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findRecord(bookTitle);
        if (record == null || (!record.isOverdue(today) && today.before(record.getReturnDue()))) {
            borrowRecords.remove(record);
            return true;
        }
        return false;
    }

    /**
     * Extends the due date of a borrowed book if it hasn't passed the original due date.
     * @param bookTitle Title of the book whose due date is to be extended.
     * @param today Current date.
     * @return New due date if extension is successful, original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findRecord(bookTitle);
        if (record != null && today.before(record.getReturnDue())) {
            record.setReturnDue(calculateReturnDue(today, record.getBook()));
        }
        return record != null ? record.getReturnDue() : null;
    }

    /**
     * Lists all titles of books currently borrowed by the member.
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
     * Returns the first name of the member.
     * @return First name of the member.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of the member.
     * @param fn New first name.
     */
    public void setFirstName(String fn) {
        firstName = fn;
    }

    /**
     * Returns the surname of the member.
     * @return Surname of the member.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the surname of the member.
     * @param sn New surname.
     */
    public void setSurname(String sn) {
        surname = sn;
    }

    /**
     * Returns the list of borrow records.
     * @return List of borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Sets the list of borrow records.
     * @param br New list of borrow records.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        borrowRecords = br;
    }

    /**
     * Finds a borrow record by book title.
     * @param bookTitle Title of the book.
     * @return Borrow record if found, null otherwise.
     */
    private BorrowRecord findRecord(String bookTitle) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    /**
     * Finds a book by title.
     * @param bookTitle Title of the book.
     * @return Book if found, null otherwise.
     */
    private Book findBook(String bookTitle) {
        for (Document doc : Library.this.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle)) {
                return (Book) doc;
            }
        }
        return null;
    }

    /**
     * Calculates the return due date for a book.
     * @param today Current date.
     * @param book Book for which to calculate the return due date.
     * @return Return due date.
     */
    private Date calculateReturnDue(Date today, Book book) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        return calendar.getTime();
    }
}

/**
 * BorrowRecord class representing a borrow record.
 */
class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Constructor for BorrowRecord.
     * @param borrowingDate Date the book was borrowed.
     * @param returnDue Return due date for the book.
     * @param book Book associated with the borrow record.
     */
    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the due date by 7 days if the current date is before the original due date.
     * @param today Current date.
     * @return New due date.
     */
    public Date extendDueDate(Date today) {
        if (today.before(returnDue)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(returnDue);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            returnDue = calendar.getTime();
        }
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today Current date.
     * @return True if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    /**
     * Returns the borrowing date.
     * @return Borrowing date.
     */
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    /**
     * Sets the borrowing date.
     * @param d New borrowing date.
     */
    public void setBorrowingDate(Date d) {
        borrowingDate = d;
    }

    /**
     * Returns the return due date.
     * @return Return due date.
     */
    public Date getReturnDue() {
        return returnDue;
    }

    /**
     * Sets the return due date.
     * @param d New return due date.
     */
    public void setReturnDue(Date d) {
        returnDue = d;
    }

    /**
     * Returns the book.
     * @return Book associated with the borrow record.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book.
     * @param b New book.
     */
    public void setBook(Book b) {
        book = b;
    }
}

/**
 * Abstract Document class.
 */
abstract class Document {
    private String title;

    /**
     * Returns the title of the document.
     * @return Title of the document.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the document.
     * @param t New title.
     */
    public void setTitle(String t) {
        title = t;
    }
}

/**
 * Journal class inheriting from Document.
 */
class Journal extends Document {
    private Date publicationDate;

    /**
     * Returns the publication date of the journal.
     * @return Publication date of the journal.
     */
    public Date getPublicationDate() {
        return publicationDate;
    }

    /**
     * Sets the publication date of the journal.
     * @param d New publication date.
     */
    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

/**
 * Abstract Volume class inheriting from Document.
 */
abstract class Volume extends Document {
    private String author;

    /**
     * Returns the author of the volume.
     * @return Author of the volume.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the volume.
     * @param a New author.
     */
    public void setAuthor(String a) {
        author = a;
    }
}

/**
 * Book class inheriting from Volume.
 */
class Book extends Volume {
    private BorrowRecord borrowRecord;

    /**
     * Returns the borrow record associated with the book.
     * @return Borrow record.
     */
    public BorrowRecord getBorrowRecord() {
        return borrowRecord;
    }

    /**
     * Sets the borrow record associated with the book.
     * @param br New borrow record.
     */
    public void setBorrowRecord(BorrowRecord br) {
        borrowRecord = br;
    }
}

/**
 * Dictionary class inheriting from Volume.
 */
class Dictionary extends Volume {
}

/**
 * Comic class inheriting from Volume.
 */
class Comic extends Volume {
    private String recipientName;

    /**
     * Returns the recipient name of the comic.
     * @return Recipient name of the comic.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Sets the recipient name of the comic.
     * @param r New recipient name.
     */
    public void setRecipientName(String r) {
        recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:215: 错误: 不是封闭类: Library
        for (Document doc : Library.this.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
