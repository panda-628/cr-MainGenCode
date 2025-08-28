
import static org.junit.Assert.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
public class CountingCheckoutsTest {

    @org.junit.Test
    public void tc1_CountingCheckoutsForBookWithMultipleCheckouts() {
        // Test logic (implement test case 1 set up)
        Book book = new Book();
        book.setTitle("Java Programming");
        book.setBarcode("123456");
        book.setISBN("978-3-16-148410-0");
        book.setNumberOfPages(500);

        User user = new User("Alice", "alice@example.com", "123 Main St", "1", UserType.MEMBER);

        CheckOut checkOut1 = new CheckOut();
        checkOut1.setStartDate(parseDate("2023-01-01"));
        checkOut1.setEndDate(parseDate("2023-01-15"));
        checkOut1.setBook(book);
        user.addCheckOut(checkOut1);

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setStartDate(parseDate("2023-02-01"));
        checkOut2.setEndDate(parseDate("2023-02-15"));
        checkOut2.setBook(book);
        user.addCheckOut(checkOut2);

        CheckOut checkOut3 = new CheckOut();
        checkOut3.setStartDate(parseDate("2023-03-01"));
        checkOut3.setEndDate(parseDate("2023-03-15"));
        checkOut3.setBook(book);
        user.addCheckOut(checkOut3);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        int totalCheckouts = librarySystem.countBookCheckOuts(book);
        assertEquals("Total checkouts count for 'Java Programming' should be 3", 3, totalCheckouts);
    }

    @org.junit.Test
    public void tc2_CountingCheckoutsForBookWithNoCheckouts() {
        // Test logic (implement test case 2 set up)
        Book book = new Book();
        book.setTitle("Python Basics");
        book.setBarcode("654321");
        book.setISBN("978-1-23-456789-0");
        book.setNumberOfPages(400);

        LibrarySystem librarySystem = new LibrarySystem();

        int totalCheckouts = librarySystem.countBookCheckOuts(book);
        assertEquals("Total checkouts count for 'Python Basics' should be 0", 0, totalCheckouts);
    }

    @org.junit.Test
    public void tc3_CountingCheckoutsForBookWithOneCheckout() {
        // Test logic (implement test case 3 set up)
        Book book = new Book();
        book.setTitle("Algorithms");
        book.setBarcode("789012");
        book.setISBN("978-0-12-345678-9");
        book.setNumberOfPages(700);

        User user = new User("Bob", "bob@example.com", "456 Elm St", "2", UserType.MEMBER);

        CheckOut checkOut = new CheckOut();
        checkOut.setStartDate(parseDate("2023-04-01"));
        checkOut.setEndDate(parseDate("2023-04-15"));
        checkOut.setBook(book);
        user.addCheckOut(checkOut);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        int totalCheckouts = librarySystem.countBookCheckOuts(book);
        assertEquals("Total checkouts count for 'Algorithms' should be 1", 1, totalCheckouts);
    }

    @org.junit.Test
    public void tc4_CountingCheckoutsForBookWithMixOfMembersAndGuests() {
        // Test logic (implement test case 4 set up)
        Book book = new Book();
        book.setTitle("Data Structures");
        book.setBarcode("101112");
        book.setISBN("978-9-87-654321-0");
        book.setNumberOfPages(600);

        User memberUser = new User("Chris", "chris@example.com", "789 Pine St", "3", UserType.MEMBER);
        User guestUser = new User("Diana", "diana@example.com", "321 Oak St", "4", UserType.GUEST);

        CheckOut memberCheckOut1 = new CheckOut();
        memberCheckOut1.setStartDate(parseDate("2023-05-01"));
        memberCheckOut1.setEndDate(parseDate("2023-05-15"));
        memberCheckOut1.setBook(book);
        memberUser.addCheckOut(memberCheckOut1);

        CheckOut guestCheckOut = new CheckOut();
        guestCheckOut.setStartDate(parseDate("2023-06-01"));
        guestCheckOut.setEndDate(parseDate("2023-06-15"));
        guestCheckOut.setBook(book);
        guestUser.addCheckOut(guestCheckOut);

        CheckOut memberCheckOut2 = new CheckOut();
        memberCheckOut2.setStartDate(parseDate("2023-07-01"));
        memberCheckOut2.setEndDate(parseDate("2023-07-15"));
        memberCheckOut2.setBook(book);
        memberUser.addCheckOut(memberCheckOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(memberUser);
        librarySystem.addUser(guestUser);

        int totalCheckouts = librarySystem.countBookCheckOuts(book);
        assertEquals("Total checkouts count for 'Data Structures' should be 3", 3, totalCheckouts);
    }

    @org.junit.Test
    public void tc5_CountingCheckoutsForBookWithSameUser() {
        // Test logic (implement test case 5 set up)
        Book book = new Book();
        book.setTitle("Web Development");
        book.setBarcode("131415");
        book.setISBN("978-2-36-547891-0");
        book.setNumberOfPages(450);

        User user = new User("Evan", "evan@example.com", "851 Maple St", "5", UserType.MEMBER);

        CheckOut checkOut1 = new CheckOut();
        checkOut1.setStartDate(parseDate("2023-08-01"));
        checkOut1.setEndDate(parseDate("2023-08-15"));
        checkOut1.setBook(book);
        user.addCheckOut(checkOut1);

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setStartDate(parseDate("2023-08-16"));
        checkOut2.setEndDate(parseDate("2023-08-30"));
        checkOut2.setBook(book);
        user.addCheckOut(checkOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(user);

        int totalCheckouts = librarySystem.countBookCheckOuts(book);
        assertEquals("Total checkouts count for 'Web Development' should be 2", 2, totalCheckouts);
    }

    private Date parseDate(String dateStr) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            return formatter.parse(dateStr);
        } catch (Exception e) {
            return null;
        }
    }
}
