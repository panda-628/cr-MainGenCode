import static org.junit.Assert.*;
import org.junit.Test;
import java.text.SimpleDateFormat;
import java.util.*;
public class CinemaRemoveFilmTest {

    // Test Case 1: Remove film with no screenings
    @Test
    public void tc1_removeFilmWithNoScreenings() throws Exception {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Film F1");
        boolean added = cinema.addFilm(film); // Add the film to the Cinema
        assertTrue("Film was not added correctly.", added);

        // Action
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        boolean removed = cinema.removeFilm(film, currentTime);

        // Assertions
        assertTrue("Film F1 was not removed successfully.", removed);
        assertFalse("Film F1 still exists in the cinema.", cinema.getFilms().contains(film));
        assertTrue("Screenings list is not empty.", cinema.getScreenings().isEmpty()); // Modified assertion for screenings state.
    }

    // Test Case 2: Remove non-existent film
    @Test
    public void tc2_removeNonExistentFilm() throws Exception {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Film F1");

        // Action
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        boolean removed = cinema.removeFilm(film, currentTime);

        // Assertions
        assertFalse("Film F1 does not exist but removal returned true.", removed);
        assertTrue("Films list is not empty.", cinema.getFilms().isEmpty()); // Ensures films list is empty as expected.
        assertTrue("Screenings list is not empty.", cinema.getScreenings().isEmpty()); // Screenings list assertion added.
    }

    // Test Case 3: Remove film with future screening
    @Test
    public void tc3_removeFilmWithFutureScreening() throws Exception {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Film F1");
        boolean added = cinema.addFilm(film);
        assertTrue("Film was not added correctly.", added);

        Room room = new Room();
        boolean roomAdded = cinema.addRoom(room);
        assertTrue("Room was not added correctly.", roomAdded);

        Date screeningTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-02 15:00:00");
        Screening screening = new Screening(screeningTime);
        boolean assigned = cinema.assignScreening(film, room, screening, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 08:00:00"));
        assertTrue("Screening was not assigned correctly.", assigned);

        // Validate setup
        assertTrue("Screening not added to cinema.", cinema.getScreenings().contains(screening));

        // Action
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        boolean removed = cinema.removeFilm(film, currentTime);

        // Assertions
        assertTrue("Film F1 was not removed successfully.", removed);
        assertFalse("Film F1 still exists in the cinema.", cinema.getFilms().contains(film));
        assertTrue("Screenings list is not empty.", cinema.getScreenings().isEmpty()); // Correctly checks that screenings are removed.
    }

    // Test Case 4: Remove film with past screening
    @Test
    public void tc4_removeFilmWithPastScreening() throws Exception {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Film F1");
        boolean added = cinema.addFilm(film);
        assertTrue("Film was not added correctly.", added);

        Room room = new Room();
        boolean roomAdded = cinema.addRoom(room);
        assertTrue("Room was not added correctly.", roomAdded);

        Date screeningTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-11-30 18:00:00");
        Screening screening = new Screening(screeningTime);
        boolean assigned = cinema.assignScreening(film, room, screening, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-11-30 17:00:00"));
        assertTrue("Screening was not assigned correctly.", assigned);

        // Validate setup
        assertTrue("Screening not added to cinema.", cinema.getScreenings().contains(screening));

        // Action
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        boolean removed = cinema.removeFilm(film, currentTime);

        // Assertions
        assertTrue("Film F1 was not removed successfully.", removed);
        assertFalse("Film F1 still exists in the cinema.", cinema.getFilms().contains(film));
        assertEquals("Past screening should still exist.", 1, cinema.getScreenings().size()); // Correctly checks the screenings list size.
    }

    // Test Case 5: Remove film with current-time screening
    @Test
    public void tc5_removeFilmWithCurrentTimeScreening() throws Exception {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Film F1");
        boolean added = cinema.addFilm(film);
        assertTrue("Film was not added correctly.", added);

        Room room = new Room();
        boolean roomAdded = cinema.addRoom(room);
        assertTrue("Room was not added correctly.", roomAdded);

        Date screeningTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        Screening screening = new Screening(screeningTime);
        boolean assigned = cinema.assignScreening(film, room, screening, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-11-30 08:00:00"));
        assertTrue("Screening was not assigned correctly.", assigned);

        // Validate setup
        assertTrue("Screening not added to cinema.", cinema.getScreenings().contains(screening));

        // Action
        Date currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2024-12-01 10:00:00");
        boolean removed = cinema.removeFilm(film, currentTime);

        // Assertions
        assertTrue("Film F1 was not removed successfully.", removed);
        assertFalse("Film F1 still exists in the cinema.", cinema.getFilms().contains(film));
        assertTrue("Screenings list is not empty.", cinema.getScreenings().isEmpty()); // Correctly checks that screenings are removed.
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.049

OK (5 tests)


*/