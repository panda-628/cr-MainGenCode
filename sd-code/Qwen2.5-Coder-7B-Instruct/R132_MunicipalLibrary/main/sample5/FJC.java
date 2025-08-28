import java.util.*;

/**
 * Represents a library member.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

    /**
     * Constructor for Member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     */
public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getter and Setter methods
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

    /**
     * Checks if the member has reached the maximum number of borrowed books.
     * @return true if the member has borrowed 3 or more books, false otherwise.
     */
    public boolean hasReachedMaxBooks() {
        return borrowedBooks.size() >= 3;
    }
}

/**
 * Represents a document with a title and unique identifier.
 */
 class Document {
    private String title;
    private String uniqueIdentifier;

    /**
     * Constructor for Document.
     * @param title The title of the document.
     * @param uniqueIdentifier The unique identifier of the document.
     */
public Document() {
    }
    public Document(String title, String uniqueIdentifier) {
        this.title = title;
        this.uniqueIdentifier = uniqueIdentifier;
    }

    // Getter and Setter methods
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUniqueIdentifier() {
        return uniqueIdentifier;
    }

    public void setUniqueIdentifier(String uniqueIdentifier) {
        this.uniqueIdentifier = uniqueIdentifier;
    }
}

/**
 * Represents a volume, which can be a dictionary, book, or comic.
 */
 class Volume extends Document {
    private String author;

    /**
     * Constructor for Volume.
     * @param title The title of the volume.
     * @param uniqueIdentifier The unique identifier of the volume.
     * @param author The author of the volume.
     */
public Volume() {
    }
    public Volume(String title, String uniqueIdentifier, String author) {
        super(title, uniqueIdentifier);
        this.author = author;
    }

    // Getter and Setter methods
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

/**
 * Represents a book, which can be borrowed.
 */
 class Book extends Volume {
    /**
     * Constructor for Book.
     * @param title The title of the book.
     * @param uniqueIdentifier The unique identifier of the book.
     * @param author The author of the book.
     */
public Book() {
    }
    public Book(String title, String uniqueIdentifier, String author) {
        super(title, uniqueIdentifier, author);
    }
}

/**
 * Represents a journal, which has a publication date.
 */
 class Journal extends Volume {
    private Date publicationDate;

    /**
     * Constructor for Journal.
     * @param title The title of the journal.
     * @param uniqueIdentifier The unique identifier of the journal.
     * @param author The author of the journal.
     * @param publicationDate The publication date of the journal.
     */
public Journal() {
    }
    public Journal(String title, String uniqueIdentifier, String author, Date publicationDate) {
        super(title, uniqueIdentifier, author);
        this.publicationDate = publicationDate;
    }

    // Getter and Setter methods
    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

/**
 * Represents a borrow record with attributes for the book, member, borrow date, and due date.
 */
 class BorrowRecord {
    private Book book;
    private Member member;
    private Date borrowDate;
    private Date dueDate;

    /**
     * Constructor for BorrowRecord.
     * @param book The book being borrowed.
     * @param member The member borrowing the book.
     */
public BorrowRecord() {
        this.borrowDate = new Date();
        this.dueDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000);
    }
    public BorrowRecord(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.borrowDate = new Date();
        this.dueDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000);
    }

    // Getter and Setter methods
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

/**
 * Represents the library system.
 */
 class Library {
    private List<Member> members;
    private List<Book> books;
    private List<Journal> journals;
    private List<Volume> volumes;
    private List<BorrowRecord> borrowRecords;

    /**
     * Constructor for Library.
     */
    public Library() {
        this.members = new ArrayList<>();
        this.books = new ArrayList<>();
        this.journals = new ArrayList<>();
        this.volumes = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
    }

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if the member is registered successfully, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }

        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param title The title of the book to borrow.
     * @param member The member borrowing the book.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String title, Member member) {
        if (member.hasReachedMaxBooks()) {
            return false;
        }

        Book book = null;
        for (Book b : books) {
            if (b.getTitle().equals(title)) {
                book = b;
                break;
            }
        }

        if (book == null || !borrowRecords.isEmpty()) {
            return false;
        }

        borrowRecords.add(new BorrowRecord(book, member));
        member.getBorrowedBooks().add(book);
        return true;
    }

    /**
     * Extends the return due date for a borrowed book.
     * @param title The title of the book to extend.
     * @param member The member borrowing the book.
     * @return The new due date if the extension is successful, the original due date otherwise.
     */
    public Date extendDueDate(String title, Member member) {
        Date newDueDate = null;
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title) && record.getMember().equals(member)) {
                newDueDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000);
                record.setDueDate(newDueDate);
                break;
            }
        }

        return newDueDate;
    }

    /**
     * Returns a book for a member.
     * @param title The title of the book to return.
     * @param member The member returning the book.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String title, Member member) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title) && record.getMember().equals(member)) {
                borrowRecords.remove(record);
                member.getBorrowedBooks().remove(record.getBook());
                return true;
            }
        }

        return false;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param member The member to list borrowed books for.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(Member member) {
        List<String> borrowedBookTitles = new ArrayList<>();
        for (Book book : member.getBorrowedBooks()) {
            borrowedBookTitles.add(book.getTitle());
        }
        return borrowedBookTitles;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:52:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
