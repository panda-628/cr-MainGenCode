import java.util.Date;
import java.util.HashSet;
import java.util.Set;

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pageCount;
    private int currentBorrows;
    private int borrowCount;
    private int availableCount;

public Book() {
        this.currentBorrows = 0;
        this.borrowCount = 0;
    }
    public Book(String title, String barcode, String isbn, int pageCount) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pageCount = pageCount;
        this.currentBorrows = 0;
        this.borrowCount = 0;
        this.borrowCount = 0;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public int getCurrentBorrows() {
        return currentBorrows;
    }

    public int getAvailableCount() {
        return borrowCount - currentBorrows;
    }
}

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private boolean isMember;
    private Set<Book> checkedOutBooks;
    private Set<Book> uniqueBooksBorrowed;
    private int totalBorrows;
    private int uniqueBorrows;

public User() {
    }
    public User(String name, String email, String address, String id, boolean isMember) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.isMember = isMember;
        checkedOutBooks = new HashSet<>();
        uniqueBooksBorrowed = new HashSet<>();
        totalBorrows = 0;
        uniqueBorrows = 0;
    }

    public void checkOut(Book book) {
        if (uniqueBooksBorrowed.add(book)) {
            checkedOutBooks.add(book);
            totalBorrows++;
        }
    }

    public void returnBook(Book book) {
        if (checkedOutBooks.contains(book)) {
            checkedOutBooks.remove(book);
            totalBorrows--;
        }
    }

    public int getAllBooksBorrowedCount() {
        return totalBorrows;
    }

    public int getAllUniqueBooksBorrowedCount() {
        return uniqueBorrows;
    }

    public void checkMember() {
        // This method is not required as per the problem statement
    }
}

 class Checkout {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

public Checkout() {
    }
    public Checkout(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Methods not used in the provided solution
    public void checkOut() {
        // No action required
    }

    public void returnBook() {
        // No action required
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:31:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
