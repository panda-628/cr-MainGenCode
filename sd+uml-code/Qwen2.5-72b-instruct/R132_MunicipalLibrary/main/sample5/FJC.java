import java.util.*;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member (non-null, non-empty).
     * @param surname The surname of the member (non-null, non-empty).
     * @return true if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Invalid input
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if (member.getFirstName().equals(firstName.trim()) && member.getSurname().equals(surname.trim())) {
                return false; // Duplicate member
            }
        }
        Member newMember = new Member(firstName.trim(), surname.trim());
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param doc The document to add (non-null).
     */
    public void addDocument(Document doc) {
        if (doc != null) {
            documents.add(doc);
        }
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

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Allows a member to borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if borrowing succeeds, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Maximum limit reached
        }
        Document doc = findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) {
            return false; // Only books can be borrowed
        }
        Book book = (Book) doc;
        if (isBookBorrowed(book)) {
            return false; // Already borrowed
        }
        BorrowRecord record = new BorrowRecord(today, addDays(today, 7), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Allows a member to return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if returning succeeds, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return false; // Not borrowed or overdue
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if extension succeeds, or the original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record != null ? record.getReturnDue() : null; // Return original due date
        }
        return record.extendDueDate(today);
    }

    /**
     * Lists all borrowed book titles for the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Helper methods
    private Document findDocumentByTitle(String title) {
        for (Document doc : Library.getInstance().getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    private boolean isBookBorrowed(Book book) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().equals(book)) {
                return true;
            }
        }
        return false;
    }

    private BorrowRecord findBorrowRecordByTitle(String title) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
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

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the due date by 7 days.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        returnDue = addDays(returnDue, 7);
        return returnDue;
    }

    /**
     * Checks if the book is overdue.
     * @param today The current date.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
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

class Book extends Volume {
}

class Dictionary extends Volume {
}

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
2025-07-02 15:33:34
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample10\src\FJC.java:132: 错误: 找不到符号
        for (Document doc : Library.getInstance().getDocuments()) {
                                   ^
  符号:   方法 getInstance()
  位置: 类 Library
1 个错误
=== END COMPILE LOG ===*/
