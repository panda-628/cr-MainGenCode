import static org.junit.Assert.*;
import org.junit.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class RentalTransactionTest {
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    private Date parseDate(String dateStr) {
        try {
            return dateFormat.parse(dateStr);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
    }

    @Test
    public void tc1_NoOverdueFees() {
        // Setup customer with 2 rentals that were returned on time
        Customer customer = new Customer();
        Tape tape1 = new Tape();
        Tape tape2 = new Tape();

        // Rental 1: 2 rental days, returned before due date (no overdue)
        VideoRental rental1 = new VideoRental(customer, tape1, parseDate("2025-01-05"));
        rental1.setReturnDate(parseDate("2025-01-03"));

        // Rental 2: 2 rental days, returned before due date (no overdue)
        VideoRental rental2 = new VideoRental(customer, tape2, parseDate("2025-01-15"));
        rental2.setReturnDate(parseDate("2025-01-12"));

        // Create transaction and add rentals
        RentalTransaction transaction = new RentalTransaction();
        transaction.setCustomer(customer);
        transaction.addRental(rental1);
        transaction.addRental(rental2);

        // Test: (2 + 2) × $1 + $0 overdue fees = $4.00
        double actualTotal = transaction.calculateTotalPrice(4, parseDate("2025-01-20"));
        assertEquals("Total price for on-time rentals should be $4.00",
                4.00, actualTotal, 0.01);
    }

    @Test
    public void tc2_OneOverdueRental() {
        // Setup customer with 1 overdue rental
        Customer customer = new Customer();
        Tape tape = new Tape();

        // Rental: 11 rental days, returned 7 days late ($3.50 overdue fee)
        VideoRental rental = new VideoRental(customer, tape, parseDate("2025-01-05"));
        rental.setReturnDate(parseDate("2025-01-12"));

        RentalTransaction transaction = new RentalTransaction();
        transaction.setCustomer(customer);
        transaction.addRental(rental);

        // Test: 11 × $1 + $3.50 overdue = $14.50
        double actualTotal = transaction.calculateTotalPrice(11, parseDate("2025-01-20"));
        assertEquals("Total price for one overdue rental should be $14.50",
                14.50, actualTotal, 0.01);
    }

    @Test
    public void tc3_MultipleOverdueRentals() {
        // Setup customer with 2 rentals, both overdue
        Customer customer = new Customer();
        Tape tape1 = new Tape();
        Tape tape2 = new Tape();

        // Rental 1: 8 rental days, 4 days overdue ($2.00 fee)
        VideoRental rental1 = new VideoRental(customer, tape1, parseDate("2025-01-05"));
        rental1.setReturnDate(parseDate("2025-01-09"));

        // Rental 2: 8 rental days, 3 days overdue ($1.50 fee)
        VideoRental rental2 = new VideoRental(customer, tape2, parseDate("2025-01-15"));
        rental2.setReturnDate(parseDate("2025-01-18"));

        RentalTransaction transaction = new RentalTransaction();
        transaction.setCustomer(customer);
        transaction.addRental(rental1);
        transaction.addRental(rental2);

        // Test: (8 + 8) × $1 + ($2.00 + $1.50) = $19.50
        double actualTotal = transaction.calculateTotalPrice(16, parseDate("2025-01-20"));
        assertEquals("Total price for multiple overdue rentals should be $19.50",
                19.50, actualTotal, 0.01);
    }

    @Test
    public void tc4_MixedOverdueAndOnTimeRentals() {
        // Setup customer with 1 overdue and 1 on-time rental
        Customer customer = new Customer();
        Tape tape1 = new Tape();
        Tape tape2 = new Tape();

        // Rental 1: 6 rental days, 2 days overdue ($1.00 fee)
        VideoRental rental1 = new VideoRental(customer, tape1, parseDate("2025-01-05"));
        rental1.setReturnDate(parseDate("2025-01-07"));

        // Rental 2: 4 rental days, no overdue
        VideoRental rental2 = new VideoRental(customer, tape2, parseDate("2025-01-15"));
        rental2.setReturnDate(parseDate("2025-01-14"));

        RentalTransaction transaction = new RentalTransaction();
        transaction.setCustomer(customer);
        transaction.addRental(rental1);
        transaction.addRental(rental2);

        // Test: (6 + 4) × $1 + $1.00 = $11.00
        double actualTotal = transaction.calculateTotalPrice(11, parseDate("2025-01-20"));
        assertEquals("Total price for mixed rentals should be $12.00",
                12.00, actualTotal, 0.01);
    }

    @Test
    public void tc5_UnreturnedTapeWithCurrentDateOverdue() {
        // Setup customer with 1 unreturned rental (5 days overdue)
        Customer customer = new Customer();
        Tape tape = new Tape();

        VideoRental rental = new VideoRental(customer, tape, parseDate("2025-01-05"));
        // returnDate remains null (tape not returned)

        RentalTransaction transaction = new RentalTransaction();
        transaction.setCustomer(customer);
        transaction.addRental(rental);

        // Test: 5 days × $1 + $2.50 overdue = $7.50
        double actualTotal = transaction.calculateTotalPrice(5, parseDate("2025-01-10"));
        assertEquals("Total price for unreturned tape should be $7.50",
                7.50, actualTotal, 0.01);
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
 * Time: 0.039
 * 
 * OK (5 tests)
 * 
 * 
 */