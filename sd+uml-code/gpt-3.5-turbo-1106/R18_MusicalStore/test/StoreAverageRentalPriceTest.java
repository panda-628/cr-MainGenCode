import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class StoreAverageRentalPriceTest {
    
    private Store store;
    private List<Customer> customers;
    private List<Tape> tapes;

    // Test Case 1: "Single Rental Average"
    @Test
    public void testSingleRentalAverage() {
        store = new Store();
        
        customers = new ArrayList<>();
        tapes = new ArrayList<>();
        
        // Set up customer and tape
        Customer customer = new Customer();
        Tape tape = new Tape(15.00);
        Rental rental = new Rental(customer, tape, new Date());
        rental.setActualReturnDate(new Date());

        // Add rental to store
        List<Rental> rentals = new ArrayList<>();
        rentals.add(rental);
        store.setRentals(rentals);

        // Calculate and assert average rental price
        assertEquals("Single Rental Average mismatch", 15.00, store.calculateAverageRentalPrice(), 0.01);
    }

    // Test Case 2: "Precision Calculation"
    @Test
    public void testPrecisionCalculation() {
        store = new Store();
        
        customers = new ArrayList<>();
        tapes = new ArrayList<>();
        
        // Set up customers and tapes
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();
        Tape tape1 = new Tape(10.00);
        Tape tape2 = new Tape(20.00);

        Rental rental1 = new Rental(customer1, tape1, new Date());
        rental1.setActualReturnDate(new Date());
        Rental rental2 = new Rental(customer2, tape2, new Date());
        rental2.setActualReturnDate(new Date());

        List<Rental> rentals = new ArrayList<>();
        rentals.add(rental1);
        rentals.add(rental2);
        store.setRentals(rentals);

        // Calculate and assert average rental price
        assertEquals("Precision Calculation mismatch", 15.00, store.calculateAverageRentalPrice(), 0.01);
    }

    // Test Case 3: "Large Sample Average"
    @Test
    public void testLargeSampleAverage() {
        store = new Store();
        
        customers = new ArrayList<>();
        tapes = new ArrayList<>();

        // Create 100 rentals with the same price
        List<Rental> rentals = new ArrayList<>();
        Tape tape = new Tape(10.00);
        for (int i = 0; i < 100; i++) {
            Customer customer = new Customer();
            Rental rental = new Rental(customer, tape, new Date());
            rental.setActualReturnDate(new Date());
            rentals.add(rental);
        }
        store.setRentals(rentals);

        // Calculate and assert average rental price
        assertEquals("Large Sample Average mismatch", 10.00, store.calculateAverageRentalPrice(), 0.01);
    }

    // Test Case 4: "New Store Average"
    @Test
    public void testNewStoreAverage() {
        store = new Store();

        // Set up empty store with no rentals
        store.setRentals(new ArrayList<>());

        // Calculate and assert average rental price
        assertEquals("New Store Average mismatch", 0.0, store.calculateAverageRentalPrice(), 0.01);
    }

    // Test Case 5: "Mixed Price Average"
    @Test
    public void testMixedPriceAverage() {
        store = new Store();
        
        customers = new ArrayList<>();
        tapes = new ArrayList<>();
        
        // Set up customers and tapes
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();
        Customer customer3 = new Customer();
        
        Tape tape1 = new Tape(5.00);
        Tape tape2 = new Tape(10.00);
        Tape tape3 = new Tape(15.00);

        Rental rental1 = new Rental(customer1, tape1, new Date());
        rental1.setActualReturnDate(new Date());
        Rental rental2 = new Rental(customer2, tape2, new Date());
        rental2.setActualReturnDate(new Date());
        Rental rental3 = new Rental(customer3, tape3, new Date());
        rental3.setActualReturnDate(new Date());

        List<Rental> rentals = new ArrayList<>();
        rentals.add(rental1);
        rentals.add(rental2);
        rentals.add(rental3);
        store.setRentals(rentals);

        // Calculate and assert average rental price
        assertEquals("Mixed Price Average mismatch", 10.00, store.calculateAverageRentalPrice(), 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.011

OK (5 tests)


*/