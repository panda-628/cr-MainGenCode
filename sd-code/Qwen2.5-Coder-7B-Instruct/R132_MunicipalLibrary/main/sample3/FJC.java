import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library member.
 */
 class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

    /**
     * Registers a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
public Member() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
        return true;
    }

    /**
     * Borrows a book.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle) {
        if (borrowedBooks.size() >= 3) {
            return false;
        }
        // Assume there is a method to find a book by title
        Book book = findBookByTitle(bookTitle);
        if (book != null && book.isBorrowable()) {
            borrowedBooks.add(book);
            book.setBorrowed(true);
            return true;
        }
        return false;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param bookTitle The title of the book to extend the due date.
     * @return The new due date if successful, otherwise the current due date.
     */
    public LocalDate extendDueDate(String bookTitle) {
        Book book = findBookByTitle(bookTitle);
        if (book != null && book.isBorrowed() && !isReturnDueDatePassed(book)) {
            LocalDate dueDate = book.getDueDate();
            book.setDueDate(dueDate.plusDays(7));
            return book.getDueDate();
        }
        return book.getDueDate();
    }

    /**
     * Returns a borrowed book.
     * @param bookTitle The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle) {
        Book book = findBookByTitle(bookTitle);
        if (book != null && book.isBorrowed()) {
            book.setBorrowed(false);
            borrowedBooks.remove(book);
            return true;
        }
        return false;
    }

    /**
     * Lists all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> getBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    /**
     * Finds a book by title.
     * @param title The title of the book.
     * @return The book if found, null otherwise.
     */
    private Book findBookByTitle(String title) {
        // Assuming there is a library object to find books
        return library.findBookByTitle(title);
    }

    /**
     * Checks if the return due date has passed.
     * @param book The book to check.
     * @return true if the return due date has passed, false otherwise.
     */
    private boolean isReturnDueDatePassed(Book book) {
        return LocalDate.now().isAfter(book.getDueDate());
    }

    // Getters and setters for private properties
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
 * Represents a document.
 */
 class Document {
    private String title;
    private boolean isBorrowed;

    /**
     * Constructs a document with the given title.
     * @param title The title of the document.
     */
public Document() {
        this.isBorrowed = false;
    }
    public Document(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    /**
     * Returns the title of the document.
     * @return The title of the document.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Checks if the document can be borrowed.
     * @return true if the document can be borrowed, false otherwise.
     */
    public boolean isBorrowable() {
        return false;
    }

    /**
     * Sets whether the document is borrowed or not.
     * @param borrowed true if the document is borrowed, false otherwise.
     */
    public void setBorrowed(boolean borrowed) {
        this.isBorrowed = borrowed;
    }
}

/**
 * Represents a book.
 */
 class Book extends Document {
    private LocalDate dueDate;

    /**
     * Constructs a book with the given title and author.
     * @param title The title of the book.
     * @param author The author of the book.
     */
public Book() {
    }
    public Book(String title, String author) {
        super(title);
    }

    /**
     * Returns the due date of the book.
     * @return The due date of the book.
     */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date of the book.
     * @param dueDate The due date of the book.
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Checks if the book can be borrowed.
     * @return true if the book can be borrowed, false otherwise.
     */
    @Override
    public boolean isBorrowable() {
        return true;
    }
}

/**
 * Represents a journal.
 */
 class Journal extends Document {
    private LocalDate publicationDate;

    /**
     * Constructs a journal with the given title and publication date.
     * @param title The title of the journal.
     * @param publicationDate The publication date of the journal.
     */
public Journal() {
    }
    public Journal(String title, LocalDate publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    /**
     * Returns the publication date of the journal.
     * @return The publication date of the journal.
     */
    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    /**
     * Checks if the journal can be borrowed.
     * @return false, as journals cannot be borrowed.
     */
    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents a dictionary.
 */
 class Dictionary extends Document {
    /**
     * Constructs a dictionary with the given title.
     * @param title The title of the dictionary.
     */
public Dictionary() {
    }
    public Dictionary(String title) {
        super(title);
    }

    /**
     * Checks if the dictionary can be borrowed.
     * @return false, as dictionaries cannot be borrowed.
     */
    @Override
    public boolean isBorrowable() {
        return false;
    }
}

/**
 * Represents a comic.
 */
 class Comic extends Document {
    private String recipientName;

    /**
     * Constructs a comic with the given title and recipient name.
     * @param title The title of the comic.
     * @param recipientName The recipient name of the comic.
     */
public Comic() {
    }
    public Comic(String title, String recipientName) {
        super(title);
        this.recipientName = recipientName;
    }

    /**
     * Returns the recipient name of the comic.
     * @return The recipient name of the comic.
     */
    public String getRecipientName() {
        return recipientName;
    }

    /**
     * Checks if the comic can be borrowed.
     * @return false, as comics cannot be borrowed.
     */
    @Override
    public boolean isBorrowable() {
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:34:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:126: 错误: 已在类 Member中定义了方法 getBorrowedBooks()
    public List<Book> getBorrowedBooks() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:55: 错误: 找不到符号
        if (book != null && book.isBorrowed() && !isReturnDueDatePassed(book)) {
                                ^
  符号:   方法 isBorrowed()
  位置: 类型为Book的变量 book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:70: 错误: 找不到符号
        if (book != null && book.isBorrowed()) {
                                ^
  符号:   方法 isBorrowed()
  位置: 类型为Book的变量 book
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R132_MunicipalLibrary_sample3\src\FJC.java:97: 错误: 找不到符号
        return library.findBookByTitle(title);
               ^
  符号:   变量 library
  位置: 类 Member
4 个错误
=== END COMPILE LOG ===*/
