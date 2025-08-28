import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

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
     * Add a document to the library.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Get all members.
     * @return A set of members.
     */
    public Set<Member> getMembers() {
        return new HashSet<>(members);
    }

    /**
     * Get all documents.
     * @return A set of documents.
     */
    public Set<Document> getDocuments() {
        return new HashSet<>(documents);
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
     * @param today The current date.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Document book = null;
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle)) {
                book = doc;
                break;
            }
        }
        if (book == null || borrowRecords.size() >= 3) {
            return false;
        }
        for (BorrowRecord record : borrowRecords) {
            if (!record.isOverdue(today)) {
                return false;
            }
        }
        borrowRecords.add(new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), (Book) book));
        return true;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false;
                }
                borrowRecords.remove(record);
                return true;
            }
        }
        return false;
    }

    /**
     * Extend the return due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if the extension is successful, otherwise the original due date.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle) && !record.isOverdue(today)) {
                record.extendDueDate(today);
                return record.getReturnDue();
            }
        }
        return null;
    }

    /**
     * List all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            if (!record.isOverdue(record.getReturnDue())) {
                titles.add(record.getBook().getTitle());
            }
        }
        return titles;
    }

    /**
     * Get the first name of the member.
     * @return The first name.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name of the member.
     * @param fn The first name.
     */
    public void setFirstName(String fn) {
        this.firstName = fn;
    }

    /**
     * Get the surname of the member.
     * @return The surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Set the surname of the member.
     * @param sn The surname.
     */
    public void setSurname(String sn) {
        this.surname = sn;
    }

    /**
     * Get the borrow records of the member.
     * @return The list of borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return new ArrayList<>(borrowRecords);
    }

    /**
     * Set the borrow records of the member.
     * @param br The list of borrow records.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        this.borrowRecords = new ArrayList<>(br);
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
     * Extend the due date by seven days if today is on or before the original return due date.
     * @param today The current date.
     * @return The new due date if the extension is successful, otherwise the original due date.
     */
    public Date extendDueDate(Date today) {
        if (today.before(returnDue)) {
            returnDue = new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000);
        }
        return returnDue;
    }

    /**
     * Check if the book is overdue.
     * @param today The current date.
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
     * @param d The borrowing date.
     */
    public void setBorrowingDate(Date d) {
        this.borrowingDate = d;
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
     * @param d The return due date.
     */
    public void setReturnDue(Date d) {
        this.returnDue = d;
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
     * @param b The book.
     */
    public void setBook(Book b) {
        this.book = b;
    }
}

abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String t) {
        this.title = t;
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date d) {
        this.publicationDate = d;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        this.author = a;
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
        this.recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample9\src\FJC.java:71: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
