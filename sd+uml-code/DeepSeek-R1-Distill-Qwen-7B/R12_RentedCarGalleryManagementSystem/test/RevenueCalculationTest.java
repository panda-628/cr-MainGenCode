import static org.junit.Assert.*;
import org.junit.Test;

import java.util.*;
public class RevenueCalculationTest {
    @Test
    public void tc1_singleRentalCalculation() {
        Store store = new Store();

        // ① Toyota Camry, 100 CNY × 3 天 = 300
        Car camry = new Car();
        camry.setPlate("ABC123");
        camry.setModel("Toyota Camry");
        camry.setDailyPrice(100);
        Rental r1 = new Rental();
        r1.setCar(camry);
        r1.setTotalPrice(100 * 3);

        // ② Honda Civic, 150 × 2 = 300
        Car civic = new Car();
        civic.setPlate("XYZ789");
        civic.setModel("Honda Civic");
        civic.setDailyPrice(150);
        Rental r2 = new Rental();
        r2.setCar(civic);
        r2.setTotalPrice(150 * 2);

        // ③ Ford Focus, 200 × 1 = 200
        Car focus = new Car();
        focus.setPlate("LMN456");
        focus.setModel("Ford Focus");
        focus.setDailyPrice(200);
        Rental r3 = new Rental();
        r3.setCar(focus);
        r3.setTotalPrice(200 * 1);

        store.setRentals(Arrays.asList(r1, r2, r3));

        double revenue = store.calculateTotalRevenue();
        assertEquals(800.0, revenue, 0.001); // 300 + 300 + 200
    }

    @Test
    public void tc2_noRentalsCalculation() {
        Store store = new Store(); // rentals 列表为空
        double revenue = store.calculateTotalRevenue();
        assertEquals(0.0, revenue, 0.001);
    }

    @Test
    public void tc3_sameDailyPriceCalculation() {
        Store store = new Store();

        // Chevrolet Malibu, 120 × 2 = 240
        Car malibu = new Car();
        malibu.setPlate("CAR001");
        malibu.setModel("Chevrolet Malibu");
        malibu.setDailyPrice(120);
        Rental r1 = new Rental();
        r1.setCar(malibu);
        r1.setTotalPrice(120 * 2);

        // Hyundai Elantra, 120 × 4 = 480
        Car elantra = new Car();
        elantra.setPlate("CAR002");
        elantra.setModel("Hyundai Elantra");
        elantra.setDailyPrice(120);
        Rental r2 = new Rental();
        r2.setCar(elantra);
        r2.setTotalPrice(120 * 4);

        store.setRentals(Arrays.asList(r1, r2));

        double revenue = store.calculateTotalRevenue();
        assertEquals(720.0, revenue, 0.001); // 240 + 480
    }

    @Test
    public void tc4_mixedPricesCalculation() {
        Store store = new Store();

        // Mazda 3, 90 × 5 = 450
        Car mazda3 = new Car();
        mazda3.setPlate("SED123");
        mazda3.setModel("Mazda 3");
        mazda3.setDailyPrice(90);
        Rental r1 = new Rental();
        r1.setCar(mazda3);
        r1.setTotalPrice(90 * 5);

        // Kia Sportage, 150 × 3 = 450
        Car sportage = new Car();
        sportage.setPlate("SUV456");
        sportage.setModel("Kia Sportage");
        sportage.setDailyPrice(150);
        Rental r2 = new Rental();
        r2.setCar(sportage);
        r2.setTotalPrice(150 * 3);

        // Ford F-150, 250 × 1 = 250
        Car f150 = new Car();
        f150.setPlate("TRK789");
        f150.setModel("Ford F-150");
        f150.setDailyPrice(250);
        Rental r3 = new Rental();
        r3.setCar(f150);
        r3.setTotalPrice(250 * 1);

        store.setRentals(Arrays.asList(r1, r2, r3));

        double revenue = store.calculateTotalRevenue();
        assertEquals(1150.0, revenue, 0.001); // 450 + 450 + 250
    }

    @Test
    public void tc5_oneDayRentalsCalculation() {
        Store store = new Store();

        // Mini Cooper, 180 × 1 = 180
        Car mini = new Car();
        mini.setPlate("MINI001");
        mini.setModel("Mini Cooper");
        mini.setDailyPrice(180);
        Rental r1 = new Rental();
        r1.setCar(mini);
        r1.setTotalPrice(180 * 1);

        // Harley Davidson, 220 × 1 = 220
        Car harley = new Car();
        harley.setPlate("MOTO002");
        harley.setModel("Harley Davidson");
        harley.setDailyPrice(220);
        Rental r2 = new Rental();
        r2.setCar(harley);
        r2.setTotalPrice(220 * 1);

        store.setRentals(Arrays.asList(r1, r2));

        double revenue = store.calculateTotalRevenue();
        assertEquals(400.0, revenue, 0.001); // 180 + 220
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
 * Time: 0.012
 * 
 * OK (5 tests)
 * 
 * 
 */