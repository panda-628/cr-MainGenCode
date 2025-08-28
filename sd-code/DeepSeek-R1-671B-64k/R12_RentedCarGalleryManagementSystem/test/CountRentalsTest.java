import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class CountRentalsTest {
    private Store store;

    @Test
    public void testTC1CountRentalsForSingleCustomer() {
        store = new Store();
        Customer customer = new Customer();
        customer.setName("John");
        customer.setSurname("Doe");

        Car car1 = new Car();
        car1.setPlate("ABC123");
        Car car2 = new Car();
        car2.setPlate("XYZ456");
        Car car3 = new Car();
        car3.setPlate("LMN789");

        Rental rental1 = new Rental();
        rental1.setCustomer(customer);
        rental1.setCar(car1);

        Rental rental2 = new Rental();
        rental2.setCustomer(customer);
        rental2.setCar(car2);

        Rental rental3 = new Rental();
        rental3.setCustomer(customer);
        rental3.setCar(car3);

        store.setRentals(Arrays.asList(rental1, rental2, rental3));

        Map<Customer, Integer> rentalCount = store.countCarsRentedPerCustomer();
        assertEquals("Count mismatch for single customer rentals",
                3, rentalCount.get(customer).intValue());
    }

    @Test
    public void testTC2CountRentalsForMultipleCustomers() {
        store = new Store();
        Customer customer1 = new Customer();
        customer1.setName("John");
        customer1.setSurname("Doe");

        Customer customer2 = new Customer();
        customer2.setName("Jane");
        customer2.setSurname("Smith");

        Car car1 = new Car();
        car1.setPlate("ABC123");
        Car car2 = new Car();
        car2.setPlate("XYZ456");
        Car car3 = new Car();
        car3.setPlate("LMN789");

        Rental rental1 = new Rental();
        rental1.setCustomer(customer1);
        rental1.setCar(car1);

        Rental rental2 = new Rental();
        rental2.setCustomer(customer1);
        rental2.setCar(car2);

        Rental rental3 = new Rental();
        rental3.setCustomer(customer2);
        rental3.setCar(car3);

        store.setRentals(Arrays.asList(rental1, rental2, rental3));

        Map<Customer, Integer> rentalCount = store.countCarsRentedPerCustomer();
        assertEquals("Count mismatch for customer1 rentals",
                2, rentalCount.get(customer1).intValue());
        assertEquals("Count mismatch for customer2 rentals",
                1, rentalCount.get(customer2).intValue());
    }

    @Test
    public void testTC3CountRentalsWithNoRecords() {
        store = new Store();
        Customer customer = new Customer();
        customer.setName("Alex");
        customer.setSurname("Brown");

        Map<Customer, Integer> rentalCount = store.countCarsRentedPerCustomer();
        assertEquals("Count should be 0 for customer with no rentals",
                0, rentalCount.getOrDefault(customer, 0).intValue());
    }

    @Test
    public void testTC4CountRentalsIncludingReturnedCars() {
        store = new Store();
        Customer customer = new Customer();
        customer.setName("Charlie");
        customer.setSurname("Johnson");

        Car car1 = new Car();
        car1.setPlate("ABC123");
        Car car2 = new Car();
        car2.setPlate("XYZ456");

        Rental rental1 = new Rental();
        rental1.setCustomer(customer);
        rental1.setCar(car1);
        rental1.setBackDate(new Date()); // Mark as returned

        Rental rental2 = new Rental();
        rental2.setCustomer(customer);
        rental2.setCar(car2); // Not returned

        store.setRentals(Arrays.asList(rental1, rental2));

        Map<Customer, Integer> rentalCount = store.countCarsRentedPerCustomer();
        assertEquals("Returned cars should still be counted",
                2, rentalCount.get(customer).intValue());
    }

    @Test
    public void testTC5CountRentalsForCustomerWithOverdueCars() {
        store = new Store();
        Customer customer = new Customer();
        customer.setName("Eva");
        customer.setSurname("Davis");

        Car car = new Car();
        car.setPlate("ABC123");

        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setCar(car);

        // Set due date to past
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -1);
        rental.setDueDate(cal.getTime());
        rental.setBackDate(null); // Not returned

        store.setRentals(Collections.singletonList(rental));

        Map<Customer, Integer> rentalCount = store.countCarsRentedPerCustomer();
        assertEquals("Overdue rental should still be counted",
                1, rentalCount.get(customer).intValue());

        // Verify overdue status
        assertTrue("Rental should be overdue",
                rental.getBackDate() == null && new Date().after(rental.getDueDate()));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.037

OK (5 tests)


*/