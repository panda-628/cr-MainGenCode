import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Member {
    private String firstName;
    private String lastName;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerNewMember(String firstName, String lastName) {
        // Check for null or empty names
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        // Check for duplicate member
        for (Member member : Library.getMembers()) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }
        // Registration succeeds
        Member newMember = new Member(firstName, lastName);
        Library.addMember(newMember);
        return true;
    }

    /**
     * Borrow a book and create a record in the system.
     * @param bookTitle The title of the book to be borrowed.
     * @return True if the operation succeeds, false otherwise.
     */
    public boolean borrowBook(String bookTitle) {
        // Check if book exists and is available for borrowing
        for (Book book : Library.getBooks()) {
            if (book.getTitle().equals(bookTitle) && book instanceof Book && !book.isBorrowed() && borrowedBooks.size() < 3) {
                book.setBorrowed(true);
                borrowedBooks.add((Book) book);
                book.setBorrowDate(new Date());
                book.setDueDate(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000));
                return true;
            }
        }
        return false;
    }

    /**
     * Extend a borrowed record’s return due date.
     * @param bookTitle The title of the book to extend the due date.
     * @return The new due date if successful, the original due date if failed.
     */
    public Date extendDueDate(String bookTitle) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equals(bookTitle) && book.getDueDate().after(new Date())) {
                Date newDueDate = new Date(book.getDueDate().getTime() + 7 * 24 * 60 * 60 * 1000);
                book.setDueDate(newDueDate);
                return newDueDate;
            }
        }
        return null;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to be returned.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equals(bookTitle)) {
                if (book.getDueDate().before(new Date())) {
                    return false; // Reject the returned request and keep the borrowed record
                } else {
                    book.setBorrowed(false);
                    borrowedBooks.remove(book);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * List all borrowed book titles for a member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        List<String> borrowedBookTitles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            borrowedBookTitles.add(book.getTitle());
        }
        return borrowedBookTitles;
    }
}

class Document {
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
}

class Volume extends Document {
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

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

class Book extends Volume {
    private boolean borrowed;
    private Date borrowDate;
    private Date dueDate;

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

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

class Library {
    private static List<Member> members = new ArrayList<>();
    private static List<Document> documents = new ArrayList<>();

public Library() {
    }
    public static List<Member> getMembers() {
        return members;
    }

    public static void addMember(Member member) {
        members.add(member);
    }

    public static List<Document> getDocuments() {
        return documents;
    }

    public static void addDocument(Document document) {
        documents.add(document);
    }

    public static List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        for (Document doc : documents) {
            if (doc instanceof Book) {
                books.add((Book) doc);
            }
        }
        return books;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:14:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
