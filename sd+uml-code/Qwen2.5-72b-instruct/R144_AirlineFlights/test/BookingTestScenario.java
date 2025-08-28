import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
// Other required imports
public class BookingTestScenario {

    @Test
    public void tc1_TwoNewPassengersSucceed() {
        // Setup
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP100");
        Airport arrivalAirport = new Airport("AP101");
        Date departureTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 8, 0).getTime();
        Date arrivalTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 12, 0).getTime();
        Flight flight = new Flight("F300", departureTime, arrivalTime, departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        List<String> passengerNames = Arrays.asList("Peter", "Beck");
        Date currentTime = new GregorianCalendar(2025, Calendar.OCTOBER, 1, 9, 0).getTime();

        // Action
        boolean result = customer.addBooking(flight, currentTime, passengerNames);

        // Assertions
        assertTrue("Booking should succeed for two new passengers", result);
        assertEquals("There should be two reservations", 2, customer.getBookings().get(0).getReservations().size());
        assertEquals("First passenger name mismatch", "Peter", customer.getBookings().get(0).getReservations().get(0).getPassenger().getName());
        assertEquals("Second passenger name mismatch", "Beck", customer.getBookings().get(0).getReservations().get(1).getPassenger().getName());
    }

    @Test
    public void tc2_DuplicatePassengerInSameRequest() {
        // Setup
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP102");
        Airport arrivalAirport = new Airport("AP103");
        Date departureTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 8, 0).getTime();
        Date arrivalTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 10, 0).getTime();
        Flight flight = new Flight("F301", departureTime, arrivalTime, departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        List<String> passengerNames = Arrays.asList("Alice", "Alice");
        Date currentTime = new GregorianCalendar(2025, Calendar.OCTOBER, 1, 9, 0).getTime();

        // Action
        boolean result = customer.addBooking(flight, currentTime, passengerNames);

        // Assertions
        assertFalse("Booking should fail due to duplicate passenger", result);
    }

    @Test
    public void tc3_PassengerAlreadyBookedEarlier() {
        // Setup
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP104");
        Airport arrivalAirport = new Airport("AP105");
        Date departureTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 18, 0).getTime();
        Date arrivalTime = new GregorianCalendar(2025, Calendar.OCTOBER, 6, 2, 0).getTime();
        Flight flight = new Flight("F302", departureTime, arrivalTime, departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        passengerPreExistingBooking(customer, flight);
        List<String> passengerNames = Arrays.asList("Jucy");
        Date currentTime = new GregorianCalendar(2025, Calendar.OCTOBER, 1, 9, 0).getTime();

        // Action
        boolean result = customer.addBooking(flight, currentTime, passengerNames);

        // Assertions
        assertFalse("Booking should fail because passenger 'Jucy' already booked", result);
    }

    @Test
    public void tc4_FlightClosedBlocksBooking() {
        // Setup
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP106");
        Airport arrivalAirport = new Airport("AP107");
        Date departureTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 18, 0).getTime();
        Date arrivalTime = new GregorianCalendar(2025, Calendar.OCTOBER, 6, 2, 0).getTime();
        Flight flight = new Flight("F303", departureTime, arrivalTime, departureAirport, arrivalAirport);
        flight.setOpenForBooking(false); 
        airline.addFlight(flight);

        Customer customer = new Customer();
        List<String> passengerNames = Arrays.asList("Ruby");
        Date currentTime = new GregorianCalendar(2025, Calendar.OCTOBER, 1, 9, 0).getTime();

        // Action
        boolean result = customer.addBooking(flight, currentTime, passengerNames);

        // Assertions
        assertFalse("Booking should fail as flight is closed for booking", result);
    }

    @Test
    public void tc5_TimeIsAfterTheDepartureTime() {
        // Setup
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP106");
        Airport arrivalAirport = new Airport("AP107");
        Date departureTime = new GregorianCalendar(2025, Calendar.OCTOBER, 5, 18, 0).getTime();
        Date arrivalTime = new GregorianCalendar(2025, Calendar.OCTOBER, 6, 2, 0).getTime();
        Flight flight = new Flight("F303", departureTime, arrivalTime, departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        List<String> passengerNames = Arrays.asList("Ruby");
        Date currentTime = new GregorianCalendar(2025, Calendar.OCTOBER, 6, 9, 0).getTime();

        // Action
        boolean result = customer.addBooking(flight, currentTime, passengerNames);

        // Assertions
        assertFalse("Booking should fail as the current time is after the departure time", result);
    }

    private void passengerPreExistingBooking(Customer customer, Flight flight) {
        // Helper method to setup a pre-existing booking for a passenger
        Booking booking = new Booking(customer);
        Reservation reservation = new Reservation("R302-A", ReservationStatus.PENDING, new Passenger("Jucy"), flight);
        booking.getReservations().add(reservation);
        customer.getBookings().add(booking);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.084

OK (5 tests)


*/