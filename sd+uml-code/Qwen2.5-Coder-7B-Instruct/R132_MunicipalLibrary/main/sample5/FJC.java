import java.util.*;

class Library {
    private Set<Member> members;
    private Set<Document> documents;

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return True if the member is registered successfully, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        Member member = new Member(firstName, surname);
        if (members.stream().anyMatch(m -> m.getFirstName().equals(firstName) && m.getSurname().equals(surname))) {
            return false;
        }
        members.add(member);
        return true;
    }

    /**
     * Add a document to the library.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Get all members in the library.
     * @return A set of all members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Set the set of members.
     * @param m The set of members to set.
     */
    public void setMembers(Set<Member> m) {
        members = m;
    }

    /**
     * Get all documents in the library.
     * @return A set of all documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Set the set of documents.
     * @param d The set of documents to set.
     */
    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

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
     * Borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return True if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Book book = getBookByTitle(bookTitle);
        if (book == null || book.getBorrowRecord() != null) {
            return false;
        }
        if (borrowRecords.size() >= 3) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, calculateDueDate(today), book);
        borrowRecords.add(record);
        book.setBorrowRecord(record);
        return true;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return True if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = getBorrowRecordByBookTitle(bookTitle);
        if (record == null) {
            return false;
        }
        record.getBook().setBorrowRecord(null);
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extend the due date of a borrowed book.
     * @param bookTitle The title of the book to extend the due date for.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = getBorrowRecordByBookTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record.getReturnDue();
        }
        return record.extendDueDate(today);
    }

    /**
     * List all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    /**
     * Get the first name of the member.
     * @return The first name of the member.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name of the member.
     * @param fn The first name of the member to set.
     */
    public void setFirstName(String fn) {
        firstName = fn;
    }

    /**
     * Get the surname of the member.
     * @return The surname of the member.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the surname of the member.
     * @param sn The surname of the member to set.
     */
    public void setSurname(String sn) {
        surname = sn;
    }

    /**
     * Get the list of borrow records.
     * @return The list of borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Set the list of borrow records.
     * @param br The list of borrow records to set.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        borrowRecords = br;
    }

    private Book getBookByTitle(String title) {
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    private BorrowRecord getBorrowRecordByBookTitle(String title) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
    }

    private Date calculateDueDate(Date today) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_YEAR, 7);
        return calendar.getTime();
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
     * Extend the due date of the borrow record.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(returnDue);
        calendar.add(Calendar.DAY_OF_YEAR, 7);
        returnDue = calendar.getTime();
        return returnDue;
    }

    /**
     * Check if the borrow record is overdue.
     * @param today The current date.
     * @return True if the borrow record is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    /**
     * Get the borrowing date.
     * @return The borrowing date.
     */
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    /**
     * Set the borrowing date.
     * @param d The borrowing date to set.
     */
    public void setBorrowingDate(Date d) {
        borrowingDate = d;
    }

    /**
     * Get the return due date.
     * @return The return due date.
     */
    public Date getReturnDue() {
        return returnDue;
    }

    /**
     * Set the return due date.
     * @param d The return due date to set.
     */
    public void setReturnDue(Date d) {
        returnDue = d;
    }

    /**
     * Get the book.
     * @return The book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Set the book.
     * @param b The book to set.
     */
    public void setBook(Book b) {
        book = b;
    }
}

abstract class Document {
    private String title;

    /**
     * Get the title of the document.
     * @return The title of the document.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the document.
     * @param t The title of the document to set.
     */
    public void setTitle(String t) {
        title = t;
    }
}

class Journal extends Document {
    private Date publicationDate;

    /**
     * Get the publication date of the journal.
     * @return The publication date of the journal.
     */
    public Date getPublicationDate() {
        return publicationDate;
    }

    /**
     * Set the publication date of the journal.
     * @param d The publication date of the journal to set.
     */
    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

abstract class Volume extends Document {
    private String author;

    /**
     * Get the author of the volume.
     * @return The author of the volume.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Set the author of the volume.
     * @param a The author of the volume to set.
     */
    public void setAuthor(String a) {
        author = a;
    }
}

class Book extends Volume {
    private BorrowRecord borrowRecord;

    public Book() {
        this.borrowRecord = null;
    }

    /**
     * Get the borrow record associated with the book.
     * @return The borrow record.
     */
    public BorrowRecord getBorrowRecord() {
        return borrowRecord;
    }

    /**
     * Set the borrow record associated with the book.
     * @param record The borrow record to set.
     */
    public void setBorrowRecord(BorrowRecord record) {
        borrowRecord = record;
    }
}

class Dictionary extends Volume {
}

class Comic extends Volume {
    private String recipientName;

    /**
     * Get the recipient name of the comic.
     * @return The recipient name of the comic.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Set the recipient name of the comic.
     * @param r The recipient name of the comic to set.
     */
    public void setRecipientName(String r) {
        recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample5\src\FJC.java:188: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
