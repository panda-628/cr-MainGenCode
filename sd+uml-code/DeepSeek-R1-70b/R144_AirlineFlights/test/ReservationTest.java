import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;
public class ReservationTest {

    @Test
    public void testConfirmPendingReservation() {
        // Setup for Test Case 1
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP160");
        Airport arrivalAirport = new Airport("AP161");

        // Add cities served by airports
        City cityAA = new City();
        City cityAB = new City();
        departureAirport.addCity(cityAA);
        arrivalAirport.addCity(cityAB);

        Flight flight = new Flight("F401", new GregorianCalendar(2025, Calendar.DECEMBER, 10, 11, 0).getTime(),
                new GregorianCalendar(2025, Calendar.DECEMBER, 10, 15, 0).getTime(), departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        Booking booking = new Booking(customer);
        Reservation reservation = new Reservation("R401", ReservationStatus.PENDING, new Passenger("P9"), flight);
        booking.setReservations(Collections.singletonList(reservation));
        customer.setBookings(Collections.singletonList(booking));

        Date now = new GregorianCalendar(2025, Calendar.NOVEMBER, 1, 9, 0).getTime();

        // Invoke method
        boolean result = customer.confirm("R401", now);

        // Assertions
        assertTrue("Failed to confirm pending reservation", result);
        assertEquals("Reservation status mismatch", ReservationStatus.CONFIRMED, reservation.getStatus());
    }

    @Test
    public void testCancelConfirmedReservation() {
        // Setup for Test Case 2
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP170");
        Airport arrivalAirport = new Airport("AP171");

        // Add cities served by airports
        City cityAC = new City();
        City cityAD = new City();

        departureAirport.addCity(cityAC);
        arrivalAirport.addCity(cityAD);

        Flight flight = new Flight("F402", new GregorianCalendar(2025, Calendar.DECEMBER, 15, 15, 0).getTime(), null,
                departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer = new Customer();
        Booking booking = new Booking(customer);
        Reservation reservation = new Reservation("R402", ReservationStatus.CONFIRMED, new Passenger("P10"), flight);
        booking.setReservations(Collections.singletonList(reservation));
        customer.setBookings(Collections.singletonList(booking));

        Date now = new GregorianCalendar(2025, Calendar.DECEMBER, 1, 12, 0).getTime();

        // Invoke method
        boolean result = customer.cancel("R402", now);

        // Assertions
        assertTrue("Failed to cancel confirmed reservation", result);
        assertEquals("Reservation status mismatch", ReservationStatus.CANCELED, reservation.getStatus());
    }

    @Test
    public void testFlightDepartedBlocksConfirmation() {
        // Setup for Test Case 3
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP180");
        Airport arrivalAirport = new Airport("AP181");

        // Add cities served by airports
        City cityAE = new City();
        City cityAF = new City();

        departureAirport.addCity(cityAE);
        arrivalAirport.addCity(cityAF);

        Flight flight = new Flight("F403", new GregorianCalendar(2025, Calendar.JANUARY, 5, 6, 0).getTime(), null,
                departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Reservation reservation = new Reservation("R403", ReservationStatus.PENDING, new Passenger("P11"), flight);

        Date now = new GregorianCalendar(2025, Calendar.JANUARY, 5, 7, 0).getTime();

        // Invoke method
        Customer customer = new Customer();
        customer.setBookings(Arrays.asList(new Booking(customer) {
            {
                setReservations(Collections.singletonList(reservation));
            }
        }));

        boolean result = customer.confirm(reservation.getId(), now);

        // Assertions
        assertFalse("Confirmed reservation after flight departure", result);
        assertEquals("Reservation status should remain unchanged", ReservationStatus.PENDING, reservation.getStatus());
    }

    @Test
    public void testClosedFlightBlocksCancellation() {
        // Setup for Test Case 4
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP190");
        Airport arrivalAirport = new Airport("AP191");

        // Add cities served by airports
        City cityAG = new City();
        City cityAH = new City();

        departureAirport.addCity(cityAG);
        arrivalAirport.addCity(cityAH);

        Flight flight = new Flight("F404", new GregorianCalendar(2025, Calendar.FEBRUARY, 1, 9, 0).getTime(), null,
                departureAirport, arrivalAirport);
        flight.setOpenForBooking(false);
        airline.addFlight(flight);

        Reservation reservation = new Reservation("R404", ReservationStatus.CONFIRMED, new Passenger("P12"), flight);

        Date now = new GregorianCalendar(2025, Calendar.JANUARY, 20, 8, 0).getTime();

        // Invoke method
        Customer customer = new Customer();
        customer.setBookings(Arrays.asList(new Booking(customer) {
            {
                setReservations(Collections.singletonList(reservation));
            }
        }));

        boolean result = customer.cancel(reservation.getId(), now);

        // Assertions
        assertFalse("Canceled reservation on closed flight", result);
        assertEquals("Reservation status should remain unchanged", ReservationStatus.CONFIRMED,
                reservation.getStatus());
    }

    @Test
    public void testUnknownReservationIdentifier() {
        // Setup for Test Case 5
        Airline airline = new Airline();
        Airport departureAirport = new Airport("AP200");
        Airport arrivalAirport = new Airport("AP201");

        // Add cities served by airports
        City cityAI = new City();
        City cityAJ = new City();

        departureAirport.addCity(cityAI);
        arrivalAirport.addCity(cityAJ);

        Flight flight = new Flight("F405", new GregorianCalendar(2025, Calendar.MARCH, 10, 10, 0).getTime(), null,
                departureAirport, arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Customer customer1 = new Customer();
        Booking booking1 = new Booking(customer1);
        Reservation reservation1 = new Reservation("R405", ReservationStatus.PENDING, new Passenger("P13"), flight);
        booking1.setReservations(Collections.singletonList(reservation1));
        customer1.setBookings(Collections.singletonList(booking1));

        Customer customer2 = new Customer();
        Booking booking2 = new Booking(customer2);
        Reservation reservation2 = new Reservation("R406", ReservationStatus.PENDING, new Passenger("P14"), flight);
        booking2.setReservations(Collections.singletonList(reservation2));
        customer2.setBookings(Collections.singletonList(booking2));

        Date now = new GregorianCalendar(2025, Calendar.FEBRUARY, 15, 9, 0).getTime();

        // Invoke method
        boolean result = customer1.confirm("R406", now);

        // Assertions
        assertFalse("Confirmed reservation with unknown identifier", result);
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