import java.util.*;
import java.text.SimpleDateFormat;
import java.util.stream.Collectors;

/**
 * Represents a library with members and documents.
 */
class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Registers a new member if the first name and surname are valid and unique.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return true if registration is successful, false otherwise.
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
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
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
     * Gets all members in the library.
     * @return A set of Member objects.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Sets the members of the library.
     * @param members The new set of members.
     */
    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    /**
     * Gets all documents in the library.
     * @return A set of Document objects.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Sets the documents of the library.
     * @param documents The new set of documents.
     */
    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }
}

/**
 * Represents a member of the library who can borrow books.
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
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if borrowing is successful, false otherwise.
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

    private Book findAvailableBook(String bookTitle) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc instanceof Book) {
                Book book = (Book) doc;
                if (book.getTitle().equals(bookTitle) && !isBookBorrowed(book)) {
                    return book;
                }
            }
        }
        return null;
    }

    private boolean isBookBorrowed(Book book) {
        for (Member member : Library.getInstance().getMembers()) {
            for (BorrowRecord record : member.getBorrowRecords()) {
                if (record.getBook().equals(book) && record.getReturnDue().after(new Date())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Attempts to return a borrowed book by title.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if return is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord recordToRemove = null;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.before(record.getReturnDue()) || today.equals(record.getReturnDue())) {
                    recordToRemove = record;
                    break;
                } else {
                    return false;
                }
            }
        }
        if (recordToRemove != null) {
            borrowRecords.remove(recordToRemove);
            return true;
        }
        return false;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date if extension is successful, otherwise the original due date.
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
     * Lists all titles of books currently borrowed by the member.
     * @return A list of book titles.
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
                .map(r -> r.getBook().getTitle())
                .collect(Collectors.toList());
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
        this.returnDue = new Date(borrowingDate.getTime() + 7 * 24 * 60 * 60 * 1000);
        this.book = book;
    }

    /**
     * Extends the return due date by 7 days if possible.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        if (today.before(returnDue) || today.equals(returnDue)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(returnDue);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            returnDue = calendar.getTime();
        }
        return returnDue;
    }

    /**
     * Checks if the record is overdue.
     * @param today The current date.
     * @return true if overdue, false otherwise.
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
 * Abstract base class for all documents.
 */
abstract class Document {
    private String title;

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
 * Abstract base class for volume documents.
 */
abstract class Volume extends Document {
    private String author;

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
2025-06-28 16:12:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample4\src\FJC.java:112: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R132_MunicipalLibrary_sample4\src\FJC.java:124: 错误: 找不到符号
        for (Member member : Library.getInstance().getMembers()) {
                                    ^
  符号:   方法 getInstance()
  位置: 类 Library
2 个错误
=== END COMPILE LOG ===*/
