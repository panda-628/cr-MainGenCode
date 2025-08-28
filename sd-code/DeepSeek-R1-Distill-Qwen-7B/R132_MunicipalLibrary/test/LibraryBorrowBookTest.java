
import org.junit.Test;
import static org.junit.Assert.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class LibraryBorrowBookTest {
    private static Date date(String yyyyMMdd) throws ParseException {
        return new SimpleDateFormat("yyyy-MM-dd").parse(yyyyMMdd);
    }

    private static Member findMember(Library lib, String first, String last) {
        for (Member m : lib.getMembers()) {
            if (first.equalsIgnoreCase(m.getFirstName())
                    && last.equalsIgnoreCase(m.getSurname())) {
                return m;
            }
        }
        return null; // Should not happen in tests
    }

    @Test
    public void tc1_borrowFirstBook() throws Exception {
        Library lib = new Library();

        // Add one book
        Book bookTT = new Book();
        bookTT.setTitle("Time Travel");
        bookTT.setAuthor("H. Wells");
        lib.addDocument(bookTT);

        // Add other non-book documents
        Dictionary dict = new Dictionary();
        dict.setTitle("Latin Lexicon");
        dict.setAuthor("Dr Lingua");
        lib.addDocument(dict);

        Comic c1 = new Comic();
        c1.setTitle("One Shot");
        c1.setAuthor("Cart Man");
        c1.setRecipientName("Teens");
        lib.addDocument(c1);

        Comic c2 = new Comic();
        c2.setTitle("Dual Worlds");
        c2.setAuthor("Art Gal");
        c2.setRecipientName("Adults");
        lib.addDocument(c2);

        // Register member
        assertTrue(lib.registerMember("Carl", "Nova"));
        Member m3 = findMember(lib, "Carl", "Nova");

        // Action & assertion
        boolean result = m3.borrowBook("Time Travel", date("2025-06-01"));
        assertTrue("M3’s first borrowing should succeed.", result);
    }

    @Test
    public void tc2_bookAlreadyLoanedOut() throws Exception {
        Library lib = new Library();

        // Add the same book
        Book book = new Book();
        book.setTitle("Time Travel");
        book.setAuthor("H. Wells");
        lib.addDocument(book);

        // First member borrows it
        lib.registerMember("Carl", "Nova");
        Member m3 = findMember(lib, "Carl", "Nova");
        assertTrue(m3.borrowBook("Time Travel", date("2025-06-01")));

        // Second member tries to borrow the same book
        lib.registerMember("Dana", "Quill");
        Member m4 = findMember(lib, "Dana", "Quill");
        boolean result = m4.borrowBook("Time Travel", date("2025-06-02"));

        assertFalse("The same book is already borrowed; second attempt should fail.", result);
    }

    @Test
    public void tc3_memberReachesBorrowLimit() throws Exception {
        Library lib = new Library();

        // Add books A/B/C and a fourth D
        String[] titles = { "Star Atlas A", "Star Atlas B", "Star Atlas C", "Star Atlas D" };
        for (String t : titles) {
            Book b = new Book();
            b.setTitle(t);
            b.setAuthor("Sky View");
            lib.addDocument(b);
        }

        // Register member and borrow three books
        lib.registerMember("Evan", "Ray");
        Member m5 = findMember(lib, "Evan", "Ray");
        Date borrowDay = date("2025-07-07");

        assertTrue(m5.borrowBook("Star Atlas A", borrowDay));
        assertTrue(m5.borrowBook("Star Atlas B", borrowDay));
        assertTrue(m5.borrowBook("Star Atlas C", borrowDay));

        // Attempt to borrow the 4th book
        boolean result = m5.borrowBook("Star Atlas D", date("2025-07-10"));
        assertFalse("Borrowing a fourth book should be rejected (limit is 3).", result);
    }

    @Test
    public void tc4_nonBookDocumentRejected() throws Exception {
        Library lib = new Library();

        // Add a journal
        Journal j = new Journal();
        j.setTitle("Science Weekly");
        j.setPublicationDate(date("2025-04-01"));
        lib.addDocument(j);

        // Add a book (borrowed earlier, not critical for this test)
        Book book = new Book();
        book.setTitle("BIO Basics");
        book.setAuthor("Bio Writer");
        lib.addDocument(book);

        lib.registerMember("Fiona", "Stone");
        Member m6 = findMember(lib, "Fiona", "Stone");

        // Borrow the book successfully (ensures member is in valid state)
        assertTrue(m6.borrowBook("BIO Basics", date("2025-01-25")));

        // Attempt to borrow the journal
        boolean result = m6.borrowBook("Science Weekly", date("2025-04-05"));
        assertFalse("Non-book documents cannot be borrowed; should return false.", result);
    }

    @Test
    public void tc5_secondBorrowAfterReturnAllowed() throws Exception {
        Library lib = new Library();

        // Add a book
        Book book = new Book();
        book.setTitle("Deep Sea");
        book.setAuthor("O. Current");
        lib.addDocument(book);

        lib.registerMember("Gina", "Wave");
        Member m7 = findMember(lib, "Gina", "Wave");

        // First borrowing
        assertTrue(m7.borrowBook("Deep Sea", date("2025-01-25")));

        // Return (not overdue)
        assertTrue(m7.returnBook("Deep Sea", date("2025-01-29")));

        // Borrow again
        boolean result = m7.borrowBook("Deep Sea", date("2025-05-15"));
        assertTrue("After returning, the same book can be borrowed again.", result);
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
 * Time: 0.041
 * 
 * OK (5 tests)
 * 
 * 
 */