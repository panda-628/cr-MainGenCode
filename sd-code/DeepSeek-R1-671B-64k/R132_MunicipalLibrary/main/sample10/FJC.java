import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

 class Library {
    private Map<String, Document> documentsByTitle = new HashMap<>();
    private Map<String, Member> membersByFullName = new HashMap<>();

    /**
     * Register a new member with first name and surname.
     * @param firstName First name of the member
     * @param surname Surname of the member
     * @return true if registration is successful, false if invalid names or duplicate exists
     */
public Library() {
    }
    public boolean registerMember(String firstName, String surname) {
        if (isInvalidName(firstName) || isInvalidName(surname)) {
            return false;
        }
        
        String fullName = getFullName(firstName, surname);
        if (membersByFullName.containsKey(fullName)) {
            return false;
        }
        
        membersByFullName.put(fullName, new Member(firstName, surname));
        return true;
    }
    
    private boolean isInvalidName(String name) {
        return name == null || name.trim().isEmpty();
    }
    
    private String getFullName(String firstName, String surname) {
        return firstName.trim() + " " + surname.trim();
    }

    /**
     * Borrow a book identified by title for a member.
     * @param memberFirstName First name of the member
     * @param memberSurname Surname of the member
     * @param bookTitle Title of the book to borrow
     * @return true if borrow is successful, false otherwise
     */
    public boolean borrowBook(String memberFirstName, String memberSurname, String bookTitle) {
        String fullName = getFullName(memberFirstName, memberSurname);
        Member member = membersByFullName.get(fullName);
        if (member == null) {
            return false;
        }
        
        Document doc = documentsByTitle.get(bookTitle);
        if (doc == null || !(doc instanceof Book)) {
            return false;
        }
        
        Book book = (Book) doc;
        if (book.isBorrowed() || member.getCurrentBorrows().size() >= 3) {
            return false;
        }
        
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowRecord record = new BorrowRecord(book, today.format(DateTimeFormatter.ISO_DATE), dueDate.format(DateTimeFormatter.ISO_DATE));
        member.getCurrentBorrows().add(record);
        book.setBorrowed(true);
        return true;
    }

    /**
     * Extend the due date of a borrowed book.
     * @param memberFirstName First name of the member
     * @param memberSurname Surname of the member
     * @param bookTitle Title of the book to extend
     * @return New due date if extended, original due date if extension refused
     */
    public String extendDueDate(String memberFirstName, String memberSurname, String bookTitle) {
        String fullName = getFullName(memberFirstName, memberSurname);
        Member member = membersByFullName.get(fullName);
        if (member == null) {
            return null;
        }
        
        BorrowRecord record = findBorrowRecord(member, bookTitle);
        if (record == null) {
            return null;
        }
        
        LocalDate today = LocalDate.now();
        LocalDate currentDueDate = LocalDate.parse(record.getDueDate());
        if (!today.isAfter(currentDueDate)) {
            LocalDate newDueDate = currentDueDate.plusDays(7);
            record.setDueDate(newDueDate.format(DateTimeFormatter.ISO_DATE));
            return record.getDueDate();
        }
        return record.getDueDate();
    }
    
    private BorrowRecord findBorrowRecord(Member member, String bookTitle) {
        for (BorrowRecord record : member.getCurrentBorrows()) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record;
            }
        }
        return null;
    }

    /**
     * Return a borrowed book.
     * @param memberFirstName First name of the member
     * @param memberSurname Surname of the member
     * @param bookTitle Title of the book to return
     * @return true if return is successful, false otherwise
     */
    public boolean returnBook(String memberFirstName, String memberSurname, String bookTitle) {
        String fullName = getFullName(memberFirstName, memberSurname);
        Member member = membersByFullName.get(fullName);
        if (member == null) {
            return false;
        }
        
        BorrowRecord record = findBorrowRecord(member, bookTitle);
        if (record == null) {
            return false;
        }
        
        LocalDate today = LocalDate.now();
        LocalDate dueDate = LocalDate.parse(record.getDueDate());
        if (today.isAfter(dueDate)) {
            return false;
        }
        
        member.getCurrentBorrows().remove(record);
        record.getBook().setBorrowed(false);
        return true;
    }

    /**
     * List all borrowed book titles for a member.
     * @param memberFirstName First name of the member
     * @param memberSurname Surname of the member
     * @return List of borrowed book titles (empty if none)
     */
    public List<String> listBorrowedBookTitles(String memberFirstName, String memberSurname) {
        String fullName = getFullName(memberFirstName, memberSurname);
        Member member = membersByFullName.get(fullName);
        List<String> titles = new ArrayList<>();
        if (member != null) {
            for (BorrowRecord record : member.getCurrentBorrows()) {
                titles.add(record.getBook().getTitle());
            }
        }
        return titles;
    }

    /**
     * Add a document to the library.
     * @param doc Document to add
     * @return true if added successfully, false if title already exists
     */
    public boolean addDocument(Document doc) {
        if (documentsByTitle.containsKey(doc.getTitle())) {
            return false;
        }
        documentsByTitle.put(doc.getTitle(), doc);
        return true;
    }
}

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

abstract class Volume extends Document {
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
    private boolean borrowed;

public Book() {
        this.borrowed = false;
    }
    public Book(String title, String author) {
        super(title, author);
        this.borrowed = false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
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

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> currentBorrows = new ArrayList<>();

public Member() {
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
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

    public List<BorrowRecord> getCurrentBorrows() {
        return currentBorrows;
    }

    public void setCurrentBorrows(List<BorrowRecord> currentBorrows) {
        this.currentBorrows = currentBorrows;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(firstName, member.firstName) && 
               Objects.equals(surname, member.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, surname);
    }
}

class BorrowRecord {
    private Book book;
    private String borrowDate;
    private String dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Book book, String borrowDate, String dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:45:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
