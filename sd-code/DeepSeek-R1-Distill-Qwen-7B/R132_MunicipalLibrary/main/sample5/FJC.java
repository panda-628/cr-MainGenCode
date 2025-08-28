import java.util.*;

 class Member {
    private String firstName;
    private String lastName;
    private Map<String, Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new HashMap<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new HashMap<>();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getBorrowedCount() { return borrowedBooks.size(); }
    public void register(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid name.");
        }
        if (containsName(firstName + " " + lastName)) {
            throw new IllegalArgumentException("Member with this name already exists.");
        }
        return true;
    }
    private boolean containsName(String name) {
        return borrowedBooks.containsKey(name);
    }
    public boolean hasBorrowedBook(String title) {
        return borrowedBooks.containsKey(title);
    }
    public void addBorrowedBook(String title, Book book) {
        if (borrowedBooks.containsKey(title)) {
            throw new IllegalArgumentException("Document already borrowed.");
        }
        if (borrowedBooks.size() >= 3) {
            throw new IllegalArgumentException("Member has borrowed 3 books.");
        }
        borrowedBooks.put(title, book);
    }
}

 class Document {
    private String title;
    private String author;
    private String recipient;
    private String type;

public Document() {
    }
    public Document(String title, String author, String recipient, String type) {
        this.title = title;
        this.author = author;
        this.recipient = recipient;
        this.type = type;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getRecipient() { return recipient; }
    public String getType() { return type; }
    public boolean isBook() { return type.equals("book"); }
    public boolean isVolume() { return type.equals("volume"); }
    public boolean isBD() { return type.equals("bd"); }

    public void setAuthor(String author) { this.author = author; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public void setType(String type) { this.type = type; }
}

 class Book extends Document {
    private Date borrowDate;
    private Date dueDate;

public Book() {
    }
    public Book(Document document) {
        super(document.getTitle(), document.getAuthor(), document.getRecipient(), document.getType());
        borrowDate = new Date();
        dueDate = new Date();
    }

    public void setBorrowDate(Date date) { this.borrowDate = date; }
    public void setDueDate(Date date) { this.dueDate = date; }

    public Date getBorrowDate() { return borrowDate; }
    public Date getDueDate() { return dueDate; }
}

 class Library {
    private Map<String, Member> memberMap;

    public Library() {
        this.memberMap = new HashMap<>();
    }

    public void addMember(Member member) {
        memberMap.put(member.getFirstName() + " " + member.getLastName(), member);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample5\src\FJC.java:24: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
1 个错误
=== END COMPILE LOG ===*/
