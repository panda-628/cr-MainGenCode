import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents the library system.
 */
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
            if ((member.getFirstName() + " " + member.getSurname()).equals(fullName)) {
                return false; // Duplicate member
            }
        }
        Member newMember = new Member();
        newMember.setFirstName(firstName.trim());
        newMember.setSurname(surname.trim());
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

/**
 * Represents a library member.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    /**
     * Borrows a book from the library.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if borrowing succeeds, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Maximum borrowing limit reached
        }
        Document document = findDocumentByTitle(bookTitle);
        if (!(document instanceof Book)) {
            return false; // Only books can be borrowed
        }
        Book book = (Book) document;
        if (isBookBorrowed(book)) {
            return false; // Book already borrowed
        }
        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowingDate(today);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        record.setReturnDue(calendar.getTime());
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the return succeeds, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return false; // Book not borrowed or overdue
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new return due date.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecordByTitle(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record != null ? record.getReturnDue() : null; // Return original due date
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

    private Document findDocumentByTitle(String title) {
        Library library = new Library(); // Assume access to the library instance
        for (Document doc : library.getDocuments()) {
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

/**
 * Represents a borrowing record.
 */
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
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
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
}

// Abstract and concrete classes for Document hierarchy omitted for brevity.
/*=== COMPILE LOG ===
2025-07-02 15:33:50
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:10: 错误: 找不到符号
    private Set<Document> documents = new HashSet<>();
                ^
  符号:   类 Document
  位置: 类 Library
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:39: 错误: 找不到符号
    public void addDocument(Document doc) {
                            ^
  符号:   类 Document
  位置: 类 Library
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:51: 错误: 找不到符号
    public Set<Document> getDocuments() {
               ^
  符号:   类 Document
  位置: 类 Library
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:55: 错误: 找不到符号
    public void setDocuments(Set<Document> documents) {
                                 ^
  符号:   类 Document
  位置: 类 Library
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:138: 错误: 找不到符号
    private Document findDocumentByTitle(String title) {
            ^
  符号:   类 Document
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:148: 错误: 找不到符号
    private boolean isBookBorrowed(Book book) {
                                   ^
  符号:   类 Book
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:197: 错误: 找不到符号
    private Book book;
            ^
  符号:   类 Book
  位置: 类 BorrowRecord
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:237: 错误: 找不到符号
    public Book getBook() {
           ^
  符号:   类 Book
  位置: 类 BorrowRecord
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:241: 错误: 找不到符号
    public void setBook(Book book) {
                        ^
  符号:   类 Book
  位置: 类 BorrowRecord
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:78: 错误: 找不到符号
        Document document = findDocumentByTitle(bookTitle);
        ^
  符号:   类 Document
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:79: 错误: 找不到符号
        if (!(document instanceof Book)) {
                                  ^
  符号:   类 Book
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:82: 错误: 找不到符号
        Book book = (Book) document;
        ^
  符号:   类 Book
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:82: 错误: 找不到符号
        Book book = (Book) document;
                     ^
  符号:   类 Book
  位置: 类 Member
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R132_MunicipalLibrary_sample8\src\FJC.java:140: 错误: 找不到符号
        for (Document doc : library.getDocuments()) {
             ^
  符号:   类 Document
  位置: 类 Member
14 个错误
=== END COMPILE LOG ===*/
