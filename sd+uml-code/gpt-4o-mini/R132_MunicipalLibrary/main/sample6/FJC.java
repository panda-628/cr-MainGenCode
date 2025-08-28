import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Register a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if the member is registered successfully, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getSurname().equalsIgnoreCase(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Add a document to the library.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> m) {
        this.members = m;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> d) {
        this.documents = d;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }

    /**
     * Borrow a book from the library.
     * @param bookTitle The title of the book to borrow.
     * @param today The date of borrowing.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Maximum books limit reached
        }

        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equalsIgnoreCase(bookTitle)) {
                Book book = (Book) doc;
                if (!isBookAlreadyBorrowed(book)) {
                    BorrowRecord record = new BorrowRecord(today, calculateDueDate(today), book);
                    borrowRecords.add(record);
                    return true;
                }
            }
        }
        return false; // Book not found or already borrowed
    }

    /**
     * Return a borrowed book to the library.
     * @param bookTitle The title of the book to return.
     * @param today The date of returning.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equalsIgnoreCase(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false; // Cannot return overdue book
                }
                borrowRecords.remove(record);
                return true;
            }
        }
        return false; // Book not borrowed
    }

    /**
     * Extend the return due date of a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date if extended, or the original due date if not.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equalsIgnoreCase(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null; // Book not found
    }

    /**
     * List all borrowed book titles by this member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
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

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }

    private boolean isBookAlreadyBorrowed(Book book) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().equals(book)) {
                return true;
            }
        }
        return false;
    }

    private Date calculateDueDate(Date today) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        return calendar.getTime();
    }
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public BorrowRecord(Date borrowingDate, Date returnDue, Book book) {
        this.borrowingDate = borrowingDate;
        this.returnDue = returnDue;
        this.book = book;
    }

    /**
     * Extend the due date by adding 7 days.
     * @param today The current date.
     * @return The new due date if the extension is successful.
     */
    public Date extendDueDate(Date today) {
        if (!isOverdue(today)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(returnDue);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            returnDue = calendar.getTime();
            return returnDue;
        }
        return returnDue; // Cannot extend overdue
    }

    /**
     * Check if the book is overdue.
     * @param today The current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters and Setters
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {
}

class Dictionary extends Volume {
}

class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:30:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample6\src\FJC.java:72: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
