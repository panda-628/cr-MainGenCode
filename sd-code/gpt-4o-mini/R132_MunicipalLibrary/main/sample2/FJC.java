import java.util.*;

class Library {
    private List<Member> members;
    private List<Document> documents;

    public Library() {
        this.members = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    /**
     * Register a new member in the library.
     * @param firstName The first name of the member.
     * @param surname The surname of the member.
     * @return true if the registration is successful, false otherwise.
     */
    public boolean registerMember(String firstName, String surname) {
        if (firstName == null || surname == null || firstName.trim().isEmpty() || surname.trim().isEmpty()) {
            return false;
        }
        for (Member member : members) {
            if (member.getFullName().equalsIgnoreCase(firstName + " " + surname)) {
                return false; // Duplicate name found
            }
        }
        members.add(new Member(firstName, surname));
        return true;
    }

    /**
     * Borrow a book for a member by title.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to borrow.
     * @return true if the book is successfully borrowed, false otherwise.
     */
    public boolean borrowBook(String memberName, String bookTitle) {
        for (Member member : members) {
            if (member.getFullName().equalsIgnoreCase(memberName)) {
                for (Document doc : documents) {
                    if (doc instanceof Book && doc.getTitle().equalsIgnoreCase(bookTitle)) {
                        Book book = (Book) doc;
                        if (book.isBorrowable() && member.getBorrowedBooks().size() < 3) {
                            member.borrowBook(book);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Extend the due date of a borrowed book for a member.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book for which to extend the due date.
     * @return The new due date if successful, or the current due date if not.
     */
    public String extendDueDate(String memberName, String bookTitle) {
        for (Member member : members) {
            if (member.getFullName().equalsIgnoreCase(memberName)) {
                return member.extendDueDate(bookTitle);
            }
        }
        return null;
    }

    /**
     * Return a borrowed book for a member.
     * @param memberName The full name of the member.
     * @param bookTitle The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String memberName, String bookTitle) {
        for (Member member : members) {
            if (member.getFullName().equalsIgnoreCase(memberName)) {
                return member.returnBook(bookTitle);
            }
        }
        return false;
    }

    /**
     * List all borrowed book titles for a member.
     * @param memberName The full name of the member.
     * @return A list of titles of borrowed books.
     */
    public List<String> listBorrowedBooks(String memberName) {
        for (Member member : members) {
            if (member.getFullName().equalsIgnoreCase(memberName)) {
                return member.getBorrowedBooks();
            }
        }
        return Collections.emptyList();
    }
}

class Member {
    private String firstName;
    private String surname;
    private List<Book> borrowedBooks;

public Member() {
        this.borrowedBooks = new ArrayList<>();
    }
    public Member(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getFullName() {
        return firstName + " " + surname;
    }

    /**
     * Borrow a book.
     * @param book The book to borrow.
     */
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.setBorrowed(true);
    }

    /**
     * Return a borrowed book by title.
     * @param title The title of the book to return.
     * @return true if the book is successfully returned, false otherwise.
     */
    public boolean returnBook(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                borrowedBooks.remove(book);
                book.setBorrowed(false);
                return true;
            }
        }
        return false; // Book not found in borrowed list
    }

    /**
     * Extend the due date for a borrowed book.
     * @param title The title of the book to extend.
     * @return The new due date if successful, or the current due date if not.
     */
    public String extendDueDate(String title) {
        for (Book book : borrowedBooks) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book.extendDueDate();
            }
        }
        return null; // Book not found
    }

    /**
     * Get a list of borrowed book titles.
     * @return The list of borrowed book titles.
     */
    public List<String> getBorrowedBooks() {
        List<String> titles = new ArrayList<>();
        for (Book book : borrowedBooks) {
            titles.add(book.getTitle());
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

public Volume() {
    }
    public Volume(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}

class Book extends Volume {
    private boolean isBorrowed;
    private String dueDate;

public Book() {
        this.isBorrowed = false;
        this.dueDate = null;
    }
    public Book(String title, String author) {
        super(title, author);
        this.isBorrowed = false;
        this.dueDate = null;
    }

    public boolean isBorrowable() {
        return !isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
        if (borrowed) {
            this.dueDate = calculateDueDate();
        } else {
            this.dueDate = null;
        }
    }

    private String calculateDueDate() {
        // Logic to calculate due date, e.g., 7 days from now
        // Placeholder for the actual date calculation.
        return "2023-10-30"; // Example date
    }

    public String extendDueDate() {
        // Logic to extend the due date.
        // Placeholder for actual date extension logic.
        return "2023-11-06"; // Example new due date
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
}

class Comic extends Volume {
    private String recipientName;

public Comic() {
    }
    public Comic(String title, String author, String recipientName) {
        super(title, author);
        this.recipientName = recipientName;
    }

    public String getRecipientName() {
        return recipientName;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:30:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
