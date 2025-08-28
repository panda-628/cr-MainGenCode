import java.util.*;

/**
 * Represents a member of the library.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
    }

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
        // Check for duplicate member
        if (Library.members.stream().anyMatch(m -> m.getFirstName().equals(firstName) && m.getSurname().equals(surname))) {
            return false;
        }
        // Register new member
        Library.members.add(this);
        return true;
    }

    /**
     * Borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, String currentDate) {
        Book book = Library.documents.stream()
                .filter(d -> d instanceof Book && d.getTitle().equals(bookTitle))
                .map(d -> (Book) d)
                .findFirst()
                .orElse(null);
        if (book != null && !book.isBorrowable() && !borrowedBooks.stream().anyMatch(r -> r.getBookTitle().equals(bookTitle))) {
            // Create borrow record
            String dueDate = Library.calculateDueDate(currentDate);
            borrowedBooks.add(new BorrowRecord(bookTitle, currentDate, dueDate));
            return true;
        }
        return false;
    }

    /**
     * Extend the due date of a borrowed book.
     * @param bookTitle The title of the book to extend the due date.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return The new due date if extension is successful, the original due date otherwise.
     */
    public String extendDueDate(String bookTitle, String currentDate) {
        BorrowRecord record = borrowedBooks.stream()
                .filter(r -> r.getBookTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
        if (record != null && Library.isBeforeOrEqual(currentDate, record.getDueDate())) {
            record.setDueDate(Library.calculateDueDate(record.getDueDate()));
            return record.getDueDate();
        }
        return record != null ? record.getDueDate() : null;
    }

    /**
     * Return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle) {
        BorrowRecord record = borrowedBooks.stream()
                .filter(r -> r.getBookTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
        if (record != null) {
            borrowedBooks.remove(record);
            return true;
        }
        return false;
    }

    /**
     * List all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        return borrowedBooks.stream().map(BorrowRecord::getBookTitle).collect(Collectors.toList());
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

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Abstract method to check if the document is borrowable
    public abstract boolean isBorrowable();
}

/**
 * Represents a book in the library.
 */
class Book extends Document {
    private String author;

public Book() {
    }
    public Book(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public boolean isBorrowable() {
        return true;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private String publicationDate;

public Journal() {
    }
    public Journal(String title, String author, String publicationDate) {
        super(title);
        this.author = author;
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Document {
    private String author;

public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Document {
    private String author;
    private String recipientName;

public Comic() {
    }
    public Comic(String title, String author, String recipientName) {
        super(title);
        this.author = author;
        this.recipientName = recipientName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents a borrow record in the library.
 */
class BorrowRecord {
    private String bookTitle;
    private String borrowDate;
    private String dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(String bookTitle, String borrowDate, String dueDate) {
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Represents the library system.
 */
class Library {
    public static List<Member> members;
    public static List<Document> documents;

    static {
        members = new ArrayList<>();
        documents = new ArrayList<>();
    }

    /**
     * Calculate the due date based on the current date.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return The due date in "yyyy-MM-dd" format.
     */
public Library() {
    }
    public static String calculateDueDate(String currentDate) {
        // Implement date calculation logic
        return "yyyy-MM-dd"; // Placeholder
    }

    /**
     * Check if the current date is before or equal to the due date.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @param dueDate The due date in "yyyy-MM-dd" format.
     * @return true if the current date is before or equal to the due date, false otherwise.
     */
    public static boolean isBeforeOrEqual(String currentDate, String dueDate) {
        // Implement date comparison logic
        return true; // Placeholder
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:97: 错误: 找不到符号
        return borrowedBooks.stream().map(BorrowRecord::getBookTitle).collect(Collectors.toList());
                                                                              ^
  符号:   变量 Collectors
  位置: 类 Member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample1\src\FJC.java:181: 错误: 找不到符号
        this.author = author;
            ^
  符号: 变量 author
2 个错误
=== END COMPILE LOG ===*/
