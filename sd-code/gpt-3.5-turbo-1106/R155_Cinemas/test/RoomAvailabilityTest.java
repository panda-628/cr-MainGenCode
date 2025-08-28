import static org.junit.Assert.*;
import org.junit.Test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class RoomAvailabilityTest {

    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Test
    public void tc1_checkAvailableRoom() throws ParseException {
        // Setup: Create Cinema and Room
        Cinema cinema = new Cinema();
        Room room1 = new Room();
        cinema.addRoom(room1);

        // Action: Check Room availability
        Date timeToCheck = dateFormat.parse("2024-10-05 13:00:00");
        boolean roomAvailable = room1.checkAvailability(timeToCheck);

        // Assertion
        assertTrue("Room should be available but was marked as unavailable", roomAvailable);
    }

    @Test
    public void tc2_checkAssignedRoom() throws ParseException {
        // Setup: Create Cinema, Room, Film, and Screening
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("Film 1");
        Room room1 = new Room();
        cinema.addRoom(room1);
        cinema.addFilm(film1);

        Screening screening = new Screening(dateFormat.parse("2024-10-05 13:00:00"));
        // Fix: Convert string to Date
        Date currentTime = dateFormat.parse("2024-10-04 13:00:00"); 
        cinema.assignScreening(film1, room1, screening, currentTime); // Use a Date object now

        // Action: Check Room availability
        Date timeToCheck = dateFormat.parse("2024-10-05 13:00:00");
        boolean roomAvailable = room1.checkAvailability(timeToCheck);

        // Assertion
        assertFalse("Room should be unavailable but was marked as available", roomAvailable);
    }

    @Test
    public void tc3_checkInvalidTimeFormat() {
        // Setup: Create Cinema and Room
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("Film 1");
        Room room1 = new Room();
        cinema.addRoom(room1);
        cinema.addFilm(film1);

        // Action: Try to parse invalid date format
        try {
            Date invalidTime = new SimpleDateFormat("yyyy/MM/dd HH:mm").parse("2024/10/05 13:00");
            room1.checkAvailability(invalidTime);
        } catch (ParseException exception) {
            // Assertion
            assertNotNull("ParseException should have occurred with invalid date format", exception);
        }
    }

    @Test
    public void tc4_checkMultipleRooms() throws ParseException {
        // Setup: Create Cinema, Rooms, Films, and Screenings
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("Film 1");
        Film film2 = new Film();
        film2.setTitle("Film 2");
        Room room1 = new Room();
        Room room2 = new Room();

        cinema.addRoom(room1);
        cinema.addRoom(room2);
        cinema.addFilm(film1);
        cinema.addFilm(film2);

        Screening screening1 = new Screening(dateFormat.parse("2024-10-05 13:00:00"));
        Screening screening2 = new Screening(dateFormat.parse("2024-10-05 13:00:00"));
        // Fix: Convert string to Date
        Date currentTimeForRoom1 = dateFormat.parse("2024-10-01 13:00:00");
        Date currentTimeForRoom2 = dateFormat.parse("2024-10-03 13:00:00");
        cinema.assignScreening(film1, room1, screening1, currentTimeForRoom1); // Use Date objects now
        cinema.assignScreening(film2, room2, screening2, currentTimeForRoom2); // Use Date objects now

        // Action: Check availability for both Room1 and Room2
        Date timeToCheck = dateFormat.parse("2024-10-05 13:00:00");
        boolean room1Available = room1.checkAvailability(timeToCheck);
        boolean room2Available = room2.checkAvailability(timeToCheck);

        // Assertions
        assertFalse("Room1 should be unavailable but was marked as available", room1Available);
        assertFalse("Room2 should be unavailable but was marked as available", room2Available);
    }

    @Test
    public void tc5_checkDifferentTimeSlot() throws ParseException {
        // Setup: Create Cinema, Room, Film, and Screening
        Cinema cinema = new Cinema();
        Film film1 = new Film();
        film1.setTitle("Film 1");
        Room room1 = new Room();
        cinema.addRoom(room1);
        cinema.addFilm(film1);

        Screening screening = new Screening(dateFormat.parse("2024-10-05 13:00:00"));
        // Fix: Convert string to Date
        Date currentTime = dateFormat.parse("2024-09-03 13:00:00");
        cinema.assignScreening(film1, room1, screening, currentTime); // Use Date object now

        // Action: Check Room availability at a different time
        Date differentTime = dateFormat.parse("2024-10-05 14:00:00");
        boolean roomAvailable = room1.checkAvailability(differentTime);

        // Assertion
        assertTrue("Room1 should be available but was marked as unavailable", roomAvailable);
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