import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class LibraryManagementSystem {
    private Map<String, Member> members;
    private Map<String, Document> documents;

    public LibraryManagementSystem() {
        members = new HashMap<>();
        documents = new HashMap<>();
    }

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
        String fullName = firstName + " " + surname;
        if (members.containsKey(fullName)) {
            return false;
        }
        members.put(fullName, new Member(firstName, surname));
        return true;
    }

    /**
     * Borrow a book and create a record in the system.
     * @param bookTitle The title of the book to borrow.
     * @param memberFullName The full name of the member borrowing the book.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(String bookTitle, String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return false;
        }
        Document document = documents.get(bookTitle);
        if (document == null || !(document instanceof Book)) {
            return false;
        }
        Book book = (Book) document;
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        if (book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(true);
        member.getBorrowedBooks().add(book);
        book.setBorrowDate(LocalDate.now());
        book.setReturnDueDate(LocalDate.now().plusDays(7));
        return true;
    }

    /**
     * Extend a borrowed record's return due date.
     * @param bookTitle The title of the book to extend.
     * @param memberFullName The full name of the member whose book is being extended.
     * @return The new due date if extension is successful, the current due date otherwise.
     */
    public LocalDate extendDueDate(String bookTitle, String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return null;
        }
        Book book = (Book) documents.get(bookTitle);
        if (book == null || !member.getBorrowedBooks().contains(book)) {
            return null;
        }
        if (LocalDate.now().isAfter(book.getBorrowDate())) {
            book.setReturnDueDate(book.getReturnDueDate().plusDays(7));
        }
        return book.getReturnDueDate();
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to return.
     * @param memberFullName The full name of the member returning the book.
     * @return true if return is successful, false otherwise.
     */
    public boolean returnBook(String bookTitle, String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return false;
        }
        Book book = (Book) documents.get(bookTitle);
        if (book == null || !member.getBorrowedBooks().contains(book)) {
            return false;
        }
        if (LocalDate.now().isAfter(book.getReturnDueDate())) {
            return false;
        }
        book.setBorrowed(false);
        member.getBorrowedBooks().remove(book);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @param memberFullName The full name of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> getBorrowedBooks(String memberFullName) {
        Member member = members.get(memberFullName);
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> borrowedBooks = new ArrayList<>();
        for (Document doc : member.getBorrowedBooks()) {
            borrowedBooks.add(doc.getTitle());
        }
        return borrowedBooks;
    }

    /**
     * Add a document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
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

abstract class Document {
    private String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Book extends Document {
    private boolean borrowed;
    private LocalDate borrowDate;
    private LocalDate returnDueDate;

public Book() {
    }
    public Book(String title) {
        super(title);
    }

    // Getters and Setters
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

    public LocalDate getReturnDueDate() {
        return returnDueDate;
    }

    public void setReturnDueDate(LocalDate returnDueDate) {
        this.returnDueDate = returnDueDate;
    }
}

class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    // Getters and Setters
    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

abstract class Volume extends Document {
    private String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    // Getters and Setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

class BD extends Volume {
    private String recipientName;

public BD() {
    }
    public BD(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    // Getters and Setters
    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:50:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
