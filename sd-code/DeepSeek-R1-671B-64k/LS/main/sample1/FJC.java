import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

enum UserType {
    MEMBER, GUEST
}

class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;
    private List<Loan> loans = new ArrayList<>();

    public Book() {}

    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }

    // Getters and setters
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

    public List<Loan> getLoans() {
        return new ArrayList<>(loans); // Return a copy
    }

    public void setLoans(List<Loan> loans) {
        this.loans = new ArrayList<>(loans);
    }

    void addLoan(Loan loan) {
        if (loan == null || loans.contains(loan)) return;
        loans.add(loan);
        if (loan.getBook() != this) {
            loan.setBook(this);
        }
    }

    void removeLoan(Loan loan) {
        if (loans.remove(loan)) {
            if (loan.getBook() == this) {
                loan.setBook(null);
            }
        }
    }

    /**
     * Counts the number of times this book has been checked out.
     * @return The total number of times this book has been checked out.
     */
    public int getCheckoutCount() {
        return loans.size();
    }
}

class User {
    private String id;
    private String name;
    private String email;
    private String address;
    private UserType type;
    private List<Loan> loans = new ArrayList<>();

    public User() {}

    public User(String id, String name, String email, String address, UserType type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.type = type;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public List<Loan> getLoans() {
        return new ArrayList<>(loans); // Return a copy
    }

    public void setLoans(List<Loan> loans) {
        this.loans = new ArrayList<>(loans);
    }

    void addLoan(Loan loan) {
        if (loan == null || loans.contains(loan)) return;
        loans.add(loan);
        if (loan.getUser() != this) {
            loan.setUser(this);
        }
    }

    void removeLoan(Loan loan) {
        if (loans.remove(loan)) {
            if (loan.getUser() == this) {
                loan.setUser(null);
            }
        }
    }

    /**
     * Counts the number of unique books borrowed by this user during a specified period.
     * @param start The start date of the period (inclusive).
     * @param end The end date of the period (inclusive).
     * @return The number of unique books borrowed during the specified period.
     */
    public long countUniqueBooksBorrowedDuringPeriod(LocalDate start, LocalDate end) {
        return loans.stream()
            .filter(loan -> loan.getStartDate() != null && loan.getEndDate() != null)
            .filter(loan -> 
                !loan.getStartDate().isAfter(end) && 
                !loan.getEndDate().isBefore(start)
            )
            .map(loan -> loan.getBook())
            .distinct()
            .count();
    }

    /**
     * Calculates the total number of unique books borrowed by this user.
     * @return The number of unique books borrowed across all loans.
     */
    public long countTotalUniqueBooksBorrowed() {
        return loans.stream()
            .map(loan -> loan.getBook())
            .distinct()
            .count();
    }

    /**
     * Calculates the average page count of the unique books borrowed by this user.
     * @return The average page count of distinct books borrowed, or 0.0 if no books were borrowed.
     */
    public double calculateAveragePageCountOfUniqueBooks() {
        List<Book> distinctBooks = loans.stream()
            .map(loan -> loan.getBook())
            .distinct()
            .collect(Collectors.toList());

        if (distinctBooks.isEmpty()) {
            return 0.0;
        }

        int totalPages = distinctBooks.stream()
            .mapToInt(Book::getNumberOfPages)
            .sum();

        return (double) totalPages / distinctBooks.size();
    }
}

class Loan {
    private Book book;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;

    public Loan() {}

    public Loan(Book book, User user, LocalDate startDate, LocalDate endDate) {
        setBook(book);
        setUser(user);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and setters with relationship management
    public Book getBook() {
        return book;
    }

    public void setBook(Book newBook) {
        if (this.book == newBook) {
            return;
        }
        Book oldBook = this.book;
        this.book = newBook;
        if (oldBook != null) {
            oldBook.removeLoan(this);
        }
        if (newBook != null) {
            newBook.addLoan(this);
        }
    }

    public User getUser() {
        return user;
    }

    public void setUser(User newUser) {
        if (this.user == newUser) {
            return;
        }
        User oldUser = this.user;
        this.user = newUser;
        if (oldUser != null) {
            oldUser.removeLoan(this);
        }
        if (newUser != null) {
            newUser.addLoan(this);
        }
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:22:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
