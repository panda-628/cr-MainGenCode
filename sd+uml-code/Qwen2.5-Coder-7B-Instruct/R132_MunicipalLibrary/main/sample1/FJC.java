import java.util.*;

/**
 * Represents a library with members and documents.
 */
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
        Member member = new Member(firstName, surname);
        if (members.contains(member)) {
            return false;
        }
        members.add(member);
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
     * Get all members in the library.
     * @return A set of members.
     */
    public Set<Member> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    /**
     * Set the members of the library.
     * @param m The set of members.
     */
    public void setMembers(Set<Member> m) {
        this.members = new HashSet<>(m);
    }

    /**
     * Get all documents in the library.
     * @return A set of documents.
     */
    public Set<Document> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    /**
     * Set the documents of the library.
     * @param d The set of documents.
     */
    public void setDocuments(Set<Document> d) {
        this.documents = new HashSet<>(d);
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
     * Constructor for Member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     */
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        Document doc = findDocument(bookTitle);
        if (doc == null || doc instanceof Journal || doc instanceof Dictionary || doc instanceof Comic) {
            return false;
        }
        if (borrowRecords.size() >= 3) {
            return false;
        }
        BorrowRecord record = new BorrowRecord(today, calculateDueDate(today), (Book) doc);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if returning is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        BorrowRecord record = findBorrowRecord(bookTitle);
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
     * Extend the return due date of a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if extension is successful, the current due date otherwise.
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
     * @return A list of book titles.
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
                .map(BorrowRecord::getBook)
                .map(Book::getTitle)
                .collect(Collectors.toList());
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
     * @return The borrow records.
     */
    public List<BorrowRecord> getBorrowRecords() {
        return Collections.unmodifiableList(borrowRecords);
    }

    /**
     * Set the borrow records of the member.
     * @param br The borrow records.
     */
    public void setBorrowRecords(List<BorrowRecord> br) {
        this.borrowRecords = new ArrayList<>(br);
    }

    private Document findDocument(String title) {
        for (Document doc : Library.this.getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return doc;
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

    private Date calculateDueDate(Date today) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DAY_OF_YEAR, 7);
        return cal.getTime();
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
     * Constructor for BorrowRecord.
     * @param borrowingDate The date the book was borrowed.
     * @param returnDue The due return date.
     * @param book The book borrowed.
     */
    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extend the return due date.
     * @param today The current date.
     */
    public void extendDueDate(Date today) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(returnDue);
        cal.add(Calendar.DAY_OF_YEAR, 7);
        returnDue = cal.getTime();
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

/**
 * Represents a document.
 */
public abstract class Document {
    private String title;

    /**
     * Constructor for Document.
     * @param title The title of the document.
     */
    public Document(String title) {
        this.title = title;
    }

    /**
     * Get the title of the document.
     * @return The title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the document.
     * @param t The title.
     */
    public void setTitle(String t) {
        this.title = t;
    }
}

/**
 * Represents a journal.
 */
 class Journal extends Document {
    private Date publicationDate;

    /**
     * Constructor for Journal.
     * @param title The title of the journal.
     * @param publicationDate The publication date of the journal.
     */
    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    /**
     * Get the publication date of the journal.
     * @return The publication date.
     */
    public Date getPublicationDate() {
        return publicationDate;
    }

    /**
     * Set the publication date of the journal.
     * @param d The publication date.
     */
    public void setPublicationDate(Date d) {
        this.publicationDate = d;
    }
}

/**
 * Represents a volume.
 */
public abstract class Volume extends Document {
    private String author;

    /**
     * Constructor for Volume.
     * @param title The title of the volume.
     * @param author The author of the volume.
     */
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    /**
     * Get the author of the volume.
     * @return The author.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Set the author of the volume.
     * @param a The author.
     */
    public void setAuthor(String a) {
        this.author = a;
    }
}

/**
 * Represents a book.
 */
 class Book extends Volume {
    /**
     * Constructor for Book.
     * @param title The title of the book.
     * @param author The author of the book.
     */
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a dictionary.
 */
 class Dictionary extends Volume {
    /**
     * Constructor for Dictionary.
     * @param title The title of the dictionary.
     * @param author The author of the dictionary.
     */
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic.
 */
 class Comic extends Volume {
    private String recipientName;

    /**
     * Constructor for Comic.
     * @param title The title of the comic.
     * @param author The author of the comic.
     * @param recipientName The recipient name of the comic.
     */
    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    /**
     * Get the recipient name of the comic.
     * @return The recipient name.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Set the recipient name of the comic.
     * @param r The recipient name.
     */
    public void setRecipientName(String r) {
        this.recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:28:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:316: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:380: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:147: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:199: 错误: 不是封闭类: Library
        for (Document doc : Library.this.getDocuments()) {
                                   ^
4 个错误
=== END COMPILE LOG ===*/
