
import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
public class CalculateDiscountedTripPriceTest {

    private Trip trip;
    private Customer customer;
    private MembershipPackage membershipPackage;

    @Test
    public void tc1_discountAppliedForEarlyBooking() throws ParseException {
        // Setup for Test Case 1
        trip = new Trip();
        trip.setPrice(100.0);
        trip.setDepartureTime("2023-12-25 08:00");

        customer = new Customer();
        membershipPackage = new MembershipPackage();
        membershipPackage.setAwards(new Award[] { Award.DISCOUNTS });
        customer.setMembershipPackage(membershipPackage);

        // Testing: calculateDiscountedPrice(Customer, String)
        double actualPrice = trip.calculateDiscountedPrice(customer, "2023-12-24 07:00");

        // Assertions
        assertEquals("Expected price after 20% discount for early booking is incorrect", 80.0, actualPrice, 0.01);
    }

    @Test
    public void tc2_discountDeniedForLateBooking() throws ParseException {
        // Setup for Test Case 2
        trip = new Trip();
        trip.setPrice(200.0);
        trip.setDepartureTime("2023-12-25 12:00");

        customer = new Customer();
        membershipPackage = new MembershipPackage();
        membershipPackage.setAwards(new Award[] { Award.DISCOUNTS });
        customer.setMembershipPackage(membershipPackage);

        // Testing: calculateDiscountedPrice(Customer, String)
        double actualPrice = trip.calculateDiscountedPrice(customer, "2023-12-25 10:30");

        // Assertions
        assertEquals("Expected price without discount for late booking is incorrect", 200.0, actualPrice, 0.01);
    }

    @Test
    public void tc3_exact24HourBoundaryForDiscount() throws ParseException {
        // Setup for Test Case 3
        trip = new Trip();
        trip.setPrice(100.0);
        trip.setDepartureTime("2023-12-25 08:00");

        customer = new Customer();
        membershipPackage = new MembershipPackage();
        membershipPackage.setAwards(new Award[] { Award.DISCOUNTS });
        customer.setMembershipPackage(membershipPackage);

        // Testing: calculateDiscountedPrice(Customer, String)
        double actualPrice = trip.calculateDiscountedPrice(customer, "2023-12-24 08:00");

        // Assertions
        assertEquals("Expected price at exact 24-hour boundary is incorrect", 80.0, actualPrice, 0.01);
    }

    @Test
    public void tc4_noDiscountWithoutMembership() throws ParseException {
        // Setup for Test Case 4
        trip = new Trip();
        trip.setPrice(200.0);
        trip.setDepartureTime("2023-12-26 12:00");

        customer = new Customer();
        // No membership package

        // Testing: calculateDiscountedPrice(Customer, String)
        double actualPrice = trip.calculateDiscountedPrice(customer, "2023-12-24 12:00");

        // Assertions
        assertEquals("Expected price without discount due to lack of membership is incorrect", 200.0, actualPrice,
                0.01);
    }

    @Test
    public void tc5_discountAppliesOnlyToEligibleMembershipType() throws ParseException {
        // Setup for Test Case 5
        trip = new Trip();
        trip.setPrice(150.0);
        trip.setDepartureTime("2023-12-25 08:00");

        customer = new Customer();
        membershipPackage = new MembershipPackage();
        membershipPackage.setAwards(new Award[] { Award.CASHBACK }); // No DISCOUNTS award
        customer.setMembershipPackage(membershipPackage);

        // Testing: calculateDiscountedPrice(Customer, String)
        double actualPrice = trip.calculateDiscountedPrice(customer, "2023-12-23 02:00");

        // Assertions
        assertEquals("Expected price without discount due to ineligible membership type is incorrect", 150.0,
                actualPrice, 0.01);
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