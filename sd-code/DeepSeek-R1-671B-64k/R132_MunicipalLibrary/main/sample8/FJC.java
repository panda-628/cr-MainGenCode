import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

abstract class Document {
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

class Dictionary extends Volume {
public Dictionary() {
    }
    public Dictionary(String title, String author) {
        super(title, author);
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

class Member {
    private String firstName;
    private String lastName;
    private List<BorrowRecord> borrowedRecords;

public Member() {
        this.borrowedRecords = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedRecords = new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(firstName, member.firstName) && 
               Objects.equals(lastName, member.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<BorrowRecord> getBorrowedRecords() {
        return borrowedRecords;
    }

    public void setBorrowedRecords(List<BorrowRecord> borrowedRecords) {
        this.borrowedRecords = borrowedRecords;
    }

    public boolean addBorrowRecord(BorrowRecord record) {
        return borrowedRecords.add(record);
    }

    public boolean removeBorrowRecord(BorrowRecord record) {
        return borrowedRecords.remove(record);
    }
}

 class Library {
    private Map<String, Document> documents = new HashMap<>();
    private Set<Member> members = new HashSet<>();

    /**
     * Registers a new library member after validating name and uniqueness
     * 
     * @param firstName Member's first name
     * @param lastName Member's last name
     * @return true if registration succeeded, false otherwise
     */
public Library() {
    }
    public boolean registerMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || 
            firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        
        Member newMember = new Member(firstName.trim(), lastName.trim());
        return members.add(newMember);
    }

    /**
     * Borrows a book for a member after validating:
     * - Member exists and has < 3 books
     * - Book exists and is borrowable
     * - Book not already borrowed
     * 
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of book to borrow
     * @param today Borrow date in "yyyy-MM-dd" format
     * @return true if borrow succeeded, false otherwise
     * @throws IllegalArgumentException if date format is invalid
     */
    public boolean borrowBook(String memberFirstName, String memberLastName, 
                             String bookTitle, String today) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null || member.getBorrowedRecords().size() >= 3) {
            return false;
        }

        Document doc = documents.get(bookTitle);
        if (!(doc instanceof Book)) {
            return false;
        }

        Book book = (Book) doc;
        if (book.isBorrowed()) {
            return false;
        }

        try {
            LocalDate borrowDate = parseDate(today);
            LocalDate dueDate = borrowDate.plusDays(7);
            
            BorrowRecord record = new BorrowRecord(
                book, 
                borrowDate.toString(), 
                dueDate.toString()
            );
            
            member.addBorrowRecord(record);
            book.setBorrowed(true);
            return true;
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format", e);
        }
    }

    /**
     * Extends a book's due date if:
     * - Member has borrowed the book
     * - Today is on/before current due date
     * 
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of book to extend
     * @param today Current date in "yyyy-MM-dd" format
     * @return New due date if extended, current due date otherwise
     * @throws IllegalArgumentException if date format is invalid
     */
    public String extendDueDate(String memberFirstName, String memberLastName, 
                               String bookTitle, String today) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return null;
        }

        Optional<BorrowRecord> recordOpt = member.getBorrowedRecords().stream()
            .filter(r -> r.getBook().getTitle().equals(bookTitle))
            .findFirst();

        if (!recordOpt.isPresent()) {
            return null;
        }

        BorrowRecord record = recordOpt.get();
        try {
            LocalDate currentDue = parseDate(record.getDueDate());
            LocalDate todayDate = parseDate(today);
            
            if (!todayDate.isAfter(currentDue)) {
                LocalDate newDueDate = currentDue.plusDays(7);
                record.setDueDate(newDueDate.toString());
                return newDueDate.toString();
            }
            return record.getDueDate();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format", e);
        }
    }

    /**
     * Returns a borrowed book after validating:
     * - Member has borrowed the book
     * 
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @param bookTitle Title of book to return
     * @param today Return date in "yyyy-MM-dd" format (unused in logic)
     * @return true if return succeeded, false otherwise
     */
    public boolean returnBook(String memberFirstName, String memberLastName, 
                            String bookTitle, String today) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return false;
        }

        Optional<BorrowRecord> recordOpt = member.getBorrowedRecords().stream()
            .filter(r -> r.getBook().getTitle().equals(bookTitle))
            .findFirst();

        if (!recordOpt.isPresent()) {
            return false;
        }

        BorrowRecord record = recordOpt.get();
        record.getBook().setBorrowed(false);
        member.removeBorrowRecord(record);
        return true;
    }

    /**
     * Lists all borrowed book titles for a member
     * 
     * @param memberFirstName Member's first name
     * @param memberLastName Member's last name
     * @return List of borrowed book titles (empty if none)
     */
    public List<String> listBorrowedBookTitles(String memberFirstName, 
                                              String memberLastName) {
        Member member = findMember(memberFirstName, memberLastName);
        if (member == null) {
            return Collections.emptyList();
        }
        
        return member.getBorrowedRecords().stream()
            .map(record -> record.getBook().getTitle())
            .collect(Collectors.toList());
    }

    // Helper methods
    private Member findMember(String firstName, String lastName) {
        return members.stream()
            .filter(m -> m.getFirstName().equals(firstName) && 
                         m.getLastName().equals(lastName))
            .findFirst()
            .orElse(null);
    }

    private LocalDate parseDate(String date) throws DateTimeParseException {
        return LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    // Additional document management methods
    public void addDocument(Document document) {
        documents.put(document.getTitle(), document);
    }

    public Document getDocument(String title) {
        return documents.get(title);
    }

    public boolean removeDocument(String title) {
        return documents.remove(title) != null;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:10:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample8\src\FJC.java:361: 错误: 找不到符号
    private LocalDate parseDate(String date) throws DateTimeParseException {
                                                    ^
  符号:   类 DateTimeParseException
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample8\src\FJC.java:254: 错误: 找不到符号
        } catch (DateTimeParseException e) {
                 ^
  符号:   类 DateTimeParseException
  位置: 类 Library
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R132_MunicipalLibrary_sample8\src\FJC.java:297: 错误: 找不到符号
        } catch (DateTimeParseException e) {
                 ^
  符号:   类 DateTimeParseException
  位置: 类 Library
3 个错误
=== END COMPILE LOG ===*/
