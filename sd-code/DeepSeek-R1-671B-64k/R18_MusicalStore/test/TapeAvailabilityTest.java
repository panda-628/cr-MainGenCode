import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Other required imports
public class TapeAvailabilityTest {

    @Test
    public void tc1_NewStoreInventory() {
        // Test logic
        Store store = new Store();
        List<Tape> tapes = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            tapes.add(new Tape(10.0)); // Assuming each tape costs 10.0
        }
        store.setTapes(tapes);

        // Assertions
        assertEquals("Expected 5 available tapes in a new store", 5, store.getNumberOfAvailableTapes());
    }

    @Test
    public void tc2_FullyRentedStore() {
        // Test logic
        Store store = new Store();
        List<Tape> tapes = new ArrayList<>();
        List<Rental> rentals = new ArrayList<>();
        Customer customer = new Customer();
        
        for (int i = 0; i < 3; i++) {
            Tape tape = new Tape(10.0);
            tape.setAvailable(false);
            tapes.add(tape);
            rentals.add(new Rental(customer, tape, new Date())); // Rental created, assume due date is today
        }

        store.setTapes(tapes);
        store.setRentals(rentals);

        // Assertions
        assertEquals("Expected 0 available tapes when all tapes are rented", 0, store.getNumberOfAvailableTapes());
    }

    @Test
    public void tc3_MixedAvailability() {
        // Test logic
        Store store = new Store();
        List<Tape> tapes = new ArrayList<>();
        
        for (int i = 0; i < 10; i++) {
            Tape tape = new Tape(10.0);
            if (i < 4) {
                tape.setAvailable(false);
            }
            tapes.add(tape);
        }

        store.setTapes(tapes);

        // Assertions
        assertEquals("Expected 6 available tapes with mixed availability", 6, store.getNumberOfAvailableTapes());
    }

    @Test
    public void tc4_EmptyInventory() {
        // Test logic
        Store store = new Store();

        // Assertions
        assertEquals("Expected 0 available tapes when inventory is empty", 0, store.getNumberOfAvailableTapes());
    }

    @Test
    public void tc5_AvailabilityAfterReturn() {
        // Test logic
        Store store = new Store();
        List<Tape> tapes = new ArrayList<>();
        Tape tape = new Tape(10.0);
        tape.setAvailable(false); // Tape initially rented out
        
        tapes.add(tape);
        store.setTapes(tapes);

        Rental rental = new Rental(new Customer(), tape, new Date());
        store.recordRental(rental);

        // Simulate tape return
        tape.setAvailable(true);

        // Assertions
        assertEquals("Expected 1 available tape after return", 1, store.getNumberOfAvailableTapes());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.012

OK (5 tests)


*/