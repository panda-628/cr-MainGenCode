import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
public class FlightReservationTest {

    @Test
    public void tc1_flightWithThreeConfirmations() {
        // Setup
        Airline airline = new Airline();
        Flight flight = createTestFlight("F501", true);
        airline.addFlight(flight);

        // Add confirmed reservations
        addReservation(flight, "R501-1", ReservationStatus.CONFIRMED);
        addReservation(flight, "R501-2", ReservationStatus.CONFIRMED);
        addReservation(flight, "R501-3", ReservationStatus.CONFIRMED);

        // Test
        List<Reservation> result = flight.getConfirmedReservations();

        // Assertions
        assertNotNull("Should return list of reservations", result);
        assertEquals(3, result.size());
        assertTrue("Should contain all confirmed reservations",
                result.stream().allMatch(r -> r.getStatus() == ReservationStatus.CONFIRMED));
        assertTrue("Should contain R501-1", result.stream().anyMatch(r -> r.getId().equals("R501-1")));
        assertTrue("Should contain R501-2", result.stream().anyMatch(r -> r.getId().equals("R501-2")));
        assertTrue("Should contain R501-3", result.stream().anyMatch(r -> r.getId().equals("R501-3")));
    }

    @Test
    public void tc2_noConfirmedReservations() {
        // Setup
        Airline airline = new Airline();
        Flight flight = createTestFlight("F502", true);
        airline.addFlight(flight);

        // Add pending reservations
        addReservation(flight, "R502-1", ReservationStatus.PENDING);
        addReservation(flight, "R502-2", ReservationStatus.PENDING);

        // Test
        List<Reservation> result = flight.getConfirmedReservations();

        // Assertions
        assertTrue("Should return empty list when no confirmed reservations",
                result != null && result.isEmpty());
    }

    @Test
    public void tc3_flightClosedReturnsEmpty() {
        // Setup
        Airline airline = new Airline();
        Flight flight = createTestFlight("F503", false); // closed flight
        airline.addFlight(flight);

        // Add confirmed reservation (shouldn't matter since flight is closed)
        addReservation(flight, "R503-1", ReservationStatus.CONFIRMED);

        // Test
        List<Reservation> result = flight.getConfirmedReservations();

        // Assertions
        assertTrue("Should return empty list when flight is closed",
                result != null && result.isEmpty());
    }

    @Test
    public void tc4_unknownFlightId() {
        // Setup
        Airline airline = new Airline();
        airline.addFlight(createTestFlight("F504", true));
        airline.addFlight(createTestFlight("F505", true));

        // Test - try to get confirmed reservations for non-existent flight
        Flight unknownFlight = airline.getFlights().stream()
                .filter(f -> f.getId().equals("FX999"))
                .findFirst()
                .orElse(null);

        // Assertions
        assertNull("Should return null for unknown flight", unknownFlight);
    }

    @Test
    public void tc5_mixedReservationStatuses() {
        // Setup
        Airline airline = new Airline();
        Flight flight = createTestFlight("F504", true);
        airline.addFlight(flight);

        // Add mixed reservations
        addReservation(flight, "R504-A", ReservationStatus.CONFIRMED);
        addReservation(flight, "R504-B", ReservationStatus.CONFIRMED);
        addReservation(flight, "R504-C", ReservationStatus.CANCELED);
        addReservation(flight, "R504-D", ReservationStatus.PENDING);

        // Test
        List<Reservation> result = flight.getConfirmedReservations();

        // Assertions
        assertNotNull("Should return list of reservations", result);
        assertEquals(2, result.size());
        assertTrue("Should contain only confirmed reservations",
                result.stream().allMatch(r -> r.getStatus() == ReservationStatus.CONFIRMED));
        assertTrue("Should contain R504-A", result.stream().anyMatch(r -> r.getId().equals("R504-A")));
        assertTrue("Should contain R504-B", result.stream().anyMatch(r -> r.getId().equals("R504-B")));
    }

    // Helper methods
    private Flight createTestFlight(String flightId, boolean openForBooking) {
        Airport departure = new Airport("AP1");
        Airport arrival = new Airport("AP2");
        Flight flight = new Flight(flightId, new Date(), new Date(), departure, arrival);
        flight.setOpenForBooking(openForBooking);
        return flight;
    }

    private void addReservation(Flight flight, String reservationId, ReservationStatus status) {
        Passenger passenger = new Passenger("Test Passenger");
        Reservation reservation = new Reservation(reservationId, status, passenger, flight);
        flight.getReservations().add(reservation);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.014

OK (5 tests)


*/