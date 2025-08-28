import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum UserType {
    MEMBER,
    GUEST
}

class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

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
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int pages) {
        this.numberOfPages = pages;
    }
}

class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private UserType type;
    private List<CheckOut> checkOuts;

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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public List<CheckOut> getCheckOuts() {
        return checkOuts;
    }

    public void setCheckOuts(List<CheckOut> checkOuts) {
        this.checkOuts = checkOuts;
    }
}

class CheckOut {
    private Date startDate;
    private Date endDate;
    private Book book;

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
    private List<User> users;
    private List<Book> books;

    public int totalUniqueBooksCheckedOutByUser(User user) {
        int count = 0;
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            if (!uniqueBooks.contains(checkout.getBook())) {
                uniqueBooks.add(checkout.getBook());
                count++;
            }
        }
        return count;
    }

    public double averageNumberOfPagesUniqueBooksByUser(User user) {
        int totalNumberOfPages = 0;
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            if (!uniqueBooks.contains(checkout.getBook())) {
                uniqueBooks.add(checkout.getBook());
                totalNumberOfPages += checkout.getBook().getNumberOfPages();
            }
        }
        return (double) totalNumberOfPages / totalUniqueBooksCheckedOutByUser(user);
    }

    public int uniqueBooksBorrowedByUser(User user, Date start, Date end) {
        int count = 0;
        List<Book> uniqueBooks = new ArrayList<>();
        for (CheckOut checkout : user.getCheckOuts()) {
            if (checkout.getStartDate().after(start) && checkout.getEndDate().before(end)) {
                if (!uniqueBooks.contains(checkout.getBook())) {
                    uniqueBooks.add(checkout.getBook());
                    count++;
                }
            }
        }
        return count;
    }

    public int countBookCheckOuts(Book book) {
        int count = 0;
        for (User user : users) {
            for (CheckOut checkout : user.getCheckOuts()) {
                if (checkout.getBook().equals(book)) {
                    count++;
                }
            }
        }
        return count;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}