import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
public class VideoRentalSystemTest {

    @Test
    public void tc1_NoRentalsExist() {
        // Test logic for "No rentals exist"
        Customer customer = new Customer();
        customer.setId("C001");

        List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
        assertTrue("Expected no unreturned tapes", unreturnedTapes.isEmpty());
    }

    @Test
    public void tc2_AllTapesReturned() {
        // Test logic for "All tapes returned"
        Customer customer = new Customer();
        customer.setId("C002");

        Tape tape1 = new Tape();
        tape1.setId("T001");

        VideoRental rental1 = new VideoRental(customer, tape1, new Date());
        rental1.setReturnDate(new Date(2025 - 01 - 01)); // rental is returned

        List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
        assertTrue("Expected all tapes to be returned", unreturnedTapes.isEmpty());
    }

    @Test
    public void tc3_OneUnreturnedTape() {
        Customer customer = new Customer();
        customer.setId("C003");

        Tape tape1 = new Tape();
        tape1.setId("T001");

        VideoRental rental1 = new VideoRental(customer, tape1, new Date());
        rental1.setReturnDate(null);

        List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
        assertEquals("Expected one unreturned tape", 1, unreturnedTapes.size());
        assertEquals("Unreturned tape ID mismatch", "T001", unreturnedTapes.get(0).getId());
    }

    @Test
    public void tc4_MixedReturnedUnreturned() {
        // Test logic for "Mixed returned/unreturned"
        Customer customer = new Customer();
        customer.setId("C004");

        Tape tape1 = new Tape();
        tape1.setId("T001");
        Tape tape2 = new Tape();
        tape2.setId("T002");

        VideoRental rental1 = new VideoRental(customer, tape1, new Date());
        rental1.setReturnDate(new Date(2025 - 01 - 01)); // rental is returned
        VideoRental rental2 = new VideoRental(customer, tape2, new Date());
        rental2.setReturnDate(null); // rental is unreturned

        List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
        assertEquals("Expected one unreturned tape", 1, unreturnedTapes.size());
        assertEquals("Unreturned tape ID mismatch", "T002", unreturnedTapes.get(0).getId());
    }

    @Test
    public void tc5_MultipleUnreturnedTapes() {
        // Test logic for "Multiple unreturned tapes"
        Customer customer = new Customer();
        customer.setId("C005");

        Tape tape1 = new Tape();
        tape1.setId("T001");
        Tape tape2 = new Tape();
        tape2.setId("T002");

        VideoRental rental1 = new VideoRental(customer, tape1, new Date());
        rental1.setReturnDate(null); // rental is unreturned
        VideoRental rental2 = new VideoRental(customer, tape2, new Date());
        rental2.setReturnDate(null); // rental is unreturned

        List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
        assertEquals("Expected two unreturned tapes", 2, unreturnedTapes.size());
        assertTrue("Unreturned tapes mismatch",
                unreturnedTapes.stream().anyMatch(tape -> tape.getId().equals("T001")) &&
                        unreturnedTapes.stream().anyMatch(tape -> tape.getId().equals("T002")));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.01

OK (5 tests)


*/