import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member with the specified first name and surname.
     * Ensures names are non-blank and full name is unique across members.
     * @param firstName Member's first name (trimmed of whitespace)
     * @param surname Member's surname (trimmed of whitespace)
     * @return true if registration succeeded, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        
        String trimmedFirst = firstName.trim();
        String trimmedSurname = surname.trim();
        
        boolean exists = members.stream()
            .anyMatch(m -> m.getFirstName().equals(trimmedFirst) && 
                            m.getSurname().equals(trimmedSurname));
        if (exists) {
            return false;
        }
        
        Member member = new Member();
        member.setFirstName(trimmedFirst);
        member.setSurname(trimmedSurname);
        member.setLibrary(this);
        members.add(member);
        return true;
    }

    /**
     * Adds a document to the library ensuring title uniqueness.
     * @param doc Document to add (ignored if title exists)
     */
    public void addDocument(Document doc) {
        boolean exists = documents.stream()
            .anyMatch(d -> d.getTitle().equals(doc.getTitle()));
        if (!exists) {
            documents.add(doc);
        }
    }

    // Getters and setters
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
     * Attempts to borrow a book by title after validating availability and member's quota.
     * @param bookTitle Title of the book to borrow
     * @param today Borrowing date
     * @return true if book was successfully borrowed
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (library == null || borrowRecords.size() >= 3) {
            return false;
        }

        Optional<Document> doc = library.getDocuments().stream()
            .filter(d -> d.getTitle().equals(bookTitle))
            .findFirst();

        if (!doc.isPresent() || !(doc.get() instanceof Book)) {
            return false;
        }
        Book book = (Book) doc.get();

        boolean isBorrowed = library.getMembers().stream()
            .flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(br -> br.getBook().equals(book));
        if (isBorrowed) {
            return false;
        }

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowingDate(today);
        record.setReturnDue(today.plusDays(7));
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a book by title if within due date.
     * @param bookTitle Title of the book to return
     * @param today Return date
     * @return true if return was successful
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Iterator<BorrowRecord> iter = borrowRecords.iterator();
        while (iter.hasNext()) {
            BorrowRecord record = iter.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(record.getReturnDue())) {
                    return false;
                }
                iter.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Extends the due date of a borrowed book if requested on/before current due date.
     * @param bookTitle Title of the book to extend
     * @param today Extension request date
     * @return New due date if extended, current due date otherwise; null if book not found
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
     * Lists titles of all currently borrowed books.
     * @return List of book titles (empty if none)
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
            .map(br -> br.getBook().getTitle())
            .collect(Collectors.toList());
    }

    // Getters and setters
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

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    /**
     * Extends due date by 7 days if today is on/before current due date.
     * @param today Date of extension request
     * @return New due date if extended; otherwise original due date
     */
    public LocalDate extendDueDate(LocalDate today) {
        if (today.isAfter(returnDue)) {
            return returnDue;
        }
        returnDue = returnDue.plusDays(7);
        return returnDue;
    }

    /**
     * Checks if the book is overdue as of the given date.
     * @param today Date to check
     * @return true if overdue
     */
    public boolean isOverdue(LocalDate today) {
        return today.isAfter(returnDue);
    }

    // Getters and setters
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
    private LocalDate publicationDate;

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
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
    // No additional fields
}

class Dictionary extends Volume {
    // No additional fields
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
2025-06-27 13:02:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
