import java.util.*;

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Register a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return True if registration succeeds, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member found
            }
        }

        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    /**
     * Add a document to the library.
     * @param doc The document to add.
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
     * @param today The current date.
     * @return True if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (borrowRecords.size() >= 3) {
            return false; // Member already has 3 books
        }
        
        // Find the book in the library documents
        for (Document doc : Library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(bookTitle) && !isBookBorrowed(bookTitle)) {
                Book book = (Book) doc;
                BorrowRecord record = new BorrowRecord(today, addDays(today, 7), book);
                borrowRecords.add(record);
                return true;
            }
        }
        return false;
    }

    /**
     * Return a borrowed book to the library.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @return True if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                // If the book is returned after the due date
                if (today.after(record.getReturnDue())) {
                    return false; // Cannot return overdue book
                }
                borrowRecords.remove(record);
                return true;
            }
        }
        return false; // Book not borrowed by this member
    }

    /**
     * Extend the return due date for a borrowed book.
     * @param bookTitle The title of the book to extend.
     * @param today The current date.
     * @return The new due date if extended, otherwise the current due date.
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
     * List all borrowed book titles for this member.
     * @return A list of titles of all borrowed books.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    // Getter and Setter methods
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String fn) {
        this.firstName = fn;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String sn) {
        this.surname = sn;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> br) {
        this.borrowRecords = br;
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
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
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

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date d) {
        this.borrowingDate = d;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date d) {
        this.returnDue = d;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book b) {
        this.book = b;
    }

    /**
     * Extend the return due date by 7 days.
     * @return The new due date.
     */
    public Date extendDueDate() {
        return setReturnDue(addDays(returnDue, 7));
    }

    /**
     * Check if the book is overdue.
     * @param today The current date.
     * @return True if the book is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    private Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
    }
}

abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String t) {
        this.title = t;
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date d) {
        this.publicationDate = d;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        this.author = a;
    }
}

class Book extends Volume {
    // Book specific properties can be added here
}

class Dictionary extends Volume {
    // Dictionary specific properties can be added here
}

class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String r) {
        this.recipientName = r;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:30:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample10\src\FJC.java:77: 错误: 无法从静态上下文中引用非静态 方法 getDocuments()
        for (Document doc : Library.getDocuments()) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R132_MunicipalLibrary_sample10\src\FJC.java:222: 错误: 不兼容的类型: void无法转换为Date
        return setReturnDue(addDays(returnDue, 7));
                           ^
2 个错误
=== END COMPILE LOG ===*/
