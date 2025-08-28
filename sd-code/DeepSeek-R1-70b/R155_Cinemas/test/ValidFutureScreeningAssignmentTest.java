import static org.junit.Assert.*;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;
public class ValidFutureScreeningAssignmentTest {

    private Cinema cinema;
    private Film film;
    private Room room;
    private Screening screening;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Test
    public void testValidFutureScreeningAssignment() throws Exception {
        // Setup
        cinema = new Cinema();
        film = new Film();
        film.setTitle("Film F1");
        room = new Room();
        screening = new Screening(sdf.parse("2024-12-02 14:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add film and room to cinema
        assertTrue("Failed to add film F1", cinema.addFilm(film));
        assertTrue("Failed to add room R1", cinema.addRoom(room));

        // Action
        boolean assigned = cinema.assignScreening(film, room, screening, currentTime);

        // Assert
        assertTrue("Screening should be successfully assigned for a valid future screening", assigned);

        // Verify screening list in room
        assertFalse("Room screenings should not be empty after assignment", room.getScreenings().isEmpty());
    }

    @Test
    public void testAssignToAlreadyBookedRoom() throws Exception {
        // Setup
        cinema = new Cinema();
        film = new Film();
        film.setTitle("Film F1");
        room = new Room();
        Screening screening1 = new Screening(sdf.parse("2024-12-02 14:00:00"));
        Screening screening2 = new Screening(sdf.parse("2024-12-02 14:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add film and room to cinema
        assertTrue("Failed to add film F1", cinema.addFilm(film));
        assertTrue("Failed to add room R1", cinema.addRoom(room));

        // Assign first screening
        assertTrue("First screening assignment failed", cinema.assignScreening(film, room, screening1, currentTime));

        // Action
        boolean assignedAgain = cinema.assignScreening(film, room, screening2, currentTime);

        // Assert
        assertFalse("Room should not allow double booking", assignedAgain);

        // Verify screenings in room
        assertFalse("Room screenings should not be empty after first assignment", room.getScreenings().isEmpty());
    }

    @Test
    public void testAssignWithNonExistentFilm() throws Exception {
        // Setup
        cinema = new Cinema();
        room = new Room();
        Screening screening = new Screening(sdf.parse("2024-12-02 14:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add room to cinema
        assertTrue("Failed to add room R1", cinema.addRoom(room));

        // Action
        Film nonexistentFilm = new Film();
        nonexistentFilm.setTitle("Film F2");
        boolean assigned = cinema.assignScreening(nonexistentFilm, room, screening, currentTime);

        // Assert
        assertFalse("Nonexistent film should not be assigned a screening", assigned);

        // Verify screenings in room
        assertTrue("Room screenings should be empty when assigning with nonexistent film",
                room.getScreenings().isEmpty());
    }

    @Test
    public void testAssignScreeningAtCurrentTimeBoundary() throws Exception {
        // Setup
        cinema = new Cinema();
        film = new Film();
        film.setTitle("Film F1");
        room = new Room();
        screening = new Screening(sdf.parse("2024-12-01 10:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add film and room to cinema
        assertTrue("Failed to add film F1", cinema.addFilm(film));
        assertTrue("Failed to add room R1", cinema.addRoom(room));

        // Action
        boolean assigned = cinema.assignScreening(film, room, screening, currentTime);

        // Assert
        assertFalse("Screening should not be assigned at the current time boundary", assigned);

        // Verify screenings in room
        assertTrue("Room screenings should be empty at time boundary", room.getScreenings().isEmpty());
    }

    @Test
    public void testAssignScreeningInPastTime() throws Exception {
        // Setup
        cinema = new Cinema();
        film = new Film();
        film.setTitle("Film F1");
        room = new Room();
        screening = new Screening(sdf.parse("2024-11-30 14:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add film and room to cinema
        assertTrue("Failed to add film F1", cinema.addFilm(film));
        assertTrue("Failed to add room R1", cinema.addRoom(room));

        // Action
        boolean assigned = cinema.assignScreening(film, room, screening, currentTime);

        // Assert
        assertFalse("Screening should not be assigned for a past time", assigned);

        // Verify screenings in room
        assertTrue("Room screenings should be empty for past time assignments", room.getScreenings().isEmpty());
    }

    @Test
    public void testAssignToNonExistentRoom() throws Exception {
        // Setup
        cinema = new Cinema();
        film = new Film();
        film.setTitle("Film F1");
        Screening screening = new Screening(sdf.parse("2024-12-02 14:00:00"));
        Date currentTime = sdf.parse("2024-12-01 10:00:00");

        // Add film to cinema
        assertTrue("Failed to add film F1", cinema.addFilm(film));

        // Action
        Room nonexistentRoom = new Room();
        boolean assigned = cinema.assignScreening(film, nonexistentRoom, screening, currentTime);

        // Assert
        assertFalse("Nonexistent room should not be assigned a screening", assigned);

        // Verify screenings in nonexistentRoom
        assertTrue("Nonexistent room screenings should be empty", nonexistentRoom.getScreenings().isEmpty());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
......
Time: 0.042

OK (6 tests)


*/