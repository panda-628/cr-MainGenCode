import java.util.*;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Register a new member in the library.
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
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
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
     * Borrow a book by title.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Max books already borrowed
        }
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle) && !isBookBorrowed(bookTitle)) {
                BorrowRecord record = new BorrowRecord(today, addDays(today, 7), (Book) doc);
                borrowRecords.add(record);
                return true;
            }
        }
        return false; // Book not found or already borrowed
    }

    /**
     * Return a borrowed book by title.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.after(record.getReturnDue())) {
                    return false; // Cannot return overdue book
                }
                borrowRecords.remove(record);
                return true; // Successful return
            }
        }
        return false; // Book not borrowed
    }

    /**
     * Extend the due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if extended, or the current due date if not allowed.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle) && !today.after(record.getReturnDue())) {
                Date newDueDate = addDays(record.getReturnDue(), 7);
                record.setReturnDue(newDueDate);
                return newDueDate;
            }
        }
        return null; // No extension possible
    }

    /**
     * List all borrowed book titles.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    private boolean isBookBorrowed(String title) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(title)) {
                return true;
            }
        }
        return false;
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
     * Extend the due date by 7 days.
     * @param today The current date.
     * @return The new due date.
     */
    public Date extendDueDate(Date today) {
        if (!today.after(returnDue)) {
            returnDue = addDays(returnDue, 7);
        }
        return returnDue;
    }

    /**
     * Check if the borrowing record is overdue.
     * @param today The current date.
     * @return true if overdue, false otherwise.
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
    // Book specific attributes can be added here
}

class Dictionary extends Volume {
    // Dictionary specific attributes can be added here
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

// Helper method to add days to a Date
private Date addDays(Date date, int days) {
    Calendar calendar = Calendar.getInstance();
    calendar.setTime(date);
    calendar.add(Calendar.DAY_OF_MONTH, days);
    return calendar.getTime();
}
/*=== COMPILE LOG ===
2025-06-30 13:30:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample7\src\FJC.java:273: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private Date addDays(Date date, int days) {
        ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
