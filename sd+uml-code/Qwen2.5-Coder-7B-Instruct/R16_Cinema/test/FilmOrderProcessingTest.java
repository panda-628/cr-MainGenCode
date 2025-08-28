import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.*;
public class FilmOrderProcessingTest {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    // Test Case 1: Complete valid order with reminder
    @Test
    public void testCompleteValidOrderWithReminder() throws Exception {
        Film film = new Film("Test Film");
        MovieShow show = new MovieShow(sdf.parse("2023-12-01 19:30:00"));
        show.setTicketsLeft(25);
        film.addMovieShow(show);

        Order order = new Order("John Doe", "john@example.com", 5, true, show);
        Date currentDate = sdf.parse("2023-12-01 19:00:00");

        boolean result = order.processOrder(currentDate);
        Confirmation confirmation = order.getConfirmation();

        assertTrue("Order should be processed successfully", result);
        assertEquals("Remaining tickets should be 20", 20, show.getTicketsLeft());
        assertNotNull("Confirmation should be generated", confirmation);
        assertEquals("Should generate 5 tickets", 5, confirmation.getTickets().size());
        assertTrue("Reminder should be scheduled", order.isNeedsReminder());
    }

    // Test Case 2: Complete valid order without reminder
    @Test
    public void testCompleteValidOrderWithoutReminder() throws Exception {
        // Setup
        MovieShow show = new MovieShow(sdf.parse("2023-12-01 20:00:00"));
        show.setTicketsLeft(15);

        // Input
        Order order = new Order("Jane Smith", "jane@example.com", 3, false, show);
        Date currentDate = sdf.parse("2023-12-01 19:30:00");

        // Execute
        boolean result = order.processOrder(currentDate);
        Confirmation confirmation = order.getConfirmation();

        // Verify
        assertTrue("Order should be processed successfully", result);
        assertEquals("Remaining tickets should be 12", 12, show.getTicketsLeft());
        assertNotNull("Confirmation should be generated", confirmation);
        assertEquals("Should generate 3 tickets", 3, confirmation.getTickets().size());
        assertFalse("Reminder should not be scheduled", order.isNeedsReminder());
    }

    // Test Case 3: Valid information but insufficient tickets
    @Test
    public void testValidInformationButInsufficientTickets() throws Exception {
        // Setup
        MovieShow show = new MovieShow(sdf.parse("2023-12-01 21:00:00"));
        show.setTicketsLeft(2);

        // Input
        Order order = new Order("Bob Johnson", "bob@example.com", 4, true, show);
        Date currentDate = sdf.parse("2023-12-01 20:30:00");

        // Execute
        boolean result = order.processOrder(currentDate);
        Confirmation confirmation = order.getConfirmation();

        // Verify
        assertFalse("Order should fail due to insufficient tickets", result);
        assertEquals("Remaining tickets should stay 2", 2, show.getTicketsLeft());
        assertNull("No confirmation should be generated", confirmation);
    }

    // Test Case 4: Missing required name field
    @Test
    public void testMissingRequiredNameField() throws Exception {
        // Setup
        MovieShow show = new MovieShow(sdf.parse("2023-12-02 18:00:00"));
        show.setTicketsLeft(10);

        // Input
        Order order = new Order("", "test@example.com", 2, false, show);
        Date currentDate = sdf.parse("2023-12-02 17:30:00");

        // Execute
        boolean result = order.processOrder(currentDate);
        Confirmation confirmation = order.getConfirmation();

        // Verify
        assertFalse("Order should fail due to missing name", result);
        assertEquals("Remaining tickets should stay 10", 10, show.getTicketsLeft());
        assertNull("No confirmation should be generated", confirmation);
    }

    // Test Case 5: Edge case - ordering maximum tickets
    @Test
    public void testEdgeCaseOrderingMaximumTickets() throws Exception {
        // Setup
        MovieShow show = new MovieShow(sdf.parse("2023-12-02 20:00:00"));
        show.setTicketsLeft(30);

        // Input
        Order order = new Order("Alice Brown", "alice@example.com", 30, false, show);
        Date currentDate = sdf.parse("2023-12-02 19:45:00");

        // Execute
        boolean result = order.processOrder(currentDate);
        Confirmation confirmation = order.getConfirmation();

        // Verify
        assertTrue("Order should be processed successfully", result);
        assertEquals("No tickets should remain", 0, show.getTicketsLeft());
        assertNotNull("Confirmation should be generated", confirmation);
        assertEquals("Should generate 30 tickets", 30, confirmation.getTickets().size());
        assertFalse("Reminder should not be scheduled", order.isNeedsReminder());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.011

OK (5 tests)


*/