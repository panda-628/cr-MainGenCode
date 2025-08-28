import static org.junit.Assert.*;
import java.util.*;
// Other required imports based on context
public class AddNewRoomToCinemaTest {

    @org.junit.Test
    public void testAddNewRoomToEmptyCinema() {
        // Test Case 1: Add new room to empty cinema
        // Setup
        Cinema cinema = new Cinema();
        Room room1 = new Room();

        // Execute
        boolean result = cinema.addRoom(room1);

        // Assertions
        assertEquals("Adding a new room to an empty cinema should return true.", true, result);
        assertEquals("The cinema's rooms list should contain the added room.", 1, cinema.getRooms().size());
        assertTrue("The cinema's rooms list should include Room1.", cinema.getRooms().contains(room1));
    }

    @org.junit.Test
    public void testAddDuplicateRoom() {
        // Test Case 2: Add duplicate room
        // Setup
        Cinema cinema = new Cinema();
        Room room1 = new Room();

        // Execute first attempt
        boolean firstAddResult = cinema.addRoom(room1);

        // Execute second attempt
        boolean secondAddResult = cinema.addRoom(room1);

        // Assertions
        assertEquals("Adding a new room to the cinema for the first time should return true.", true, firstAddResult);
        assertEquals("Adding the same room to the cinema again should return false.", false, secondAddResult);
        assertEquals("The cinema's rooms list should only contain one room.", 1, cinema.getRooms().size());
    }

    @org.junit.Test
    public void testAddMultipleRooms() {
        // Test Case 3: Add multiple rooms
        // Setup
        Cinema cinema = new Cinema();
        Room room1 = new Room();
        Room room2 = new Room();

        // Execute
        boolean addRoom1Result = cinema.addRoom(room1);
        boolean addRoom2Result = cinema.addRoom(room2);
        boolean addDuplicateRoomResult = cinema.addRoom(room1);

        // Assertions
        assertEquals("Adding Room1 should return true.", true, addRoom1Result);
        assertEquals("Adding Room2 should return true.", true, addRoom2Result);
        assertEquals("Adding Room1 again should return false.", false, addDuplicateRoomResult);
        assertEquals("The cinema's rooms list should include two unique rooms.", 2, cinema.getRooms().size());
        assertTrue("The cinema's rooms list should include Room1.", cinema.getRooms().contains(room1));
        assertTrue("The cinema's rooms list should include Room2.", cinema.getRooms().contains(room2));
    }

    @org.junit.Test
    public void testAddMultipleUniqueRooms() {
        // Test Case 4: Add multiple unique rooms
        // Setup
        Cinema cinema = new Cinema();
        Room room1 = new Room();
        Room room2 = new Room();

        // Execute
        boolean addRoom1Result = cinema.addRoom(room1);
        boolean addRoom2Result = cinema.addRoom(room2);

        // Assertions
        assertEquals("Adding Room1 should return true.", true, addRoom1Result);
        assertEquals("Adding Room2 should return true.", true, addRoom2Result);
        assertEquals("The cinema's rooms list should include two unique rooms.", 2, cinema.getRooms().size());
        assertTrue("The cinema's rooms list should include Room1.", cinema.getRooms().contains(room1));
        assertTrue("The cinema's rooms list should include Room2.", cinema.getRooms().contains(room2));
    }

    @org.junit.Test
    public void testAddDuplicateRoomAcrossMultipleCinemas() {
        // Test Case 5: Add duplicate room
        // Setup
        Cinema cinema1 = new Cinema();
        Cinema cinema2 = new Cinema();
        Room room1 = new Room();
        Room room2 = new Room();
        Room room3 = new Room();

        // Execute
        boolean addRoom1ToCinema1Result = cinema1.addRoom(room1);
        boolean addRoom2ToCinema1Result = cinema1.addRoom(room2);
        boolean addRoom3ToCinema2Result = cinema2.addRoom(room3);
        boolean addDuplicateRoomToCinema1Result = cinema1.addRoom(room1);

        // Assertions
        assertEquals("Adding Room1 to Cinema1 should return true.", true, addRoom1ToCinema1Result);
        assertEquals("Adding Room2 to Cinema1 should return true.", true, addRoom2ToCinema1Result);
        assertEquals("Adding Room3 to Cinema2 should return true.", true, addRoom3ToCinema2Result);
        assertEquals("Adding Room1 again to Cinema1 should return false.", false, addDuplicateRoomToCinema1Result);
        assertEquals("Cinema1 should contain only two unique rooms.", 2, cinema1.getRooms().size());
        assertEquals("Cinema2 should contain only one room.", 1, cinema2.getRooms().size());
        assertTrue("Cinema1's rooms should include Room1.", cinema1.getRooms().contains(room1));
        assertTrue("Cinema1's rooms should include Room2.", cinema1.getRooms().contains(room2));
        assertTrue("Cinema2's rooms should include Room3.", cinema2.getRooms().contains(room3));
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