import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

 enum UserType {
    MEMBER, GUEST;

    private String type;

    private String name;
    private String email;
    private String address;
    private String ID;

    public UserType() {
        this.type = null;
        this.name = null;
        this.email = null;
        this.address = null;
        this.ID = null;
    }

    public UserType(String name, String email, String address, String ID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public void setId(String ID) {
        this.ID = ID;
    }

    @Override
    public UserType getType() {
        return type;
    }

    @Override
    public void setType(UserType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UserType other = (UserType) obj;
        return name.equals(other.name) &&
                email.equals(other.email) &&
                address.equals(other.address) &&
                ID.equals(other.ID);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + name.hashCode();
        result = result * 31 + email.hashCode();
        result = result * 31 + address.hashCode();
        result = result * 31 + ID.hashCode();
        return result;
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int numberOfPages;

    public Book(String title, String barcode, String isbn, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String getBarcode() {
        return barcode;
    }

    @Override
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    @Override
    public String getISBN() {
        return isbn;
    }

    @Override
    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public int getNumberOfPages() {
        return numberOfPages;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book other = (Book) obj;
        return title.equals(other.title) &&
                barcode.equals(other.barcode) &&
                isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + title.hashCode();
        result = result * 31 + barcode.hashCode();
        result = result * 31 + isbn.hashCode();
        return result;
    }
}

 class CheckOut {
    private Book book;
    private Date startDate;
    private Date endDate;

    public CheckOut(Book book, Date startDate, Date endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public Book getBook() {
        return book;
    }

    @Override
    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public Date getStartDate() {
        return startDate;
    }

    @Override
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    @Override
    public Date getEndDate() {
        return endDate;
    }

    @Override
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CheckOut other = (CheckOut) obj;
        return book.equals(other.book) &&
                startDate.equals(other.startDate) &&
                endDate.equals(other.endDate);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = result * 31 + book.hashCode();
        result = result * 31 + startDate.hashCode();
        result = result * 31 + endDate.hashCode();
        return result;
    }
}

 class LibrarySystem {
    private Users users;
    private Books books;
    private Checkouts checkouts;

    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
        this.checkouts = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addCheckout(User user, Book book, Date startDate, Date endDate) {
        Checkouts checkout = new Checkouts();
        checkout.book = book;
        checkout.startDate = startDate;
        checkout.endDate = endDate;
        checkouts.add(checkout);
    }

    @Override
    public List<User> getUsers() {
        return users;
    }

    @Override
    public List<Book> getBooks() {
        return books;
    }

    @Override
    public List<CheckOut> getCheckouts() {
        return checkouts;
    }

    public int size() {
        return checkouts.size();
    }

    @Override
    public int countBookCheckouts(Book book) {
        int count = 0;
        for (CheckOut checkout : checkouts) {
            if (checkout.getBook().equals(book)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getUser().equals(user) &&
                checkout.getStartDate() >= start &&
                checkout.getEndDate() <= end) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    @Override
    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getUser().equals(user)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        if (uniqueBooks.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getNumberOfPages();
        }
        return (double) sum / uniqueBooks.size();
    }

    @Override
    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : checkouts) {
            if (checkout.getUser().equals(user)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }
}