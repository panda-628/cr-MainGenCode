import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member to the library.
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

    // Getters and Setters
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
     * Allows the member to borrow a book.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @return true if the book is borrowed successfully, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        for (Document doc : Library.documents) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle)) {
                Book book = (Book) doc;
                if (borrowRecords.size() >= 3) {
                    return false; // Max books reached
                }
                // Assuming the book is not borrowed yet
                BorrowRecord record = new BorrowRecord(today, addDays(today, 7), book);
                borrowRecords.add(record);
                return true;
            }
        }
        return false; // Book does not exist or is not a book
    }

    /**
     * Allows the member to return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (Iterator<BorrowRecord> iterator = borrowRecords.iterator(); iterator.hasNext();) {
            BorrowRecord record = iterator.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                // Check if the book is overdue
                if (today.after(record.getReturnDue())) {
                    return false; // Cannot return overdue book
                }
                iterator.remove(); // Remove the record
                return true;
            }
        }
        return false; // Book not borrowed by this member
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book to extend the due date.
     * @param today The current date.
     * @return The new due date if successful, or the original due date if not.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (!today.after(record.getReturnDue())) {
                    Date newDueDate = addDays(record.getReturnDue(), 7);
                    record.setReturnDue(newDueDate);
                    return newDueDate;
                }
                return record.getReturnDue(); // Cannot extend overdue book
            }
        }
        return null; // Book not borrowed by this member
    }

    /**
     * Lists all borrowed book titles for the member.
     * @return A list of titles of borrowed books.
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
     * Extends the due date by seven days.
     * @return The new due date after extension.
     */
    public Date extendDueDate() {
        returnDue = addDays(returnDue, 7);
        return returnDue;
    }

    /**
     * Checks if the borrowing record is overdue.
     * @param today The current date.
     * @return true if the record is overdue, false otherwise.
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

// Helper Methods
private static Date addDays(Date date, int days) {
    Calendar cal = Calendar.getInstance();
    cal.setTime(date);
    cal.add(Calendar.DATE, days);
    return cal.getTime();
}
/*=== COMPILE LOG ===
2025-06-30 13:30:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample5\src\FJC.java:274: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static Date addDays(Date date, int days) {
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
