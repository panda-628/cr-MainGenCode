
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class SingleUserBorrowingCalculationForAMemberTest {
    @org.junit.Test
    public void tc1_SingleUserBorrowingCalculationForAMember() {
        // SetUp: Create a MEMBER user and books
        User memberUser = new User("Alice", "alice@example.com", "123 Main St.", "U001", UserType.MEMBER);
        Book book1 = new Book();
        book1.setISBN("978-3-16-148410-0");
        Book book2 = new Book();
        book2.setISBN("978-1-4028-9467-7");

        // Record CheckOuts
        CheckOut checkOut1 = new CheckOut();
        checkOut1.setBook(book1);
        checkOut1.setStartDate(new Date(2023 - 1900, 0, 10));
        checkOut1.setEndDate(new Date(2023 - 1900, 0, 15));

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setBook(book2);
        checkOut2.setStartDate(new Date(2023 - 1900, 2, 5));
        checkOut2.setEndDate(new Date(2023 - 1900, 2, 10));

        CheckOut checkOut3 = new CheckOut();
        checkOut3.setBook(book1);
        checkOut3.setStartDate(new Date(2023 - 1900, 4, 20));
        checkOut3.setEndDate(new Date(2023 - 1900, 4, 25));

        memberUser.addCheckOut(checkOut1);
        memberUser.addCheckOut(checkOut2);
        memberUser.addCheckOut(checkOut3);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(memberUser);

        // Execute the method to count unique book borrowings
        int totalUniqueBooks = librarySystem.uniqueBooksBorrowedByUser(memberUser,
                new Date(2023 - 1900, 0, 1),
                new Date(2023 - 1900, 11, 31));

        // Assertions
        assertEquals("Total unique books borrowed should be 2", 2, totalUniqueBooks);
    }

    @org.junit.Test
    public void tc2_SingleUserBorrowingCalculationForAGuest() {
        // SetUp: Create a GUEST user and books
        User guestUser = new User("Bob", "bob@example.com", "456 Oak St.", "U002", UserType.GUEST);
        Book book3 = new Book();
        book3.setISBN("978-0-1234-5678-9");
        Book book4 = new Book();
        book4.setISBN("978-1-2345-6789-7");

        // Record CheckOuts
        CheckOut checkOut1 = new CheckOut();
        checkOut1.setBook(book3);
        checkOut1.setStartDate(new Date(2023 - 1900, 5, 10));
        checkOut1.setEndDate(new Date(2023 - 1900, 5, 15));

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setBook(book4);
        checkOut2.setStartDate(new Date(2023 - 1900, 5, 20));
        checkOut2.setEndDate(new Date(2023 - 1900, 5, 25));

        guestUser.addCheckOut(checkOut1);
        guestUser.addCheckOut(checkOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(guestUser);

        // Execute the method to count unique book borrowings
        int totalUniqueBooks = librarySystem.uniqueBooksBorrowedByUser(guestUser,
                new Date(2023 - 1900, 5, 1),
                new Date(2023 - 1900, 5, 30));

        // Assertions
        assertEquals("Total unique books borrowed should be 2", 2, totalUniqueBooks);
    }

    @org.junit.Test
    public void tc3_NoBorrowingActivityWithinDateRange() {
        // SetUp: Create a MEMBER user with no checkouts
        User memberUser = new User("Charlie", "charlie@example.com", "789 Pine St.", "U003", UserType.MEMBER);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(memberUser);

        // Execute the method to count unique book borrowings
        int totalUniqueBooks = librarySystem.uniqueBooksBorrowedByUser(memberUser,
                new Date(2023 - 1900, 6, 1),
                new Date(2023 - 1900, 6, 31));

        // Assertions
        assertEquals("Total unique books borrowed should be 0", 0, totalUniqueBooks);
    }

    @org.junit.Test
    public void tc4_OverlappingCheckoutPeriod() {
        // SetUp: Create a MEMBER user and a book with overlapping CheckOuts
        User memberUser = new User("Diana", "diana@example.com", "101 Maple St.", "U004", UserType.MEMBER);
        Book book5 = new Book();
        book5.setISBN("978-3-16-148410-1");

        // Record CheckOuts with overlapping periods
        CheckOut checkOut1 = new CheckOut();
        checkOut1.setBook(book5);
        checkOut1.setStartDate(new Date(2023 - 1900, 7, 1));
        checkOut1.setEndDate(new Date(2023 - 1900, 7, 10));

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setBook(book5);
        checkOut2.setStartDate(new Date(2023 - 1900, 7, 5));
        checkOut2.setEndDate(new Date(2023 - 1900, 7, 15));

        memberUser.addCheckOut(checkOut1);
        memberUser.addCheckOut(checkOut2);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(memberUser);

        // Execute the method to count unique book borrowings
        int totalUniqueBooks = librarySystem.uniqueBooksBorrowedByUser(memberUser,
                new Date(2023 - 1900, 7, 1),
                new Date(2023 - 1900, 7, 31));

        // Assertions
        assertEquals("Total unique books borrowed should be 1", 1, totalUniqueBooks);
    }

    @org.junit.Test
    public void tc5_MultipleUsersWithDifferentBorrowingActivities() {
        // SetUp: Creating multiple users with different books
        User memberUser = new User("Eve", "eve@example.com", "202 Birch St.", "U005", UserType.MEMBER);
        User guestUser = new User("Frank", "frank@example.com", "303 Cedar St.", "U006", UserType.GUEST);

        Book book6 = new Book();
        book6.setISBN("978-0-321-56789-1");
        Book book7 = new Book();
        book7.setISBN("978-0-12-345678-9");

        // Record CheckOuts
        CheckOut checkOut1 = new CheckOut();
        checkOut1.setBook(book6);
        checkOut1.setStartDate(new Date(2023 - 1900, 8, 1));
        checkOut1.setEndDate(new Date(2023 - 1900, 8, 10));

        CheckOut checkOut2 = new CheckOut();
        checkOut2.setBook(book7);
        checkOut2.setStartDate(new Date(2023 - 1900, 8, 15));
        checkOut2.setEndDate(new Date(2023 - 1900, 8, 20));

        CheckOut checkOut3 = new CheckOut();
        checkOut3.setBook(book6);
        checkOut3.setStartDate(new Date(2023 - 1900, 8, 5));
        checkOut3.setEndDate(new Date(2023 - 1900, 8, 15));

        memberUser.addCheckOut(checkOut1);
        memberUser.addCheckOut(checkOut2);
        guestUser.addCheckOut(checkOut3);

        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.addUser(memberUser);
        librarySystem.addUser(guestUser);

        // Execute the method to count unique book borrowings
        int totalUniqueBooks = librarySystem.uniqueBooksBorrowedByUser(memberUser,
                new Date(2023 - 1900, 8, 1),
                new Date(2023 - 1900, 8, 30));

        // Assertions
        assertEquals("Total unique books borrowed by U005 should be 2", 2, totalUniqueBooks);
    }
}
