import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class TapeAvailabilityTest {

    private Customer customer;
    private Tape tape;
    private VideoRental rental;
    
    @Test
    public void tc1_TapeIsAvailable() {
        // Setup
        tape = new Tape();
        tape.setId("T001");

        Date currentDate = new Date(2025 - 1900, 1 - 1, 1); // January 1, 2025 (Year is offset by 1900 in Date constructor)

        // Execution
        boolean isAvailable = tape.isAvailable(currentDate);

        // Assertions
        assertTrue("Tape availability should be true", isAvailable);
    }

    @Test
    public void tc2_TapeIsRentedOut() {
        // Setup
        tape = new Tape();
        tape.setId("T002");
        
        customer = new Customer();
        customer.setId("C001");

        Date dueDate = new Date(2025 - 1900, 1 - 1, 5); // January 5, 2025
        rental = new VideoRental(customer, tape, dueDate);

        Date currentDate = new Date(2025 - 1900, 1 - 1, 1); // January 1, 2025

        // Execution
        boolean isAvailable = tape.isAvailable(currentDate);

        // Assertions
        assertFalse("Tape availability should be false", isAvailable);
    }

    @Test
    public void tc3_TapeWasRentedButReturned() {
        // Setup
        tape = new Tape();
        tape.setId("T003");
        
        customer = new Customer();
        customer.setId("C002");

        Date returnDate = new Date(2024 - 1900, 12 - 1, 31); // December 31, 2024
        rental = new VideoRental(customer, tape, returnDate);
        rental.setReturnDate(returnDate);

        Date currentDate = new Date(2025 - 1900, 1 - 1, 1); // January 1, 2025

        // Execution
        boolean isAvailable = tape.isAvailable(currentDate);

        // Assertions
        assertTrue("Tape availability should be true", isAvailable);
    }

    @Test
    public void tc4_TapeExistsButHasOverdueRental() {
        // Setup
        tape = new Tape();
        tape.setId("T004");
        
        customer = new Customer();
        customer.setId("C003");

        Date dueDate = new Date(2025 - 1900, 1 - 1, 1); // January 1, 2025
        rental = new VideoRental(customer, tape, dueDate);

        Date currentDate = new Date(2025 - 1900, 1 - 1, 10); // January 10, 2025

        // Execution
        boolean isAvailable = tape.isAvailable(currentDate);

        // Assertions
        assertFalse("Tape availability should be false", isAvailable);
    }

    @Test
    public void tc5_TapeWasRentedMultipleTimes() {
        // Setup for first creation
        tape = new Tape();
        tape.setId("T005");

        customer = new Customer();
        customer.setId("C004");

        Date returnDate = new Date(2025 - 1900, 1 - 1, 1); // January 1, 2025
        VideoRental firstRental = new VideoRental(customer, tape, returnDate);
        firstRental.setReturnDate(returnDate);

        Date currentDate = new Date(2025 - 1900, 1 - 1, 10); // January 10, 2025

        // Execution for first rental
        boolean isFirstRentalAvailable = tape.isAvailable(currentDate);

        // Assertions for first creation
        assertTrue("Tape availability for first creation should be true", isFirstRentalAvailable);

        // Setup for second creation
        customer = new Customer();
        customer.setId("C005");

        Date dueDate = new Date(2025 - 1900, 1 - 1, 15); // January 15, 2025
        VideoRental secondRental = new VideoRental(customer, tape, dueDate);

        // Execution for second rental
        boolean isSecondRentalAvailable = tape.isAvailable(currentDate);

        // Assertions for second creation
        assertFalse("Tape availability for second creation should be false", isSecondRentalAvailable);
    }
}

/*
compile_result:
注: D:\eclipse-workshop\testCase\src\test\java\TapeAvailabilityTest.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。



run_result:
JUnit version 4.13.2
.....
Time: 0.017

OK (5 tests)


*/