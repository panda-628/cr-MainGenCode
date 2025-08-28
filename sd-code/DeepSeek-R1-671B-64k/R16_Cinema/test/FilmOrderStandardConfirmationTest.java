import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
public class FilmOrderStandardConfirmationTest {

    @Test
    public void tc1_StandardConfirmationWithAllAttributes() throws ParseException {
        // Setup
        Film film = new Film("Avatar");
        Date showDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(showDate);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:00:00");
        Order order = new Order("Chris Lee", "chris@example.com", 3, false, show);

        // Execute
        boolean isProcessed = order.processOrder(currentDate);

        // Validate
        assertTrue("Order should be processed successfully", isProcessed);
        assertEquals("Name mismatch", "Chris Lee", order.getName());
        assertEquals("Email mismatch", "chris@example.com", order.getEmail());
        assertEquals("Number of tickets mismatch", 3, order.getNumberOfTickets());
        assertFalse("Reminder flag mismatch", order.isNeedsReminder());
        assertEquals("Show date mismatch", showDate, order.getShow().getDate());
        assertEquals("Film title mismatch", "Avatar", order.getShow().getFilm().getTitle());
        assertEquals("Tickets left mismatch", 27, order.getShow().getTicketsLeft());
    }

    @Test
    public void tc2_ConfirmationWithReminderFlag() throws ParseException {
        // Setup
        Film film = new Film("Inception");
        Date showDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-12-01 20:00:00");
        MovieShow show = new MovieShow(showDate);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-12-01 19:30:00");
        Order order = new Order("John Doe", "john@example.com", 3, true, show);

        // Execute
        boolean isProcessed = order.processOrder(currentDate);

        // Validate
        assertTrue("Order should be processed successfully", isProcessed);
        assertEquals("Tickets left mismatch", 27, order.getShow().getTicketsLeft());
    }

    @Test
    public void tc3_SingleTicketConfirmation() throws ParseException {
        // Setup
        Date showDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-20 15:00:00");
        MovieShow show = new MovieShow(showDate);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-20 14:30:00");
        Order order = new Order("Jane Smith", "jane@example.com", 1, false, show);

        // Execute
        boolean isProcessed = order.processOrder(currentDate);

        // Validate
        assertTrue("Order should be processed successfully", isProcessed);
        assertEquals("Tickets left mismatch", 29, order.getShow().getTicketsLeft());
    }

    @Test
    public void tc4_MaxTicketsConfirmation() throws ParseException {
        // Setup
        Date showDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-25 18:00:00");
        MovieShow show = new MovieShow(showDate);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-25 17:30:00");
        Order order = new Order("Alice Johnson", "alice@example.com", 30, false, show);

        // Execute
        boolean isProcessed = order.processOrder(currentDate);

        // Validate
        assertTrue("Order should be processed successfully", isProcessed);
        assertEquals("Tickets left mismatch", 0, order.getShow().getTicketsLeft());
    }

    @Test
    public void tc5_NoFilmConfirmation() throws ParseException {
        // Setup
        Film film = new Film("Dune: Part Two");
        Date showDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-01-10 20:00:00");
        MovieShow show = new MovieShow(showDate);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-01-10 19:50:00");
        Order order = new Order("Bob Baker", "bob@example.com", 30, false, show);

        // Execute
        boolean isProcessed = order.processOrder(currentDate);

        // Validate
        assertFalse("Order should not be processed due to time constraint", isProcessed);
        assertEquals("Tickets left mismatch", 30, order.getShow().getTicketsLeft());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.047

OK (5 tests)


*/