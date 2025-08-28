import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private Map<String, LocalDate> borrowedBooks; // Maps book title to due date

public Member() {
        this.borrowedBooks = new HashMap<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new HashMap<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration succeeds, false otherwise.
     * @throws IllegalArgumentException if the first name or surname is invalid.
     */
    public static boolean registerMember(List<Member> members, String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        for (Member member : members) {
            if ((member.firstName + " " + member.surname).equals(fullName)) {
                return false;
            }
        }
        members.add(new Member(firstName.trim(), surname.trim()));
        return true;
    }

    /**
     * Borrows a book.
     * @param title The title of the book to borrow.
     * @param library The library instance.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String title, Library library) {
        if (borrowedBooks.size() >= 3 || !library.isBookAvailable(title)) {
            return false;
        }
        Book book = library.findBookByTitle(title);
        if (book == null || !(book instanceof Book)) {
            return false;
        }
        borrowedBooks.put(title, LocalDate.now().plusDays(7));
        book.setBorrowed(true);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param title The title of the book to extend.
     * @return The new due date if successful, or the current due date if failed.
     */
    public LocalDate extendDueDate(String title) {
        if (!borrowedBooks.containsKey(title)) {
            return null;
        }
        LocalDate dueDate = borrowedBooks.get(title);
        if (LocalDate.now().isAfter(dueDate)) {
            return dueDate;
        }
        LocalDate newDueDate = dueDate.plusDays(7);
        borrowedBooks.put(title, newDueDate);
        return newDueDate;
    }

    /**
     * Returns a borrowed book.
     * @param title The title of the book to return.
     * @param library The library instance.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String title, Library library) {
        if (!borrowedBooks.containsKey(title)) {
            return false;
        }
        LocalDate dueDate = borrowedBooks.get(title);
        if (LocalDate.now().isAfter(dueDate)) {
            return false;
        }
        borrowedBooks.remove(title);
        Book book = library.findBookByTitle(title);
        if (book != null) {
            book.setBorrowed(false);
        }
        return true;
    }

    /**
     * Lists all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        return new ArrayList<>(borrowedBooks.keySet());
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
}

/**
 * Represents a volume in the library.
 */
abstract class Volume extends Document {
    protected String author;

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
 * Represents a book in the library.
 */
class Book extends Volume {
    private boolean borrowed;

public Book() {
        this.borrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.borrowed = false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}

/**
 * Represents a comic in the library.
 */
class Comic extends Volume {
    private String recipientName;

public Comic() {
    }
    public Comic(String title, String author, String recipientName) {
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

/**
 * Represents a dictionary in the library.
 */
class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a journal in the library.
 */
class Journal extends Document {
    private LocalDate publicationDate;

public Journal() {
    }
    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents the library.
 */
class Library {
    private List<Document> documents;
    private List<Member> members;

    public Library() {
        this.documents = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    /**
     * Adds a new document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Finds a book by its title.
     * @param title The title of the book.
     * @return The book if found, null otherwise.
     */
    public Book findBookByTitle(String title) {
        for (Document document : documents) {
            if (document instanceof Book && document.getTitle().equals(title)) {
                return (Book) document;
            }
        }
        return null;
    }

    /**
     * Checks if a book is available for borrowing.
     * @param title The title of the book.
     * @return true if the book is available, false otherwise.
     */
    public boolean isBookAvailable(String title) {
        Book book = findBookByTitle(title);
        return book != null && !book.isBorrowed();
    }

    // Getters and Setters
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:30:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
