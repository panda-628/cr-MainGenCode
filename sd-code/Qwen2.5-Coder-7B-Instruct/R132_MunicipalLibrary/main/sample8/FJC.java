import java.time.LocalDate;
import java.util.*;

class Member {
    private String firstName;
    private String surname;
    private Set<Book> borrowedBooks = new HashSet<>();

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Member() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : Library.members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getSurname().equalsIgnoreCase(surname)) {
                return false;
            }
        }
        this.firstName = firstName;
        this.surname = surname;
        Library.members.add(this);
        return true;
    }

    /**
     * Borrows a book.
     * @param title The title of the book to borrow.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String title) {
        Book book = Library.getBookByTitle(title);
        if (book == null || !book.isBorrowable() || borrowedBooks.size() >= 3) {
            return false;
        }
        book.setBorrowed(true);
        borrowedBooks.add(book);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param title The title of the book to extend.
     * @return The new due date or the current due date if extension is not possible.
     */
    public LocalDate extendBorrowedBookDueDate(String title) {
        Book book = borrowedBooks.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).findFirst().orElse(null);
        if (book != null && book.isBorrowed()) {
            LocalDate dueDate = book.getBorrowedDate().plusDays(7);
            book.setBorrowedDate(dueDate);
            return dueDate;
        }
        return null;
    }

    /**
     * Returns a borrowed book.
     * @param title The title of the book to return.
     * @return true if returning is successful, false otherwise.
     */
    public boolean returnBook(String title) {
        Book book = borrowedBooks.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).findFirst().orElse(null);
        if (book != null && book.isBorrowed()) {
            book.setBorrowed(false);
            borrowedBooks.remove(book);
            return true;
        }
        return false;
    }

    /**
     * Lists all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> getBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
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

    public Set<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(Set<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

abstract class Document {
    private String title;
    private String author;

public Document() {
    }
    public Document(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, String author, LocalDate publicationDate) {
        super(title, author);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

abstract class Volume extends Document {
    private String recipientName;

public Volume() {
    }
    public Volume(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author, String recipientName) {
        super(title, author, recipientName);
    }
}

class Book extends Volume {
    private boolean borrowed = false;
    private LocalDate borrowedDate;

public Book() {
    }
    public Book(String title, String author, String recipientName) {
        super(title, author, recipientName);
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }
}

class Comic extends Volume {
public Comic() {
    }
    public Comic(String title, String author, String recipientName) {
        super(title, author, recipientName);
    }
}

class Library {
    private static Set<Member> members = new HashSet<>();
    private static Set<Document> documents = new HashSet<>();

public Library() {
    }
    public static boolean addDocument(Document document) {
        if (documents.contains(document)) {
            return false;
        }
        documents.add(document);
        return true;
    }

    public static Document getBookByTitle(String title) {
        for (Document document : documents) {
            if (document instanceof Book && document.getTitle().equalsIgnoreCase(title)) {
                return document;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:104: 错误: 已在类 Member中定义了方法 getBorrowedBooks()
    public Set<Book> getBorrowedBooks() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:19: 错误: members 在 Library 中是 private 访问控制
        for (Member member : Library.members) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:26: 错误: members 在 Library 中是 private 访问控制
        Library.members.add(this);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:36: 错误: 不兼容的类型: Document无法转换为Book
        Book book = Library.getBookByTitle(title);
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample8\src\FJC.java:37: 错误: 找不到符号
        if (book == null || !book.isBorrowable() || borrowedBooks.size() >= 3) {
                                 ^
  符号:   方法 isBorrowable()
  位置: 类型为Book的变量 book
5 个错误
=== END COMPILE LOG ===*/
