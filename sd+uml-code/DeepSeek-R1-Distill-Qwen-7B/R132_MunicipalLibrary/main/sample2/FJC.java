package com.examplelibrary;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

// Formatting for dates
private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
private static final Calendar calendar = Calendar.getInstance();

 class Library {
    private final Set<Member> members;
    private final Set<Document> documents;

    public Library() {
        members = new HashSet<>();
        documents = new HashSet<>();
    }

    /**
     * Register a new member.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return true if the registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty() ||
            firstName.contains(" ") || surname.contains(" ")) {
            return false;
        }

        // Check for duplicate members
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && 
                member.getSurname().equals(surname)) {
                return false;
            }
        }

        // Add the member
        members.add(new Member(firstName, surname, new ArrayList<BorrowRecord>()));

        return true;
    }

    /**
     * Add a new document to the library.
     * @param document The document to add.
     */
    public void addDocument<Document>(Document document) {
        if (documents.contains(document)) {
            throw new IllegalArgumentException("Document with this title already exists.");
        }
        documents.add(document);
    }

    /**
     * Get all members in the library.
     * @return Set of members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Set the members.
     * @param members The new set of members.
     */
    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    /**
     * Get all documents in the library.
     * @return Set of documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Set the documents.
     * @param documents The new set of documents.
     */
    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }
}

public abstract class Member {
    private final String firstName;
    private final String surname;
    private final List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname, List<BorrowRecord> borrowRecords) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = borrowRecords;
    }

    /**
     * Get the first name.
     * @return the first name.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name.
     * @param firstName the new first name.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Get the surname.
     * @return the surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the surname.
     * @param surname the new surname.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Get the list of borrowed books.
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
     * Set the list of borrowed books.
     * @param list the new list of borrowed books.
     */
    public void setBorrowedBookTitles(List<String> list) {
        borrowRecords.clear();
        borrowRecords.addAll(list);
    }

    /**
     * Get the list of borrow records.
     * @return List of borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Set the list of borrow records.
     * @param list the new list of borrow records.
     */
    public void setBorrowRecords(List<BorrowRecord> list) {
        this.borrowRecords = list;
    }
}

 interface Document {
    public String getTitle();
    public void setTitle(String title);
}

public abstract class Volume extends Document {
    public Volume(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume {
    public Book(String title) {
        super(title);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        super(title);
    }

    public String getAuthor() {
        return getTitle(); // Since author is not a separate field
    }

    public void setAuthor(String author) {
        super.setAuthor(author);
    }
}

 class Dictionary extends Volume {
    public Dictionary(String recipientName) {
        super(recipientName);
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        super.setRecipientName(recipientName);
    }

    public String getTitle() {
        return recipientName; // Assuming title is the recipient name
    }

    public void setTitle(String title) {
        super setTitle(title);
    }
}

 class Journal extends Document {
    public Journal(String publicationDate) {
        super();
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        super.setPublicationDate(publicationDate);
    }
}

 class BorrowRecord {
    private final Date borrowingDate;
    private final Date returnDue;
    private final Document document;
    private final Book book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Document document, Book book) {
        this.borrowningDate = borrowingDate;
        this.returnDue = returnDue;
        this.document = document;
        this.book = book;
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowningDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public boolean isOverdue(Date today) {
        return isOverdue(today);
    }

    public boolean isOverdue(Date today) {
        return today.toString().equals(sdf.format(returnDue));
        // Wait, no. To check if the current date is beyond the due date, we can compare the dates directly.
        return today >= returnDue;
    }
}

 class LibraryTest {
    // Test methods for the library class
    public static void main(String[] args) {
        // Example usage and testing of the library methods
        // This is a placeholder for testing, not part of the generated code
        System.out.println("Testing Library registration...");
        Library library = new Library();
        library.registerMember("John", "Doe");
        System.out.println("Member registered: " + library.getMembers());
        library.registerMember("Jane", "Smith");
        System.out.println("Member registered: " + library.getMembers());
        
        // Add a document
        String title = "Test Book";
        Document doc = new Book(title);
        library.addDocument(doc);
        System.out.println("Document added: " + library.getDocuments());
        
        // Borrow a book
        BorrowRecord record = library.borrowBook(doc, new Date());
        System.out.println("Borrowed record: " + record);
        
        // Extend due date
        Date today = new Date();
        Date newDue = record.extendDueDate(today);
        System.out.println("Extended due date: " + newDue);
        
        // Return a book
        record.returnBook();
        System.out.println("Borrowed record after return: " + record);
        
        // List borrowed books
        List<String> books = library.listBorrowedBookTitles();
        System.out.println("Borrowed books: " + books);
        
        // Cleanup
        library.addDocument(new Document());
        library.removeDocument(doc); // Assuming removeDocument is implemented
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:12: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                     ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:55: 错误: 需要'('
    public void addDocument<Document>(Document document) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:55: 错误: 非法的类型开始
    public void addDocument<Document>(Document document) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:235: 错误: 需要'.'
        super setTitle(title);
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample2\src\FJC.java:1: 错误: 隐式声明的类不应有程序包声明
package com.examplelibrary;
^
5 个错误
=== END COMPILE LOG ===*/
