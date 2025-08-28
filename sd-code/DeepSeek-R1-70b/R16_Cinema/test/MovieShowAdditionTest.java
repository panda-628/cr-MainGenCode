import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class MovieShowAdditionTest {

    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    private Date parseDate(String dateString) {
        try {
            return new SimpleDateFormat(DATE_FORMAT).parse(dateString);
        } catch (ParseException e) {
            fail("Date parsing failed for input: " + dateString);
            return null; // Will never reach here as fail() throws Exception
        }
    }
    
    @Test
    public void tc1_NonOverlappingShowAddition() {
        Film film = new Film("Test Film");
        MovieShow existingShow = new MovieShow(parseDate("2023-12-01 14:00:00"));
        film.addMovieShow(existingShow);
        
        MovieShow newShow = new MovieShow(parseDate("2023-12-01 18:00:00"));
        boolean result = film.addMovieShow(newShow);

        assertEquals("Expected no conflict for non-overlapping show", true, result);
    }

    @Test
    public void tc2_OverlappingShowAddition() {
        Film film = new Film("Test Film");
        MovieShow existingShow = new MovieShow(parseDate("2023-12-05 20:00:00"));
        film.addMovieShow(existingShow);
        
        MovieShow newShow = new MovieShow(parseDate("2023-12-05 20:00:00"));
        boolean result = film.addMovieShow(newShow);

        assertEquals("Expected conflict for overlapping show", false, result);
    }

    @Test
    public void tc3_OverlappingShowAddition() {
        Film film = new Film("Test Film");
        MovieShow existingShow = new MovieShow(parseDate("2023-12-10 15:30:00"));
        film.addMovieShow(existingShow);
        
        MovieShow newShow = new MovieShow(parseDate("2023-12-10 15:30:00"));
        boolean result = film.addMovieShow(newShow);

        assertEquals("Expected conflict for overlapping show at the same time", false, result);
    }

    @Test
    public void tc4_NonOverlappingShowAddition() {
        Film film = new Film("Test Film");
        MovieShow show1 = new MovieShow(parseDate("2023-12-15 10:00:00"));
        MovieShow show2 = new MovieShow(parseDate("2023-12-15 14:00:00"));
        film.addMovieShow(show1);
        film.addMovieShow(show2);
        
        MovieShow newShow = new MovieShow(parseDate("2023-12-15 11:00:00"));
        boolean result = film.addMovieShow(newShow);

        assertEquals("Expected no conflict for non-overlapping show", true, result);
    }

    @Test
    public void tc5_SameTimeAdditionAttempt() {
        Film film = new Film("Test Film");
        MovieShow existingShow = new MovieShow(parseDate("2023-12-20 20:00:00"));
        film.addMovieShow(existingShow);
        
        MovieShow newShow = new MovieShow(parseDate("2023-12-20 20:00:00"));
        boolean result = film.addMovieShow(newShow);

        assertEquals("Expected conflict for show added at the exact same time", false, result);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.038

OK (5 tests)


*/