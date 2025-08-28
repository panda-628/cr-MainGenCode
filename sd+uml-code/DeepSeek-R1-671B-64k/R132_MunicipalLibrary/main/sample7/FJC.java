import java.util.*;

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
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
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

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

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
     * Extends the due date by seven days if today is on or before the current due date.
     * @param today The current date to check against.
     * @return The new due date if extended, otherwise the current due date.
     */
    public Date extendDueDate(Date today) {
        if (today.compareTo(returnDue) <= 0) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(returnDue);
            cal.add(Calendar.DAY_OF_MONTH, 7);
            returnDue = cal.getTime();
        }
        return returnDue;
    }

    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private Library library;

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

    /**
     * Borrows a book by title after validating availability and member's borrowing capacity.
     * @param bookTitle The title of the book to borrow.
     * @param today The current date of the borrowing.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (library == null) return false;

        Document doc = library.getDocumentByTitle(bookTitle);
        if (doc == null || !(doc instanceof Book)) return false;
        Book book = (Book) doc;

        for (Member member : library.getMembers()) {
            for (BorrowRecord br : member.getBorrowRecords()) {
                if (br.getBook().equals(book)) return false;
            }
        }

        if (borrowRecords.size() >= 3) return false;

        BorrowRecord br = new BorrowRecord();
        br.setBook(book);
        br.setBorrowingDate(today);
        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DAY_OF_MONTH, 7);
        br.setReturnDue(cal.getTime());
        borrowRecords.add(br);
        return true;
    }

    /**
     * Returns a borrowed book, removing the record if returned on time.
     * @param bookTitle The title of the book to return.
     * @param today The current date of return.
     * @return true if the book is returned successfully, false otherwise.
     */
    public boolean returnBook(String bookTitle, Date today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        while (iterator.hasNext()) {
            BorrowRecord br = iterator.next();
            if (br.getBook().getTitle().equals(bookTitle)) {
                if (today.after(br.getReturnDue())) {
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
     * Extends the return due date for a borrowed book if possible.
     * @param bookTitle The title of the book to extend.
     * @param today The current date to validate extension eligibility.
     * @return The new due date if extended, current due date if not eligible, or null if book not found.
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getBook().getTitle().equals(bookTitle)) {
                return br.extendDueDate(today);
            }
        }
        return null;
    }

    /**
     * Retrieves titles of all currently borrowed books.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowRecord br : borrowRecords) {
            titles.add(br.getBook().getTitle());
        }
        return titles;
    }
}

class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member after validating name uniqueness and format.
     * @param firstName The member's first name.
     * @param surname The member's surname.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) return false;

        for (Member m : members) {
            if (m.getFirstName().equals(firstName.trim()) && m.getSurname().equals(surname.trim())) return false;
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
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        if (doc == null || doc.getTitle() == null) return;
        for (Document d : documents) {
            if (d.getTitle().equals(doc.getTitle())) return;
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

    /**
     * Finds a document by title in the library's collection.
     * @param title The title to search for.
     * @return The document if found, otherwise null.
     */
    public Document getDocumentByTitle(String title) {
        for (Document doc : documents) {
            if (doc.getTitle().equals(title)) return doc;
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-27 16:24:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
