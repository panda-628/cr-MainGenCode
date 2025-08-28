import java.util.*;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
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
     * Add a document to the library.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Get the set of members.
     * @return The set of members.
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
     * Get the set of documents.
     * @return The set of documents.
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
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The date today.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Book book = findBook(bookTitle);
        if (book == null || borrowRecords.size() >= 3 || book instanceof Journal || book instanceof Dictionary || book instanceof Comic) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, DateUtils.addDays(today, 7), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to return.
     * @param today The date today.
     * @return true if returning is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (record == null || !record.getBook().getTitle().equals(bookTitle)) {
            return false;
        }
        if (record.isOverdue(today)) {
            return false;
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extend the return due date of a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The date today.
     * @return The new due date if extension is successful, otherwise the current due date.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
        if (record == null || record.isOverdue(today)) {
            return record.getReturnDue();
        }
        record.extendDueDate(today);
        return record.getReturnDue();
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
     * @param fn The first name of the member.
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
     * @param sn The surname of the member.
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

    private Book findBook(String title) {
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    private BorrowRecord findBorrowRecord(String title) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return record;
            }
        }
        return null;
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
     * Extend the return due date.
     * @param today The date today.
     */
    public void extendDueDate(Date today) {
        returnDue = DateUtils.addDays(today, 7);
    }

    /**
     * Check if the book is overdue.
     * @param today The date today.
     * @return true if the book is overdue, false otherwise.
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String t) {
        title = t;
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        author = a;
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

    public void setRecipientName(String r) {
        recipientName = r;
    }
}

class DateUtils {
    public static Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_YEAR, days);
        return calendar.getTime();
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample6\src\FJC.java:85: 错误: 不兼容的类型: Book无法转换为Journal
        if (book == null || borrowRecords.size() >= 3 || book instanceof Journal || book instanceof Dictionary || book instanceof Comic) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample6\src\FJC.java:85: 错误: 不兼容的类型: Book无法转换为Dictionary
        if (book == null || borrowRecords.size() >= 3 || book instanceof Journal || book instanceof Dictionary || book instanceof Comic) {
                                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample6\src\FJC.java:85: 错误: 不兼容的类型: Book无法转换为Comic
        if (book == null || borrowRecords.size() >= 3 || book instanceof Journal || book instanceof Dictionary || book instanceof Comic) {
                                                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample6\src\FJC.java:187: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
4 个错误
=== END COMPILE LOG ===*/
