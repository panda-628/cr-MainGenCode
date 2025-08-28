import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member if validation passes and no duplicate exists.
     * @param firstName First name of the member
     * @param surname Surname of the member
     * @return true if registration succeeds, false otherwise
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
        newMember.setFirstName(firstName.trim());
        newMember.setSurname(surname.trim());
        newMember.setLibrary(this);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library if the title is unique.
     * @param doc Document to add
     */
    public void addDocument(Document doc) {
        if (doc == null || doc.getTitle() == null) return;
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
    private Library library;

    /**
     * Borrows a book if all conditions are met.
     * @param bookTitle Title of the book to borrow
     * @param today Borrowing date
     * @return true if successful, false otherwise
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) return false;
        if (library == null) return false;

        Document doc = null;
        for (Document d : library.getDocuments()) {
            if (d.getTitle().equals(bookTitle)) {
                doc = d;
                break;
            }
        }

        if (doc == null || !(doc instanceof Book)) return false;

        Book book = (Book) doc;
        for (Member m : library.getMembers()) {
            for (BorrowRecord br : m.getBorrowRecords()) {
                if (br.getBook().equals(book)) return false;
            }
        }

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowingDate(today);
        record.setReturnDue(today.plusDays(7));
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book if within due date.
     * @param bookTitle Title of the book
     * @param today Return date
     * @return true if successful, false otherwise
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        BorrowRecord target = null;
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().getTitle().equals(bookTitle)) {
                target = br;
                break;
            }
        }

        if (target == null) return false;
        if (today.isAfter(target.getReturnDue())) return false;

        borrowRecords.remove(target);
        return true;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param bookTitle Title of the book
     * @param today Current date
     * @return New due date if extended, original otherwise. Returns null if book not found.
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().getTitle().equals(bookTitle)) {
                return br.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists all borrowed book titles.
     * @return List of titles
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord br : borrowRecords) {
            titles.add(br.getBook().getTitle());
        }
        return titles;
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> borrowRecords) { this.borrowRecords = borrowRecords; }

    public Library getLibrary() { return library; }
    public void setLibrary(Library library) { this.library = library; }
}

 class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    /**
     * Extends the due date by 7 days if today is before or on the current due date.
     * @param today Current date
     * @return Updated or original due date
     */
    public LocalDate extendDueDate(LocalDate today) {
        if (!today.isAfter(returnDue)) {
            returnDue = returnDue.plusDays(7);
        }
        return returnDue;
    }

    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    // Getters and setters
    public LocalDate getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(LocalDate borrowingDate) { this.borrowingDate = borrowingDate; }

    public LocalDate getReturnDue() { return returnDue; }
    public void setReturnDue(LocalDate returnDue) { this.returnDue = returnDue; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}

public abstract class Document {
    private String title;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}

 class Journal extends Document {
    private LocalDate publicationDate;

    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate publicationDate) { this.publicationDate = publicationDate; }
}

public abstract class Volume extends Document {
    private String author;

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}

 class Book extends Volume {}

 class Dictionary extends Volume {}

 class Comic extends Volume {
    private String recipientName;

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
}
/*=== COMPILE LOG ===
2025-06-27 12:59:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample9\src\FJC.java:203: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample9\src\FJC.java:217: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
