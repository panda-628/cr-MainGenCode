import java.time.LocalDate;
import java.util.*;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member in the library after validating name uniqueness and format.
     * @param firstName The member's first name
     * @param surname The member's surname
     * @return true if registration succeeds, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || 
            firstName.trim().isEmpty() || surname.trim().isEmpty()) return false;

        for (Member m : members) {
            if (m.getFirstName().equals(firstName.trim()) && 
                m.getSurname().equals(surname.trim())) return false;
        }

        Member member = new Member();
        member.setFirstName(firstName.trim());
        member.setSurname(surname.trim());
        member.setLibrary(this);
        members.add(member);
        return true;
    }

    /**
     * Adds a document to the library if title is unique
     * @param doc Document to add
     */
    public void addDocument(Document doc) {
        if (documents.stream().anyMatch(d -> d.getTitle().equals(doc.getTitle()))) return;
        documents.add(doc);
    }

    /**
     * Finds an available book by title
     * @param title Book title to search
     * @return Available Book object or null
     */
    public Book getAvailableBook(String title) {
        return documents.stream()
            .filter(d -> d instanceof Book)
            .map(b -> (Book) b)
            .filter(b -> b.getTitle().equals(title) && !isBookBorrowed(b))
            .findFirst()
            .orElse(null);
    }

    private boolean isBookBorrowed(Book book) {
        return members.stream()
            .flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(br -> br.getBook().equals(book));
    }

    // Getters and setters
    public Set<Member> getMembers() { return members; }
    public void setMembers(Set<Member> m) { members = m; }
    public Set<Document> getDocuments() { return documents; }
    public void setDocuments(Set<Document> d) { documents = d; }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private Library library;

    /**
     * Attempts to borrow a book with validation checks
     * @param bookTitle Title of book to borrow
     * @param today Current date
     * @return true if successful borrow
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) return false;
        
        Book book = library.getAvailableBook(bookTitle);
        if (book == null) return false;

        borrowRecords.add(new BorrowRecord(today, today.plusDays(7), book));
        return true;
    }

    /**
     * Extends return due date if conditions met
     * @param bookTitle Book to extend
     * @param today Current date
     * @return New due date if extended, original otherwise
     */
    public LocalDate extendReturnDueDate(String bookTitle, LocalDate today) {
        return borrowRecords.stream()
            .filter(br -> br.getBook().getTitle().equals(bookTitle))
            .findFirst()
            .map(br -> {
                if (today.isAfter(br.getReturnDue())) return br.getReturnDue();
                br.setReturnDue(br.getReturnDue().plusDays(7));
                return br.getReturnDue();
            })
            .orElse(null);
    }

    /**
     * Returns a book if within due date
     * @param bookTitle Book to return
     * @param today Current date
     * @return true if successful return
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Iterator<BorrowRecord> it = borrowRecords.iterator();
        while (it.hasNext()) {
            BorrowRecord br = it.next();
            if (br.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(br.getReturnDue())) return false;
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Gets titles of all currently borrowed books
     * @return List of borrowed book titles
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        borrowRecords.forEach(br -> titles.add(br.getBook().getTitle()));
        return titles;
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String n) { firstName = n; }
    public String getSurname() { return surname; }
    public void setSurname(String s) { surname = s; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> br) { borrowRecords = br; }
    public Library getLibrary() { return library; }
    public void setLibrary(Library l) { library = l; }
}

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    public BorrowRecord(LocalDate bd, LocalDate rd, Book b) {
        borrowingDate = bd;
        returnDue = rd;
        book = b;
    }

    // Getters and setters
    public LocalDate getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(LocalDate d) { borrowingDate = d; }
    public LocalDate getReturnDue() { return returnDue; }
    public void setReturnDue(LocalDate d) { returnDue = d; }
    public Book getBook() { return book; }
    public void setBook(Book b) { book = b; }
}

abstract class Document {
    private String title;
    public String getTitle() { return title; }
    public void setTitle(String t) { title = t; }
}

class Journal extends Document {
    private LocalDate publicationDate;
    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate d) { publicationDate = d; }
}

abstract class Volume extends Document {
    private String author;
    public String getAuthor() { return author; }
    public void setAuthor(String a) { author = a; }
}

class Book extends Volume {}
class Dictionary extends Volume {}

class Comic extends Volume {
    private String recipientName;
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String r) { recipientName = r; }
}
/*=== COMPILE LOG ===
2025-06-27 13:00:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
