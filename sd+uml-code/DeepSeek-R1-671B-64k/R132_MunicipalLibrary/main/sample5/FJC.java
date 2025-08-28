import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library.
     * The first name and surname must not be null, empty, or whitespace-only.
     * Also, ensures that no existing member has the same full name.
     *
     * @param firstName the first name of the member
     * @param surname   the surname of the member
     * @return true if registration is successful, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }

        Member newMember = new Member();
        newMember.setFirstName(firstName);
        newMember.setSurname(surname);
        newMember.setBorrowRecords(new ArrayList<>());
        newMember.setLibrary(this);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library's collection.
     * Ensures that no two documents have the same title.
     *
     * @param doc the document to add
     */
    public void addDocument(Document doc) {
        for (Document existing : documents) {
            if (existing.getTitle().equals(doc.getTitle())) {
                return;
            }
        }
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
        for (Member member : members) {
            member.setLibrary(this);
        }
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> documents) {
        this.documents = documents;
    }
}

public abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

 class Journal extends Document {
    private LocalDate publicationDate;

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }
}

public abstract class Volume extends Document {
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

 class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    /**
     * Extends the due date of the borrow record by 7 days if today is on or before the original due date.
     *
     * @param today the current date
     * @return the new due date if extended, otherwise the current due date
     */
    public LocalDate extendDueDate(LocalDate today) {
        LocalDate originalDueDate = borrowingDate.plusDays(7);
        if (today.isAfter(originalDueDate)) {
            return returnDue;
        }
        returnDue = returnDue.plusDays(7);
        return returnDue;
    }

    /**
     * Checks if the borrow record is overdue as of the given date.
     *
     * @param today the current date
     * @return true if today is after the return due date, false otherwise
     */
    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(LocalDate returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private Library library;

    /**
     * Allows a member to borrow a book by its title.
     * Checks if the member has less than 3 borrowed books, the book exists in the library,
     * is a Book instance, and is not currently borrowed by any member.
     *
     * @param bookTitle the title of the book to borrow
     * @param today     the current date
     * @return true if the book is successfully borrowed, false otherwise
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) {
            return false;
        }

        Set<Document> documents = library.getDocuments();
        Book targetBook = null;
        for (Document doc : documents) {
            if (doc.getTitle().equals(bookTitle) && doc instanceof Book) {
                targetBook = (Book) doc;
                break;
            }
        }

        if (targetBook == null) {
            return false;
        }

        for (Member member : library.getMembers()) {
            for (BorrowRecord record : member.getBorrowRecords()) {
                if (record.getBook().equals(targetBook)) {
                    return false;
                }
            }
        }

        LocalDate dueDate = today.plusDays(7);
        BorrowRecord newRecord = new BorrowRecord();
        newRecord.setBook(targetBook);
        newRecord.setBorrowingDate(today);
        newRecord.setReturnDue(dueDate);
        borrowRecords.add(newRecord);
        return true;
    }

    /**
     * Allows a member to return a borrowed book by its title.
     * If the book is returned on or before the due date, the borrow record is removed.
     * If the return is after the due date, the request is rejected and the record remains.
     *
     * @param bookTitle the title of the book to return
     * @param today     the current date
     * @return true if the book is successfully returned, false otherwise
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        while (iterator.hasNext()) {
            BorrowRecord record = iterator.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(record.getReturnDue())) {
                    return false;
                } else {
                    iterator.remove();
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Extends the return due date of a borrowed book.
     * The due date is extended by 7 days if today is on or before the original due date.
     *
     * @param bookTitle the title of the book to extend
     * @param today     the current date
     * @return the new due date if extended, or the current due date if not extended
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists the titles of all currently borrowed books by the member.
     *
     * @return a list of borrowed book titles, empty if none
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

    public Library getLibrary() {
        return library;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:00:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample5\src\FJC.java:76: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample5\src\FJC.java:100: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
