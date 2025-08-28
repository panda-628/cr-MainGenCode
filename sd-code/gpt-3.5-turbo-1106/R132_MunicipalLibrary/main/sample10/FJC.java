import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Member {
    private String firstName;
    private String lastName;
    private List<BorrowedRecord> borrowedRecords;

public Member() {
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

    public List<BorrowedRecord> getBorrowedRecords() {
        return borrowedRecords;
    }

    public void setBorrowedRecords(List<BorrowedRecord> borrowedRecords) {
        this.borrowedRecords = borrowedRecords;
    }

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param lastName The last name of the member.
     * @return True if the registration is successful, false otherwise.
     */
    public boolean registerNewMember(String firstName, String lastName) {
        // Implementation logic
        return true;
    }

    /**
     * Borrow a book and create a record in the system.
     * @param bookTitle The title of the book to be borrowed.
     * @return True if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle) {
        // Implementation logic
        return true;
    }

    /**
     * Extend a borrowed record’s return due date.
     * @param bookTitle The title of the book for which the return due date is to be extended.
     * @return The new return due date if the extension is successful, otherwise the original return due date.
     */
    public Date extendReturnDueDate(String bookTitle) {
        // Implementation logic
        return new Date();
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to be returned.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle) {
        // Implementation logic
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks() {
        // Implementation logic
        return new ArrayList<>();
    }
}

class Document {
    private String title;

public Document() {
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
    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

class BorrowedRecord {
    private String bookTitle;
    private Date borrowDate;
    private Date returnDueDate;

public BorrowedRecord() {
    }
    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getReturnDueDate() {
        return returnDueDate;
    }

    public void setReturnDueDate(Date returnDueDate) {
        this.returnDueDate = returnDueDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:12:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
