import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a document in the library.
 */
abstract class Document {
    protected String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Document document = (Document) obj;
        return Objects.equals(title, document.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

/**
 * Represents a journal document.
 */
class Journal extends Document {
    private Date publicationDate;

    public Journal(String title, String publicationDate) throws ParseException {
        super(title);
        this.publicationDate = new SimpleDateFormat("yyyy-MM-dd").parse(publicationDate);
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (this == obj) return true;
        if (getClass() != obj.getClass()) return false;
        Journal journal = (Journal) obj;
        return Objects.equals(publicationDate, journal.publicationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), publicationDate);
    }
}

/**
 * Represents a volume document.
 */
abstract class Volume extends Document {
    protected String author;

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

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (this == obj) return true;
        if (getClass() != obj.getClass()) return false;
        Volume volume = (Volume) obj;
        return Objects.equals(author, volume.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), author);
    }
}

/**
 * Represents a book volume.
 */
class Book extends Volume {
    public Book(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a dictionary volume.
 */
class Dictionary extends Volume {
    public Dictionary(String title, String author) {
        super(title, author);
    }
}

/**
 * Represents a comic volume.
 */
class Comic extends Volume {
    private String recipientName;

    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (this == obj) return true;
        if (getClass() != obj.getClass()) return false;
        Comic comic = (Comic) obj;
        return Objects.equals(recipientName, comic.recipientName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), recipientName);
    }
}

/**
 * Represents a borrowing record.
 */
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

    public void setBorrowingDate(Date borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date returnDue) {
        this.returnDue = returnDue;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    /**
     * Extends the due date by 7 days if today is on or before the current due date.
     * @param today The current date.
     * @return The new due date or the original if extension is not allowed.
     */
    public Date extendDueDate(Date today) {
        if (today.before(this.returnDue) || today.equals(this.returnDue)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.returnDue);
            calendar.add(Calendar.DAY_OF_MONTH, 7);
            Date newDueDate = calendar.getTime();
            this.returnDue = newDueDate;
            return newDueDate;
        } else {
            return this.returnDue;
        }
    }

    /**
     * Checks if the current date is after the due date.
     * @param today The current date.
     * @return True if the record is overdue, false otherwise.
     */
    public boolean isOverdue(Date today) {
        return today.after(this.returnDue);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BorrowRecord that = (BorrowRecord) obj;
        return Objects.equals(borrowingDate, that.borrowingDate) &&
               Objects.equals(returnDue, that.returnDue) &&
               Objects.equals(book, that.book);
    }

    @Override
    public int hashCode() {
        return Objects.hash(borrowingDate, returnDue, book);
    }
}

/**
 * Represents a library member.
 */
class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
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

    /**
     * Attempts to borrow a book with the given title.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date.
     * @param library The library instance.
     * @return True if the book was successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today, Library library) {
        if (this.borrowRecords.size() >= 3) {
            return false;
        }

        Book book = findBookByTitle(bookTitle, library);
        if (book == null) {
            return false;
        }

        if (isBookBorrowed(book, library)) {
            return false;
        }

        Date dueDate = new Date(today.getTime() + 7 * 24 * 60 * 60 * 1000);
        BorrowRecord record = new BorrowRecord(today, dueDate, book);
        this.borrowRecords.add(record);
        return true;
    }

    private Book findBookByTitle(String title, Library library) {
        for (Document doc : library.getDocuments()) {
            if (doc instanceof Book && doc.getTitle().equals(title)) {
                return (Book) doc;
            }
        }
        return null;
    }

    private boolean isBookBorrowed(Book book, Library library) {
        for (Member member : library.getMembers()) {
            for (BorrowRecord record : member.getBorrowRecords()) {
                if (record.getBook().equals(book)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Attempts to return a borrowed book.
     * @param bookTitle The title of the book to return.
     * @param today The current date.
     * @param library The library instance.
     * @return True if the book was successfully returned, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today, Library library) {
        BorrowRecord recordToRemove = null;
        for (BorrowRecord record : this.borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                recordToRemove = record;
                break;
            }
        }

        if (recordToRemove == null) {
            return false;
        }

        if (recordToRemove.getReturnDue().before(today)) {
            return false;
        }

        this.borrowRecords.remove(recordToRemove);
        return true;
    }

    /**
     * Extends the return due date of a borrowed book.
     * @param bookTitle The title of the book.
     * @param today The current date.
     * @return The new due date or the original if extension is not allowed.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : this.borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                return record.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Lists all titles of books currently borrowed by this member.
     * @return A list of book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : this.borrowRecords) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Member member = (Member) obj;
        return Objects.equals(firstName, member.firstName) &&
               Objects.equals(surname, member.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, surname);
    }
}

/**
 * Represents the library with its members and documents.
 */
class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public Library() {
        this.members = new HashSet<>();
        this.documents = new HashSet<>();
    }

    /**
     * Registers a new member with the given first name and surname.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return True if registration was successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() ||
            surname == null || surname.trim().isEmpty()) {
            return false;
        }

        for (Member member : members) {
            if (member.getFirstName().equals(firstName) &&
                member.getSurname().equals(surname)) {
                return false;
            }
        }

        Member newMember = new Member(firstName, surname);
        return members.add(newMember);
    }

    public void addDocument(Document document) {
        this.documents.add(document);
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
/*=== COMPILE LOG ===
2025-06-28 16:37:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
