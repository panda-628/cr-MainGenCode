import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class RemoveCarpenterTest {

    @Test
    public void tc1_removeExistingCarpenter() {
        // Setup
        House house = House.createHouse("H101", 6, 2, 8, 300, 1400);
        Carpenter peter = new Carpenter("C01", "Peter", 30);
        Carpenter maria = new Carpenter("C02", "Maria", 28);
        house.addCarpenter(peter);
        house.addCarpenter(maria);

        // Test
        boolean result = house.removeCarpenter("C01");

        // Verify
        assertTrue(result);
        assertEquals(1, house.getCarpenters().size());
        assertFalse(house.getCarpenters().contains(peter));
        assertNull(peter.getAssignedHouse());
    }

    @Test
    public void tc2_attemptToRemoveCarpenterNotPresent() {
        // Setup
        House house = House.createHouse("H102", 6, 2, 8, 300, 1400);
        Carpenter peter = new Carpenter("C01", "Peter", 30);
        Carpenter maria = new Carpenter("C02", "Maria", 28);
        house.addCarpenter(peter);
        house.addCarpenter(maria);
        Carpenter joseph = new Carpenter("C03", "Joseph", 25);

        // Test
        boolean result = house.removeCarpenter("C03");

        // Verify
        assertFalse(result);
        assertEquals(2, house.getCarpenters().size());
    }

    @Test
    public void tc3_removeOnlyCarpenterWithHammer() {
        // Setup
        House house = House.createHouse("H103", 4, 1, 6, 240, 1300);
        Carpenter alex = new Carpenter("C04", "Alex", 29);
        Hammer h001 = new Hammer();
        alex.useHammer(h001);
        house.addCarpenter(alex);

        // Test
        boolean result = house.removeCarpenter("C04");

        // Verify
        assertTrue(result);
        assertTrue(house.getCarpenters().isEmpty());
        assertNull(alex.getAssignedHouse());
        assertSame(h001, alex.getHammer()); // Verify tool remains
    }

    @Test
    public void tc4_removeAlreadyDetachedCarpenter() {
        // Setup
        House house = House.createHouse("H104", 6, 2, 6, 240, 2000);
        Carpenter alex = new Carpenter("C04", "Alex", 29);

        // Test
        boolean result = house.removeCarpenter("C04");

        // Verify
        assertFalse(result);
    }

    @Test
    public void tc5_removeCarpenterFromWrongHouse() {
        // Setup
        House house108 = House.createHouse("H108", 6, 2, 6, 240, 2000);
        House house109 = House.createHouse("H109", 4, 1, 5, 240, 2000);

        Carpenter zamda = new Carpenter("C06", "Zamda", 30);
        Saw s002 = new Saw();
        zamda.useSaw(s002);
        house108.addCarpenter(zamda);

        Carpenter linda = new Carpenter("C09", "Linda", 27);
        house109.addCarpenter(linda);

        // Test
        boolean result = house108.removeCarpenter("C09");

        // Verify
        assertFalse(result);
        assertEquals(1, house108.getCarpenters().size());
        assertTrue(house108.getCarpenters().contains(zamda));
        assertEquals(house109, linda.getAssignedHouse());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.02

OK (5 tests)


*/