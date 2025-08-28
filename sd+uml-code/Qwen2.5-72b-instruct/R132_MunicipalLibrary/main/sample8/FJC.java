import java.util.*;
import java.text.SimpleDateFormat;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if ((member.getFirstName() + " " + member.getSurname()).equals(fullName)) {
                return false;
            }
        }
        Member newMember = new Member();
        newMember.setFirstName(firstName.trim());
        newMember.setSurname(surname.trim());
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
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    /**
     * Borrows a book from the library.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }
        Document doc = findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book) || isBookBorrowed((Book) doc)) {
            return false;
        }
        BorrowRecord record = new BorrowRecord();
        record.setBook((Book) doc);
        record.setBorrowingDate(today);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        record.setReturnDue(calendar.getTime());
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book to the library.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return false;
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new return due date if successful, the original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record.getReturnDue();
        }
        return record.extendDueDate(today);
    }

    /**
     * Lists all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper method to find a document by title
    private Document findDocumentByTitle(String title) {
        for (Document doc : Library.this.getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    // Helper method to check if a book is already borrowed
    private boolean isBookBorrowed(Book book) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().equals(book)) {
                return true;
            }
        }
        return false;
    }

    // Helper method to find a borrow record by book title
    private BorrowRecord findBorrowRecordByTitle(String title) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }

    // Getters and Setters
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
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Extends the return due date by 7 days.
     * @param today The current date.
     * @return The new return due date.
     */
    public Date extendDueDate(Date today) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(returnDue);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        returnDue = calendar.getTime();
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today The current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters and Setters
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
}

abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {}

class Dictionary extends Volume {}

class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:41
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample13\src\FJC.java:130: 错误: 不是封闭类: Library
        for (Document doc : Library.this.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
