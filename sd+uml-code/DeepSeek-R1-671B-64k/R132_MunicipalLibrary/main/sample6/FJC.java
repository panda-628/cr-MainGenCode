import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library system after validating name uniqueness and format.
     * @param firstName First name of the member
     * @param surname Last name of the member
     * @return true if registration succeeded, false if validation failed
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }

        boolean nameExists = members.stream().anyMatch(m -> 
            m.getFirstName().equals(firstName) && m.getSurname().equals(surname));
        if (nameExists) {
            return false;
        }

        Member newMember = new Member();
        newMember.setFirstName(firstName);
        newMember.setSurname(surname);
        newMember.setLibrary(this);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a document to the library ensuring title uniqueness.
     * @param doc Document to add
     */
    public void addDocument(Document doc) {
        boolean exists = documents.stream()
            .anyMatch(d -> d.getTitle().equals(doc.getTitle()));
        if (!exists) {
            documents.add(doc);
        }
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
     * Attempts to borrow a book by title after validating availability and quota.
     * @param bookTitle Title of the book to borrow
     * @param today Borrow initiation date
     * @return true if borrow succeeded, false if validation failed
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (library == null) return false;

        Optional<Document> docOpt = library.getDocuments().stream()
            .filter(d -> d.getTitle().equals(bookTitle))
            .findFirst();
        if (!docOpt.isPresent() || !(docOpt.get() instanceof Book)) {
            return false;
        }

        Book book = (Book) docOpt.get();
        boolean isBorrowed = library.getMembers().stream()
            .flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(br -> br.getBook().equals(book));
        if (isBorrowed || borrowRecords.size() >= 3) {
            return false;
        }

        BorrowRecord br = new BorrowRecord();
        br.setBorrowingDate(today);
        br.setOriginalDueDate(today.plusDays(7));
        br.setReturnDue(today.plusDays(7));
        br.setBook(book);
        borrowRecords.add(br);
        return true;
    }

    /**
     * Returns a borrowed book and removes the borrow record if within due date.
     * @param bookTitle Title of the book to return
     * @param today Date of return attempt
     * @return true if return succeeded, false if validation failed
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Optional<BorrowRecord> brOpt = borrowRecords.stream()
            .filter(br -> br.getBook().getTitle().equals(bookTitle))
            .findFirst();
        if (!brOpt.isPresent()) return false;

        BorrowRecord br = brOpt.get();
        if (today.isAfter(br.getReturnDue())) {
            return false;
        }
        borrowRecords.remove(br);
        return true;
    }

    /**
     * Extends the due date of a borrowed book if within original due period.
     * @param bookTitle Title of the book to extend
     * @param today Date of extension request
     * @return New due date if extended, original due date if rejected
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        return borrowRecords.stream()
            .filter(br -> br.getBook().getTitle().equals(bookTitle))
            .findFirst()
            .map(br -> br.extendDueDate(today))
            .orElse(null);
    }

    /**
     * Lists titles of all currently borrowed books.
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
            .map(br -> br.getBook().getTitle())
            .collect(Collectors.toList());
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

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate originalDueDate;
    private LocalDate returnDue;
    private Book book;

    /**
     * Extends due date by 7 days if request is made before original due date.
     * @param today Date of extension request
     * @return New due date if extended, original date otherwise
     */
    public LocalDate extendDueDate(LocalDate today) {
        if (today.isAfter(originalDueDate)) {
            return returnDue;
        }
        returnDue = returnDue.plusDays(7);
        return returnDue;
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getOriginalDueDate() {
        return originalDueDate;
    }

    public void setOriginalDueDate(LocalDate originalDueDate) {
        this.originalDueDate = originalDueDate;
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
/*=== COMPILE LOG ===
2025-06-27 13:01:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
