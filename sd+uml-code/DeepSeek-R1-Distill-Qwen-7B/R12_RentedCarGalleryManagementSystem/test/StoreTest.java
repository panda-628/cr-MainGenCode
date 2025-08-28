// Required imports
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.*;

// Other required imports
public class StoreTest {
    // Test object and data declarations
    private Store store;

    @Before
    public void setUp() {
        // Setup for various test scenarios will be covered in respective test methods
    }

    // Test Case 1: Single Available Car Check
    @Test
    public void testTC1SingleAvailableCar() {
        store = new Store();
        Car car1 = new Car();
        car1.setPlate("ABC123");
        car1.setModel("Toyota Camry");
        car1.setDailyPrice(500);

        Car car2 = new Car();
        car2.setPlate("XYZ789");
        car2.setModel("Honda Accord");
        car2.setDailyPrice(600);

        Car car3 = new Car();
        car3.setPlate("DEF456");
        car3.setModel("Ford Focus");
        car3.setDailyPrice(450);

        store.setCars(Arrays.asList(car1, car2, car3));

        Rental rental = new Rental();
        rental.setCar(car2);
        rental.setBackDate(null); // Mark the car as rented
        store.setRentals(Collections.singletonList(rental));

        List<Car> availableCars = store.identifyAvailableCars();
        assertEquals("Available cars count mismatch", 2, availableCars.size());

        assertEquals("First car plate mismatch", "DEF456", availableCars.get(0).getPlate());
        assertEquals("First car model mismatch", "Ford Focus", availableCars.get(0).getModel());
        assertEquals("First car daily price mismatch", 450, availableCars.get(0).getDailyPrice(), 0.01);

        assertEquals("Second car plate mismatch", "ABC123", availableCars.get(1).getPlate());
        assertEquals("Second car model mismatch", "Toyota Camry", availableCars.get(1).getModel());
        assertEquals("Second car daily price mismatch", 500, availableCars.get(1).getDailyPrice(), 0.01);
    }

    // Test Case 2: All Cars Rented Check
    @Test
    public void testTC2AllCarsRented() {
        store = new Store();
        Car car1 = new Car();
        car1.setPlate("AAA111");
        car1.setModel("Nissan Altima");
        car1.setDailyPrice(600);

        Car car2 = new Car();
        car2.setPlate("BBB222");
        car2.setModel("Chevy Malibu");
        car2.setDailyPrice(700);

        Car car3 = new Car();
        car3.setPlate("CCC333");
        car3.setModel("Kia Optima");
        car3.setDailyPrice(650);

        store.setCars(Arrays.asList(car1, car2, car3));

        Rental rental1 = new Rental();
        rental1.setCar(car1);
        rental1.setBackDate(null);

        Rental rental2 = new Rental();
        rental2.setCar(car2);
        rental2.setBackDate(null);

        Rental rental3 = new Rental();
        rental3.setCar(car3);
        rental3.setBackDate(null);

        store.setRentals(Arrays.asList(rental1, rental2, rental3));

        List<Car> availableCars = store.identifyAvailableCars();
        assertTrue("Expected no available cars, but found some.", availableCars.isEmpty());
    }

    // Test Case 3: Multiple Cars with Different Rental Status
    @Test
    public void testTC3MultipleCarsDifferentStatus() {
        store = new Store();
        Car car1 = new Car();
        car1.setPlate("LMN456");
        car1.setModel("Porsche 911");
        car1.setDailyPrice(1500);

        Car car2 = new Car();
        car2.setPlate("OPQ789");
        car2.setModel("Mercedes Benz");
        car2.setDailyPrice(1200);

        Car car3 = new Car();
        car3.setPlate("RST012");
        car3.setModel("BMW 5 Series");
        car3.setDailyPrice(1300);

        store.setCars(Arrays.asList(car1, car2, car3));

        Rental rental = new Rental();
        rental.setCar(car2);
        rental.setBackDate(null);

        store.setRentals(Collections.singletonList(rental));

        List<Car> availableCars = store.identifyAvailableCars();
        assertEquals("Available cars count mismatch", 2, availableCars.size());

        assertEquals("First car plate mismatch", "RST012", availableCars.get(0).getPlate());
        assertEquals("First car model mismatch", "BMW 5 Series", availableCars.get(0).getModel());
        assertEquals("First car daily price mismatch", 1300, availableCars.get(0).getDailyPrice(), 0.01);

        assertEquals("Second car plate mismatch", "LMN456", availableCars.get(1).getPlate());
        assertEquals("Second car model mismatch", "Porsche 911", availableCars.get(1).getModel());
        assertEquals("Second car daily price mismatch", 1500, availableCars.get(1).getDailyPrice(), 0.01);
    }

    // Test Case 4: No Cars in Store
    @Test
    public void testTC4NoCarsInStore() {
        store = new Store();

        List<Car> availableCars = store.identifyAvailableCars();
        assertTrue("Expected no available cars, but found some.", availableCars.isEmpty());
    }

    // Test Case 5: Single Car Rented and One Available
    @Test
    public void testTC5SingleCarRentedOneAvailable() {
        store = new Store();
        Car car1 = new Car();
        car1.setPlate("GHI789");
        car1.setModel("Subaru Impreza");
        car1.setDailyPrice(400);

        Car car2 = new Car();
        car2.setPlate("JKL012");
        car2.setModel("Mazda 3");
        car2.setDailyPrice(350);

        store.setCars(Arrays.asList(car1, car2));

        Rental rental = new Rental();
        rental.setCar(car1);
        rental.setBackDate(null);

        store.setRentals(Collections.singletonList(rental));

        List<Car> availableCars = store.identifyAvailableCars();
        assertEquals("Available cars count mismatch", 1, availableCars.size());

        assertEquals("Available car plate mismatch", "JKL012", availableCars.get(0).getPlate());
        assertEquals("Available car model mismatch", "Mazda 3", availableCars.get(0).getModel());
        assertEquals("Available car daily price mismatch", 350, availableCars.get(0).getDailyPrice(), 0.01);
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