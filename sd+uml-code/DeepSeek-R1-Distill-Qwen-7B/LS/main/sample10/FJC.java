package librarySystem;

import java.util.*;

 enum UserType {
    MEMBER("member"),
    GUEST("guest")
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

    public String getISBN() {
        return isbn;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    public int getNumberOfPages() {
        return numberOfPages;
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
    private List<Book> checkouts;

    public User(String name, String email, String address, String id, UserType type) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.type = type;
        this.checkouts = new ArrayList<>();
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

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public List<Book> getCheckouts() {
        return checkouts;
    }

    public void addCheckout(Book book) {
        checkouts.add(book);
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

 class LibrarySystem {
    private List<User> users;
    private List<Book> books;

    public LibrarySystem() {
        this.users = new ArrayList<>();
        this.books = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addCheckOut(User user, Book book) {
        CheckOut checkout = new CheckOut(book, null, null);
        user.addCheckout(checkout);
        books.add(book);
    }

    public void removeCheckOut(User user, Book book) {
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getBook().equals(book)) {
                checkout.setBook(null);
                books.remove(book);
                break;
            }
        }
    }

    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (Book b : books) {
            if (b.equals(book)) {
                count++;
            }
        }
        return count;
    }

    public int totalUniqueBooksCheckedOutByUser(User user) {
        Set<Book> checkedBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            checkedBooks.add(checkout.getBook());
        }
        return checkedBooks.size();
    }

    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (CheckOut checkout : user.getCheckouts()) {
            if (checkout.getStartDate() >= start && checkout.getEndDate() <= end) {
                uniqueBooks.add(checkout.getBook());
            }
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
}

    public static void main(String[] args) {
        // Example usage:
        User member = new User("John Doe", "john@example.com", "123 Main St", "12345", UserType.MEMBER);
        member.addCheckout(new Book("The Great Gatsby", "1234567890", "9780987654321", 200));
        member.addCheckout(new Book("1984", "6789012345", "9780821234567", 150));
        System.out.println("Total checkouts by member: " + LibrarySystem.totalUniqueBooksCheckedOutByUser(member));
        System.out.println("Unique books borrowed by member: " + LibrarySystem.uniqueBooksBorrowedByUser(member, null, null));
        System.out.println("Average pages: " + LibrarySystem.averageNumberOfPagesUniqueBooksByUser(member));
    }
}