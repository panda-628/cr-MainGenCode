import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.DateTimeFormatter;

 class Member {
    private String firstName;
    private String lastName;
    private List<BorrowedBook> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean register(String firstName, String lastName) {
        if (isValidName(firstName) && isValidName(lastName)) {
            String fullName = firstName + " " + lastName;
            if (this.borrowedBooks.size() >= 3) {
                return false;
            }
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
            return true;
        }
        return false;
    }

    private boolean isValidName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return false;
        }
        if (trimmed.matches("\\S+")) {
            return true;
        }
        return false;
    }

    public boolean isBorrowed() {
        return !borrowedBooks.isEmpty();
    }

    public List<BorrowedBook> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }

    public String getBorrowedTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowedBook book : getBorrowedBooks()) {
            titles.add(book.getBook().getTitle());
        }
        return titles;
    }
}

 class Document {
    private String title;
    private Author author;
    private String recipient;
    private LocalDate publicationDate;
    private boolean isBook;
    private String isJournal;

public Document() {
    }
    public Document(String title, String author, String recipient, LocalDate publicationDate, boolean isBook, boolean isJournal) {
        this.title = title;
        this.author = author;
        this.recipient = recipient;
        this.publicationDate = publicationDate;
        this.isBook = isBook;
        this.isJournal = isJournal;
    }

    public String getTitle() { return title; }

    public String getAuthor() { return author; }

    public String getRecipient() { return recipient; }

    public String getPublicationDate() { return publicationDate.toString(); }

    public boolean isBook() { return isBook; }

    public boolean isJournal() { return isJournal; }
}

 class Book extends Document {
public Book() {
    }
    public Book(String title, String author, String recipient, LocalDate publicationDate) {
        super(title, author, recipient, publicationDate, true, false);
    }

    public Book(String title, String author) {
        super(title, author, "", LocalDate.now(), true, false);
    }

    public Book(String title) {
        super(title, "", "", LocalDate.now(), true, false);
    }

    public Book(String title, String author, String publicationDate) {
        super(title, author, "", publicationDate, true, false);
    }

    public String getTitle() { return super.getTitle(); }

    public String getAuthor() { return super.getAuthor(); }

    public String getRecipient() { return super.getRecipient(); }

    public String getPublicationDate() { return super.getPublicationDate(); }
}

 class Library {
    private final Map<String, Member> members = new HashMap<>();
    private final Set<Document> documents = new HashSet<>();

public Library() {
    }
    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }

    public Set<Document> getDocuments() {
        return documents;
    }

    public boolean isDocument(String title) {
        for (Document doc : getDocuments()) {
            if (doc.getTitle().equals(title)) {
                return true;
            }
        }
        return false;
    }

    public List<BorrowedBook> getAllBorrowedBooks() {
        List<BorrowedBook> books = new ArrayList<>();
        for (Document doc : getDocuments()) {
            if (doc.isBook()) {
                for (BorrowedBook book : doc.getBorrowedBooks()) {
                    books.add(book);
                }
            }
        }
        return books;
    }

    public void removeBorrowedBook(BorrowedBook borrowedBook) {
        for (BorrowedBook bk : getAllBorrowedBooks()) {
            if (bk == borrowedBook) {
                getAllBorrowedBooks().remove(bk);
                return;
            }
        }
    }

    public void removeAllBorrows() {
        for (BorrowedBook bk : getBorrowedBooks()) {
            getBorrowedBooks().remove(bk);
        }
    }
}

 class BorrowedBook {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private Member member;

public BorrowedBook() {
        this.member = null;
    }
    public BorrowedBook(Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.member = null;
    }

    public String getTitle() {
        return book.getTitle();
    }

    public String getBorrowDate() {
        return borrowDate.toString();
    }

    public String getDueDate() {
        return dueDate.toString();
    }

    public boolean isBorrowedBy(Member member) {
        return this.member == member;
    }

    public void setBorrowDate(LocalDate newBorrowDate) {
        this.borrowDate = newBorrowDate;
    }

    public void setDueDate(LocalDate newDueDate) {
        this.dueDate = newDueDate;
    }

    public String getBorrowerName() {
        return member != null ? member.getFullname() : "";
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:36:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:27: 错误: 需要')'或','
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:27: 错误: 不是语句
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:27: 错误: 需要';'
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:27: 错误: 需要';'
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R132_MunicipalLibrary_sample7\src\FJC.java:27: 错误: 需要';'
            this.borrowedBooks.add(new BorrowedBook(Member this, today(), today().addDays(7)));
                                                                                            ^
5 个错误
=== END COMPILE LOG ===*/
