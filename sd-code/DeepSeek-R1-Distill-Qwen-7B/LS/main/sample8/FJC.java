package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 interface UserRepository {
    List<User> getAllUsers();
}

 interface BookRepository {
    List<Book> getAllBooks();
}

 interface CheckoutRepository {
    List<Checkout> getAllCheckouts();
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int totalPages;
    
public Book() {
    }
    public Book(String title, String barcode, String isbn, int totalPages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.totalPages = totalPages;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void addCheckout(Checkout checkout) {
        this.checkouts.add(checkout);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book the book to count checkouts for
     * @return the number of checkouts
     */
    public int countCheckouts<Book>(Book book) {
        return this.checkouts.stream()
                .filter(c -> c.getBook().equals(book))
                .count();
    }
}

 class User {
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

    public void borrowBook(int bookId, Date startDate, Date endDate) {
        Book book = new Book();
        book.setId(bookId);
        Book existingBook = findBookById(bookId);
        if (existingBook != null) {
            existingBook.addCheckout(new Checkout(this, startDate, endDate, book));
        }
    }

    public void returnBook(Book book) {
        for (Checkout checkout : getCheckouts()) {
            if (checkout.getBook().equals(book)) {
                this.checkouts.remove(checkout);
                break;
            }
        }
    }

    public List<Book> getCheckouts() {
        return this.checkouts;
    }

    public List<Book> getUniqueCheckouts() {
        return this.checkouts.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    public int countCheckouts(int bookId) {
        return this.checkouts.stream()
                .filter(c -> c.getBook().getId().equals(bookId))
                .count();
    }

    public int countUniqueCheckouts() {
        return this.getCheckouts().size();
    }

    public double averagePageCount() {
        int sum = getUniqueCheckouts().stream()
                .mapToInt(c -> c.getBook().getTotalPages())
                .sum();
        int count = getUniqueCheckouts().size();
        return count == 0 ? 0.0 : (double) sum / count;
    }

    public List<User> getUsers() {
        return userRepository.getAllUsers();
    }
}

 class Checkout {
    private Book book;
    private Date startDate;
    private Date endDate;

public Checkout() {
    }
    public Checkout(Book book, Date startDate, Date endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Book getBook() {
        return book;
    }

    public String getDateStart() {
        return startDate.toString();
    }

    public String getDateEnd() {
        return endDate.toString();
    }

    public void addCheckout(int userId) {
        book.setBorrower(userId);
    }

    public User getBorrower() {
        return book.getBorrower();
    }
}

 class BookRepository implements BookRepository {
    private List<Book> allBooks;

    public BookRepository() {
        this.allBooks = new ArrayList<>();
    }

    public List<Book> getAllBooks() {
        return allBooks;
    }
}

 class UserRepository implements UserRepository {
    private List<User> allUsers;

    public UserRepository() {
        this.allUsers = new ArrayList<>();
    }

    public List<User> getAllUsers() {
        return allUsers;
    }
}

 class CheckoutRepository implements CheckoutRepository {
    private List<Checkout> allCheckouts;

    public CheckoutRepository() {
        this.allCheckouts = new ArrayList<>();
    }

    public List<Checkout> getAllCheckouts() {
        return allCheckouts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample8\src\FJC.java:45: 错误: 需要';'
    public int countCheckouts<Book>(Book book) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample8\src\FJC.java:45: 错误: 非法的类型开始
    public int countCheckouts<Book>(Book book) {
                                   ^
2 个错误
=== END COMPILE LOG ===*/
