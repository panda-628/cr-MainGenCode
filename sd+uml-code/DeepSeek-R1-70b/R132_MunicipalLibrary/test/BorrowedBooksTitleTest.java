
import static org.junit.Assert.*;
import org.junit.Test;

import java.util.*;
public class BorrowedBooksTitleTest {

    // Test Case 1: Member with three loans

    @Test
    public void tc1_MemberWithThreeLoans() {
        Library library = new Library();

        // Adding books to the library
        Book marsDiary = new Book();
        marsDiary.setTitle("Mars Diary");
        marsDiary.setAuthor("A. Astro");
        library.addDocument(marsDiary);

        Book venusRoses = new Book();
        venusRoses.setTitle("Venus Roses");
        venusRoses.setAuthor("B. Botany");
        library.addDocument(venusRoses);

        Book earthChronicle = new Book();
        earthChronicle.setTitle("Earth Chronicle");
        earthChronicle.setAuthor("C. Core");
        library.addDocument(earthChronicle);

        // Register member M12
        library.registerMember("Quinn", "Orbit");
        Member memberM12 = library.getMembers().stream().filter(m -> m.getFirstName().equals("Quinn")).findFirst()
                .orElse(null);

        assertNotNull("Member M12 should be registered", memberM12);

        // Creating borrow records for M12
        Calendar cal = Calendar.getInstance();
        cal.set(2025, Calendar.MARCH, 1);
        memberM12.getBorrowRecords().add(new BorrowRecord(cal.getTime(), marsDiary));
        memberM12.getBorrowRecords().add(new BorrowRecord(cal.getTime(), venusRoses));
        memberM12.getBorrowRecords().add(new BorrowRecord(cal.getTime(), earthChronicle));

        List<String> borrowedTitles = memberM12.listBorrowedBookTitles();
        assertEquals("Mismatch in number of borrowed books", 3, borrowedTitles.size());
        assertTrue("Mars Diary is missing", borrowedTitles.contains("Mars Diary"));
        assertTrue("Venus Roses is missing", borrowedTitles.contains("Venus Roses"));
        assertTrue("Earth Chronicle is missing", borrowedTitles.contains("Earth Chronicle"));
    }

    // Test Case 2: Member with no loans

    @Test
    public void tc2_MemberWithNoLoans() {
        Library library = new Library();

        // Register member M13
        library.registerMember("Rita", "Null");
        Member memberM13 = library.getMembers().stream().filter(m -> m.getFirstName().equals("Rita")).findFirst()
                .orElse(null);

        assertNotNull("Member M13 should be registered", memberM13);

        // Check borrow records
        List<String> borrowedTitles = memberM13.listBorrowedBookTitles();
        assertTrue("Expected borrowed titles list to be empty", borrowedTitles.isEmpty());
    }

    // Test Case 3: One returned, one active

    @Test
    public void tc3_OneReturnedOneActive() {
        Library library = new Library();

        // Adding books to the library
        Book cityLights = new Book();
        cityLights.setTitle("City Lights");
        cityLights.setAuthor("D. Urban");
        library.addDocument(cityLights);

        Book moonOrbit = new Book();
        moonOrbit.setTitle("Moon Orbit");
        moonOrbit.setAuthor("E. Lunar");
        library.addDocument(moonOrbit);

        // Register member M14
        library.registerMember("Sam", "Toggle");
        Member memberM14 = library.getMembers().stream().filter(m -> m.getFirstName().equals("Sam")).findFirst()
                .orElse(null);

        assertNotNull("Member M14 should be registered", memberM14);

        // Create and return BorrowRecord BR-X
        Calendar cal = Calendar.getInstance();
        cal.set(2025, Calendar.FEBRUARY, 1);
        BorrowRecord brx = new BorrowRecord(cal.getTime(), cityLights);
        memberM14.getBorrowRecords().add(brx);

        // Return the book on 2025-02-05
        cal.set(2025, Calendar.FEBRUARY, 5);
        memberM14.returnBook(cityLights.getTitle(), cal.getTime());

        // Create BorrowRecord BR-Y
        cal.set(2025, Calendar.FEBRUARY, 28);
        BorrowRecord bry = new BorrowRecord(cal.getTime(), moonOrbit);
        memberM14.getBorrowRecords().add(bry);

        List<String> borrowedTitles = memberM14.listBorrowedBookTitles();
        assertEquals("Mismatch in number of borrowed books", 1, borrowedTitles.size());
        assertTrue("Moon Orbit is missing", borrowedTitles.contains("Moon Orbit"));
    }

    // Test Case 4: Member at limit

    @Test
    public void tc4_MemberAtLimit() {
        Library library = new Library();

        // Adding books to the library
        Book alphaZone = new Book();
        alphaZone.setTitle("Alpha Zone");
        alphaZone.setAuthor("F. Frontier");
        library.addDocument(alphaZone);

        Book betaDrift = new Book();
        betaDrift.setTitle("Beta Drift");
        betaDrift.setAuthor("G. Galaxy");
        library.addDocument(betaDrift);

        Book gammaRay = new Book();
        gammaRay.setTitle("Gamma Ray");
        gammaRay.setAuthor("H. Horizon");
        library.addDocument(gammaRay);

        // Register member M15
        library.registerMember("Tara", "Limit");
        Member memberM15 = library.getMembers().stream().filter(m -> m.getFirstName().equals("Tara")).findFirst()
                .orElse(null);

        assertNotNull("Member M15 should be registered", memberM15);

        // Creating borrow records for M15
        Calendar cal = Calendar.getInstance();
        cal.set(2025, Calendar.APRIL, 10);
        memberM15.getBorrowRecords().add(new BorrowRecord(cal.getTime(), alphaZone));

        cal.set(2025, Calendar.APRIL, 11);
        memberM15.getBorrowRecords().add(new BorrowRecord(cal.getTime(), betaDrift));

        cal.set(2025, Calendar.APRIL, 12);
        memberM15.getBorrowRecords().add(new BorrowRecord(cal.getTime(), gammaRay));

        List<String> borrowedTitles = memberM15.listBorrowedBookTitles();
        assertEquals("Mismatch in number of borrowed books", 3, borrowedTitles.size());
        assertTrue("Alpha Zone is missing", borrowedTitles.contains("Alpha Zone"));
        assertTrue("Beta Drift is missing", borrowedTitles.contains("Beta Drift"));
        assertTrue("Gamma Ray is missing", borrowedTitles.contains("Gamma Ray"));
    }

    // Test Case 5: Brand-new member

    @Test
    public void tc5_BrandNewMember() {
        Library library = new Library();

        // Register member M16
        library.registerMember("Uma", "Fresh");
        Member memberM16 = library.getMembers().stream().filter(m -> m.getFirstName().equals("Uma")).findFirst()
                .orElse(null);

        assertNotNull("Member M16 should be registered", memberM16);

        // Check borrow records
        List<String> borrowedTitles = memberM16.listBorrowedBookTitles();
        assertTrue("Expected borrowed titles list to be empty", borrowedTitles.isEmpty());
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
 * Time: 0.04
 * 
 * OK (5 tests)
 * 
 * 
 */