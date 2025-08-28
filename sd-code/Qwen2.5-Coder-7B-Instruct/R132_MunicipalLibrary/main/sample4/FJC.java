import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a member of the library.
 */
 class Member {
    private String firstName;
    private String surname;

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Member() {
    }
    public boolean register(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() ||
            surname == null || surname.trim().isEmpty()) {
            return false;
        }
        // Check for duplicate member
        if (MemberDatabase.getInstance().exists(firstName, surname)) {
            return false;
        }
        this.firstName = firstName;
        this.surname = surname;
        return true;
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
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    protected String title;

    /**
     * Checks if a document with the given title exists.
     * @param title The title of the document.
     * @return true if the document exists, false otherwise.
     */
    public abstract boolean exists(String title);
public Document() {
    }
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    protected String author;

    /**
     * Checks if a volume is borrowable.
     * @return true if the volume is borrowable, false otherwise.
     */
    public abstract boolean isBorrowable();
public Volume() {
    }
}

/**
 * Represents a book in the library.
 */
class Book extends Volume {
    @Override
public Book() {
    }
    public boolean isBorrowable() {
        return true;
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;

    @Override
public Comic() {
    }
    public boolean isBorrowable() {
        return false;
    }

    // Getters and Setters
    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private LocalDate publicationDate;

    @Override
public Journal() {
    }
    public boolean isBorrowable() {
        return false;
    }

    // Getters and Setters
    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents a borrow record in the library.
 */
 class BorrowRecord {
    private Book book;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    /**
     * Creates a borrow record for a book.
     * @param book The book to borrow.
     * @param member The member borrowing the book.
     * @return true if the record is created successfully, false otherwise.
     */
public BorrowRecord() {
    }
    public boolean create(Book book, Member member) {
        if (book == null || member == null) {
            return false;
        }
        if (book.isBorrowable() && member.getBorrowedBooks().size() < 3) {
            this.book = book;
            this.member = member;
            this.borrowDate = LocalDate.now();
            this.dueDate = borrowDate.plusDays(7);
            return true;
        }
        return false;
    }

    /**
     * Extends the due date of a borrow record.
     * @return the new due date if successful, the old due date otherwise.
     */
    public LocalDate extendDueDate() {
        if (LocalDate.now().isBefore(dueDate)) {
            dueDate = dueDate.plusDays(7);
        }
        return dueDate;
    }

    /**
     * Returns a borrowed book.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook() {
        if (book != null && member != null) {
            this.returnDate = LocalDate.now();
            return true;
        }
        return false;
    }

    /**
     * Checks if a book is currently borrowed by a member.
     * @return true if the book is borrowed, false otherwise.
     */
    public boolean isBorrowed() {
        return book != null && returnDate == null;
    }

    // Getters and Setters
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}

/**
 * Represents the library system.
 */
 class Library {
    private List<Member> members;
    private List<Document> documents;
    private List<BorrowRecord> borrowRecords;

    public Library() {
        members = new ArrayList<>();
        documents = new ArrayList<>();
        borrowRecords = new ArrayList<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        Member member = new Member();
        return member.register(firstName, surname);
    }

    /**
     * Borrows a book by a member.
     * @param title The title of the book to borrow.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String title, String firstName, String surname) {
        Book book = findBook(title);
        Member member = findMember(firstName, surname);
        if (book != null && member != null) {
            BorrowRecord record = new BorrowRecord();
            return record.create(book, member);
        }
        return false;
    }

    /**
     * Extends the due date of a borrow record.
     * @param title The title of the book.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return the new due date if successful, the old due date otherwise.
     */
    public LocalDate extendDueDate(String title, String firstName, String surname) {
        BorrowRecord record = findBorrowRecord(title, firstName, surname);
        if (record != null && record.isBorrowed()) {
            return record.extendDueDate();
        }
        return null;
    }

    /**
     * Returns a borrowed book.
     * @param title The title of the book.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String title, String firstName, String surname) {
        BorrowRecord record = findBorrowRecord(title, firstName, surname);
        if (record != null && record.isBorrowed()) {
            return record.returnBook();
        }
        return false;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return a list of borrowed book titles, or an empty list if no books are borrowed.
     */
    public List<String> getBorrowedBooks(String firstName, String surname) {
        Member member = findMember(firstName, surname);
        List<String> titles = new ArrayList<>();
        if (member != null) {
            for (BorrowRecord record : borrowRecords) {
                if (record.getMember().equals(member) && record.isBorrowed()) {
                    titles.add(record.getBook().getTitle());
                }
            }
        }
        return titles;
    }

    // Helper methods
    private Book findBook(String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    private Member findMember(String firstName, String surname) {
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return member;
            }
        }
        return null;
    }

    private BorrowRecord findBorrowRecord(String title, String firstName, String surname) {
        Member member = findMember(firstName, surname);
        if (member != null) {
            for (BorrowRecord record : borrowRecords) {
                if (record.getMember().equals(member) && record.getBook().getTitle().equals(title)) {
                    return record;
                }
            }
        }
        return null;
    }
}

/**
 * Represents the database of members.
 */
class MemberDatabase {
    private static MemberDatabase instance;
    private List<Member> members;

    private MemberDatabase() {
        members = new ArrayList<>();
    }

    public static MemberDatabase getInstance() {
        if (instance == null) {
            instance = new MemberDatabase();
        }
        return instance;
    }

    public boolean exists(String firstName, String surname) {
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return true;
            }
        }
        return false;
    }

    public void addMember(Member member) {
        members.add(member);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:80: 错误: Book不是抽象的, 并且未覆盖Document中的抽象方法exists(String)
class Book extends Volume {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:90: 错误: Comic不是抽象的, 并且未覆盖Document中的抽象方法exists(String)
class Comic extends Volume {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:111: 错误: Journal不是抽象的, 并且未覆盖Document中的抽象方法exists(String)
class Journal extends Document {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:114: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:149: 错误: 找不到符号
public Book() {
        }
        if (book.isBorrowable() && member.getBorrowedBooks().size() < 3) {
                                         ^
  符号:   方法 getBorrowedBooks()
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:316: 错误: 找不到符号
                    titles.add(record.getBook().getTitle());
                                               ^
  符号:   方法 getTitle()
  位置: 类 Book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:326: 错误: 找不到符号
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                                          ^
  符号:   方法 getTitle()
  位置: 类型为Document的变量 doc
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample4\src\FJC.java:346: 错误: 找不到符号
                if (record.getMember().equals(member) && record.getBook().getTitle().equals(title)) {
                                                                         ^
  符号:   方法 getTitle()
  位置: 类 Book
8 个错误
=== END COMPILE LOG ===*/

=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
