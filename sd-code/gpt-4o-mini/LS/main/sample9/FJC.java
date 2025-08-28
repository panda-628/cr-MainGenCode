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

    // Getters and Setters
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

public User() {
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
    }

    // Getters and Setters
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
}

class Member extends User {
    private List<Checkout> checkouts;

public Member() {
        this.checkouts = new ArrayList<>();
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
        this.checkouts = new ArrayList<>();
    }

    public void borrowBook(Book book, Date startDate, Date endDate) {
        Checkout checkout = new Checkout(book, this, startDate, endDate);
        checkouts.add(checkout);
        book.incrementCheckoutCount();
    }

    public List<Checkout> getCheckouts() {
        return checkouts;
    }

    public int uniqueBooksBorrowed(Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Checkout checkout : checkouts) {
            if (!checkout.getStartDate().before(startDate) && !checkout.getEndDate().after(endDate)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    public int totalUniqueBooksBorrowed() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Checkout checkout : checkouts) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    public double averagePageCount() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Checkout checkout : checkouts) {
            uniqueBooks.add(checkout.getBook());
        }
        int totalPages = uniqueBooks.stream().mapToInt(Book::getNumberOfPages).sum();
        return uniqueBooks.size() > 0 ? (double) totalPages / uniqueBooks.size() : 0;
    }
}

class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }

    // Guest-specific borrowing logic can be added here
}

class Checkout {
    private Book book;
    private User user;
    private Date startDate;
    private Date endDate;

public Checkout() {
    }
    public Checkout(Book book, User user, Date startDate, Date endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:49:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
