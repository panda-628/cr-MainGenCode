import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Register a new member.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && 
                member.getSurname().equalsIgnoreCase(surname)) {
                return false; // Duplicate member
            }
        }

        Member newMember = new Member(firstName, surname);
        members.add(newMember);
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

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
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
     * Borrow a book and create a record in the system.
     * @param bookTitle The title of the book to borrow.
     * @param today The date of borrowing.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Max limit reached
        }

        for (Document doc : Library.documents) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle)) {
                for (BorrowRecord record : borrowRecords) {
                    if (record.getBook().getTitle().equals(bookTitle)) {
                        return false; // Book is already borrowed
                    }
                }
                Book book = (Book) doc;
                BorrowRecord newRecord = new BorrowRecord(today, book);
                borrowRecords.add(newRecord);
                return true;
            }
        }
        return false; // Book not found or not a book
    }

    /**
     * Return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The date of returning the book.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.after(record.getReturnDue())) {
                    return false; // Book returned after due date
                }
                borrowRecords.remove(record);
                return true; // Book returned successfully
            }
        }
        return false; // Member did not borrow this book
    }

    /**
     * Extend the return due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if extended, or the current due date if not allowed.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (!today.after(record.getReturnDue())) {
                    return record.extendDueDate(today);
                }
                return record.getReturnDue(); // Cannot extend due date
            }
        }
        return null; // Book not found
    }

    /**
     * List all borrowed book titles for the member.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Getters and setters for firstName, surname, and borrowRecords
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
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public BorrowRecord(Date borrowingDate, Book book) {
        this.borrowingDate = borrowingDate;
        this.book = book;
        this.returnDue = new Date(borrowingDate.getTime() + (7 * 24 * 60 * 60 * 1000)); // 7 days later
    }

    /**
     * Extend the return due date by another week.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        this.returnDue = new Date(this.returnDue.getTime() + (7 * 24 * 60 * 60 * 1000)); // 7 days later
        return this.returnDue;
    }

    /**
     * Check if the book is overdue.
     * @param today The current date.
     * @return true if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters and setters for borrowingDate, returnDue, and book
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
2025-06-30 13:30:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample4\src\FJC.java:77: 错误: documents 在 Library 中是 private 访问控制
        for (Document doc : Library.documents) {
                                   ^
1 个错误
=== END COMPILE LOG ===*/
