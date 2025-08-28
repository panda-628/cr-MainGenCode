
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class LibraryExtendDueDateTest {

    @Test
    public void tc1_EligibleForExtension() {
        Library library = new Library();
        Member member = new Member("Hugh", "Bright");
        library.registerMember(member.getFirstName(), member.getSurname());

        Book book = new Book();
        book.setTitle("Solar Physics");
        book.setAuthor("Dr Ray");
        library.addDocument(book);

        BorrowRecord borrowRecord = new BorrowRecord(new GregorianCalendar(2025, Calendar.JANUARY, 1).getTime(), book);
        member.setBorrowRecords(Arrays.asList(borrowRecord));

        Date extendedDate = member.extendReturnDueDate("Solar Physics",
                new GregorianCalendar(2025, Calendar.JANUARY, 5).getTime());
        assertEquals("Expected date mismatch", new GregorianCalendar(2025, Calendar.JANUARY, 15).getTime(),
                extendedDate);
    }

    @Test
    public void tc2_TodayEqualsDueDate() {
        Library library = new Library();
        Member member = new Member("Ian", "Saga");
        library.registerMember(member.getFirstName(), member.getSurname());

        Book book = new Book();
        book.setTitle("Ancient Myths");
        book.setAuthor("Hist Lore");
        library.addDocument(book);

        BorrowRecord borrowRecord = new BorrowRecord(new GregorianCalendar(2025, Calendar.FEBRUARY, 3).getTime(), book);
        member.setBorrowRecords(Arrays.asList(borrowRecord));

        Date extendedDate = member.extendReturnDueDate("Ancient Myths",
                new GregorianCalendar(2025, Calendar.FEBRUARY, 10).getTime());
        assertEquals("Expected date mismatch", new GregorianCalendar(2025, Calendar.FEBRUARY, 10).getTime(),
                extendedDate);
    }

    @Test
    public void tc3_TodayBeforeBorrowingDate() {
        Library library = new Library();
        Member member = new Member("Jill", "Matrix");
        library.registerMember(member.getFirstName(), member.getSurname());

        Book book = new Book();
        book.setTitle("Linear Algebra");
        book.setAuthor("Prof Calc");
        library.addDocument(book);

        BorrowRecord borrowRecord = new BorrowRecord(new GregorianCalendar(2025, Calendar.MARCH, 5).getTime(), book);
        member.setBorrowRecords(Arrays.asList(borrowRecord));

        Date extendedDate = member.extendReturnDueDate("Linear Algebra",
                new GregorianCalendar(2025, Calendar.MARCH, 3).getTime());
        assertEquals("Expected date mismatch", new GregorianCalendar(2025, Calendar.MARCH, 12).getTime(), extendedDate);
    }

    @Test
    public void tc4_MultipleBorrowingByMember() {
        Library library = new Library();
        Member member = new Member("Karl", "Paint");
        library.registerMember(member.getFirstName(), member.getSurname());

        Book book = new Book();
        book.setTitle("Modern Art");
        book.setAuthor("Lores");
        library.addDocument(book);

        BorrowRecord borrowRecord = new BorrowRecord(new GregorianCalendar(2025, Calendar.APRIL, 1).getTime(), book);
        member.setBorrowRecords(Arrays.asList(borrowRecord));

        Date extendedDate = member.extendReturnDueDate("Modern Art",
                new GregorianCalendar(2025, Calendar.APRIL, 5).getTime());
        assertEquals("Expected date mismatch", new GregorianCalendar(2025, Calendar.APRIL, 15).getTime(), extendedDate);
    }

    @Test
    public void tc5_SecondExtensionAttempt() {
        Library library = new Library();
        Member member = new Member("Lara", "Wave");
        library.registerMember(member.getFirstName(), member.getSurname());

        Book book = new Book();
        book.setTitle("Quantum Fields");
        book.setAuthor("Phys Mind");
        library.addDocument(book);

        BorrowRecord borrowRecord = new BorrowRecord(new GregorianCalendar(2025, Calendar.MAY, 1).getTime(), book);
        borrowRecord.setReturnDue(new GregorianCalendar(2025, Calendar.MAY, 22).getTime()); // already extended once
        member.setBorrowRecords(Arrays.asList(borrowRecord));

        Date extendedDate = member.extendReturnDueDate("Quantum Fields",
                new GregorianCalendar(2025, Calendar.MAY, 18).getTime());
        assertEquals("Expected date mismatch", new GregorianCalendar(2025, Calendar.MAY, 29).getTime(), extendedDate);
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.027
 * 
 * OK (5 tests)
 * 
 * 
 */