
import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class ComputeMonthlyRewardPointsTest {

    private Date createDate(String dateStr) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        return format.parse(dateStr);
    }

    @Test
    public void testPointsCalculationWithMultipleBookings() throws ParseException {
        Customer customer = new Customer();
        MembershipPackage packageWithPoints = new MembershipPackage();
        packageWithPoints.setAwards(new Award[] { Award.POINTS });
        customer.setMembershipPackage(packageWithPoints);

        Trip trip1 = new Trip();
        trip1.setDepartureTime("2023-12-25 12:00");

        Trip trip2 = new Trip();
        trip2.setDepartureTime("2023-12-26 12:00");

        Booking booking1 = new Booking();
        booking1.setNumberOfSeats(2);
        booking1.setBookingDate(createDate("2023-12-01 10:00"));
        booking1.setCustomer(customer);
        booking1.setTrip(trip1);

        Booking booking2 = new Booking();
        booking2.setNumberOfSeats(3);
        booking2.setBookingDate(createDate("2023-12-05 10:00"));
        booking2.setCustomer(customer);
        booking2.setTrip(trip2);

        customer.getBookings().add(booking1);
        customer.getBookings().add(booking2);

        int points = customer.computeMonthlyRewardPoints("2023-12");
        assertEquals("Total points calculation mismatch", 25, points);
    }

    @Test
    public void testZeroPointsWithExpiredBookings() throws ParseException {
        Customer customer = new Customer();
        MembershipPackage packageWithPoints = new MembershipPackage();
        packageWithPoints.setAwards(new Award[] { Award.POINTS });
        customer.setMembershipPackage(packageWithPoints);

        Trip trip = new Trip();
        trip.setDepartureTime("2024-12-26 12:00");

        Booking booking = new Booking();
        booking.setNumberOfSeats(4);
        booking.setBookingDate(createDate("2024-12-01 10:00"));
        booking.setCustomer(customer);
        booking.setTrip(trip);

        customer.getBookings().add(booking);

        int points = customer.computeMonthlyRewardPoints("2023-12");
        assertEquals("Total points calculation mismatch", 0, points);
    }

    @Test
    public void testPartialMonthInclusion() throws ParseException {
        Customer customer = new Customer();
        MembershipPackage packageWithPoints = new MembershipPackage();
        packageWithPoints.setAwards(new Award[] { Award.POINTS });
        customer.setMembershipPackage(packageWithPoints);

        Trip trip = new Trip();
        trip.setDepartureTime("2023-12-25 12:00");

        Booking booking1 = new Booking();
        booking1.setNumberOfSeats(2);
        booking1.setBookingDate(createDate("2023-11-30 10:00"));
        booking1.setCustomer(customer);
        booking1.setTrip(trip);

        Booking booking2 = new Booking();
        booking2.setNumberOfSeats(3);
        booking2.setBookingDate(createDate("2023-12-01 10:00"));
        booking2.setCustomer(customer);
        booking2.setTrip(trip);

        customer.getBookings().add(booking1);
        customer.getBookings().add(booking2);

        int points = customer.computeMonthlyRewardPoints("2023-12");
        assertEquals("Total points calculation mismatch", 15, points);
    }

    @Test
    public void testMultipleSeatsEdgeCase() throws ParseException {
        Customer customer = new Customer();
        MembershipPackage packageWithPoints = new MembershipPackage();
        packageWithPoints.setAwards(new Award[] { Award.POINTS });
        customer.setMembershipPackage(packageWithPoints);

        Trip trip = new Trip();
        trip.setDepartureTime("2024-03-25 12:00");

        Booking booking = new Booking();
        booking.setNumberOfSeats(2);
        booking.setBookingDate(createDate("2023-12-10 10:00"));
        booking.setCustomer(customer);
        booking.setTrip(trip);

        customer.getBookings().add(booking);

        int points = customer.computeMonthlyRewardPoints("2023-12");
        assertEquals("Total points calculation mismatch", 10, points);
    }

    @Test
    public void testLargeSeatQuantity() throws ParseException {
        Customer customer1 = new Customer();
        MembershipPackage packageWithPoints1 = new MembershipPackage();
        packageWithPoints1.setAwards(new Award[] { Award.POINTS });
        customer1.setMembershipPackage(packageWithPoints1);

        Customer customer2 = new Customer();
        MembershipPackage packageWithPoints2 = new MembershipPackage();
        packageWithPoints2.setAwards(new Award[] { Award.POINTS });
        customer2.setMembershipPackage(packageWithPoints2);

        Trip trip1 = new Trip();
        trip1.setDepartureTime("2024-05-25 12:00");

        Trip trip2 = new Trip();
        trip2.setDepartureTime("2024-06-25 12:00");

        Trip trip3 = new Trip();
        trip3.setDepartureTime("2024-07-25 12:00");

        Booking booking1 = new Booking();
        booking1.setNumberOfSeats(50);
        booking1.setBookingDate(createDate("2024-01-10 10:00"));
        booking1.setCustomer(customer1);
        booking1.setTrip(trip1);

        Booking booking2 = new Booking();
        booking2.setNumberOfSeats(50);
        booking2.setBookingDate(createDate("2024-01-15 10:00"));
        booking2.setCustomer(customer1);
        booking2.setTrip(trip2);

        Booking booking3 = new Booking();
        booking3.setNumberOfSeats(50);
        booking3.setBookingDate(createDate("2024-01-10 10:00"));
        booking3.setCustomer(customer2);
        booking3.setTrip(trip3);

        customer1.getBookings().add(booking1);
        customer1.getBookings().add(booking2);
        customer2.getBookings().add(booking3);

        int pointsCustomer1 = customer1.computeMonthlyRewardPoints("2024-01");
        int pointsCustomer2 = customer2.computeMonthlyRewardPoints("2024-01");

        assertEquals("Customer C8 points calculation mismatch", 500, pointsCustomer1);
        assertEquals("Customer C9 points calculation mismatch", 250, pointsCustomer2);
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
 * Time: 0.046
 * 
 * OK (5 tests)
 * 
 * 
 */