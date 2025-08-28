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
    private List<Loan> loans;

public Member() {
        this.loans = new ArrayList<>();
    }
    public Member(String name, String email, String address, String id) {
        super(name, email, address, id);
        this.loans = new ArrayList<>();
    }

    public void borrowBook(Book book, Date startDate, Date endDate) {
        Loan loan = new Loan(this, book, startDate, endDate);
        loans.add(loan);
        book.incrementCheckoutCount();
    }

    public int countUniqueBooksBorrowed(Date startDate, Date endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            if (!loan.getStartDate().before(startDate) && !loan.getEndDate().after(endDate)) {
                uniqueBooks.add(loan.getBook());
            }
        }
        return uniqueBooks.size();
    }

    public int getTotalUniqueBooks() {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        return uniqueBooks.size();
    }

    public double getAveragePageCount() {
        Set<Book> uniqueBooks = new HashSet<>();
        int totalPages = 0;
        for (Loan loan : loans) {
            uniqueBooks.add(loan.getBook());
        }
        for (Book book : uniqueBooks) {
            totalPages += book.getNumberOfPages();
        }
        return uniqueBooks.isEmpty() ? 0 : (double) totalPages / uniqueBooks.size();
    }
}

class Guest extends User {
public Guest() {
    }
    public Guest(String name, String email, String address, String id) {
        super(name, email, address, id);
    }
}

class Loan {
    private User user;
    private Book book;
    private Date startDate;
    private Date endDate;

public Loan() {
    }
    public Loan(User user, Book book, Date startDate, Date endDate) {
        this.user = user;
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:47:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
