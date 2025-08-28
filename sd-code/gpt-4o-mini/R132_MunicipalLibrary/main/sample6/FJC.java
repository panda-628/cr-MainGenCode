import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Base Document class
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

// Volume class extending Document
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
}

// Book class extending Volume
class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

// Journal class extending Document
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

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= 3) {
            return false; // Cannot borrow more than three books
        }
        borrowedBooks.add(book);
        return true;
    }

    public boolean returnBook(Book book) {
        return borrowedBooks.remove(book);
    }

    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }
}

// Library class
class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Invalid name
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    public boolean addDocument(Document document) {
        documents.add(document);
        return true;
    }

    public boolean borrowBook(Member member, String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                Book book = (Book) doc;
                if (member.borrowBook(book)) {
                    return true; // Book borrowed successfully
                }
            }
        }
        return false; // Book not found or cannot be borrowed
    }

    public boolean returnBook(Member member, String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                Book book = (Book) doc;
                if (member.returnBook(book)) {
                    return true; // Book returned successfully
                }
            }
        }
        return false; // Book not found or not borrowed by member
    }

    public List<String> listBorrowedBooks(Member member) {
        return member.listBorrowedBookTitles();
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:41:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
