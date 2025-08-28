import java.util.*;

class Member {
    private String firstName;
    private String surname;
    private List<BorrowedBook> borrowedBooks;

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

    public String getSurname() {
        return surname;
    }

    public List<BorrowedBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    public boolean borrowBook(String title, Library library) {
        if (borrowedBooks.size() >= 3) {
            return false; // Maximum borrowed books reached
        }
        Document book = library.findDocument(title);
        if (book instanceof Volume && !((Volume) book).isBorrowed()) {
            BorrowedBook borrowedBook = new BorrowedBook((Volume) book);
            borrowedBooks.add(borrowedBook);
            ((Volume) book).setBorrowed(true);
            return true;
        }
        return false;
    }

    public boolean returnBook(String title, Library library) {
        for (BorrowedBook borrowedBook : borrowedBooks) {
            if (borrowedBook.getTitle().equals(title)) {
                if (borrowedBook.isReturned()) {
                    return false; // Already returned
                }
                borrowedBook.setReturned(true);
                library.getDocumentByTitle(title).setBorrowed(false);
                return true;
            }
        }
        return false; // Book not borrowed
    }

    public List<String> listBorrowedBookTitles() {
        List<String> titles = new ArrayList<>();
        for (BorrowedBook borrowedBook : borrowedBooks) {
            if (!borrowedBook.isReturned()) {
                titles.add(borrowedBook.getTitle());
            }
        }
        return titles;
    }
}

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
}

class Volume extends Document {
    private String author;
    private boolean isBorrowed;

public Volume() {
        this.isBorrowed = false;
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
        this.isBorrowed = false;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

class Journal extends Document {
    private Date publicationDate;

public Journal() {
    }
    public Journal(String title, Date publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }
}

class BorrowedBook {
    private Volume book;
    private Date borrowDate;
    private Date dueDate;
    private boolean isReturned;

public BorrowedBook() {
        this.borrowDate = new Date();
        this.dueDate = calendar.getTime();
        this.isReturned = false;
    }
    public BorrowedBook(Volume book) {
        this.book = book;
        this.borrowDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(borrowDate);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        this.dueDate = calendar.getTime();
        this.isReturned = false;
    }

    public String getTitle() {
        return book.getTitle();
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }

    public Date getDueDate() {
        return dueDate;
    }
}

class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false; // Invalid name
        }
        for (Member member : members) {
            if (member.getFirstName().equals(firstName) && member.getSurname().equals(surname)) {
                return false; // Duplicate member
            }
        }
        members.add(new Member(firstName, surname));
        return true; // Registration succeeded
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public Document findDocument(String title) {
        for (Document document : documents) {
            if (document.getTitle().equals(title)) {
                return document;
            }
        }
        return null; // Document not found
    }

    public Document getDocumentByTitle(String title) {
        return findDocument(title);
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R132_MunicipalLibrary_sample4\src\FJC.java:47: 错误: 找不到符号
                library.getDocumentByTitle(title).setBorrowed(false);
                                                 ^
  符号:   方法 setBorrowed(boolean)
  位置: 类 Document
1 个错误
=== END COMPILE LOG ===*/
