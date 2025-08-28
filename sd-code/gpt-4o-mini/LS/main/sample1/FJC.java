import java.time.LocalDate;
import java.util.*;

class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private int checkoutCount;

public Book() {
        this.checkoutCount = 0;
    }
    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
        this.checkoutCount = 0;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public int getCheckoutCount() {
        return checkoutCount;
    }

    public void incrementCheckoutCount() {
        this.checkoutCount++;
    }
}

abstract class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<Borrowing> borrowings;

public User() {
        this.borrowings = new ArrayList<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.borrowings = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void borrowBook(Book book, LocalDate startDate, LocalDate endDate) {
        book.incrementCheckoutCount();
        Borrowing borrowing = new Borrowing(this, book, startDate, endDate);
        this.borrowings.add(borrowing);
    }

    public List<Book> getUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Borrowing borrowing : borrowings) {
            uniqueBooks.add(borrowing.getBook());
        }
        return new ArrayList<>(uniqueBooks);
    }

    public int countUniqueBooksBorrowed() {
        return getUniqueBooksBorrowed().size();
    }

    public double averagePagesOfUniqueBooksBorrowed() {
        List<Book> uniqueBooks = getUniqueBooksBorrowed();
        if (uniqueBooks.isEmpty()) return 0;
        int totalPages = uniqueBooks.stream().mapToInt(Book::getNumberOfPages).sum();
        return (double) totalPages / uniqueBooks.size();
    }
}

class Member extends User {
public Member() {
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

class Borrowing {
    private User user;
    private Book book;
    private LocalDate startDate;
    private LocalDate endDate;

public Borrowing() {
    }
    public Borrowing(User user, Book book, LocalDate startDate, LocalDate endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:32:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
