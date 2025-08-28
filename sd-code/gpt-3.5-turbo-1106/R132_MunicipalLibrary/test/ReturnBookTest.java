import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.SimpleDateFormat;

// Other required imports
public class ReturnBookTest {

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    // Do not generate @Before public void setUp() {...}

    @Test
    public void tc1_ReturnOwnedBook() throws Exception {
        Library library = new Library();
        Book oceanCurrents = new Book();
        oceanCurrents.setTitle("Ocean Currents");
        oceanCurrents.setAuthor("Dr Blue");
        library.addDocument(oceanCurrents);

        Member mikeStream = new Member("Mike", "Stream");
        BorrowRecord borrowRecord = new BorrowRecord(sdf.parse("2025-06-25"), oceanCurrents);
        mikeStream.getBorrowRecords().add(borrowRecord);

        Date today = sdf.parse("2025-07-01");
        boolean returnResult = mikeStream.returnBook("Ocean Currents", today);

        // Assertions
        assertTrue("Expected the borrowed book to be returned successfully", returnResult);
        assertEquals("Expected no borrow records after return", 0, mikeStream.getBorrowRecords().size());
    }

    @Test
    public void tc2_ReturnNonBorrowedTitle() throws Exception {
        Library library = new Library();
        Book mountainPeaks = new Book();
        mountainPeaks.setTitle("Mountain Peaks");
        mountainPeaks.setAuthor("Alp Climb");
        library.addDocument(mountainPeaks);

        Member mikeStream = new Member("Mike", "Stream");

        Date today = sdf.parse("2025-07-10");
        boolean returnResult = mikeStream.returnBook("Mountain Peaks", today);

        // Assertions
        assertFalse("Expected the non-borrowed book return operation to fail", returnResult);
    }

    @Test
    public void tc3_ReturnAfterDueDatePassed() throws Exception {
        Library library = new Library();
        Book desertStorm = new Book();
        desertStorm.setTitle("Desert Storm");
        desertStorm.setAuthor("Dune Wind");
        library.addDocument(desertStorm);

        Member noraSand = new Member("Nora", "Sand");
        BorrowRecord borrowRecord = new BorrowRecord(sdf.parse("2025-07-25"), desertStorm);
        noraSand.getBorrowRecords().add(borrowRecord);

        Date today = sdf.parse("2025-08-05");
        boolean returnResult = noraSand.returnBook("Desert Storm", today);

        // Assertions
        assertFalse("Expected the borrowed book not to be returned due to overdue status", returnResult);
        assertEquals("Expected to retain borrow record for overdue book", 1, noraSand.getBorrowRecords().size());
    }

    @Test
    public void tc4_ReturnWhenNoActiveLoans() throws Exception {
        Library library = new Library();
        Book hiddenGarden = new Book();
        hiddenGarden.setTitle("Hidden Garden");
        hiddenGarden.setAuthor("Leaf Light");
        library.addDocument(hiddenGarden);

        Member owenPlot = new Member("Owen", "Plot");

        Date today = sdf.parse("2025-07-10");
        boolean returnResult = owenPlot.returnBook("Hidden Garden", today);

        // Assertions
        assertFalse("Expected return operation to fail as there are no active loans", returnResult);
    }

    @Test
    public void tc5_ReturnLastRemainingBook() throws Exception {
        // Test logic for Test Case 5
        Library library = new Library();
        Book polarNight = new Book();
        polarNight.setTitle("Polar Night");
        polarNight.setAuthor("Arctic Star");
        library.addDocument(polarNight);

        Member paulaFrost = new Member("Paula", "Frost");
        BorrowRecord borrowRecord = new BorrowRecord(sdf.parse("2025-08-10"), polarNight);
        paulaFrost.getBorrowRecords().add(borrowRecord);

        Date today = sdf.parse("2025-08-11");
        boolean returnResult = paulaFrost.returnBook("Polar Night", today);

        // Assertions
        assertTrue("Expected the last remaining book to be returned successfully", returnResult);
        assertEquals("Expected no borrow records after return", 0, paulaFrost.getBorrowRecords().size());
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
 * Time: 0.035
 * 
 * OK (5 tests)
 * 
 * 
 */