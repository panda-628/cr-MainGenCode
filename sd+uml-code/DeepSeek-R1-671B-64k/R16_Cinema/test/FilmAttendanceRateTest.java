import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.*;
import java.text.ParseException;
public class FilmAttendanceRateTest {

    @Test
    public void tc1_FullyBookedFilm() throws ParseException {
        // Setup
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = sdf.parse("2023-09-25");

        Film film = new Film("Fully Booked Film");
        MovieShow show1 = new MovieShow(sdf.parse("2023-09-23"));
        show1.setTicketsLeft(10); // 20 sold
        film.addMovieShow(show1);

        MovieShow show2 = new MovieShow(sdf.parse("2023-09-24"));
        show2.setTicketsLeft(20); // 10 sold
        film.addMovieShow(show2);

        MovieShow show3 = new MovieShow(sdf.parse("2023-09-29"));
        show3.setTicketsLeft(30); // 0 sold, not started
        film.addMovieShow(show3);

        // Testing: calculateAttendanceRate(Date currentDate): double
        double attendanceRate = film.calculateAttendanceRate(currentDate);

        // Assertions
        assertEquals("Attendance rate percentage mismatch", 0.5, attendanceRate, 0.01);
    }

    @Test
    public void tc2_NewFilmWithUpcomingShows() throws ParseException {
        // Setup
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = sdf.parse("2023-09-15");

        Film film = new Film("New Film");
        MovieShow show1 = new MovieShow(sdf.parse("2023-09-23"));
        show1.setTicketsLeft(30); // 0 sold
        film.addMovieShow(show1);

        MovieShow show2 = new MovieShow(sdf.parse("2023-09-24"));
        show2.setTicketsLeft(30); // 0 sold
        film.addMovieShow(show2);

        // Testing: calculateAttendanceRate(Date currentDate): double
        double attendanceRate = film.calculateAttendanceRate(currentDate);

        // Assertions
        assertEquals("Attendance rate percentage mismatch", 0.0, attendanceRate, 0.01);
    }

    @Test
    public void tc3_PartiallyAttendedFilm() throws ParseException {
        // Setup
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = sdf.parse("2023-10-01");

        Film film = new Film("Partially Attended Film");
        MovieShow show1 = new MovieShow(sdf.parse("2023-09-23"));
        show1.setTicketsLeft(0); // 30 sold
        film.addMovieShow(show1);

        MovieShow show2 = new MovieShow(sdf.parse("2023-09-24"));
        show2.setTicketsLeft(0); // 30 sold
        film.addMovieShow(show2);

        MovieShow show3 = new MovieShow(sdf.parse("2023-11-02"));
        show3.setTicketsLeft(30); // 0 sold
        film.addMovieShow(show3);

        MovieShow show4 = new MovieShow(sdf.parse("2023-09-25"));
        show4.setTicketsLeft(5); // 25 sold
        film.addMovieShow(show4);

        // Testing: calculateAttendanceRate(Date currentDate): double
        double attendanceRate = film.calculateAttendanceRate(currentDate);

        // Assertions
        assertEquals("Attendance rate percentage mismatch", 0.9444, attendanceRate, 0.01);
    }

    @Test
    public void tc4_PartiallyAttendedFilm() throws ParseException {
        // Setup
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = sdf.parse("2023-10-05");

        Film film = new Film("Partially Attended Film");
        MovieShow show1 = new MovieShow(sdf.parse("2023-10-12"));
        show1.setTicketsLeft(25); // 5 sold but not started
        film.addMovieShow(show1);

        MovieShow show2 = new MovieShow(sdf.parse("2023-10-02"));
        show2.setTicketsLeft(10); // 20 sold
        film.addMovieShow(show2);

        // Testing: calculateAttendanceRate(Date currentDate): double
        double attendanceRate = film.calculateAttendanceRate(currentDate);

        // Assertions
        assertEquals("Attendance rate percentage mismatch", 0.6667, attendanceRate, 0.01);
    }

    @Test
    public void tc5_FilmWithMixedStatusShows() throws ParseException {
        // Setup
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = sdf.parse("2023-10-18");

        Film film = new Film("Mixed Status Film");
        MovieShow show1 = new MovieShow(sdf.parse("2023-10-15"));
        show1.setTicketsLeft(3); // 27 sold
        film.addMovieShow(show1);

        MovieShow show2 = new MovieShow(sdf.parse("2023-10-16"));
        show2.setTicketsLeft(0); // 30 sold
        film.addMovieShow(show2);

        MovieShow show3 = new MovieShow(sdf.parse("2024-01-15"));
        show3.setTicketsLeft(30); // 0 sold, future show
        film.addMovieShow(show3);

        // Testing: calculateAttendanceRate(Date currentDate): double
        double attendanceRate = film.calculateAttendanceRate(currentDate);

        // Assertions
        assertEquals("Attendance rate percentage mismatch", 0.95, attendanceRate, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.043

OK (5 tests)


*/