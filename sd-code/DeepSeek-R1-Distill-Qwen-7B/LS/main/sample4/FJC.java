package librarybookborrowing;

import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;
    private String email;
    private String address;
    private String id;
    private List<BorrowedBook> borrowedBooks;

public User() {
        this.borrowedBooks = new ArrayList<>();
    }
    public User(String name, String email, String address, String id) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
        this.borrowedBooks = new ArrayList<>();
    }

    public void addBorrowedBook(BorrowedBook borrowedBook) {
        borrowedBooks.add(borrowedBook);
        borrowedBook.addUser(this);
    }

    public void removeBorrowedBook(BorrowedBook borrowedBook) {
        borrowedBooks.remove(borrowedBook);
        borrowedBook.addUser(null);
    }

    public List<BorrowedBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    /**
     * @param dates A range of dates
     * @return The count of unique books borrowed during the given period
     */
    public int countUniqueBooksDuringPeriod(List<Date> dates) {
        return this.borrowedBooks.stream()
                .filter(book -> isBookBorrowedDuringPeriod(book, dates))
                .distinct()
                .count();
    }

    public int countTotalBooks() {
        return this.borrowedBooks.size();
    }

    public int countCheckouts() {
        return this.borrowedBooks.size();
    }

    public double averagePageCount() {
        int sum = this.borrowedBooks.stream()
                .filter(book -> book != null)
                .mapToInt(book -> book.book.getPages())
                .sum();
        if (sum == 0) {
            return 0.0;
        }
        return (double) sum / this.borrowedBooks.size();
    }

    /**
     * @param book The book to check out
     * @param start The start date of the loan
     * @param end The end date of the loan
     */
    public void checkoutBook<Book>CheckedOut(
            Book book, Date start, Date end) {
        BorrowedBook borrowedBook = new BorrowedBook(this, book);
        addBorrowedBook(borrowedBook);
        setStartEndDates(borrowedBook, start, end);
    }

    private void setStartEndDates(BorrowedBook borrowedBook, Date start, Date end) {
        borrowedBook.getStartDate() == null ? borrowedBook.getStartDate() : 
        borrowedBook.getEndDate() == null ? borrowedBook.getEndDate() : 
        (start != null ? start : borrowedBook.getStartDate(),
         end != null ? end : borrowedBook.getEndDate());
    }

    private boolean isBookBorrowedDuringPeriod(BorrowedBook borrowedBook, List<Date> dates) {
        if (borrowedBook.getStartDate() == null || dates.isEmpty()) {
            return false;
        }
        for (Date date : dates) {
            if (date.isBetween(borrowedBook.getStartDate(), borrowedBook.getEndDate())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format(
                "Name: %s, Email: %s, Address: %s, ID: %s",
                name, email, address, id);
    }
}

 class Member extends User {
    private String memberNumber;

public Member() {
    }
    public Member(String name, String email, String address, String id, String memberNumber) {
        super(name, email, address, id);
        this.memberNumber = memberNumber;
    }

    public String getMemberNumber() {
        return memberNumber;
    }

    @Override
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
        BorrowedBook borrowedBook = new BorrowedBook(this, book);
        addBorrowedBook(borrowedBook);
        setStartEndDates(borrowedBook, start, end);
        setMemberNumber(borrowedBook, memberNumber);
    }

    private void setMemberNumber(BorrowedBook borrowedBook, String memberNumber) {
        borrowedBook.setMemberNumber(memberNumber);
    }
}

 class Guest extends User {
    @Override
public Guest() {
    }
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
        BorrowedBook borrowedBook = new BorrowedBook(this, book);
        addBorrowedBook(borrowedBook);
        setStartEndDates(borrowedBook, start, end);
    }
}

 class Book {
    private String title;
    private String barcode;
    private String isbn;
    private int pages;

public Book() {
    }
    public Book(String title, String barcode, String isbn, int pages) {
        this.title = title;
        this.barcode = barcode;
        this.isbn = isbn;
        this.pages = pages;
    }

    public List<BorrowedBook> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void addBorrowedBook(BorrowedBook borrowedBook) {
        borrowedBooks.add(borrowedBook);
    }

    public void removeBorrowedBook(BorrowedBook borrowedBook) {
        borrowedBooks.remove(borrowedBook);
    }

    public int countCheckouts() {
        return borrowedBooks.size();
    }

    /**
     * @param book The book to count
     * @return The number of times the book has been checked out
     */
    public int countCheckoutsForBook<Book>CheckedOut(String bookTitle) {
        return borrowedBooks.stream()
                .filter(book -> book != null && book.getBook().getTitle().equals(bookTitle))
                .count();
    }

    @Override
    public String toString() {
        return String.format("Title: %s, Barcode: %s, ISBN: %s, Pages: %d",
                title, barcode, isbn, pages);
    }
}

 class BorrowedBook {
    private User user;
    private Book book;

public BorrowedBook() {
    }
    public BorrowedBook(User user, Book book) {
        this.user = user;
        this.book = book;
    }

    public void getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void addUser(User user) {
        if (user != null) {
            user.addBorrowedBook(this);
        }
    }

    public void removeUser(User user) {
        if (user != null) {
            user.removeBorrowedBook(this);
        }
    }

    public void setStartEndDates(Date start, Date end) {
        if (user != null) {
            user.setStartEndDates(this, start, end);
        }
    }

    @Override
    public String toString() {
        return String.format("User: %s, Book: %s", user, book);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:70: 错误: 需要'('
    public void checkoutBook<Book>CheckedOut(
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:70: 错误: 方法声明无效; 需要返回类型
    public void checkoutBook<Book>CheckedOut(
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:80: 错误: 需要')'
        (start != null ? start : borrowedBook.getStartDate(),
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:78: 错误: 不是语句
        borrowedBook.getStartDate() == null ? borrowedBook.getStartDate() : 
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:81: 错误: 不是语句
         end != null ? end : borrowedBook.getEndDate());
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:81: 错误: 需要';'
         end != null ? end : borrowedBook.getEndDate());
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:117: 错误: 需要'('
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:117: 错误: 方法声明无效; 需要返回类型
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:131: 错误: 需要'('
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:131: 错误: 方法声明无效; 需要返回类型
    public void checkoutBook<Book>CheckedOut(Book book, Date start, Date end) {
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:171: 错误: 需要';'
    public int countCheckoutsForBook<Book>CheckedOut(String bookTitle) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample4\src\FJC.java:171: 错误: 方法声明无效; 需要返回类型
    public int countCheckoutsForBook<Book>CheckedOut(String bookTitle) {
                                          ^
12 个错误
=== END COMPILE LOG ===*/
