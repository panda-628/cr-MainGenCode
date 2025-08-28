import static org.junit.Assert.*;
import java.util.Date;
import java.text.SimpleDateFormat;
public class LibrarySystemUniqueBooksTest {

    private LibrarySystem librarySystem;
    private User member1, member2, member3, member4, guest1, guest2;
    private Book book1, book2, book3, book4;

    @org.junit.Before
    public void setUp() {
        librarySystem = new LibrarySystem();

        book1 = createBook("Book 1", "B001", "ISBN001", 100);
        book2 = createBook("Book 2", "B002", "ISBN002", 150);
        book3 = createBook("Book 3", "B003", "ISBN003", 200);
        book4 = createBook("Book 4", "B004", "ISBN004", 250);
    }

    @org.junit.Test
    public void testMemberUserUniqueBooks() {

        member1 = new User("Alice", "alice@example.com", "123 Main St", "M001", UserType.MEMBER);
        member2 = new User("Bob", "bob@example.com", "456 Elm St", "M002", UserType.MEMBER);

        createCheckOut(member1, book1, "2023-01-01", "2023-01-15");
        createCheckOut(member1, book2, "2023-02-01", "2023-02-10");
        createCheckOut(member1, book3, "2023-03-15", "2023-03-30");

        createCheckOut(member2, book1, "2023-04-01", "2023-04-12");
        createCheckOut(member2, book1, "2023-04-15", "2023-04-20");

        librarySystem.addUser(member1);
        librarySystem.addUser(member2);

        assertEquals("M001 should borrow 3 unique books", 3, librarySystem.totalUniqueBooksCheckedOutByUser(member1));
        assertEquals("M002 should borrow 1 unique books", 1, librarySystem.totalUniqueBooksCheckedOutByUser(member2));
    }

    @org.junit.Test
    public void testGuestUserUniqueBooks() {

        guest1 = new User("Charlie", "charlie@example.com", "789 Pine St", "G001", UserType.GUEST);

        createCheckOut(guest1, book1, "2023-05-01", "2023-05-10");

        librarySystem.addUser(guest1);

        assertEquals("G001 should borrow 1 unique book", 1, librarySystem.totalUniqueBooksCheckedOutByUser(guest1));
    }

    @org.junit.Test
    public void testUserWithNoCheckouts() {

        member3 = new User("Eve", "eve@example.com", "654 Maple St", "M003", UserType.MEMBER);
        librarySystem.addUser(member3);

        assertEquals("M003 has no check out", 0, librarySystem.totalUniqueBooksCheckedOutByUser(member3));
    }

    @org.junit.Test
    public void testMemberWithMultipleUniqueBooks() {

        member4 = new User("George", "george@example.com", "135 Cedar St", "M004", UserType.MEMBER);

        createCheckOut(member4, book1, "2023-06-01", "2023-07-01");
        createCheckOut(member4, book2, "2023-06-01", "2023-07-01");
        createCheckOut(member4, book3, "2023-06-01", "2023-07-01");
        createCheckOut(member4, book4, "2023-06-01", "2023-07-01");

        librarySystem.addUser(member4);

        assertEquals("M004 borrowed 4 unique books ", 4, librarySystem.totalUniqueBooksCheckedOutByUser(member4));
    }

    @org.junit.Test
    public void testMixedUserCheckoutsWithDuplicates() {
        guest2 = new User("Hannah", "hannah@example.com", "246 Spruce St", "G002", UserType.GUEST);

        createCheckOut(guest2, book1, "2023-07-15", "2023-08-01");
        createCheckOut(guest2, book1, "2023-08-15", "2023-09-01");

        createCheckOut(guest2, book4, "2024-06-01", "2024-07-01");
        createCheckOut(guest2, book4, "2024-07-02", "2024-07-11");
        createCheckOut(guest2, book4, "2024-08-01", "2024-09-01");

        librarySystem.addUser(guest2);

        assertEquals("G002 borrowed 2 unique books", 2, librarySystem.totalUniqueBooksCheckedOutByUser(guest2));
    }

    private Book createBook(String title, String barcode, String isbn, int pages) {
        Book book = new Book();
        book.setTitle(title);
        book.setBarcode(barcode);
        book.setISBN(isbn);
        book.setNumberOfPages(pages);
        return book;
    }

    private void createCheckOut(User user, Book book, String startDate, String endDate) {
        CheckOut checkOut = new CheckOut();
        checkOut.setStartDate(parseDate(startDate));
        checkOut.setEndDate(parseDate(endDate));
        checkOut.setBook(book);
        user.addCheckOut(checkOut);
    }

    private Date parseDate(String dateString) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(dateString);
        } catch (Exception e) {
            return null;
        }
    }
}