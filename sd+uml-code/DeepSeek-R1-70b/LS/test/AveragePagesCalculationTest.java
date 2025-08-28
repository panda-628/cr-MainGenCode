
import static org.junit.Assert.*;
import java.util.Date;
import java.util.Calendar;
public class AveragePagesCalculationTest {
    // No @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_AveragePagesCalculationForSingleBookBorrowed() {
        // Test logic (implement test case 1 set up)
        User user = new User("Alice", "alice@example.com", "123 Main St.", "U001", UserType.MEMBER);
        Book book = new Book();
        book.setTitle("Java Programming");
        book.setISBN("123456789");
        book.setBarcode("B001");
        book.setNumberOfPages(300);

        CheckOut checkOut = new CheckOut();
        Calendar calendar = Calendar.getInstance();
        calendar.set(2023, Calendar.OCTOBER, 1);
        checkOut.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.OCTOBER, 15);
        checkOut.setEndDate(calendar.getTime());
        checkOut.setBook(book);

        user.addCheckOut(checkOut);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        double averagePages = librarySystem.averageNumberOfPagesUniqueBooksByUser(user);
        assertEquals("Average pages calculation for single book is incorrect", 300.0, averagePages, 0.01);
    }

    @org.junit.Test
    public void tc2_AveragePagesCalculationForMultipleBooksBorrowed() {
        // Test logic (implement test case 2 set up)
        User user = new User("Bob", "bob@example.com", "456 Elm St.", "U002", UserType.MEMBER);

        Book book1 = new Book();
        book1.setTitle("Data Structures");
        book1.setISBN("987654321");
        book1.setBarcode("B002");
        book1.setNumberOfPages(500);

        Book book2 = new Book();
        book2.setTitle("Algorithms");
        book2.setISBN("123123123");
        book2.setBarcode("B003");
        book2.setNumberOfPages(600);

        CheckOut checkOut1 = new CheckOut();
        Calendar calendar = Calendar.getInstance();
        calendar.set(2023, Calendar.SEPTEMBER, 20);
        checkOut1.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.SEPTEMBER, 25);
        checkOut1.setEndDate(calendar.getTime());
        checkOut1.setBook(book1);

        CheckOut checkOut2 = new CheckOut();
        calendar.set(2023, Calendar.SEPTEMBER, 30);
        checkOut2.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.OCTOBER, 5);
        checkOut2.setEndDate(calendar.getTime());
        checkOut2.setBook(book2);

        user.addCheckOut(checkOut1);
        user.addCheckOut(checkOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        double averagePages = librarySystem.averageNumberOfPagesUniqueBooksByUser(user);
        assertEquals("Average pages calculation for multiple books is incorrect", 550.0, averagePages, 0.01);
    }

    @org.junit.Test
    public void tc3_AveragePagesCalculationForUserWithNoBooksBorrowed() {
        // Test logic (implement test case 3 set up)
        User user = new User("Charlie", "charlie@example.com", "789 Oak St.", "U003", UserType.MEMBER);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        double averagePages = librarySystem.averageNumberOfPagesUniqueBooksByUser(user);
        assertEquals("Average pages calculation for user with no borrowed books is incorrect", 0.0, averagePages, 0.01);
    }

    @org.junit.Test
    public void tc4_AveragePagesCalculationForBooksWithDifferentPageCounts() {
        // Test logic (implement test case 4 set up)
        User user = new User("Daisy", "daisy@example.com", "101 Maple St.", "U004", UserType.MEMBER);

        Book book1 = new Book();
        book1.setTitle("Web Development");
        book1.setISBN("321321321");
        book1.setBarcode("B004");
        book1.setNumberOfPages(250);

        Book book2 = new Book();
        book2.setTitle("Machine Learning");
        book2.setISBN("456456456");
        book2.setBarcode("B005");
        book2.setNumberOfPages(350);

        Book book3 = new Book();
        book3.setTitle("Database Systems");
        book3.setISBN("654654654");
        book3.setBarcode("B006");
        book3.setNumberOfPages(450);

        CheckOut checkOut1 = new CheckOut();
        Calendar calendar = Calendar.getInstance();
        calendar.set(2023, Calendar.SEPTEMBER, 15);
        checkOut1.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.SEPTEMBER, 22);
        checkOut1.setEndDate(calendar.getTime());
        checkOut1.setBook(book1);

        CheckOut checkOut2 = new CheckOut();
        calendar.set(2023, Calendar.SEPTEMBER, 25);
        checkOut2.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.OCTOBER, 2);
        checkOut2.setEndDate(calendar.getTime());
        checkOut2.setBook(book2);

        CheckOut checkOut3 = new CheckOut();
        calendar.set(2023, Calendar.OCTOBER, 3);
        checkOut3.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.OCTOBER, 10);
        checkOut3.setEndDate(calendar.getTime());
        checkOut3.setBook(book3);

        user.addCheckOut(checkOut1);
        user.addCheckOut(checkOut2);
        user.addCheckOut(checkOut3);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        double averagePages = librarySystem.averageNumberOfPagesUniqueBooksByUser(user);
        assertEquals("Average pages calculation for books with different page counts is incorrect", 350.0, averagePages,
                0.01);
    }

    @org.junit.Test
    public void tc5_AveragePagesCalculationForGuestUser() {
        // Test logic (implement test case 5 set up)
        User user = new User("Eve", "eve@example.com", "202 Birch St.", "U005", UserType.GUEST);

        Book book1 = new Book();
        book1.setTitle("Networking");
        book1.setISBN("111111111");
        book1.setBarcode("B007");
        book1.setNumberOfPages(400);

        Book book2 = new Book();
        book2.setTitle("Cybersecurity");
        book2.setISBN("222222222");
        book2.setBarcode("B008");
        book2.setNumberOfPages(350);

        CheckOut checkOut1 = new CheckOut();
        Calendar calendar = Calendar.getInstance();
        calendar.set(2023, Calendar.AUGUST, 20);
        checkOut1.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.AUGUST, 30);
        checkOut1.setEndDate(calendar.getTime());
        checkOut1.setBook(book1);

        CheckOut checkOut2 = new CheckOut();
        calendar.set(2023, Calendar.SEPTEMBER, 1);
        checkOut2.setStartDate(calendar.getTime());
        calendar.set(2023, Calendar.SEPTEMBER, 10);
        checkOut2.setEndDate(calendar.getTime());
        checkOut2.setBook(book2);

        user.addCheckOut(checkOut1);
        user.addCheckOut(checkOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        double averagePages = librarySystem.averageNumberOfPagesUniqueBooksByUser(user);
        assertEquals("Average pages calculation for guest user is incorrect", 375.0, averagePages, 0.01);
    }
}
