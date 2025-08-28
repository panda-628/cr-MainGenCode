import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library member with a first name and surname.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

    /**
     * Constructor for creating a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @throws IllegalArgumentException if firstName or surname is null, empty, or whitespace.
     */
public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("First name and surname cannot be null, empty, or whitespace.");
        }
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters and setters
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
 * Represents a library document with a title.
 */
 class Document {
    private String title;

    /**
     * Constructor for creating a new document.
     * @param title The title of the document.
     * @throws IllegalArgumentException if title is null or empty.
     */
public Document() {
    }
    public Document(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
        this.title = title;
    }

    // Getter and setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

/**
 * Represents a book, which can be borrowed.
 */
 class Book extends Document {
    private String author;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    /**
     * Constructor for creating a new book.
     * @param title The title of the book.
     * @param author The author of the book.
     * @throws IllegalArgumentException if title or author is null or empty.
     */
public Book() {
    }
    public Book(String title, String author) {
        super(title);
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty.");
        }
        this.author = author;
    }

    // Getters and setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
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
}

/**
 * Represents a library with a set of documents and members.
 */
 class Library {
    private List<Document> documents;
    private List<Member> members;

    /**
     * Constructor for creating a new library.
     */
    public Library() {
        this.documents = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    /**
     * Registers a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (members.stream().anyMatch(member -> member.getFirstName().equals(firstName) && member.getSurname().equals(surname))) {
            return false;
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Borrows a book for a member.
     * @param member The member borrowing the book.
     * @param title The title of the book to borrow.
     * @return true if borrowing is successful, false otherwise.
     */
    public boolean borrowBook(Member member, String title) {
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        Book book = findBook(title);
        if (book == null || member.getBorrowedBooks().stream().anyMatch(borrowedBook -> borrowedBook.getTitle().equals(title))) {
            return false;
        }
        book.setBorrowDate(LocalDate.now());
        book.setDueDate(LocalDate.now().plusDays(7));
        member.getBorrowedBooks().add(book);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param member The member extending the due date.
     * @param title The title of the book.
     * @return The new due date if extension is successful, the original due date otherwise.
     */
    public LocalDate extendDueDate(Member member, String title) {
        Book book = findBook(title);
        if (book == null || !member.getBorrowedBooks().stream().anyMatch(borrowedBook -> borrowedBook.getTitle().equals(title))) {
            return book.getDueDate();
        }
        if (LocalDate.now().isAfter(book.getDueDate())) {
            book.setDueDate(book.getDueDate().plusDays(7));
            return book.getDueDate();
        }
        return book.getDueDate();
    }

    /**
     * Returns a book to the library.
     * @param member The member returning the book.
     * @param title The title of the book to return.
     * @return true if returning is successful, false otherwise.
     */
    public boolean returnBook(Member member, String title) {
        Book book = findBook(title);
        if (book == null || !member.getBorrowedBooks().stream().anyMatch(borrowedBook -> borrowedBook.getTitle().equals(title))) {
            return false;
        }
        member.getBorrowedBooks().remove(book);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param member The member whose borrowed books are listed.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(Member member) {
        return member.getBorrowedBooks().stream().map(Book::getTitle).toList();
    }

    /**
     * Finds a book by its title.
     * @param title The title of the book to find.
     * @return The book if found, null otherwise.
     */
    private Book findBook(String title) {
        return documents.stream()
                .filter(document -> document instanceof Book)
                .map(document -> (Book) document)
                .filter(book -> book.getTitle().equals(title))
                .findFirst()
                .orElse(null);
    }

    // Getters and setters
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
2025-06-29 23:51:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
