
import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
public class TripPostingTest {
    private Driver driver;
    private Trip existingTrip;
    private Trip newTrip;

    @Test
    public void tc1_ValidTripPostingWithTimeGap() throws ParseException {
        // Setting up driver D5
        driver = new Driver();
        driver.setId("D5");

        // Setting up existing trip
        existingTrip = new Trip();
        existingTrip.setDepartureTime("2023-12-25 09:00");
        existingTrip.setArrivalTime("2023-12-25 11:00");

        List<Trip> driverTrips = new ArrayList<>();
        driverTrips.add(existingTrip);
        driver.setTrips(driverTrips);

        // Setting up new trip without conflict
        newTrip = new Trip();
        newTrip.setDepartureTime("2023-12-25 13:00");
        newTrip.setArrivalTime("2023-12-25 15:00");

        // Testing: canPostTrip(Trip) returns true
        assertTrue("The new trip should not conflict with existing trips.", driver.canPostTrip(newTrip));
    }

    @Test
    public void tc2_PostingDeniedDueToTimeConflict() throws ParseException {
        // Setting up driver D6
        driver = new Driver();
        driver.setId("D6");

        // Setting up existing trip
        existingTrip = new Trip();
        existingTrip.setDepartureTime("2023-12-25 14:00");
        existingTrip.setArrivalTime("2023-12-25 16:00");

        List<Trip> driverTrips = new ArrayList<>();
        driverTrips.add(existingTrip);
        driver.setTrips(driverTrips);

        // Setting up new conflicting trip
        newTrip = new Trip();
        newTrip.setDepartureTime("2023-12-25 14:30");
        newTrip.setArrivalTime("2023-12-25 17:30");

        // Testing: canPostTrip(Trip) returns false
        assertFalse("The new trip conflicts with existing trips.", driver.canPostTrip(newTrip));
    }

    @Test
    public void tc3_BackToBackTripsAllowed() throws ParseException {
        // Setting up driver D7
        driver = new Driver();
        driver.setId("D7");

        // Setting up existing trip
        existingTrip = new Trip();
        existingTrip.setDepartureTime("2023-12-25 09:00");
        existingTrip.setArrivalTime("2023-12-25 11:00");

        List<Trip> driverTrips = new ArrayList<>();
        driverTrips.add(existingTrip);
        driver.setTrips(driverTrips);

        // Setting up back-to-back trip
        newTrip = new Trip();
        newTrip.setDepartureTime("2023-12-25 11:00");
        newTrip.setArrivalTime("2023-12-25 13:00");

        // Testing: canPostTrip(Trip) returns true
        assertTrue("Back-to-back trips should be allowed.", driver.canPostTrip(newTrip));
    }

    @Test
    public void tc4_CompleteTimeEnclosureRejection() throws ParseException {
        // Setting up driver D8
        driver = new Driver();
        driver.setId("D8");

        // Setting up existing trip
        existingTrip = new Trip();
        existingTrip.setDepartureTime("2023-12-25 10:00");
        existingTrip.setArrivalTime("2023-12-25 16:00");

        List<Trip> driverTrips = new ArrayList<>();
        driverTrips.add(existingTrip);
        driver.setTrips(driverTrips);

        // Setting up new trip completely within existing trip
        newTrip = new Trip();
        newTrip.setDepartureTime("2023-12-25 12:00");
        newTrip.setArrivalTime("2023-12-25 14:00");

        // Testing: canPostTrip(Trip) returns false
        assertFalse("The new trip is completely enclosed by the existing trip.", driver.canPostTrip(newTrip));
    }

    @Test
    public void tc5_MultipleExistingTripComparison() throws ParseException {
        // Setting up driver D9
        driver = new Driver();
        driver.setId("D9");

        // Setting up existing trips
        Trip trip1 = new Trip();
        trip1.setDepartureTime("2023-12-21 08:00");
        trip1.setArrivalTime("2023-12-21 10:00");

        Trip trip2 = new Trip();
        trip2.setDepartureTime("2023-12-21 11:00");
        trip2.setArrivalTime("2023-12-21 13:00");

        Trip trip3 = new Trip();
        trip3.setDepartureTime("2023-12-23 14:00");
        trip3.setArrivalTime("2023-12-23 16:00");

        List<Trip> driverTrips = new ArrayList<>();
        driverTrips.add(trip1);
        driverTrips.add(trip2);
        driverTrips.add(trip3);
        driver.setTrips(driverTrips);

        // Setting up new conflicting trip
        newTrip = new Trip();
        newTrip.setDepartureTime("2023-12-21 09:30");
        newTrip.setArrivalTime("2023-12-21 10:30");

        // Testing: canPostTrip(Trip) returns false
        assertFalse("The new trip overlaps with existing trips.", driver.canPostTrip(newTrip));
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.035
 * 
 * OK (5 tests)
 * 
 * 
 */