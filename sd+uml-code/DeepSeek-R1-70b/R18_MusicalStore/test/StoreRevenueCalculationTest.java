import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
// Other required imports
public class StoreRevenueCalculationTest {

    @Test
    public void testSingleRentalCalculation() {
        // Setup
        Store store = new Store();
        Customer customer = new Customer();
        Tape tape = new Tape(9.99);
        tape.setAvailable(false);
        Date dueDate = new GregorianCalendar(2022, Calendar.JANUARY, 10).getTime();
        Rental rental = new Rental(customer, tape, dueDate);
        rental.setActualReturnDate(dueDate); // Tape was returned

        store.setRentals(Arrays.asList(rental));
        
        // Testing: calculateTotalRentalRevenue()
        double totalRevenue = store.calculateTotalRentalRevenue();

        // Assertions
        assertEquals("Total revenue mismatch", 9.99, totalRevenue, 0.01);
    }

    @Test
    public void testMultipleRentalsWithDifferentPrices() {
        // Setup
        Store store = new Store();
        Customer customer = new Customer();

        Tape tape1 = new Tape(12.50);
        tape1.setAvailable(false);
        Rental rental1 = new Rental(customer, tape1, new Date());
        rental1.setActualReturnDate(new Date());

        Tape tape2 = new Tape(8.75);
        tape2.setAvailable(false);
        Rental rental2 = new Rental(customer, tape2, new Date());
        rental2.setActualReturnDate(new Date());

        Tape tape3 = new Tape(15.00);
        tape3.setAvailable(false);
        Rental rental3 = new Rental(customer, tape3, new Date());
        rental3.setActualReturnDate(new Date());

        store.setRentals(Arrays.asList(rental1, rental2, rental3));

        // Testing: calculateTotalRentalRevenue()
        double totalRevenue = store.calculateTotalRentalRevenue();

        // Assertions
        assertEquals("Total revenue mismatch", 36.25, totalRevenue, 0.01);
    }
    
    @Test
    public void testEmptyStoreCalculation() {
        // Setup
        Store store = new Store();
        
        // Testing: calculateTotalRentalRevenue()
        double totalRevenue = store.calculateTotalRentalRevenue();

        // Assertions
        assertEquals("Total revenue for empty store mismatch", 0.00, totalRevenue, 0.01);
    }

    @Test
    public void testRentalWithZeroPriceTape() {
        // Setup
        Store store = new Store();
        Customer customer = new Customer();

        Tape tape1 = new Tape(0.00);
        tape1.setAvailable(false);
        Rental rental1 = new Rental(customer, tape1, new Date());
        rental1.setActualReturnDate(new Date());

        Tape tape2 = new Tape(19.99);
        tape2.setAvailable(false);
        Rental rental2 = new Rental(customer, tape2, new Date());
        rental2.setActualReturnDate(new Date());

        store.setRentals(Arrays.asList(rental1, rental2));

        // Testing: calculateTotalRentalRevenue()
        double totalRevenue = store.calculateTotalRentalRevenue();

        // Assertions
        assertEquals("Total revenue with zero price tapes mismatch", 19.99, totalRevenue, 0.01);
    }

    @Test
    public void testLargeVolumeRentalsCalculation() {
        // Setup
        Store store = new Store();
        List<Rental> rentals = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 1000; i++) {
            double randomPrice = 5.00 + (15.00 * rand.nextDouble());
            Tape tape = new Tape(randomPrice);
            tape.setAvailable(false);
            Rental rental = new Rental(new Customer(), tape, new Date());
            rental.setActualReturnDate(new Date());
            rentals.add(rental);
        }

        store.setRentals(rentals);

        // Testing: calculateTotalRentalRevenue()
        double totalRevenue = store.calculateTotalRentalRevenue();

        // Verification: Sum matches and it's correctly rounded
        double expectedRevenue = rentals.stream().mapToDouble(r -> r.getTape().getPrice()).sum();
        assertEquals("Total revenue for large volume mismatch", expectedRevenue, totalRevenue, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.032

OK (5 tests)


*/