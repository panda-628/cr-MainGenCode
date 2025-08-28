import java.util.*;

// Member class
 class Member {
    private String firstName;
    private String lastName;
    private List<String> borrowedBooks;

    /**
     * Register a new member.
     * @param firstName The first name of the member
     * @param lastName The last name of the member
     * @return True if registration is successful, false otherwise
     */
public Member() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            return false;
        }
        for (Member member : Library.getMembers()) {
            if (member.getFirstName().equals(firstName) && member.getLastName().equals(lastName)) {
                return false;
            }
        }
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setBorrowedBooks(new ArrayList<>());
        Library.addMember(this);
        return true;
    }

    /**
     * Borrow a book and create a record in the system.
     * @param bookTitle The title of the book to be borrowed
     * @return True if the book is successfully borrowed, false otherwise
     */
    public boolean borrowBook(String bookTitle) {
        if (this.getBorrowedBooks().size() >= 3) {
            return false;
        }
        Document document = Library.findDocumentByTitle(bookTitle);
        if (document instanceof Volume) {
            Volume volume = (Volume) document;
            if (document instanceof Book && !volume.isBorrowed()) {
                volume.setBorrowed(true);
                volume.setBorrowDate(new Date());
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(volume.getBorrowDate());
                calendar.add(Calendar.DATE, 7);
                volume.setReturnDueDate(calendar.getTime());
                this.getBorrowedBooks().add(bookTitle);
                return true;
            }
        }
        return false;
    }

    /**
     * Extend a borrowed record’s return due date.
     * @param bookTitle The title of the book to be extended
     * @return The new return due date if successful, otherwise the original return due date
     */
    public Date extendReturnDueDate(String bookTitle) {
        Document document = Library.findDocumentByTitle(bookTitle);
        if (document instanceof Volume) {
            Volume volume = (Volume) document;
            if (this.getBorrowedBooks().contains(bookTitle) && new Date().before(volume.getReturnDueDate())) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(volume.getReturnDueDate());
                calendar.add(Calendar.DATE, 7);
                volume.setReturnDueDate(calendar.getTime());
                return volume.getReturnDueDate();
            }
        }
        return null;
    }

    /**
     * Return a book.
     * @param bookTitle The title of the book to be returned
     * @throws Exception when the book is not borrowed by the member
     */
    public void returnBook(String bookTitle) throws Exception {
        if (this.getBorrowedBooks().contains(bookTitle)) {
            Document document = Library.findDocumentByTitle(bookTitle);
            if (document instanceof Volume) {
                Volume volume = (Volume) document;
                volume.setBorrowed(false);
                volume.setBorrowDate(null);
                volume.setReturnDueDate(null);
                this.getBorrowedBooks().remove(bookTitle);
            }
        } else {
            throw new Exception("The member has not borrowed the book");
        }
    }

    /**
     * List all borrowed book titles for a member.
     * @return A list of borrowed book titles
     */
    public List<String> listBorrowedBooks() {
        return this.getBorrowedBooks();
    }

    // Getters and setters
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

    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<String> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

// Document class (abstract)
public abstract class Document {
    private String title;

    // Getters and setters
public Document() {
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

// Volume class (abstract)
public abstract class Volume extends Document {
    private String author;
    private boolean borrowed;
    private Date borrowDate;
    private Date returnDueDate;

    // Getters and setters
public Volume() {
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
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

    public Date getReturnDueDate() {
        return returnDueDate;
    }

    public void setReturnDueDate(Date returnDueDate) {
        this.returnDueDate = returnDueDate;
    }
}

// Journal class
 class Journal extends Document {
    private Date publicationDate;

    // Getters and setters
public Journal() {
    }
    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

// Book class
 class Book extends Volume {
    // Additional fields and methods specific to Book
public Book() {
    }
}

// Dictionary class
 class Dictionary extends Volume {
    // Additional fields and methods specific to Dictionary
public Dictionary() {
    }
}

// Comic class
 class Comic extends Volume {
    private String recipientName;

    // Getters and setters
public Comic() {
    }
    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

// Library class
 class Library {
    private static List<Member> members = new ArrayList<>();
    private static Set<Document> documents = new HashSet<>();

public Library() {
    }
    public static List<Member> getMembers() {
        return members;
    }

    public static void addMember(Member member) {
        members.add(member);
    }

    public static Set<Document> getDocuments() {
        return documents;
    }

    public static void addDocument(Document document) {
        documents.add(document);
    }

    public static Document findDocumentByTitle(String title) {
        for (Document document : documents) {
            if (document.getTitle().equals(title)) {
                return document;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:51:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample5\src\FJC.java:132: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample5\src\FJC.java:146: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Document() {
}
public Volume() {
}
