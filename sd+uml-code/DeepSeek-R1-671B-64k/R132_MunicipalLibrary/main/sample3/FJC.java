import java.util.*;
import java.util.stream.Collectors;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member with the given first name and surname.
     * @param firstName the member's first name
     * @param surname the member's surname
     * @return true if the member is successfully registered, false if the names are invalid or a duplicate exists.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }

        boolean exists = members.stream()
            .anyMatch(m -> m.getFirstName().equals(firstName) && m.getSurname().equals(surname));
        if (exists) {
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
     * Adds a document to the library if the title is unique.
     * @param doc the document to add
     */
    public void addDocument(Document doc) {
        if (doc == null || documents.stream().anyMatch(d -> d.getTitle().equals(doc.getTitle()))) {
            return;
        }
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> m) {
        this.members = m;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> d) {
        this.documents = d;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private Library library;

    /**
     * Borrows a book from the library if all conditions are met.
     * @param bookTitle the title of the book to borrow
     * @param today the borrowing date
     * @return true if the book is successfully borrowed, false otherwise
     */
    public boolean borrowBook(String bookTitle, Date today) {
        if (library == null) return false;

        Document doc = library.getDocuments().stream()
            .filter(d -> d.getTitle().equals(bookTitle))
            .findFirst()
            .orElse(null);
        if (!(doc instanceof Book)) return false;

        Book book = (Book) doc;
        boolean isBorrowed = library.getMembers().stream()
            .flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(br -> br.getBook().equals(book));
        if (isBorrowed || borrowRecords.size() >= 3) return false;

        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DATE, 7);
        Date dueDate = cal.getTime();

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrowingDate(today);
        record.setReturnDue(dueDate);
        borrowRecords.add(record);
        return true;
    }

    /**
     * Returns a borrowed book, removing the borrow record.
     * @param bookTitle the title of the book to return
     * @param today the return date
     * @return true if the book was successfully returned, false otherwise
     */
    public boolean returnBook(String bookTitle, Date today) {
        Iterator<BorrowRecord> iterator = borrowRecords.iterator();
        boolean removed = false;
        while (iterator.hasNext()) {
            BorrowRecord record = iterator.next();
            if (record.getBook().getTitle().equals(bookTitle)) {
                iterator.remove();
                removed = true;
            }
        }
        return removed;
    }

    /**
     * Extends the due date for a borrowed book if possible.
     * @param bookTitle the title of the book
     * @param today the current date
     * @return the new due date if extended, original due date otherwise
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBook().getTitle().equals(bookTitle)) {
                if (today.after(record.getReturnDue())) {
                    return record.getReturnDue();
                }
                Calendar cal = Calendar.getInstance();
                cal.setTime(record.getReturnDue());
                cal.add(Calendar.DATE, 7);
                Date newDueDate = cal.getTime();
                record.setReturnDue(newDueDate);
                return newDueDate;
            }
        }
        return null;
    }

    /**
     * Lists all borrowed book titles.
     * @return a list of borrowed book titles
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
            .map(br -> br.getBook().getTitle())
            .collect(Collectors.toList());
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String fn) {
        this.firstName = fn;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String sn) {
        this.surname = sn;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> br) {
        this.borrowRecords = br;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return firstName.equals(member.firstName) && surname.equals(member.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, surname);
    }
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public Date getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(Date d) {
        this.borrowingDate = d;
    }

    public Date getReturnDue() {
        return returnDue;
    }

    public void setReturnDue(Date d) {
        this.returnDue = d;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book b) {
        this.book = b;
    }
}

abstract class Document {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String t) {
        this.title = t;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Document)) return false;
        Document document = (Document) o;
        return title.equals(document.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

class Journal extends Document {
    private Date publicationDate;

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date d) {
        this.publicationDate = d;
    }
}

abstract class Volume extends Document {
    private String author;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String a) {
        this.author = a;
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

    public void setRecipientName(String rn) {
        this.recipientName = rn;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:02:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
