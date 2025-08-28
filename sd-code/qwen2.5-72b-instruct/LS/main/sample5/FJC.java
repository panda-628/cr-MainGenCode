import java.time.LocalDate;
import java.util.*;

/**
 * Represents a book in the library.
 */
class Book {
    private String title;
    private String barcode;
    private String ISBN;
    private int numberOfPages;

public Book() {
    }
    public Book(String title, String barcode, String ISBN, int numberOfPages) {
        this.title = title;
        this.barcode = barcode;
        this.ISBN = ISBN;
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

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}

/**
 * Represents a user in the library system.
 */
class User {
    private String name;
    private String email;
    private String address;
    private String ID;
    private Map<Book, List<LocalDate[]>> borrowedBooks; // Maps books to a list of [startDate, endDate] arrays

public User() {
        this.borrowedBooks = new HashMap<>();
    }
    public User(String name, String email, String address, String ID) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.ID = ID;
        this.borrowedBooks = new HashMap<>();
    }

    // Getters and setters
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

    /**
     * Adds a book to the user's borrowed list.
     * @param book The book being borrowed.
     * @param startDate The start date of the loan.
     * @param endDate The end date of the loan.
     */
    public void addBookOnLoan(Book book, LocalDate startDate, LocalDate endDate) {
        borrowedBooks.computeIfAbsent(book, k -> new ArrayList<>()).add(new LocalDate[]{startDate, endDate});
    }

    /**
     * Removes a book from the user's borrowed list.
     * @param book The book being returned.
     */
    public void removeBookOnLoan(Book book) {
        borrowedBooks.remove(book);
    }

    /**
     * Gets a set of unique books borrowed by the user within a specified period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return A set of unique books borrowed during the period.
     */
    public Set<Book> getUniqueBooksBorrowedInPeriod(LocalDate startDate, LocalDate endDate) {
        Set<Book> uniqueBooks = new HashSet<>();
        for (Map.Entry<Book, List<LocalDate[]>> entry : borrowedBooks.entrySet()) {
            for (LocalDate[] dates : entry.getValue()) {
                if (!dates[0].isAfter(endDate) && !dates[1].isBefore(startDate)) {
                    uniqueBooks.add(entry.getKey());
                }
            }
        }
        return uniqueBooks;
    }

    /**
     * Gets the total number of unique books borrowed by the user.
     * @return The total number of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowed() {
        return borrowedBooks.keySet().size();
    }

    /**
     * Calculates the average page count of unique books borrowed by the user.
     * @return The average page count of unique books borrowed.
     */
    public double getAveragePageCountOfUniqueBooksBorrowed() {
        if (borrowedBooks.isEmpty()) return 0.0;
        int totalPages = borrowedBooks.keySet().stream().mapToInt(Book::getNumberOfPages).sum();
        return (double) totalPages / borrowedBooks.size();
    }
}

/**
 * Represents the library system.
 */
class Library {
    private Map<String, Book> books; // Maps barcodes to books
    private Map<String, User> users; // Maps IDs to users

    public Library() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(Book book) {
        books.put(book.getBarcode(), book);
    }

    /**
     * Removes a book from the library.
     * @param barcode The barcode of the book to remove.
     */
    public void removeBook(String barcode) {
        books.remove(barcode);
    }

    /**
     * Adds a user to the library.
     * @param user The user to add.
     */
    public void addUser(User user) {
        users.put(user.getID(), user);
    }

    /**
     * Removes a user from the library.
     * @param ID The ID of the user to remove.
     */
    public void removeUser(String ID) {
        users.remove(ID);
    }

    /**
     * Counts the number of times a specific book has been checked out.
     * @param book The book to check.
     * @return The number of times the book has been checked out.
     */
    public int countCheckoutsForBook(Book book) {
        int count = 0;
        for (User user : users.values()) {
            if (user.borrowedBooks.containsKey(book)) {
                count += user.borrowedBooks.get(book).size();
            }
        }
        return count;
    }

    /**
     * Gets the number of unique books a user has borrowed during a specified period.
     * @param user The user to check.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The number of unique books borrowed during the period.
     */
    public int getUniqueBooksBorrowedByUserInPeriod(User user, LocalDate startDate, LocalDate endDate) {
        return user.getUniqueBooksBorrowedInPeriod(startDate, endDate).size();
    }

    /**
     * Gets the total number of unique books borrowed by a user.
     * @param user The user to check.
     * @return The total number of unique books borrowed.
     */
    public int getTotalUniqueBooksBorrowedByUser(User user) {
        return user.getTotalUniqueBooksBorrowed();
    }

    /**
     * Calculates the average page count of unique books borrowed by a user.
     * @param user The user to check.
     * @return The average page count of unique books borrowed.
     */
    public double getAveragePageCountOfUniqueBooksBorrowedByUser(User user) {
        return user.getAveragePageCountOfUniqueBooksBorrowed();
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:17:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\LS_sample5\src\FJC.java:212: 错误: borrowedBooks 在 User 中是 private 访问控制
            if (user.borrowedBooks.containsKey(book)) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\LS_sample5\src\FJC.java:213: 错误: borrowedBooks 在 User 中是 private 访问控制
                count += user.borrowedBooks.get(book).size();
                             ^
2 个错误
=== END COMPILE LOG ===*/
