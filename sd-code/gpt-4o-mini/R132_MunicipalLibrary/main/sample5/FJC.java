import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Document Class
abstract class Document {
    private String title;
    private boolean isBorrowed;

public Document() {
        this.isBorrowed = false;
    }
    public Document(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

// Book Class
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

// Journal Class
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
}

// Member Class
class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;
    private final int MAX_BORROWED_BOOKS = 3;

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

    public boolean registerMember(String firstName, String surname) {
        // Registration logic
        // For simplicity, this method is not implemented here
        return true;
    }

    public boolean borrowBook(Book book) {
        if (book.isBorrowed() || borrowedBooks.size() >= MAX_BORROWED_BOOKS) {
            return false;
        }
        borrowedBooks.add(book);
        book.setBorrowed(true);
        return true;
    }

    public String extendDueDate(String title) {
        // Extend due date logic
        // This method is not implemented here
        return "Due date extended.";
    }

    public boolean returnBook(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equals(title)) {
                borrowedBooks.remove(book);
                book.setBorrowed(false);
                return true;
            }
        }
        return false;
    }

    public List<String> listBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }
}

// Library Class
class Library {
    private List<Document> documents;
    private List<Member> members;

    public Library() {
        this.documents = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public boolean addDocument(Document document) {
        documents.add(document);
        return true;
    }

    public boolean registerMember(String firstName, String surname) {
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    public Document findDocument(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null; // Document not found
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:28:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
