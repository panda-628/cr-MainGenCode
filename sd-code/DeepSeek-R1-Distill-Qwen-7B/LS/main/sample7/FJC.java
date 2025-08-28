import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private MemberType userType;
    private List<Checkout> checkouts;

public User() {
        this.checkouts = new ArrayList<>();
    }
    public User(String name, String email, String address, String id, MemberType userType) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.userType = userType;
        this.checkouts = new ArrayList<>();
    }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setId(String id) { this.id = id; }
    public void setType(MemberType userType) { this.userType = userType; }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getId() { return id; }
    public MemberType getType() { return userType; }

    public List<Checkout> getAllCheckouts() {
        return checkouts;
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private int checkoutCount;
    private List<Checkout> checkouts;

public Book() {
        this.checkoutCount = 0;
        this.checkouts = new ArrayList<>();
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.checkoutCount = 0;
        this.checkouts = new ArrayList<>();
    }

    public void setTitle(String title) { this.title = title; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public void setISBN(String isbn) { this.isbn = isbn; }
    public void setPages(int pages) { this.pages = pages; }
    public void incrementCheckoutCount() { this.checkoutCount++; }
    public void addCheckout(Checkout checkout) { this.checkouts.add(checkout); }
    public int getCheckoutCount() { return checkoutCount; }
}

 class Checkout {
    private Book book;
    private User user;
    private String startDate;
    private String endDate;

    public Checkout<Book book, User user, String startDate, String endDate) {
        this.book = book;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

public Checkout() {
    }
    public void setBook(Book book) { this.book = book; }
    public void setUser(User user) { this.user = user; }
    public void setStart(String startDate) { this.startDate = startDate; }
    public void setEnd(String endDate) { this.endDate = endDate; }

    public Book getBook() { return book; }
    public User getUserId() { return user; }
    public String getStart() { return startDate; }
    public String getEnd() { return endDate; }
}

 class User implements java.util.Cloneable {
    @Override
    public void clone() {
        User userCopy = new User(this.name, this.email, this.address, this.id, this.userType);
        userCopy.checkouts = new ArrayList<>();
        for (Checkout checkout : checkouts) {
            userCopy.checkouts.add(new Checkout(checkout.getBook(), userCopy, checkout.getStart(), checkout.getEnd()));
        }
        return userCopy;
    }
}

 class Book implements java.util.Cloneable {
    @Override
    public void clone() {
        Book bookCopy = new Book(this.title, this.barcode, this.isbn, this.pages);
        bookCopy.checkouts = new ArrayList<>();
        for (Checkout checkout : checkouts) {
            bookCopy.checkouts.add(new Checkout(checkout.getBook(), null, checkout.getStart(), checkout.getEnd()));
        }
        return bookCopy;
    }
}

public int countCheckoutsForBook(String bookTitle) {
    Book book = findBook(bookTitle);
    return book.getCheckoutCount();
}

public int countUniqueBooksBorrowedByUser(User user, Date startDate, Date endDate) {
    Set<String> uniqueBooks = new HashSet<>();
    for (Checkout checkout : user.getAllCheckouts()) {
        Book book = checkout.getBook();
        if (doesOverlap(checkout.getStart(), checkout.getEnd(), startDate, endDate)) {
            uniqueBooks.add(book.getTitle());
        }
    }
    return uniqueBooks.size();
}

public int totalUniqueBooksBorrowedByUser(User user) {
    Set<String> uniqueBooks = new HashSet<>();
    for (Checkout checkout : user.getAllCheckouts()) {
        Book book = checkout.getBook();
        String title = book.getTitle();
        if (!uniqueBooks.contains(title)) {
            uniqueBooks.add(title);
        }
    }
    return uniqueBooks.size();
}

public double averagePageCountForBooksBorrowedByUser(User user) {
    Set<String> uniqueBooks = new HashSet<>();
    int sum = 0;
    for (Checkout checkout : user.getAllCheckouts()) {
        Book book = checkout.getBook();
        String title = book.getTitle();
        if (!uniqueBooks.contains(title)) {
            uniqueBooks.add(title);
            sum += book.getPages();
        }
    }
    if (uniqueBooks.isEmpty()) {
        return 0.0;
    }
    return (double) sum / uniqueBooks.size();
}

private boolean doesOverlap(Date checkoutStart, Date checkoutEnd, Date periodStart, Date periodEnd) {
    return (checkoutStart <= periodEnd) && (checkoutEnd >= periodStart);
}
/*=== COMPILE LOG ===
2025-06-29 17:15:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要>或','
    public Checkout<Book book, User user, String startDate, String endDate) {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要';'
    public Checkout<Book book, User user, String startDate, String endDate) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要<标识符>
    public Checkout<Book book, User user, String startDate, String endDate) {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要';'
    public Checkout<Book book, User user, String startDate, String endDate) {
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要<标识符>
    public Checkout<Book book, User user, String startDate, String endDate) {
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要';'
    public Checkout<Book book, User user, String startDate, String endDate) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:72: 错误: 需要<标识符>
    public Checkout<Book book, User user, String startDate, String endDate) {
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample7\src\FJC.java:114: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public int countCheckoutsForBook(String bookTitle) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
8 个错误
=== END COMPILE LOG ===*/
