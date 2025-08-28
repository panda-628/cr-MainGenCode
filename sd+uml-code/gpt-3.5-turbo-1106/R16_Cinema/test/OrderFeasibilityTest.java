import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class OrderFeasibilityTest {

    @Test
    public void tc1_SuccessfulOrderWithAvailableTickets() throws ParseException {
        // Set up
        Film film = new Film("Avatar");
        Date movieShowDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(movieShowDate);
        show.setTicketsLeft(30);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:00:00");
        Order order = new Order("John Doe", "john.doe@example.com", 10, false, show);

        // Testing
        boolean isFeasible = order.checkOrderFeasible(currentDate);

        // Assertions
        assertTrue("Order should be feasible", isFeasible);
    }

    @Test
    public void tc2_OrderingAllRemainingTickets() throws ParseException {
        // Set up
        Film film = new Film("Avatar");
        Date movieShowDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(movieShowDate);
        show.setTicketsLeft(15);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:15:00");
        Order order = new Order("John Doe", "john.doe@example.com", 15, false, show);

        // Testing: checkOrderFeasible(Date)
        boolean isFeasible = order.checkOrderFeasible(currentDate);

        // Assertions
        assertEquals("Order feasibility mismatch for all remaining tickets.", true, isFeasible);
    }

    @Test
    public void tc3_OrderingMoreTicketsThanAvailable() throws ParseException {
        // Set up
        Film film = new Film("Avatar");
        Date movieShowDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(movieShowDate);
        show.setTicketsLeft(5);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:05:00");
        Order order = new Order("John Doe", "john.doe@example.com", 8, false, show);

        // Testing: checkOrderFeasible(Date)
        boolean isFeasible = order.checkOrderFeasible(currentDate);

        // Assertions
        assertEquals("Order feasibility mismatch for exceeding ticket count.", false, isFeasible);
    }

    @Test
    public void tc4_OrderingWithNoTicketsLeft() throws ParseException {
        // Set up
        Film film = new Film("Avatar");
        Date movieShowDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(movieShowDate);
        show.setTicketsLeft(0);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:15:00");
        Order order = new Order("John Doe", "john.doe@example.com", 3, false, show);

        // Testing: checkOrderFeasible(Date)
        boolean isFeasible = order.checkOrderFeasible(currentDate);

        // Assertions
        assertEquals("Order feasibility mismatch for zero tickets left.", false, isFeasible);
    }

    @Test
    public void tc5_LateOrderAttempt() throws ParseException {
        // Set up
        Film film = new Film("Avatar");
        Date movieShowDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:30:00");
        MovieShow show = new MovieShow(movieShowDate);
        show.setTicketsLeft(20);
        film.addMovieShow(show);

        Date currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2023-11-15 19:20:00");
        Order order = new Order("John Doe", "john.doe@example.com", 1, false, show);

        // Testing: checkOrderFeasible(Date)
        boolean isFeasible = order.checkOrderFeasible(currentDate);

        // Assertions
        assertEquals("Order feasibility mismatch for late order timing.", false, isFeasible);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.039

OK (5 tests)


*/