import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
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
                return false; // Duplicate member
            }
        }
        
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public Set<Document> getDocuments() {
        return documents;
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
     * Allows a member to borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Max books limit reached
        }
        
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle) && !isBookBorrowed(bookTitle)) {
                BorrowRecord record = new BorrowRecord(today, addDays(today, 7), (Book) doc);
                borrowRecords.add(record);
                return true;
            }
        }
        return false;
    }

    /**
     * Allows a member to return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                // Check for overdue
                if (record.isOverdue(today)) {
                    return false; // Cannot return overdue book
                }
                borrowRecords.remove(record);
                return true; // Book returned successfully
            }
        }
        return false; // Book not found in borrowed records
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date if extended, current due date otherwise.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null; // Book not found
    }

    /**
     * Lists all borrowed book titles for this member.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    private boolean isBookBorrowed(String bookTitle) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return true;
            }
        }
        return false;
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, days);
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
     * Extends the return due date of the borrowed book by 7 days.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        if (!isOverdue(today)) {
            returnDue = addDays(returnDue, 7);
            return returnDue;
        }
        return returnDue; // Cannot extend overdue
    }

    /**
     * Checks if the book is overdue.
     * @param today The current date.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public Book getBook() {
        return book;
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, days);
        return calendar.getTime();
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
    // Additional attributes and methods for Book can be added here
}

class Dictionary extends Volume {
    // Additional attributes and methods for Dictionary can be added here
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

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:30:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample2\src\FJC.java:67: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
