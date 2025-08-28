import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class User {
    private List<Book> loans;
    private Set<Book> uniqueBooks;

public User() {
    }
    public User(List<Book> books) {
        loans = new ArrayList<>(books);
        uniqueBooks = new HashSet<>();
        for (Book book : books) {
            if (!uniqueBooks.contains(book)) {
                uniqueBooks.add(book);
            }
        }
    }

    public void addLoan(int index, Book book, String startDate, String endDate) {
        if (!uniqueBooks.contains(book)) {
            uniqueBooks.add(book);
        }
        loans.add(book);
        Book checkout = new Checkout(book, startDate, endDate);
        book.addCheckout(checkout);
    }

    public int getUniqueBooksCount() {
        return uniqueBooks.size();
    }

    public double calculateAveragePageCount() {
        int sum = 0;
        for (Book book : uniqueBooks) {
            sum += book.getPages();
        }
        return (double) sum / uniqueBooks.size();
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;
    private List<Checkout> checkouts;

public Book() {
        this.checkouts = new ArrayList<>();
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
        this.checkouts = new ArrayList<>();
    }

    public void addCheckout(Checkout checkout) {
        checkouts.add(checkout);
    }

    public void removeCheckout(int index) {
        if (index >= 0 && index < checkouts.size()) {
            checkouts.remove(index);
        }
    }

    public int getCheckedOutCount() {
        return checkouts.size();
    }
}

 class Checkout {
    private Book book;
    private String startDate;
    private String endDate;

    public Checkout<Book book, String startDate, String endDate) {
        this.book = book;
        this.startDate = startDate;
        this.endDate = endDate;
    }

public Checkout() {
    }
    public Book getBook() {
        return book;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample5\src\FJC.java:77: 错误: 需要>或','
    public Checkout<Book book, String startDate, String endDate) {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample5\src\FJC.java:77: 错误: 需要';'
    public Checkout<Book book, String startDate, String endDate) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample5\src\FJC.java:77: 错误: 需要<标识符>
    public Checkout<Book book, String startDate, String endDate) {
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample5\src\FJC.java:77: 错误: 需要';'
    public Checkout<Book book, String startDate, String endDate) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample5\src\FJC.java:77: 错误: 需要<标识符>
    public Checkout<Book book, String startDate, String endDate) {
                                                               ^
5 个错误
=== END COMPILE LOG ===*/
