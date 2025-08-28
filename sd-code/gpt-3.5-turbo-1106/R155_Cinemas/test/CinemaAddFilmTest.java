import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class CinemaAddFilmTest {
    @Test
    public void testAddNewFilm() {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Inception");

        // Action
        boolean result = cinema.addFilm(film);

        // Assertions
        assertTrue("Failed to add a new film to the cinema.", result);
        assertEquals("Film size mismatch after addition.", 1, cinema.getFilms().size());
        assertEquals("Added film's title mismatch.", "Inception", cinema.getFilms().get(0).getTitle());
    }
    @Test
    public void testAddDuplicateFilm() {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Interstellar");
        cinema.addFilm(film); // First addition

        // Action
        boolean result = cinema.addFilm(film); // Duplicate addition

        // Assertions
        assertFalse("Duplicate film addition was incorrectly allowed.", result);
        assertEquals("Film count mismatch after duplicate addition.", 1, cinema.getFilms().size());
    }
    @Test
    public void testAddMultipleUniqueFilms() {
        // Setup
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("Avatar");
        Film film2 = new Film();
        film2.setTitle("Titanic");

        // Action 1: Add first film
        boolean result1 = cinema.addFilm(film1);

        // Action 2: Add second film
        boolean result2 = cinema.addFilm(film2);

        // Assertions
        assertTrue("Failed to add the first unique film.", result1);
        assertTrue("Failed to add the second unique film.", result2);
        assertEquals("Film count mismatch after adding two unique films.", 2, cinema.getFilms().size());
        assertEquals("First film's title mismatch.", "Avatar", cinema.getFilms().get(0).getTitle());
        assertEquals("Second film's title mismatch.", "Titanic", cinema.getFilms().get(1).getTitle());
    }
    @Test
    public void testAddMultipleUniqueFilmsRepeated() {
        // Setup
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("The Matrix");
        Film film2 = new Film();
        film2.setTitle("The Godfather");

        // Action 1: Add first film
        boolean result1 = cinema.addFilm(film1);

        // Action 2: Add second film
        boolean result2 = cinema.addFilm(film2);

        // Assertions
        assertTrue("Failed to add the first film.", result1);
        assertTrue("Failed to add the second film.", result2);
        assertEquals("Film count mismatch after adding two unique films.", 2, cinema.getFilms().size());
        assertEquals("First film's title mismatch.", "The Matrix", cinema.getFilms().get(0).getTitle());
        assertEquals("Second film's title mismatch.", "The Godfather", cinema.getFilms().get(1).getTitle());
    }
    @Test
    public void testAddFilmAfterRemoval() {
        // Setup
        Cinema cinema = new Cinema();
        Film film = new Film();
        film.setTitle("Jurassic Park");
        cinema.addFilm(film); // Add film first
        Date currentTime = new Date();
        boolean removeResult = cinema.removeFilm(film, currentTime);

        // Action: Re-add the film
        boolean addResult = cinema.addFilm(film);

        // Assertions
        assertTrue("Failed to remove the film from the cinema.", removeResult);
        assertTrue("Failed to re-add the film after removal.", addResult);
        assertEquals("Film count mismatch after re-adding.", 1, cinema.getFilms().size());
        assertEquals("Re-added film's title mismatch.", "Jurassic Park", cinema.getFilms().get(0).getTitle());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.012

OK (5 tests)


*/