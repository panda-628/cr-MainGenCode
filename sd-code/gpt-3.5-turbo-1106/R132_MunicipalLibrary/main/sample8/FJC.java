import java.util.*;

// Member class
 class Member {
    private String firstName;
    private String lastName;
    private List<String> borrowedBooks;

    // Constructor
public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getter and Setter methods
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

    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<String> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    // Register a new member
    /**
     * Register a new member in the library.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return True if registration is successful, false otherwise.
     */
    public boolean registerNewMember(String firstName, String lastName) {
        // Check for null or empty strings
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        
        // Check for duplicate member
        for (Member member : Library.getMembers()) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }
        
        // Create new member
        Member newMember = new Member(firstName, lastName);
        Library.addMember(newMember);
        return true;
    }

    // Borrow a book and create a record in the system
    /**
     * Borrow a book from the library and create a record in the system.
     * @param bookTitle The title of the book to be borrowed.
     * @return True if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle) {
        // Check if member can borrow more books
        if (this.borrowedBooks.size() >= 3) {
            return false;
        }
        
        // Check if book is available for borrowing
        Document doc = Library.findDocumentByTitle(bookTitle);
        if (doc instanceof Book && !this.borrowedBooks.contains(bookTitle)) {
            // Create borrowed record
            BorrowedRecord record = new BorrowedRecord(this, doc, new Date(), new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000));
            Library.addBorrowedRecord(record);
            this.borrowedBooks.add(bookTitle);
            return true;
        } else {
            return false;
        }
    }
    
    // Extend a borrowed record’s return due date
    /**
     * Extend the return due date for a borrowed book.
     * @param bookTitle The title of the borrowed book.
     * @return The new due date after extension.
     */
    public Date extendDueDate(String bookTitle) {
        BorrowedRecord record = Library.findBorrowedRecordByTitleAndMember(bookTitle, this);
        if (record != null && new Date().before(record.getDueDate())) {
            record.setDueDate(new Date(record.getDueDate().getTime() + 7 * 24 * 60 * 60 * 1000));
            return record.getDueDate();
        } else {
            return record.getDueDate();
        }
    }
    
    // Return a book
    /**
     * Return a borrowed book to the library.
     * @param bookTitle The title of the book to be returned.
     * @return True if return is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle) {
        BorrowedRecord record = Library.findBorrowedRecordByTitleAndMember(bookTitle, this);
        if (record != null) {
            Library.removeBorrowedRecord(record);
            this.borrowedBooks.remove(bookTitle);
            return true;
        } else {
            return false;
        }
    }
    
    // List all borrowed book titles for a member
    /**
     * List all borrowed book titles for the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        return this.borrowedBooks;
    }
}


// Library class
 class Library {
    private static List<Member> members = new ArrayList<>();
    private static List<Document> documents = new ArrayList<>();
    private static List<BorrowedRecord> borrowedRecords = new ArrayList<>();
    
    // Getter and Setter methods
public Library() {
    }
    public static List<Member> getMembers() {
        return members;
    }

    public static void setMembers(List<Member> members) {
        Library.members = members;
    }

    public static List<Document> getDocuments() {
        return documents;
    }

    public static void setDocuments(List<Document> documents) {
        Library.documents = documents;
    }

    public static List<BorrowedRecord> getBorrowedRecords() {
        return borrowedRecords;
    }

    public static void setBorrowedRecords(List<BorrowedRecord> borrowedRecords) {
        Library.borrowedRecords = borrowedRecords;
    }
    
    // Helper methods to add and find objects
    public static void addMember(Member member) {
        members.add(member);
    }
    
    public static void addDocument(Document document) {
        documents.add(document);
    }
    
    public static void addBorrowedRecord(BorrowedRecord record) {
        borrowedRecords.add(record);
    }
    
    public static void removeBorrowedRecord(BorrowedRecord record) {
        borrowedRecords.remove(record);
    }
    
    public static Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }
    
    public static BorrowedRecord findBorrowedRecordByTitleAndMember(String title, Member member) {
        for (BorrowedRecord record : borrowedRecords) {
            if (record.getMember().equals(member) && record.getDocument().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }
}

// Document class
public abstract class Document {
    private String title;

    // Constructor
public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    // Getter and Setter methods
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

// Book class
 class Book extends Document {
    // Constructor
public Book() {
    }
    public Book(String title) {
        super(title);
    }
}

// BorrowedRecord class
 class BorrowedRecord {
    private Member member;
    private Document document;
    private Date borrowDate;
    private Date dueDate;

    // Constructor
public BorrowedRecord() {
    }
    public BorrowedRecord(Member member, Document document, Date borrowDate, Date dueDate) {
        this.member = member;
        this.document = document;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    // Getter and Setter methods
    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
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
/*=== COMPILE LOG ===
2025-06-29 14:51:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample8\src\FJC.java:204: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Document() {
}
