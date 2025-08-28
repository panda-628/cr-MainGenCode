import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class CancelScreeningTest {

    private Cinema cinema;
    private Film film1;
    private Room room1;
    private Screening screening1;
    @Test
    public void tc1_CancelFutureScreening() throws ParseException {
        // Setup
        cinema = new Cinema();
        film1 = new Film();
        film1.setTitle("Film1");
        room1 = new Room();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        screening1 = new Screening(dateFormat.parse("2024-10-03 12:00:00"));

        cinema.addFilm(film1);
        cinema.addRoom(room1);
        cinema.assignScreening(film1, room1, screening1, dateFormat.parse("2024-10-02 12:00:00"));

        // Action
        boolean result = cinema.cancelScreening(screening1, dateFormat.parse("2024-10-02 12:00:00"));

        // Validation
        assertTrue("Expected screening to be canceled successfully", result);
        assertTrue("Expected no screenings in the cinema after cancellation", cinema.getScreenings().isEmpty());
    }
    @Test
    public void tc2_CancelNonExistentScreening() throws ParseException {
        // Setup
        cinema = new Cinema();
        film1 = new Film();
        film1.setTitle("Film1");
        room1 = new Room();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Screening screening2 = new Screening(dateFormat.parse("2024-10-02 12:05:00"));

        cinema.addFilm(film1);
        cinema.addRoom(room1);

        // Action
        boolean result = cinema.cancelScreening(screening2, dateFormat.parse("2024-10-03 12:05:00"));

        // Validation
        assertFalse("Expected cancellation to fail for a non-existent screening", result);
    }
    @Test
    public void tc3_CancelAtBoundaryTime() throws ParseException {
        // Setup
        cinema = new Cinema();
        film1 = new Film();
        film1.setTitle("Film F1");
        room1 = new Room();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Screening screeningBoundary = new Screening(dateFormat.parse("2024-12-03 10:00:00"));

        cinema.addFilm(film1);
        cinema.addRoom(room1);
        cinema.assignScreening(film1, room1, screeningBoundary, dateFormat.parse("2024-12-02 10:00:00"));

        // Action
        boolean result = cinema.cancelScreening(screeningBoundary, dateFormat.parse("2024-12-03 10:00:00"));

        // Validation
        assertFalse("Expected cancellation to fail at the exact screening time boundary", result);
        assertEquals("Expected 1 screening to remain in the cinema", 1, cinema.getScreenings().size());
    }
    @Test
    public void tc4_CancelAlreadyCancelledScreening() throws ParseException {
        // Setup
        cinema = new Cinema();
        film1 = new Film();
        film1.setTitle("Film1");
        room1 = new Room();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        screening1 = new Screening(dateFormat.parse("2024-10-03 12:00:00"));

        cinema.addFilm(film1);
        cinema.addRoom(room1);
        cinema.assignScreening(film1, room1, screening1, dateFormat.parse("2024-10-02 12:00:00"));
        cinema.cancelScreening(screening1, dateFormat.parse("2024-10-02 12:00:00")); // First cancellation

        // Action
        boolean result = cinema.cancelScreening(screening1, dateFormat.parse("2024-10-02 12:05:00"));

        // Validation
        assertFalse("Expected cancellation to fail for an already canceled screening", result);
        assertTrue("Expected no screenings in the cinema", cinema.getScreenings().isEmpty());
    }
    @Test
    public void tc5_CancelPastScreening() throws ParseException {
        // Setup
        cinema = new Cinema();
        film1 = new Film();
        film1.setTitle("Film F1");
        room1 = new Room();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Screening screeningPast = new Screening(dateFormat.parse("2024-12-01 14:00:00"));

        cinema.addFilm(film1);
        cinema.addRoom(room1);
        cinema.assignScreening(film1, room1, screeningPast, dateFormat.parse("2024-11-30 14:00:00"));

        // Action
        boolean result = cinema.cancelScreening(screeningPast, dateFormat.parse("2024-12-03 10:00:00"));

        // Validation
        assertFalse("Expected cancellation to fail for a past screening after showtime", result);
        assertEquals("Expected 1 screening to remain in the cinema", 1, cinema.getScreenings().size());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.06

OK (5 tests)


*/