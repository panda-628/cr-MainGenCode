// Assuming you are updating the actual class `VideoRental`
// The method expected to be present
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class CustomerAddVideoTapeRentalTest {

    @Test
    public void tc1_SuccessfulRental() {
        Customer customer = new Customer();
        customer.setId("C001");
        createActiveRentals(customer, 5, new Date());

        Tape tape = new Tape();
        tape.setId("T001");

        boolean result = customer.addVideoTapeRental(tape, new Date());
        assertTrue("Rental should succeed", result);
        assertEquals("Customer should have 6 rentals", 6, customer.getRentals().size());
        assertEquals("Tape should have 1 rental", 1, tape.getRentals().size());
    }

    @Test
    public void tc2_CustomerHas20Rentals() {
        Customer customer = new Customer();
        customer.setId("C002");
        createActiveRentals(customer, 20, new Date());

        Tape tape = new Tape();
        tape.setId("T002");

        boolean result = customer.addVideoTapeRental(tape, new Date());
        assertFalse("Rental should fail at max limit", result);
        assertEquals("Customer should still have 20 rentals", 20, customer.getRentals().size());
        assertEquals("Tape should have no rentals", 0, tape.getRentals().size());
    }

    @Test
    public void tc3_CustomerHasOverdueFees() {
        Customer customer = new Customer();
        customer.setId("C003");

        // Create overdue rental (due 1 day ago)
        Tape overdueTape = new Tape();
        Date pastDueDate = new Date(new Date().getTime() - 86400000);
        new VideoRental(customer, overdueTape, pastDueDate);

        Tape tape = new Tape();
        tape.setId("T003");

        boolean result = customer.addVideoTapeRental(tape, new Date());
        assertFalse("Rental should fail with overdue fees", result);
        assertEquals("Customer should have 1 rental", 1, customer.getRentals().size());
        assertEquals("Overdue amount should be 0.50", 0.50, customer.calculateTotalPastDueAmount(new Date()), 0.01);
    }

    @Test
    public void tc4_TapeIsUnavailable() {
        Customer customer = new Customer();
        customer.setId("C004");

        // Create unavailable tape (rented by someone else)
        Tape unavailableTape = new Tape();
        Customer otherCustomer = new Customer();
        new VideoRental(otherCustomer, unavailableTape, new Date());

        boolean result = customer.addVideoTapeRental(unavailableTape, new Date());
        assertFalse("Rental should fail for unavailable tape", result);
        assertEquals("Customer should have no rentals", 0, customer.getRentals().size());
    }

    @Test
    public void tc5_AllConditionsFail() {
        Customer customer = new Customer();
        customer.setId("C005");
        createActiveRentals(customer, 20, new Date());

        // Add overdue rental
        Tape overdueTape = new Tape();
        Date pastDueDate = new Date(new Date().getTime() - 86400000);
        new VideoRental(customer, overdueTape, pastDueDate);

        // Create unavailable tape
        Tape unavailableTape = new Tape();
        Customer otherCustomer = new Customer();
        new VideoRental(otherCustomer, unavailableTape, new Date());

        boolean result = customer.addVideoTapeRental(unavailableTape, new Date());
        assertFalse("Rental should fail all conditions", result);
        assertEquals("Customer should have 21 rentals", 21, customer.getRentals().size());
        assertEquals("Overdue amount should be 0.50", 0.50, customer.calculateTotalPastDueAmount(new Date()), 0.01);
    }

    private void createActiveRentals(Customer customer, int count, Date currentDate) {
        for (int i = 0; i < count; i++) {
            Tape tape = new Tape();
            tape.setId("T_" + i);
            Date dueDate = new Date(currentDate.getTime() + 86400000); // 1 day in future
            new VideoRental(customer, tape, dueDate);
        }
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.016

OK (5 tests)


*/