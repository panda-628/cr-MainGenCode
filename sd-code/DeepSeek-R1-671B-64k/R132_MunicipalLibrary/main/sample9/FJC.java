import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Document {
    private String title;

public Document() {
    }
    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Journal extends Document {
    private String publicationDate;

public Journal() {
    }
    public Journal(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }
}

class Volume extends Document {
    private String author;

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Book extends Volume {
public Book() {
    }
    public Book(String title, String author) {
        super(title, author);
    }
}

class Comic extends Volume {
    private String recipient;

public Comic() {
    }
    public Comic(String title, String author, String recipient) {
        super(title, author);
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

class Member {
    private String firstName;
    private String lastName;
    private List<LoanRecord> borrowedBooks = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<LoanRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<LoanRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void addLoanRecord(LoanRecord record) {
        borrowedBooks.add(record);
    }

    public void removeLoanRecord(LoanRecord record) {
        borrowedBooks.remove(record);
    }
}

class LoanRecord {
    private Book book;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public LoanRecord() {
    }
    public LoanRecord(Book book, Member member, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

 class Library {
    private Map<String, Document> documents = new HashMap<>();
    private List<Member> members = new ArrayList<>();
    private List<LoanRecord> loanRecords = new ArrayList<>();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Register a new member in the library system.
     * @param firstName First name of the member
     * @param lastName Last name of the member
     * @return true if registration is successful, false if names are invalid or duplicate exists
     */
public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        
        boolean duplicateExists = members.stream()
                .anyMatch(m -> m.getFirstName().equals(firstName) && m.getLastName().equals(lastName));
        
        if (duplicateExists) {
            return false;
        }
        
        members.add(new Member(firstName, lastName));
        return true;
    }

    /**
     * Borrow a book and create a loan record.
     * @param memberFirstName Borrower's first name
     * @param memberLastName Borrower's last name
     * @param bookTitle Title of book to borrow
     * @return true if borrow succeeds, false on validation failure
     */
    public boolean borrowBook(String memberFirstName, String memberLastName, String bookTitle) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null || member.getBorrowedBooks().size() >= 3) {
            return false;
        }

        Document doc = documents.get(bookTitle);
        if (!(doc instanceof Book) || isBookBorrowed(bookTitle)) {
            return false;
        }

        LocalDate today = LocalDate.now();
        LoanRecord record = new LoanRecord((Book) doc, member, today, today.plusDays(7));
        loanRecords.add(record);
        member.addLoanRecord(record);
        return true;
    }

    /**
     * Extend the due date of a borrowed book.
     * @param memberFirstName Borrower's first name
     * @param memberLastName Borrower's last name
     * @param bookTitle Title of book to extend
     * @return New due date if extended, current due date if extension rejected
     */
    public String extendDueDate(String memberFirstName, String memberLastName, String bookTitle) {
        LoanRecord record = findActiveRecord(memberFirstName, memberLastName, bookTitle);
        if (record == null) {
            return "";
        }

        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().format(DATE_FORMAT);
        }

        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate.format(DATE_FORMAT);
    }

    /**
     * Return a borrowed book and remove loan record.
     * @param memberFirstName Borrower's first name
     * @param memberLastName Borrower's last name
     * @param bookTitle Title of book to return
     * @return true if return succeeds, false if validation fails
     */
    public boolean returnBook(String memberFirstName, String memberLastName, String bookTitle) {
        LoanRecord record = findActiveRecord(memberFirstName, memberLastName, bookTitle);
        if (record == null) {
            return false;
        }

        if (LocalDate.now().isAfter(record.getDueDate())) {
            return false;
        }

        loanRecords.remove(record);
        record.getMember().removeLoanRecord(record);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @param memberFirstName Borrower's first name
     * @param memberLastName Borrower's last name
     * @return List of borrowed book titles (empty if none)
     */
    public List<String> listBorrowedBooks(String memberFirstName, String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return new ArrayList<>();
        }
        return member.getBorrowedBooks().stream()
                .map(r -> r.getBook().getTitle())
                .collect(Collectors.toList());
    }

    // Helper methods
    private Member findMember(String firstName, String lastName) {
        return members.stream()
                .filter(m -> m.getFirstName().equals(firstName) && m.getLastName().equals(lastName))
                .findFirst()
                .orElse(null);
    }

    private LoanRecord findActiveRecord(String firstName, String lastName, String bookTitle) {
        return loanRecords.stream()
                .filter(r -> r.getMember().getFirstName().equals(firstName) && 
                             r.getMember().getLastName().equals(lastName) &&
                             r.getBook().getTitle().equals(bookTitle))
                .findFirst()
                .orElse(null);
    }

    private boolean isBookBorrowed(String bookTitle) {
        return loanRecords.stream()
                .anyMatch(r -> r.getBook().getTitle().equals(bookTitle));
    }

    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:41:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
