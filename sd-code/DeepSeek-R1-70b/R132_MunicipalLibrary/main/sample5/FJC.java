import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

abstract class Document {
    protected String title;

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

abstract class Volume extends Document {
    protected String author;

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
    private BorrowRecord currentBorrow;

public Book() {
        this.currentBorrow = null;
    }
    public Book(String title, String author) {
        super(title, author);
        this.currentBorrow = null;
    }

    public BorrowRecord getCurrentBorrow() {
        return currentBorrow;
    }

    public void setCurrentBorrow(BorrowRecord currentBorrow) {
        this.currentBorrow = currentBorrow;
    }
}

class BorrowRecord {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

public BorrowRecord() {
    }
    public BorrowRecord(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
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

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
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

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}

 class Library {
    private Map<String, Member> members;
    private Map<String, Document> documents;
    private List<BorrowRecord> borrowRecords;

    public Library() {
        this.members = new HashMap<>();
        this.documents = new HashMap<>();
        this.borrowRecords = new ArrayList<>();
    }

    /**
     * Registers a new member with the given first name and surname.
     * @param firstName The member's first name. Must not be null, empty, or whitespace.
     * @param surname The member's surname. Must not be null, empty, or whitespace.
     * @return true if the registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        String fullName = firstName.trim() + " " + surname.trim();
        if (members.containsKey(fullName)) {
            return false;
        }
        Member member = new Member(firstName, surname);
        members.put(fullName, member);
        return true;
    }

    /**
     * Adds a new document to the library.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }

    /**
     * Borrows a book for a member if possible.
     * @param memberFirstName The first name of the member.
     * @param memberSurname The surname of the member.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book was successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberFirstName, String memberSurname, String bookTitle) {
        String memberKey = memberFirstName + " " + memberSurname;
        Member member = members.get(memberKey);
        if (member == null) {
            return false;
        }
        Document document = documents.get(bookTitle);
        if (document == null || !(document instanceof Book)) {
            return false;
        }
        Book book = (Book) document;
        if (book.getCurrentBorrow() != null) {
            return false;
        }
        if (member.getBorrowedBooks().size() >= 3) {
            return false;
        }
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(7);
        BorrowRecord record = new BorrowRecord(member, book, today, dueDate);
        borrowRecords.add(record);
        member.getBorrowedBooks().add(record);
        book.setCurrentBorrow(record);
        return true;
    }

    /**
     * Extends the due date of a borrowed book if possible.
     * @param memberFirstName The first name of the member.
     * @param memberSurname The surname of the member.
     * @param bookTitle The title of the book.
     * @return The new due date as a string if extended, otherwise the original due date.
     */
    public String extendDueDate(String memberFirstName, String memberSurname, String bookTitle) {
        String memberKey = memberFirstName + " " + memberSurname;
        Member member = members.get(memberKey);
        if (member == null) {
            return null;
        }
        Document document = documents.get(bookTitle);
        if (document == null || !(document instanceof Book)) {
            return null;
        }
        Book book = (Book) document;
        BorrowRecord record = book.getCurrentBorrow();
        if (record == null) {
            return null;
        }
        if (!record.getMember().getFirstName().equals(memberFirstName) || !record.getMember().getSurname().equals(memberSurname)) {
            return null;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return record.getDueDate().toString();
        }
        LocalDate newDueDate = record.getDueDate().plusDays(7);
        record.setDueDate(newDueDate);
        return newDueDate.toString();
    }

    /**
     * Returns a borrowed book if possible.
     * @param memberFirstName The first name of the member.
     * @param memberSurname The surname of the member.
     * @param bookTitle The title of the book to return.
     * @return true if the book was successfully returned, false otherwise.
     */
    public boolean returnBook(String memberFirstName, String memberSurname, String bookTitle) {
        String memberKey = memberFirstName + " " + memberSurname;
        Member member = members.get(memberKey);
        if (member == null) {
            return false;
        }
        Document document = documents.get(bookTitle);
        if (document == null || !(document instanceof Book)) {
            return false;
        }
        Book book = (Book) document;
        BorrowRecord record = book.getCurrentBorrow();
        if (record == null) {
            return false;
        }
        if (!record.getMember().getFirstName().equals(memberFirstName) || !record.getMember().getSurname().equals(memberSurname)) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (today.isAfter(record.getDueDate())) {
            return false;
        }
        book.setCurrentBorrow(null);
        member.getBorrowedBooks().remove(record);
        borrowRecords.remove(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member.
     * @param memberFirstName The first name of the member.
     * @param memberSurname The surname of the member.
     * @return A list of borrowed book titles.
     */
    public List<String> listBorrowedBooks(String memberFirstName, String memberSurname) {
        String memberKey = memberFirstName + " " + memberSurname;
        Member member = members.get(memberKey);
        if (member == null) {
            return new ArrayList<>();
        }
        List<String> titles = new ArrayList<>();
        for (BorrowRecord record : member.getBorrowedBooks()) {
            titles.add(record.getBook().getTitle());
        }
        return titles;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:28:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
