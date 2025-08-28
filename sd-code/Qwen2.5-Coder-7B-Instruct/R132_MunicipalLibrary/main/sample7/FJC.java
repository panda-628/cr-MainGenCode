import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a member of the library.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks = new ArrayList<>();

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Member() {
    }
    public boolean register(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : Library.members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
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
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String title) {
        if (borrowedBooks.size() >= 3) {
            return false;
        }
        Document book = Library.findDocumentByTitle(title);
        if (book != null && book instanceof Book && !book.isBorrowed() && book.checkAvailability()) {
            book.setBorrowed(true);
            book.setBorrowDate(LocalDate.now());
            book.setDueDate(LocalDate.now().plusDays(7));
            borrowedBooks.add((Book) book);
            return true;
        }
        return false;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param title The title of the book to extend.
     * @return The new due date if the extension is successful, otherwise the current due date.
     */
    public LocalDate extendDueDate(String title) {
        Document book = Library.findDocumentByTitle(title);
        if (book != null && book instanceof Book && book.isBorrowed() && LocalDate.now().isBefore(book.getDueDate())) {
            book.setDueDate(book.getDueDate().plusDays(7));
            return book.getDueDate();
        }
        return book != null ? book.getDueDate() : LocalDate.now();
    }

    /**
     * Returns a borrowed book.
     * @param title The title of the book to return.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String title) {
        Document book = Library.findDocumentByTitle(title);
        if (book != null && book instanceof Book && book.isBorrowed()) {
            book.setBorrowed(false);
            borrowedBooks.remove((Book) book);
            return true;
        }
        return false;
    }

    /**
     * Lists all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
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

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

/**
 * Represents a document in the library.
 */
abstract class Document {
    private String title;
    private boolean borrowed;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public Document() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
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

    public abstract boolean isBorrowable();
    public abstract boolean checkAvailability();
    public abstract LocalDate extendDueDate();
    public abstract boolean returnBook();
}

/**
 * Represents a book in the library.
 */
class Book extends Document {
    private String author;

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

    @Override
    public boolean checkAvailability() {
        return !isBorrowed();
    }

    @Override
    public LocalDate extendDueDate() {
        if (isBorrowed() && LocalDate.now().isBefore(getDueDate())) {
            setDueDate(getDueDate().plusDays(7));
            return getDueDate();
        }
        return getDueDate();
    }

    @Override
    public boolean returnBook() {
        if (isBorrowed()) {
            setBorrowed(false);
            return true;
        }
        return false;
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }

    @Override
    public boolean checkAvailability() {
        return !isBorrowed();
    }

    @Override
    public LocalDate extendDueDate() {
        return getDueDate();
    }

    @Override
    public boolean returnBook() {
        if (isBorrowed()) {
            setBorrowed(false);
            return true;
        }
        return false;
    }
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public boolean checkAvailability() {
        return !isBorrowed();
    }
}

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Volume {
    @Override
public Dictionary() {
    }
    public boolean isBorrowable() {
        return false;
    }

    @Override
    public LocalDate extendDueDate() {
        return getDueDate();
    }

    @Override
    public boolean returnBook() {
        if (isBorrowed()) {
            setBorrowed(false);
            return true;
        }
        return false;
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;

public Comic() {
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

    @Override
    public LocalDate extendDueDate() {
        return getDueDate();
    }

    @Override
    public boolean returnBook() {
        if (isBorrowed()) {
            setBorrowed(false);
            return true;
        }
        return false;
    }
}

/**
 * Represents the library.
 */
class Library {
    private static List<Member> members = new ArrayList<>();
    private static List<Document> documents = new ArrayList<>();

public Library() {
    }
    public static void addDocument(Document document) {
        documents.add(document);
    }

    public static Document findDocumentByTitle(String title) {
        for (Document document : documents) {
            if (document.getTitle().equals(title)) {
                return document;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample7\src\FJC.java:23: 错误: members 在 Library 中是 private 访问控制
        for (Member member : Library.members) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample7\src\FJC.java:30: 错误: members 在 Library 中是 private 访问控制
        Library.members.add(this);
               ^
2 个错误
=== END COMPILE LOG ===*/
