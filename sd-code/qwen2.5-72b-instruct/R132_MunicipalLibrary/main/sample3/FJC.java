import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library that manages members and documents.
 */
 class Library {
    private final Map<String, Member> members = new HashMap<>();
    private final Map<String, Document> documents = new HashMap<>();

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration succeeds, false otherwise.
     * @throws IllegalArgumentException if the first name or surname is invalid.
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("First name and surname must not be null or empty.");
        }
        String fullName = firstName.trim() + " " + surname.trim();
        if (members.containsKey(fullName)) {
            return false; // Duplicate member
        }
        members.put(fullName, new Member(firstName.trim(), surname.trim()));
        return true;
    }

    /**
     * Allows a member to borrow a book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        Document document = documents.get(bookTitle);

        if (member == null || document == null || !(document instanceof Book)) {
            return false; // Invalid member or document
        }

        Book book = (Book) document;
        if (!book.isAvailable() || member.getBorrowedBooks().size() >= 3) {
            return false; // Book unavailable or member has max books
        }

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(7);
        BorrowRecord record = new BorrowRecord(book, borrowDate, dueDate);
        member.addBorrowedBook(book, dueDate);
        book.setAvailable(false);
        return true;
    }

    /**
     * Extends the due date for a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return The new due date if successful, or the original due date if failed.
     */
    public LocalDate extendDueDate(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        if (member == null) {
            throw new IllegalArgumentException("Member not found.");
        }

        BorrowRecord record = member.getBorrowRecord(bookTitle);
        if (record == null || LocalDate.now().isAfter(record.getDueDate())) {
            return record != null ? record.getDueDate() : null; // Refuse extension
        }

        record.extendDueDate();
        return record.getDueDate();
    }

    /**
     * Processes the return of a borrowed book.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberName, String bookTitle) {
        Member member = members.get(memberName);
        if (member == null) {
            return false; // Invalid member
        }

        BorrowRecord record = member.getBorrowRecord(bookTitle);
        if (record == null || LocalDate.now().isAfter(record.getDueDate())) {
            return false; // Book not borrowed or returned late
        }

        Book book = record.getBook();
        book.setAvailable(true);
        member.removeBorrowedBook(bookTitle);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberName The full name of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(String memberName) {
        Member member = members.get(memberName);
        if (member == null) {
            return Collections.emptyList(); // No such member
        }
        return member.getBorrowedBooks().stream()
                .map(BorrowRecord::getBook)
                .map(Book::getTitle)
                .toList();
    }

    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }
}

/**
 * Represents a library member.
 */
 class Member {
    private final String firstName;
    private final String surname;
    private final Map<String, BorrowRecord> borrowedBooks = new HashMap<>();

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    public void addBorrowedBook(Book book, LocalDate dueDate) {
        borrowedBooks.put(book.getTitle(), new BorrowRecord(book, LocalDate.now(), dueDate));
    }

    public void removeBorrowedBook(String bookTitle) {
        borrowedBooks.remove(bookTitle);
    }

    public BorrowRecord getBorrowRecord(String bookTitle) {
        return borrowedBooks.get(bookTitle);
    }

    public List<BorrowRecord> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks.values());
    }

    public String getFullName() {
        return firstName + " " + surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }
}

/**
 * Represents a document in the library.
 */
public abstract class Document {
    private final String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

/**
 * Represents a volume, a subclass of Document.
 */
public abstract class Volume extends Document {
    private final String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}

/**
 * Represents a book, a subclass of Volume.
 */
 class Book extends Volume {
    private boolean available;

public Book() {
        this.available = true;
    }
    public Book(String title, String author) {
        super(title, author);
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

/**
 * Represents a borrowing record.
 */
 class BorrowRecord {
    private final Book book;
    private final LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public void extendDueDate() {
        this.dueDate = dueDate.plusDays(7);
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:08:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample3\src\FJC.java:167: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R132_MunicipalLibrary_sample3\src\FJC.java:182: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Document() {
}
public Volume() {
}
