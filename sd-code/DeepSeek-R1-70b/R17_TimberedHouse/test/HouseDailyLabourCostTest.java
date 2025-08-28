import org.junit.Test;
import static org.junit.Assert.*;
public class HouseDailyLabourCostTest {

    @Test
    public void testSingleCarpenter() {
        House h301 = House.createHouse("H301", 4, 1, 6, 250, 1300);
        assertNotNull(h301);

        Carpenter c01 = new Carpenter("C01", "Peter", 20.00);
        assertTrue(h301.addCarpenter(c01));

        double cost = h301.calculateDailyLabourCost();
        assertEquals(160.00, cost, 0.001);
    }

    @Test
    public void testTwoCarpenters() {
        House h302 = House.createHouse("H302", 5, 2, 7, 310, 1450);
        assertNotNull(h302);

        Carpenter c02 = new Carpenter("C02", "Maria", 18.50);
        Carpenter c03 = new Carpenter("C03", "John", 21.00);
        assertTrue(h302.addCarpenter(c02));
        assertTrue(h302.addCarpenter(c03));

        double cost = h302.calculateDailyLabourCost();
        assertEquals(316.00, cost, 0.001);
    }

    @Test
    public void testThreeHighWageCarpentersWithRemoval() {
        House h303 = House.createHouse("H303", 8, 2, 9, 320, 1600);
        assertNotNull(h303);

        Carpenter c05 = new Carpenter("C05", "Alice", 100.00);
        Carpenter c06 = new Carpenter("C06", "Bob", 120.00);
        Carpenter c07 = new Carpenter("C07", "Eve", 80.00);
        assertTrue(h303.addCarpenter(c05));
        assertTrue(h303.addCarpenter(c06));
        assertTrue(h303.addCarpenter(c07));

        // Remove Bob (C06) before calculation
        assertTrue(h303.removeCarpenter("C06"));

        double cost = h303.calculateDailyLabourCost();
        assertEquals(1440.00, cost, 0.001);
    }

    @Test
    public void testFractionalWageRounding() {
        House h304 = House.createHouse("H304", 3, 1, 5, 220, 1050);
        assertNotNull(h304);

        Carpenter c08 = new Carpenter("C08", "Dan", 12.345);
        assertTrue(h304.addCarpenter(c08));

        double cost = h304.calculateDailyLabourCost();
        assertEquals(98.76, cost, 0.001);
    }

    @Test
    public void testRepeatingDecimalWages() {
        House h305 = House.createHouse("H305", 6, 2, 8, 300, 1500);
        assertNotNull(h305);

        Carpenter c09 = new Carpenter("C09", "Grace", 15.333);
        Carpenter c10 = new Carpenter("C10", "Henry", 15.333);
        assertTrue(h305.addCarpenter(c09));
        assertTrue(h305.addCarpenter(c10));

        double cost = h305.calculateDailyLabourCost();
        assertEquals(245.33, cost, 0.001);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.026

OK (5 tests)


*/