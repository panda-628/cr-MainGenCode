import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
// Other required imports
public class CloseFlightTest {

    private Airline airline;
    private Flight flight;
    private Date now;

    @Test
    public void testCase1_NoReservationsToCancel() {
        // Setup
        airline = new Airline();
        Airport departureAirport = new Airport("AP10");
        Airport arrivalAirport = new Airport("AP11");
        flight = new Flight("F200", new Date(2025, 6, 20, 9, 0, 0), new Date(2025, 6, 20, 13, 0, 0), departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        now = new Date(2025, 5, 1, 8, 0, 0);

        // Test
        boolean result = airline.closeFlight("F200", now);

        // Assert
        assertTrue("Flight should be closed successfully", result);
        assertFalse("Flight should now be closed", flight.isOpenForBooking());
    }

    @Test
    public void testCase2_ThreeConfirmedReservationsCanceled() {
        // Setup
        airline = new Airline();
        Airport departureAirport = new Airport("AP12");
        Airport arrivalAirport = new Airport("AP13");
        flight = new Flight("F201", new Date(2025, 7, 15, 14, 0, 0), new Date(2025, 7, 15, 18, 0, 0), departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        // Create reservations
        Booking booking = new Booking(new Customer());
        booking.createReservation(flight, "Passenger1", new Date(2025, 6, 10, 12, 0, 0));
        booking.createReservation(flight, "Passenger2", new Date(2025, 6, 10, 12, 0, 0));
        booking.createReservation(flight, "Passenger3", new Date(2025, 6, 10, 12, 0, 0));

        // Confirm all reservations
        for (Reservation reservation : flight.getReservations()) {
            reservation.setStatus(ReservationStatus.CONFIRMED);
        }

        now = new Date(2025, 6, 10, 12, 0, 0);

        // Test
        boolean result = airline.closeFlight("F201", now);

        // Assert
        assertTrue("Flight should be closed successfully", result);
        assertFalse("Flight should now be closed", flight.isOpenForBooking());

        // Verify reservations were canceled
        long canceledCount = flight.getReservations().stream()
                .filter(r -> r.getStatus() == ReservationStatus.CANCELED)
                .count();
        assertEquals("All confirmed reservations should be canceled", 3, canceledCount);
    }

    @Test
    public void testCase3_FlightAlreadyClosed() {
        // Setup
        airline = new Airline();
        flight = new Flight("F202", new Date(2025, 8, 10, 11, 0, 0), new Date(2025, 8, 10, 15, 0, 0), null, null);
        flight.setOpenForBooking(false);
        airline.addFlight(flight);

        now = new Date(2025, 7, 1, 9, 0, 0);

        // Test
        boolean result = airline.closeFlight("F202", now);

        // Assert
        assertFalse("Should not be able to close already closed flight", result);
    }

    @Test
    public void testCase4_CloseOnDepartureDay() {
        // Setup
        airline = new Airline();
        flight = new Flight("F203", new Date(2025, 9, 10, 9, 0, 0), new Date(2025, 9, 10, 13, 0, 0), null, null);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        now = new Date(2025, 9, 10, 5, 0, 0);

        // Test
        boolean result = airline.closeFlight("F203", now);

        // Assert
        assertFalse("Should not be able to close flight on departure day", result);
    }

    @Test
    public void testCase5_AttemptToCloseAfterDeparture() {
        // Setup
        airline = new Airline();
        flight = new Flight("F204", new Date(2025, 4, 1, 10, 0, 0), new Date(2025, 4, 1, 14, 0, 0), null, null);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        now = new Date(2025, 4, 1, 12, 0, 0);

        // Test
        boolean result = airline.closeFlight("F204", now);

        // Assert
        assertFalse("Should not be able to close flight after departure", result);
    }
}

/*
compile_result:
注: D:\eclipse-workshop\testCase\src\test\java\CloseFlightTest.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。



run_result:
JUnit version 4.13.2
.....
Time: 0.069

OK (5 tests)


*/