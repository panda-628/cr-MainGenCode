import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a member of the library.
 */
class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks = new ArrayList<>();

    // Constructor
public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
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

    /**
     * Registers a new member with the library.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(Library library) {
        return library.registerMember(this);
    }

    /**
     * Borrow a book from the library.
     * @param title The title of the book to borrow.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String title, Library library) {
        return library.borrowBook(title, this);
    }

    /**
     * Extend the return due date for a borrowed book.
     * @param title The title of the book to extend the due date.
     * @return The new due date or the original due date if the extension fails.
     */
    public Date extendDueDate(String title, Library library) {
        return library.extendDueDate(title, this);
    }

    /**
     * Return a borrowed book to the library.
     * @param title The title of the book to return.
     * @return true if the return is successful, false otherwise.
     */
    public boolean returnBook(String title, Library library) {
        return library.returnBook(title, this);
    }

    /**
     * List all borrowed book titles.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    public void addBorrowedBook(Book book) {
        borrowedBooks.add(book);
    }

    public void removeBorrowedBook(Book book) {
        borrowedBooks.remove(book);
    }
}

/**
 * Abstract class representing a document in the library.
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

    public abstract boolean isBorrowable();
}

/**
 * Represents a volume, which is a type of document.
 */
abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a book, which is a borrowable volume.
 */
class Book extends Volume {
    private boolean isBorrowed = false;
    private Date dueDate;

    public Book(String title, String author) {
        super(title, author);
    }

    @Override
    public boolean isBorrowable() {
        return !isBorrowed;
    }

    public boolean borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            dueDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000);
            return true;
        }
        return false;
    }

    public boolean returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
            return true;
        }
        return false;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void extendDueDate() {
        if (isBorrowed) {
            dueDate = new Date(dueDate.getTime() + 7 * 24 * 60 * 60 * 1000);
        }
    }
}

/**
 * Represents a journal, which is not borrowable.
 */
class Journal extends Document {
    private Date publicationDate;

public Journal() {
    }
    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents the library, managing members and documents.
 */
class Library {
    private List<Member> members = new ArrayList<>();
    private List<Document> documents = new ArrayList<>();

    /**
     * Registers a new member in the library.
     * @param member The member to register.
     * @return true if registration is successful, false if there is a duplicate or invalid input.
     */
public Library() {
    }
    public boolean registerMember(Member member) {
        if (member.getFirstName() == null || member.getSurname() == null || 
            member.getFirstName().trim().isEmpty() || member.getSurname().trim().isEmpty()) {
            return false;
        }
        for (Member m : members) {
            if (m.getFirstName().equals(member.getFirstName()) && m.getSurname().equals(member.getSurname())) {
                return false;
            }
        }
        members.add(member);
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param title The title of the book to borrow.
     * @param member The member borrowing the book.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String title, Member member) {
        for (Document doc : documents) {
            if (doc instanceof Book) {
                Book book = (Book) doc;
                if (book.getTitle().equals(title) && book.isBorrowable()) {
                    if (member.listBorrowedBooks().size() < 3) {
                        book.borrow();
                        member.addBorrowedBook(book);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Extends the due date for a borrowed book.
     * @param title The title of the book to extend.
     * @param member The member requesting the extension.
     * @return The new due date if successful, or the original due date.
     */
    public Date extendDueDate(String title, Member member) {
        for (Book book : member.listBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                if (new Date().before(book.getDueDate())) {
                    book.extendDueDate();
                    return book.getDueDate();
                }
                return book.getDueDate();
            }
        }
        return null;
    }

    /**
     * Returns a borrowed book.
     * @param title The title of the book to return.
     * @param member The member returning the book.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String title, Member member) {
        for (Book book : member.listBorrowedBooks()) {
            if (book.getTitle().equals(title)) {
                if (new Date().after(book.getDueDate())) {
                    return false; // Late return
                }
                book.returnBook();
                member.removeBorrowedBook(book);
                return true;
            }
        }
        return false; // Book not found in member's borrowed list
    }

    /**
     * Adds a document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:15:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R132_MunicipalLibrary_sample3\src\FJC.java:250: 错误: 不兼容的类型: String无法转换为Book
        for (Book book : member.listBorrowedBooks()) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R132_MunicipalLibrary_sample3\src\FJC.java:269: 错误: 不兼容的类型: String无法转换为Book
        for (Book book : member.listBorrowedBooks()) {
                                                 ^
2 个错误
=== END COMPILE LOG ===*/
