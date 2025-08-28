
import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

// Other required imports
public class BookingEligibilityTest {

    // Required instance variables
    private Driver driver;
    private Customer customer;
    private Trip trip;
    private Booking booking;

    @Test
    public void tc1_validBookingWithAvailableSeatsAndNoOverlap() throws ParseException {
        // Test logic: "Valid booking with available seats and no overlap"
        driver = new Driver();
        trip = new Trip();
        trip.setDepartureTime("2023-12-25 14:00");
        trip.setArrivalTime("2023-12-25 16:00");
        trip.setNumberOfSeats(5);
        driver.getTrips().add(trip);

        customer = new Customer();
        booking = new Booking();
        booking.setCustomer(customer);
        booking.setTrip(trip);
        booking.setNumberOfSeats(3);
        booking.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-25 11:00"));

        boolean isEligible = booking.isBookingEligible();
        if (isEligible)
            booking.updateTripSeats();

        // Assertions
        assertTrue("Booking eligibility mismatch", isEligible);
        assertEquals("Trip seats not updated correctly", 2, trip.getNumberOfSeats());
    }

    @Test
    public void tc2_bookingDeniedDueToSeatShortage() throws ParseException {
        // Test logic: "Booking denied due to seat shortage"
        driver = new Driver();
        trip = new Trip();
        trip.setDepartureTime("2023-12-25 10:00");
        trip.setArrivalTime("2023-12-25 12:00");
        trip.setNumberOfSeats(2);
        driver.getTrips().add(trip);

        customer = new Customer();
        booking = new Booking();
        booking.setCustomer(customer);
        booking.setTrip(trip);
        booking.setNumberOfSeats(3);
        booking.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-25 07:30"));

        boolean isEligible = booking.isBookingEligible();
        if (isEligible)
            booking.updateTripSeats();

        // Assertions
        assertFalse("Booking eligibility mismatch", isEligible);
        assertEquals("Trip seats not updated correctly", 2, trip.getNumberOfSeats());
    }

    @Test
    public void tc3_bookingDeniedDueToTimeCutoff() throws ParseException {
        // Test logic: "Booking denied due to time cutoff (exactly 2 hours before)"
        trip = new Trip();
        trip.setDepartureTime("2023-12-25 14:00");
        trip.setArrivalTime("2023-12-25 16:00");
        trip.setNumberOfSeats(50);

        customer = new Customer();
        booking = new Booking();
        booking.setCustomer(customer);
        booking.setTrip(trip);
        booking.setNumberOfSeats(3);
        booking.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-25 12:00"));

        boolean isEligible = booking.isBookingEligible();
        if (isEligible)
            booking.updateTripSeats();
        // Assertions
        assertFalse("Booking eligibility mismatch", isEligible);
        assertEquals("Trip seats not updated correctly", 50, trip.getNumberOfSeats());
    }

    @Test
    public void tc4_bookingAllowedWithMultipleNonOverlappingTrips() throws ParseException {
        // Test logic: "Booking allowed with multiple non-overlapping trips"
        trip = new Trip();
        trip.setDepartureTime("2023-12-25 08:00");
        trip.setArrivalTime("2023-12-25 10:00");
        trip.setNumberOfSeats(50);

        customer = new Customer();
        booking = new Booking();
        booking.setCustomer(customer);
        booking.setTrip(trip);
        booking.setNumberOfSeats(2);
        booking.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-23 12:00"));

        customer.getBookings().add(booking);

        Trip trip2 = new Trip();
        trip2.setDepartureTime("2023-12-25 12:00");
        trip2.setArrivalTime("2023-12-25 14:00");
        trip2.setNumberOfSeats(40);

        Booking booking2 = new Booking();
        booking2.setTrip(trip2);
        booking2.setCustomer(customer);
        booking2.setNumberOfSeats(4);
        booking2.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-23 14:00"));

        boolean isEligible = booking2.isBookingEligible();
        if (isEligible)
            booking2.updateTripSeats();
        // Assertions
        assertTrue("Booking eligibility mismatch", isEligible);
        assertEquals("Trip seats not updated correctly", 36, trip2.getNumberOfSeats());
    }

    @Test
    public void tc5_bookingDeniedWhenCustomerHasOverlappingBooking() throws ParseException {
        // Test logic: "Booking denied when customer has overlapping booking"
        trip = new Trip();
        trip.setDepartureTime("2023-12-25 13:00");
        trip.setArrivalTime("2023-12-25 15:00");
        trip.setNumberOfSeats(50);

        customer = new Customer();
        booking = new Booking();
        booking.setTrip(trip);
        booking.setCustomer(customer);
        booking.setNumberOfSeats(2);
        booking.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-23 12:00"));
        customer.getBookings().add(booking);

        Trip trip2 = new Trip();
        trip2.setDepartureTime("2023-12-25 14:00");
        trip2.setArrivalTime("2023-12-25 15:30");
        trip2.setNumberOfSeats(40);
        Booking booking2 = new Booking();
        booking2.setCustomer(customer);
        booking2.setTrip(trip2);
        booking2.setNumberOfSeats(4);
        booking2.setBookingDate(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2023-12-23 14:00"));

        boolean isEligible = booking2.isBookingEligible();
        if (isEligible)
            booking2.updateTripSeats();
        // Assertions
        assertFalse("Booking eligibility mismatch", isEligible);
        assertEquals("Trip seats not updated correctly", 40, trip2.getNumberOfSeats());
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
 * Time: 0.05
 * 
 * OK (5 tests)
 * 
 * 
 */