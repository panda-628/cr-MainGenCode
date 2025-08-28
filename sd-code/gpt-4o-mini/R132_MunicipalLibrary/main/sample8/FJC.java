import java.util.*;

class Document {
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

class Book extends Document {
    private String author;
    private Member borrowedBy;
    private Date dueDate;

    public Book(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return borrowedBy == null;
    }

    public void borrow(Member member) {
        this.borrowedBy = member;
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 7); // Set due date to 7 days later
        this.dueDate = cal.getTime();
    }

    public void returnBook() {
        this.borrowedBy = null;
        this.dueDate = null;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Member getBorrowedBy() {
        return borrowedBy;
    }
}

class Member {
    private String firstName;
    private String lastName;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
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

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= 3 || !book.isAvailable()) {
            return false;
        }
        book.borrow(this);
        borrowedBooks.add(book);
        return true;
    }

    public boolean returnBook(Book book) {
        if (!borrowedBooks.contains(book)) {
            return false;
        }
        book.returnBook();
        borrowedBooks.remove(book);
        return true;
    }

    public List<String> listBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    public boolean extendDueDate(Book book) {
        if (borrowedBooks.contains(book) && new Date().before(book.getDueDate())) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(book.getDueDate());
            cal.add(Calendar.DATE, 7);
            book.dueDate = cal.getTime();
            return true;
        }
        return false;
    }
}

class Library {
    private List<Member> members;
    private List<Book> books;

    public Library() {
        members = new ArrayList<>();
        books = new ArrayList<>();
    }

    public boolean addMember(String firstName, String lastName) {
        if (firstName == null || lastName == null || firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFirstName().equalsIgnoreCase(firstName) && member.getLastName().equalsIgnoreCase(lastName)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, lastName));
        return true;
    }

    public void addDocument(Book book) {
        books.add(book);
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null; // Book not found
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R132_MunicipalLibrary_sample8\src\FJC.java:120: 错误: dueDate 在 Book 中是 private 访问控制
            book.dueDate = cal.getTime();
                ^
1 个错误
=== END COMPILE LOG ===*/
