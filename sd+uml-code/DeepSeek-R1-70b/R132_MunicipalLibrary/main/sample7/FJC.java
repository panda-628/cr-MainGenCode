import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * Represents a document in the library.
 */
abstract class Document {
    protected String title;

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
 * Represents a volume document, which can be a book, dictionary, or comic.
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
 * Represents a comic book.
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

/**
 * Represents a borrowing record.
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

    /**
     * Extends the return due date by seven days if today is on or before the current due date.
     * @param today The current date.
     * @return The new due date or the original due date if extension is not possible.
     */
    public Date extendDueDate(Date today) {
        if (today.before(returnDue) || today.equals(returnDue)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(returnDue);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            Date newDueDate = calendar.getTime();
            this.returnDue = newDueDate;
            return newDueDate;
        }
        return this.returnDue;
    }

    /**
     * Checks if the borrow record is overdue based on the given date.
     * @param today The date to check against.
     * @return True if the record is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }
}

/**
 * Represents a library member.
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

    /**
     * Attempts to borrow a book by title.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return True if the book was borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        // Check if the member already has 3 books
        if (this.borrowRecords.size() >= 3) {
            return false;
        }

        // Find the book in the library
        Book book = Library.findBookByTitle(bookTitle);
        if (book == null) {
            return false;
        }

        // Check if the book is available (not already borrowed)
        if (Library.isBookBorrowed(book)) {
            return false;
        }

        // Create a new borrow record
        Date dueDate = addSevenDays(today);
        BorrowRecord record = new BorrowRecord(today, dueDate, book);
        this.borrowRecords.add(record);
        return true;
    }

    /**
     * Attempts to return a borrowed book by title.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return True if the book was returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : this.borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false;
                }
                this.borrowRecords.remove(record);
                return true;
            }
        }
        return false;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date or the original date if extension is not possible.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : this.borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists all borrowed book titles by this member.
     * @return A list of book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : this.borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    private Date addSevenDays(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        return calendar.getTime();
    }
}

/**
 * Represents the library, managing members and documents.
 */
class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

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

    /**
     * Registers a new member.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return True if registration was successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() ||
                surname == null || surname.trim().isEmpty()) {
            return false;
        }

        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) &&
                    member.getSurname().equals(surname)) {
                return false;
            }
        }

        Member newMember = new Member(firstName, surname);
        this.members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        this.documents.add(doc);
    }

    private static Book findBookByTitle(String title) {
        for (Document doc : ((Library) Library.class).getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    private static boolean isBookBorrowed(Book book) {
        for (Member member : ((Library) Library.class).getMembers()) {
            for (BorrowRecord record : member.getBorrowRecords()) {
                if (record.getBook().equals(book)) {
                    return true;
                }
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:12:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample7\src\FJC.java:218: 错误: findBookByTitle(String) 在 Library 中是 private 访问控制
        Book book = Library.findBookByTitle(bookTitle);
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample7\src\FJC.java:224: 错误: isBookBorrowed(Book) 在 Library 中是 private 访问控制
        if (Library.isBookBorrowed(book)) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample7\src\FJC.java:351: 错误: 不兼容的类型: Class<Library>无法转换为Library
        for (Document doc : ((Library) Library.class).getDocuments()) {
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample7\src\FJC.java:360: 错误: 不兼容的类型: Class<Library>无法转换为Library
        for (Member member : ((Library) Library.class).getMembers()) {
                                               ^
4 个错误
=== END COMPILE LOG ===*/
