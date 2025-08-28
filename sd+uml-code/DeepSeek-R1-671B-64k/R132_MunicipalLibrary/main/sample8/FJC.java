import java.util.*;
import java.text.SimpleDateFormat;
import java.util.stream.Collectors;

 class Library {
    private Set<Member> members = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

    /**
     * Registers a new member after validating name and checking duplicates.
     * @param firstName First name of the member (non-empty, non-whitespace)
     * @param surname Surname of the member (non-empty, non-whitespace)
     * @return true if registration succeeded, false otherwise
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        boolean exists = members.stream().anyMatch(m -> 
            m.getFirstName().equals(firstName) && m.getSurname().equals(surname));
        if (exists) return false;
        Member member = new Member();
        member.setFirstName(firstName.trim());
        member.setSurname(surname.trim());
        members.add(member);
        return true;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public Set<Member> getMembers() { return new HashSet<>(members); }
    public void setMembers(Set<Member> m) { this.members = m; }
    public Set<Document> getDocuments() { return new HashSet<>(documents); }
    public void setDocuments(Set<Document> d) { this.documents = d; }

    /**
     * Handles book borrowing logic with full validation checks.
     * @param member Member attempting to borrow
     * @param bookTitle Title of the book to borrow
     * @param today Borrowing date
     * @return true if borrow succeeded, false otherwise
     */
    public boolean borrowBook(Member member, String bookTitle, Date today) {
        Document doc = documents.stream().filter(d -> d.getTitle().equals(bookTitle)).findFirst().orElse(null);
        if (!(doc instanceof Book)) return false;
        
        Book book = (Book) doc;
        boolean isBorrowed = members.stream().flatMap(m -> m.getBorrowRecords().stream())
            .anyMatch(br -> br.getBook().equals(book));
        if (isBorrowed || member.getBorrowRecords().size() >= 3) return false;

        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        BorrowRecord br = new BorrowRecord();
        br.setBook(book);
        br.setBorrowingDate(today);
        cal.add(Calendar.DATE, 7);
        br.setReturnDue(cal.getTime());
        member.getBorrowRecords().add(br);
        return true;
    }

    /**
     * Processes book return with overdue validation.
     * @param member Member returning the book
     * @param bookTitle Title of the book
     * @param today Return date
     * @return true if return succeeded, false if overdue or not borrowed
     */
    public boolean returnBook(Member member, String bookTitle, Date today) {
        Optional<BorrowRecord> recordOpt = member.getBorrowRecords().stream()
            .filter(br -> br.getBook().getTitle().equals(bookTitle)).findFirst();
        if (!recordOpt.isPresent()) return false;
        
        BorrowRecord record = recordOpt.get();
        if (record.isOverdue(today)) return false;
        member.getBorrowRecords().remove(record);
        return true;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<BorrowRecord> getBorrowRecords() { return new ArrayList<>(borrowRecords); }
    public void setBorrowRecords(List<BorrowRecord> br) { this.borrowRecords = br; }

    /**
     * Extends due date if possible and returns new due date
     * @param bookTitle Book title to extend
     * @param today Current date
     * @return New due date if extended, original otherwise
     */
    public Date extendReturnDueDate(String bookTitle, Date today) {
        return borrowRecords.stream()
            .filter(br -> br.getBook().getTitle().equals(bookTitle))
            .findFirst()
            .map(br -> br.extendDueDate(today))
            .orElse(null);
    }

    /**
     * @return List of currently borrowed book titles
     */
    public List<String> listBorrowedBookTitles() {
        return borrowRecords.stream()
            .map(br -> br.getBook().getTitle())
            .collect(Collectors.toList());
    }
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public Date getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(Date d) { this.borrowingDate = d; }
    public Date getReturnDue() { return returnDue; }
    public void setReturnDue(Date d) { this.returnDue = d; }
    public Book getBook() { return book; }
    public void setBook(Book b) { this.book = b; }

    /**
     * Extends due date by 7 days if today is before current due date
     * @param today Current date
     * @return Updated due date if extended, original otherwise
     */
    public Date extendDueDate(Date today) {
        if (!today.after(returnDue)) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(returnDue);
            cal.add(Calendar.DATE, 7);
            returnDue = cal.getTime();
        }
        return returnDue;
    }

    public boolean isOverdue(Date today) {
        return today.after(returnDue);
    }
}

abstract class Document {
    private String title;
    public String getTitle() { return title; }
    public void setTitle(String t) { title = t; }
}

class Journal extends Document {
    private Date publicationDate;
    public Date getPublicationDate() { return publicationDate; }
    public void setPublicationDate(Date d) { publicationDate = d; }
}

abstract class Volume extends Document {
    private String author;
    public String getAuthor() { return author; }
    public void setAuthor(String a) { author = a; }
}

class Book extends Volume { }

class Dictionary extends Volume { }

class Comic extends Volume {
    private String recipientName;
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String r) { recipientName = r; }
}
/*=== COMPILE LOG ===
2025-06-27 13:01:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
