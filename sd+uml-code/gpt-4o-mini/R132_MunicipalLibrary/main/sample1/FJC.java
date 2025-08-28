import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * @param firstName the first name of the member
     * @param surname the surname of the member
     * @return true if registration is successful, false otherwise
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
     * @param doc the document to add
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
     * @param bookTitle the title of the book to borrow
     * @param today the current date
     * @return true if borrowing is successful, false otherwise
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) return false; // Max 3 books
        for (Document doc : Library.documents) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle) && !((Book) doc).isBorrowed()) {
                BorrowRecord record = new BorrowRecord(today, addDays(today, 7), (Book) doc);
                borrowRecords.add(record);
                ((Book) doc).setBorrowed(true); // Mark as borrowed
                return true;
            }
        }
        return false; // Book not available or it's not a book
    }

    /**
     * Allows a member to return a borrowed book.
     * @param bookTitle the title of the book to return
     * @param today the current date
     * @return true if return is successful, false otherwise
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (record.isOverdue(today)) {
                    return false; // Cannot return an overdue book
                }
                borrowRecords.remove(record);
                record.getBook().setBorrowed(false); // Mark as returned
                return true;
            }
        }
        return false; // Not borrowed
    }

    /**
     * Allows a member to extend the return due date of a borrowed book.
     * @param bookTitle the title of the book to extend
     * @param today the current date
     * @return the new due date if successful, the old due date otherwise
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null; // Not found
    }

    /**
     * Lists all borrowed book titles.
     * @return a list of borrowed book titles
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

    public String getSurname() {
        return surname;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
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
     * Extends the return due date by 7 days.
     * @param today the current date
     * @return the new due date
     */
    public Date extendDueDate(Date today) {
        if (!isOverdue(today)) {
            this.returnDue = addDays(this.returnDue, 7);
            return this.returnDue;
        }
        return this.returnDue; // Cannot extend overdue
    }

    /**
     * Checks if the book is overdue.
     * @param today the current date
     * @return true if overdue, false otherwise
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters
    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public Book getBook() {
        return book;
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
    private boolean isBorrowed = false;

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

class Dictionary extends Volume {}

class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}

// Utility method to add days to a date
private Date addDays(Date date, int days) {
    Calendar cal = Calendar.getInstance();
    cal.setTime(date);
    cal.add(Calendar.DATE, days);
    return cal.getTime();
}
/*=== COMPILE LOG ===
2025-06-30 13:30:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample1\src\FJC.java:244: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private Date addDays(Date date, int days) {
        ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
