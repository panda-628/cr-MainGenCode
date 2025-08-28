import java.util.*;
import java.util.stream.Collectors;

public abstract class Document {
    private String title;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Document)) return false;
        Document document = (Document) o;
        return Objects.equals(title, document.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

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

public abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

 class Book extends Volume { }

 class Dictionary extends Volume { }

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
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    /**
     * Extends the return due date by 7 days if today is on or before the current due date.
     * @param today The current date for validation
     * @return New due date if extended, current due date otherwise
     */
    public Date extendDueDate(Date today) {
        if (today.after(returnDue)) return returnDue;
        Calendar cal = Calendar.getInstance();
        cal.setTime(returnDue);
        cal.add(Calendar.DATE, 7);
        returnDue = cal.getTime();
        return returnDue;
    }

    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }

    // Getters and Setters
    public Date getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(Date borrowingDate) { this.borrowingDate = borrowingDate; }
    public Date getReturnDue() { return returnDue; }
    public void setReturnDue(Date returnDue) { this.returnDue = returnDue; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}

 class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private Library library;

    /**
     * Borrows a book after validating availability and member's borrowing capacity.
     * @param bookTitle Title of the book to borrow
     * @param today Current date for loan tracking
     * @return true if successful, false otherwise
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (library == null || borrowRecords.size() >= 3) return false;
        
        Book targetBook = library.getDocuments().stream()
            .filter(doc -> doc instanceof Book && doc.getTitle().equals(bookTitle))
            .map(doc -> (Book) doc)
            .findFirst().orElse(null);
        
        if (targetBook == null || library.isBookBorrowed(targetBook)) return false;
        
        BorrowRecord record = new BorrowRecord();
        record.setBook(targetBook);
        record.setBorrowingDate(today);
        
        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DATE, 7);
        record.setReturnDue(cal.getTime());
        
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a book and removes the borrow record if within due date.
     * @param bookTitle Title of the book to return
     * @param today Current date for validation
     * @return true if return successful, false otherwise
     */
    public boolean returnBook(String bookTitle, Date today) {
        Iterator<BorrowRecord> it = borrowRecords.iterator();
        while (it.hasNext()) {
            BorrowRecord record = it.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.after(record.getReturnDue())) return false;
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Extends the due date of a borrowed book.
     * @param bookTitle Title of the book to extend
     * @param today Current date for validation
     * @return New due date if extended, existing date if invalid, null if book not found
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        return borrowRecords.stream()
            .filter(record -> record.getBook().getTitle().equals(bookTitle))
            .findFirst()
            .map(record -> record.extendDueDate(today))
            .orElse(null);
    }

    /**
     * Lists titles of all currently borrowed books.
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
            .map(record -> record.getBook().getTitle())
            .collect(Collectors.toList());
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> borrowRecords) { this.borrowRecords = borrowRecords; }
    public Library getLibrary() { return library; }
    public void setLibrary(Library library) { this.library = library; }
}

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member after validating name uniqueness and format.
     * @param firstName Member's first name
     * @param surname Member's surname
     * @return true if registration succeeds, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || 
            surname == null || surname.trim().isEmpty()) return false;
        
        boolean nameExists = members.stream()
            .anyMatch(m -> m.getFirstName().equals(firstName) && m.getSurname().equals(surname));
        if (nameExists) return false;
        
        Member member = new Member();
        member.setFirstName(firstName);
        member.setSurname(surname);
        member.setLibrary(this);
        members.add(member);
        return true;
    }

    public void addDocument(Document doc) {
        if (documents.stream().noneMatch(d -> d.equals(doc))) {
            documents.add(doc);
        }
    }

    /**
     * Checks if a book is currently borrowed.
     * @param book Book to check
     * @return true if book is borrowed, false otherwise
     */
    public boolean isBookBorrowed(Book book) {
        return members.stream()
            .flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(record -> record.getBook().equals(book));
    }

    // Getters and Setters
    public Set<Member> getMembers() { return members; }
    public void setMembers(Set<Member> members) { this.members = members; }
    public Set<Document> getDocuments() { return documents; }
    public void setDocuments(Set<Document> documents) { this.documents = documents; }
}
/*=== COMPILE LOG ===
2025-06-27 12:59:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample4\src\FJC.java:4: 错误: 类 Document 是公共的, 应在名为 Document.java 的文件中声明
public abstract class Document {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample4\src\FJC.java:41: 错误: 类 Volume 是公共的, 应在名为 Volume.java 的文件中声明
public abstract class Volume extends Document {
                ^
2 个错误
=== END COMPILE LOG ===*/
