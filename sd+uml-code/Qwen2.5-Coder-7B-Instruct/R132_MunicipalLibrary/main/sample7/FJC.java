import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a library system.
 */
 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        Member newMember = new Member(firstName, surname);
        if (members.stream().anyMatch(member -> member.equals(newMember))) {
            return false;
        }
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
     * Gets all members.
     * @return A set of members.
     */
    public Set<Member> getMembers() {
        return members;
    }

    /**
     * Sets all members.
     * @param m The set of members to set.
     */
    public void setMembers(Set<Member> m) {
        members = m;
    }

    /**
     * Gets all documents.
     * @return A set of documents.
     */
    public Set<Document> getDocuments() {
        return documents;
    }

    /**
     * Sets all documents.
     * @param d The set of documents to set.
     */
    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

/**
 * Represents a member of the library.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    /**
     * Constructs a member with the given first and surname.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     */
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    /**
     * Borrows a book and creates a record in the system.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Book book = documents.stream()
                .filter(doc -> doc instanceof Book && doc.getTitle().equals(bookTitle))
                .map(doc -> (Book) doc)
                .findFirst()
                .orElse(null);
        if (book == null || borrowRecords.stream().anyMatch(record -> record.getBook().equals(book))) {
            return false;
        }
        if (borrowRecords.size() >= 3) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000), book);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a book and deletes the record.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if returning is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = borrowRecords.stream()
                .filter(r -> r.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
        if (record == null) {
            return false;
        }
        if (record.isOverdue(today)) {
            return false;
        }
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Extends the return due date for a borrowed record.
     * @param bookTitle The title of the book to extend the due date for.
     * @param today The current date.
     * @return The new due date if extension is successful, the original due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        BorrowRecord record = borrowRecords.stream()
                .filter(r -> r.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
        if (record == null) {
            return null;
        }
        if (record.getBorrowingDate().after(today)) {
            return null;
        }
        return record.extendDueDate(today);
    }

    /**
     * Lists all borrowed book titles for a member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
                .map(record -> record.getBook().getTitle())
                .collect(Collectors.toList());
    }

    /**
     * Gets the first name of the member.
     * @return The first name of the member.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of the member.
     * @param fn The first name to set.
     */
    public void setFirstName(String fn) {
        firstName = fn;
    }

    /**
     * Gets the surname of the member.
     * @return The surname of the member.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the surname of the member.
     * @param sn The surname to set.
     */
    public void setSurname(String sn) {
        surname = sn;
    }

    /**
     * Gets the borrow records of the member.
     * @return The borrow records of the member.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    /**
     * Sets the borrow records of the member.
     * @param br The borrow records to set.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        borrowRecords = br;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return firstName.equals(member.firstName) &&
                surname.equals(member.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, surname);
    }
}

/**
 * Represents a borrow record.
 */
class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Constructs a borrow record with the given borrowing date, return due date, and book.
     * @param borrowingDate The borrowing date.
     * @param returnDue The return due date.
     * @param book The book.
     */
    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extends the return due date by seven days.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        returnDue.setTime(today.getTime() + 7 * 24 * 60 * 60 * 1000);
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

    /**
     * Gets the borrowing date.
     * @return The borrowing date.
     */
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    /**
     * Sets the borrowing date.
     * @param d The borrowing date to set.
     */
    public void setBorrowingDate(Date d) {
        borrowingDate = d;
    }

    /**
     * Gets the return due date.
     * @return The return due date.
     */
    public Date getReturnDue() {
        return returnDue;
    }

    /**
     * Sets the return due date.
     * @param d The return due date to set.
     */
    public void setReturnDue(Date d) {
        returnDue = d;
    }

    /**
     * Gets the book.
     * @return The book.
     */
    public Book getBook() {
        return book;
    }

    /**
     * Sets the book.
     * @param b The book to set.
     */
    public void setBook(Book b) {
        book = b;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

    /**
     * Gets the title of the document.
     * @return The title of the document.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the document.
     * @param t The title to set.
     */
    public void setTitle(String t) {
        title = t;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private Date publicationDate;

    /**
     * Gets the publication date of the journal.
     * @return The publication date of the journal.
     */
    public Date getPublicationDate() {
        return publicationDate;
    }

    /**
     * Sets the publication date of the journal.
     * @param d The publication date to set.
     */
    public void setPublicationDate(Date d) {
        publicationDate = d;
    }
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    private String author;

    /**
     * Gets the author of the volume.
     * @return The author of the volume.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the volume.
     * @param a The author to set.
     */
    public void setAuthor(String a) {
        author = a;
    }
}

/**
 * Represents a book in the library.
 */
class Book extends Volume {
}

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Volume {
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;

    /**
     * Gets the recipient name of the comic.
     * @return The recipient name of the comic.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Sets the recipient name of the comic.
     * @param r The recipient name to set.
     */
    public void setRecipientName(String r) {
        recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample7\src\FJC.java:96: 错误: 找不到符号
        Book book = documents.stream()
                    ^
  符号:   变量 documents
  位置: 类 Member
1 个错误
=== END COMPILE LOG ===*/
