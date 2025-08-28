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
     * Registers a new member with the provided first name and surname.
     * Validates input and checks for duplicate names to ensure uniqueness.
     * @param firstName The first name of the member (non-empty, non-whitespace)
     * @param surname The surname of the member (non-empty, non-whitespace)
     * @return true if registration is successful, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String trimmedFirstName = firstName.trim();
        String trimmedSurname = surname.trim();
        String fullName = trimmedFirstName + " " + trimmedSurname;

        for (Member member : members) {
            if ((member.getFirstName().trim() + " " + member.getSurname().trim()).equals(fullName)) {
                return false;
            }
        }

        Member newMember = new Member();
        newMember.setFirstName(trimmedFirstName);
        newMember.setSurname(trimmedSurname);
        newMember.setLibrary(this);
        members.add(newMember);
        return true;
    }

    /**
     * Adds a new document to the library's collection.
     * @param doc The document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Finds a document by its title.
     * @param title The title of the document to find
     * @return The document with the matching title, or null if not found
     */
    public Document findDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) {
                return doc;
            }
        }
        return null;
    }

    /**
     * Checks if a book is currently borrowed by any member.
     * @param book The book to check
     * @return true if the book is borrowed, false otherwise
     */
    public boolean isBookBorrowed(Book book) {
        for (Member member : members) {
            for (BorrowRecord br : member.getBorrowRecords()) {
                if (br.getBook().equals(book)) {
                    return true;
                }
            }
        }
        return false;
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
     * Attempts to borrow a book identified by title. Validates borrowing conditions.
     * @param bookTitle Title of the book to borrow
     * @param today Current date (yyyy-MM-dd format)
     * @return true if successful, false if conditions not met
     */
    public boolean borrowBook(String bookTitle, LocalDate today) {
        if (borrowRecords.size() >= 3) return false;

        Document doc = library.findDocumentByTitle(bookTitle);
        if (!(doc instanceof Book)) return false;

        Book book = (Book) doc;
        if (library.isBookBorrowed(book)) return false;

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowingDate(today);
        record.setReturnDue(today.plusDays(7));
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book and removes the borrow record if not overdue.
     * @param bookTitle Title of the book to return
     * @param today Current date (yyyy-MM-dd format)
     * @return true if return accepted, false if overdue or not borrowed
     */
    public boolean returnBook(String bookTitle, LocalDate today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        while (iterator.hasNext()) {
            BorrowRecord br = iterator.next();
            if (br.getBook().getTitle().equals(bookTitle)) {
                if (today.isAfter(br.getReturnDue())) {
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
     * Extends the due date of a borrowed book if possible.
     * @param bookTitle Title of the borrowed book
     * @param today Current date (yyyy-MM-dd format)
     * @return New due date if extended, original date otherwise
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
     * Lists titles of all currently borrowed books.
     * @return List of borrowed book titles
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
    public void setFirstName(String fn) { firstName = fn; }
    public String getSurname() { return surname; }
    public void setSurname(String sn) { surname = sn; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public void setBorrowRecords(List<BorrowRecord> br) { borrowRecords = br; }
    public void setLibrary(Library lib) { library = lib; }
}

class BorrowRecord {
    private LocalDate borrowingDate;
    private LocalDate returnDue;
    private Book book;

    /**
     * Extends the due date by 7 days if extension is allowed.
     * @param today Current date (yyyy-MM-dd format)
     * @return New due date if extended, otherwise original date
     */
    public LocalDate extendDueDate(LocalDate today) {
        if (!today.isAfter(returnDue)) {
            returnDue = returnDue.plusDays(7);
        }
        return returnDue;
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
2025-06-27 13:01:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
