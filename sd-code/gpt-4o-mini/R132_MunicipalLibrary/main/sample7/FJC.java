import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Main Library class
class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        members = new ArrayList<>();
        documents = new ArrayList<>();
    }

    /**
     * Register a new member to the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getSurname().equalsIgnoreCase(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Add a document to the library collection.
     * @param document The document to be added.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Find a document by title.
     * @param title The title of the document.
     * @return The document if found, null otherwise.
     */
    public Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equalsIgnoreCase(title)) {
                return doc;
            }
        }
        return null;
    }
}

// Abstract Document class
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
}

// Book class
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
}

// Journal class
class Journal extends Document {
    private Date publicationDate;

public Journal() {
    }
    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }
}

// Volume class (Base for Comics and Dictionaries)
abstract class Volume extends Document {
public Volume() {
    }
    public Volume(String title) {
        super(title);
    }
}

// Comic class
class Comic extends Volume {
    private String recipientName;

public Comic() {
    }
    public Comic(String title, String recipientName) {
        super(title);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }
}

// Member class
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

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    /**
     * Borrow a book from the library.
     * @param book The book to borrow.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= 3) {
            return false; // Cannot borrow more than 3 books
        }
        borrowedBooks.add(book);
        return true;
    }

    /**
     * Return a borrowed book.
     * @param title The title of the book to return.
     * @return true if the return is successful, false otherwise.
     */
    public boolean returnBook(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                borrowedBooks.remove(book);
                return true; // Book returned
            }
        }
        return false; // Book not found in borrowed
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
}
/*=== COMPILE LOG ===
2025-06-30 09:36:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
