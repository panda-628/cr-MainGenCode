import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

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

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() < 3 && book != null && !book.isBorrowed()) {
            borrowedBooks.add(book);
            book.setBorrowed(true);
            book.setBorrowDate(new Date());
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_YEAR, 7);
            book.setDueDate(calendar.getTime());
            return true;
        }
        return false;
    }

    public boolean returnBook(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equals(title)) {
                if (new Date().after(book.getDueDate())) {
                    return false; // Cannot return overdue book
                }
                borrowedBooks.remove(book);
                book.setBorrowed(false);
                return true;
            }
        }
        return false; // Book not found in borrowed list
    }

    public String extendDueDate(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equals(title)) {
                if (new Date().before(book.getDueDate()) || new Date().equals(book.getDueDate())) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(book.getDueDate());
                    calendar.add(Calendar.DAY_OF_YEAR, 7);
                    book.setDueDate(calendar.getTime());
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    return sdf.format(book.getDueDate());
                }
                return sdf.format(book.getDueDate()); // Cannot extend overdue
            }
        }
        return ""; // Book not found
    }

    public List<String> listBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }
}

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

class Book extends Volume {
    private boolean isBorrowed;
    private Date borrowDate;
    private Date dueDate;

public Book() {
        this.isBorrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.isBorrowed = false;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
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

class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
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
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Add a document to the library.
     * @param document The document to add (Book or Journal).
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Borrow a book for a member.
     * @param member The member borrowing the book.
     * @param title The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(Member member, String title) {
        for (Document doc : documents) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return member.borrowBook((Book) doc);
            }
        }
        return false; // Book not found or not a book type
    }

    /**
     * Return a borrowed book for a member.
     * @param member The member returning the book.
     * @param title The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(Member member, String title) {
        return member.returnBook(title);
    }

    /**
     * Extend the due date of a borrowed book for a member.
     * @param member The member requesting the extension.
     * @param title The title of the book to extend.
     * @return The new due date if successful, or the original due date if not.
     */
    public String extendDueDate(Member member, String title) {
        return member.extendDueDate(title);
    }

    /**
     * List all borrowed book titles for a member.
     * @param member The member whose borrowed books are to be listed.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBooks(Member member) {
        return member.listBorrowedBooks();
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:15:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R132_MunicipalLibrary_sample10\src\FJC.java:77: 错误: 找不到符号
                return sdf.format(book.getDueDate()); // Cannot extend overdue
                       ^
  符号:   变量 sdf
  位置: 类 Member
1 个错误
=== END COMPILE LOG ===*/
