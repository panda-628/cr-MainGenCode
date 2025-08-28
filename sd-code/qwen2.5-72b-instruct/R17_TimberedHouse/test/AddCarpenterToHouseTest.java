import static org.junit.Assert.*;
import org.junit.Test;
public class AddCarpenterToHouseTest {
    @Test
    public void testFreeCarpenterJoinsHouse() {
        House h001 = House.createHouse("H001", 6, 2, 7, 300, 1_500);
        Carpenter c01 = new Carpenter("C01", "Peter", 30);

        assertNotNull("House creation must succeed", h001);
        boolean result = h001.addCarpenter(c01);

        assertTrue("Addition should succeed", result);
        assertTrue("House must list the carpenter", h001.getCarpenters().contains(c01));
        assertEquals("Carpenter must be assigned to the house", h001, c01.getAssignedHouse());
    }
    @Test
    public void testCarpenterAlreadyAssignedElsewhere() {
        House h002 = House.createHouse("H002", 5, 1, 6, 260, 1_200);
        House h003 = House.createHouse("H003", 7, 2, 8, 310, 1_400);
        Carpenter c02 = new Carpenter("C02", "Maria", 28);

        assertNotNull(h002);
        assertNotNull(h003);

        assertTrue("Initial assignment should succeed", h003.addCarpenter(c02));
        boolean result = h002.addCarpenter(c02);

        assertFalse("Re‑assignment should fail", result);
        assertFalse("h002 must not list the carpenter", h002.getCarpenters().contains(c02));
        assertEquals("Carpenter must still belong to h003", h003, c02.getAssignedHouse());
    }
    @Test
    public void testDuplicateAssignmentSameHouse() {
        House h004 = House.createHouse("H004", 4, 1, 6, 240, 1_300);
        Carpenter c03 = new Carpenter("C03", "Joseph", 25);

        assertNotNull(h004);

        assertTrue("Initial assignment should succeed", h004.addCarpenter(c03));
        boolean result = h004.addCarpenter(c03);

        assertFalse("Duplicate assignment should fail", result);
        assertEquals("House should still have exactly one carpenter", 1, h004.getCarpenters().size());
    }
    @Test
    public void testSecondCarpenterAddedSuccessfully() {
        House h005 = House.createHouse("H005", 8, 2, 9, 320, 1_600);
        Carpenter c05 = new Carpenter("C05", "Linda", 27);
        Carpenter c04 = new Carpenter("C04", "Alex", 29);

        assertNotNull(h005);

        assertTrue(h005.addCarpenter(c05)); // First carpenter already there
        boolean result = h005.addCarpenter(c04);

        assertTrue("Second carpenter should be added", result);
        assertEquals("House should now have two carpenters", 2, h005.getCarpenters().size());
        assertTrue(h005.getCarpenters().contains(c04));
        assertEquals(h005, c04.getAssignedHouse());
    }
    @Test
    public void testCarpenterFreedThenReassigned() {
        House h006 = House.createHouse("H006", 3, 1, 5, 200, 1_050);
        Carpenter c06 = new Carpenter("C06", "Nina", 26);

        assertNotNull(h006);

        boolean result = h006.addCarpenter(c06);

        assertTrue("Assignment should succeed", result);
        assertTrue(h006.getCarpenters().contains(c06));
        assertEquals(h006, c06.getAssignedHouse());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.025

OK (5 tests)


*/