import java.util.*;

 class Library {
    private Set<Member> members;
    private Set<Document> documents;

    public boolean registerMember(String firstName, String surname) {
        // Register a new member with first name and surname
        // @param firstName: First name of the member
        // @param surname: Surname of the member
        // @return true if registration succeeds, false otherwise
        if (firstName == null || firstName.trim().isEmpty() || surname == null || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false;
            }
        }
        Member newMember = new Member(firstName, surname);
        members.add(newMember);
        return true;
    }

    public void addDocument(Document doc) {
        // Add a new document to the library
        // @param doc: Document to be added
        documents.add(doc);
    }

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> m) {
        members = m;
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<Document> d) {
        documents = d;
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<BorrowRecord> borrowRecords;

    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowRecords = new ArrayList<>();
    }

    public boolean borrowBook(String bookTitle, Date today) {
        // Borrow a book by providing the book's title
        // @param bookTitle: Title of the book to be borrowed
        // @param today: Current date
        // @return true if book is successfully borrowed, false otherwise
        // Logic for borrowing a book
    }

    public boolean returnBook(String bookTitle, Date today) {
        // Return a borrowed book
        // @param bookTitle: Title of the book to be returned
        // @param today: Current date
        // @return true if book is successfully returned, false otherwise
        // Logic for returning a book
    }

    public Date extendReturnDueDate(String bookTitle, Date today) {
        // Extend the return due date for a borrowed book
        // @param bookTitle: Title of the book for which due date needs to be extended
        // @param today: Current date
        // @return New due date after extension
        // Logic for extending due date
    }

    public List<String> listBorrowedBookTitles() {
        // List all borrowed book titles for a member
        // @return List of borrowed book titles
        // Logic for listing borrowed book titles
    }

    // Getter and setter methods
}

class BorrowRecord {
    private Date borrowingDate;
    private Date returnDue;
    private Book book;

    public Date extendDueDate(Date today) {
        // Extend the return due date for a borrowed book
        // @param today: Current date
        // @return New due date after extension
        // Logic for extending due date
    }

    public boolean isOverdue(Date today) {
        // Check if the borrowed book is overdue
        // @param today: Current date
        // @return true if book is overdue, false otherwise
        // Logic for checking overdue status
    }

    // Getter and setter methods
}

abstract class Document {
    private String title;

    // Getter and setter methods
}

class Journal extends Document {
    private Date publicationDate;

    // Getter and setter methods
}

abstract class Volume extends Document {
    private String author;

    // Getter and setter methods
}

class Book extends Volume {
    // Additional methods specific to Book class
}

class Dictionary extends Volume {
    // Additional methods specific to Dictionary class
}

class Comic extends Volume {
    private String recipientName;

    // Getter and setter methods
}
/*=== COMPILE LOG ===
2025-06-29 04:07:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample10\src\FJC.java:16: 错误: 找不到符号
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                      ^
  符号:   方法 getFirstName()
  位置: 类型为Member的变量 member
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R132_MunicipalLibrary_sample10\src\FJC.java:16: 错误: 找不到符号
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                                                                 ^
  符号:   方法 getSurname()
  位置: 类型为Member的变量 member
2 个错误
=== END COMPILE LOG ===*/
