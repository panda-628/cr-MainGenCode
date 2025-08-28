package library management system;

import java.util.*;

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

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getISBN() { return isbn; }
    public void setISBN(String isbn) { this.isbn = isbn; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
    
    // Computational Methods
    public int getCount() { return count; }
    public void incrementCount() { count++; }
    
    // Javadoc Comments
    /**
     * Returns the number of times this book has been checked out.
     * @return The count of checkouts
     */
    public int getCount() {
        return count;
    }
    
    /**
     * Increments the checkout count for this book.
     */
    public void incrementCount() {
        increment();
    }
    
    private int count = 0;
}

 class User {
    private String userType;
    private String name;
    private String email;
    private String address;
    private String id;
    private Set<Book> borrowedBooks = new HashSet<>();
    
public User() {
    }
    public User(String userType, String name, String email, String address, String id) {
        this.userType = userType;
        this.name = name;
        this.email = email;
        this.address = address;
        this.id = id;
    }

    // Getters and Setters
    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Computational Methods
    public int getBorrowedBooksCount() { return borrowedBooks.size(); }
    public int getBorrowedBooksCountInRange(String startDate, String endDate) {
        List<Book> filteredBooks = new ArrayList<>();
        for (Book book : borrowedBooks) {
            if (isBookAvailableBetweenDates(startDate, endDate, book)) {
                filteredBooks.add(book);
            }
        }
        return filteredBooks.size();
    }
    public double getAveragePageCount() {
        if (borrowedBooks.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Book book : borrowedBooks) {
            sum += book.pages;
        }
        return (double) sum / borrowedBooks.size();
    }
    
    // Helper Method
    private boolean isBookAvailableBetweenDates(String startDate, String endDate, Book book) {
        return book.getCheckOutDate() != null && book.getCheckInDate() != null &&
               book.getCheckInDate() >= startDate && book.getCheckOutDate() <= endDate;
    }
    
    // Javadoc Comments
    /**
     * Returns the number of unique books this user has borrowed.
     * @return Number of borrowed books
     */
    public int getBorrowedBooksCount() {
        return borrowedBooks.size();
    }
    
    /**
     * Returns the number of unique books this user has borrowed within a specified date range.
     * @param startDate The start date of the period
     * @param endDate The end date of the period
     * @return Number of unique books borrowed within the date range
     */
    public int getBorrowedBooksCountInRange(String startDate, String endDate) {
        return getBorrowedBooksCountInRange(startDate, endDate);
    }
    
    /**
     * Returns the average page count of unique borrowed books.
     * @return Average page count
     */
    public double getAveragePageCount() {
        return getAveragePageCount();
    }
    
    // Methods for Adding and Removing Checkouts
    public void addCheckout(User user, Book book, String checkOutDate, String checkInDate) {
        if (user == null || book == null) {
            throw new IllegalArgumentException("User or Book cannot be null");
        }
        BorrowedBook borrowedBook = new BorrowedBook(user, book, checkOutDate, checkInDate);
        borrowedBooks.add(borrowedBook);
    }
    
    public void removeCheckout(BorrowedBook borrowedBook) {
        borrowedBooks.remove(borrowedBook);
        if (borrowedBook.book.getCount() == 1) {
            borrowedBook.book.incrementCount();
        }
    }
    
    public void removeAllCheckouts() {
        for (BorrowedBook borrowedBook : borrowedBooks) {
            borrowedBook.book.incrementCount();
        }
        borrowedBooks.clear();
    }
}

 class BorrowedBook {
    private Book book;
    private User user;
    private String checkOutDate;
    private String checkInDate;
    
public BorrowedBook() {
    }
    public BorrowedBook(Book book, User user, String checkOutDate, String checkInDate) {
        this.book = book;
        this.user = user;
        this.checkOutDate = checkOutDate;
        this.checkInDate = checkInDate;
    }

    // Getters and Setters
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }
    public String getCheckInDate() { return checkInDate; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }
    
    // Javadoc Comments
    /**
     * Returns the book details that have been borrowed.
     * @return Borrowed book details
     */
    public BorrowedBook getBook() {
        return book;
    }
    
    /**
     * Returns the user details associated with the borrowed book.
     * @return Borrowed user details
     */
    public BorrowedBook getUser() {
        return user;
    }
    
    // Methods for Adding and Removing Checkouts
    public void addCheckOut() {
        incrementCheckOut();
    }
    
    public void removeCheckIn() {
        decrementCheckIn();
    }
    
    private void incrementCheckOut() {
        book.getCount();
    }
    
    private void decrementCheckIn() {
        if (book.getCount() == 1) {
            book.incrementCount();
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\LS_sample1\src\FJC.java:1: 错误: 需要';'
package library management system;
               ^
1 个错误
=== END COMPILE LOG ===*/
