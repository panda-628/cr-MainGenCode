package librarySystem;

import java.util.*;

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

    public String getTitle() {
        return title;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getISBN() {
        return isbn;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private UserType type;

    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getId() {
        return id;
    }

    public UserType getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setType(UserType type) {
        this.type = type;
    }
}

 class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

    public CheckOut(Date startDate, Date endDate, Book book) {
        this.startDate = startDate;
        this.endDate = endDate;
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

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}

 class LibrarySystem {
    private List<Book> books;
    private List<User> users;

    public LibrarySystem() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public int countBookCheckOuts(Book book) {
        // Assuming we have a Map to track checkouts
        Map<Book, Integer> checkoutCount = new HashMap<>();
        for (CheckOut checkout : users.stream().filter(u -> book.equals(u.getBook())).map(c -> c)) {
            checkoutCount.put(book, checkoutCount.getOrDefault(book, 0) + 1);
        }
        return checkoutCount.getOrDefault(book, 0);
    }

    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
        }
        return uniqueBooks.size();
    }

    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            uniqueBooks.add(checkout.getBook());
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

    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkoutsBetween(checkout, start, end)) {
                uniqueBooks.add(checkout.getBook());
            }
        }
        return uniqueBooks.size();
    }

    private boolean checkoutsBetween(CheckOut checkout, Date start, Date end) {
        return checkout.getStartDate() >= start && checkout.getEndDate() <= end;
    }
}