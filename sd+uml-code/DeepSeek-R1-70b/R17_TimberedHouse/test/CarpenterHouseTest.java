import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;
public class CarpenterHouseTest {

    @Test
    public void testFreeCarpenterJoinsHouse() {
        // Setup
        House house = new House("H001", 6, 2, 7, 300, 1500);
        Carpenter carpenter = new Carpenter("C01", "Peter", 30);

        // Test logic
        boolean result = house.addCarpenter(carpenter);

        // Assertions
        assertTrue("Carpenter assignment failed", result);
        assertEquals("Carpenter house assignment failed", "H001", carpenter.getAssignedHouse().getHid());
        assertTrue("Carpenter list does not contain the carpenter", house.getCarpenters().contains(carpenter));
    }

    @Test
    public void testCarpenterAlreadyAssignedElsewhere() {
        // Setup
        House house2 = new House("H002", 5, 1, 6, 260, 1200);
        House house3 = new House("H003", 7, 2, 8, 310, 1400);
        Carpenter carpenter = new Carpenter("C02", "Maria", 28);
        house3.addCarpenter(carpenter);  // Assign carpenter to house H003

        // Test logic
        boolean result = house2.addCarpenter(carpenter);

        // Assertions
        assertFalse("Carpenter incorrectly assigned", result);
        assertEquals("Carpenter reassigned incorrectly", "H003", carpenter.getAssignedHouse().getHid());
        assertFalse("House carpenters list incorrectly modified", house2.getCarpenters().contains(carpenter));
    }

    @Test
    public void testDuplicateAssignmentToSameHouse() {
        // Setup
        House house = new House("H004", 4, 1, 6, 240, 1300);
        Carpenter carpenter = new Carpenter("C03", "Joseph", 25);
        house.addCarpenter(carpenter);  // First assign to house H004

        // Test logic
        boolean result = house.addCarpenter(carpenter);

        // Assertions
        assertFalse("Carpenter incorrectly reassigned to the same house", result);
        assertEquals("Carpenter's house assignment is incorrect", "H004", carpenter.getAssignedHouse().getHid());
        assertEquals("Carpenter count mismatch", 1, house.getCarpenters().size());
    }

    @Test
    public void testSecondCarpenterAddedSuccessfully() {
        // Setup
        House house = new House("H005", 8, 2, 9, 320, 1600);
        Carpenter carpenter1 = new Carpenter("C05", "Linda", 27);
        Carpenter carpenter2 = new Carpenter("C04", "Alex", 29);
        
        house.addCarpenter(carpenter1);  // First carpenter added

        // Test logic
        boolean result = house.addCarpenter(carpenter2);

        // Assertions
        assertTrue("Second carpenter not added successfully", result);
        assertEquals("Carpenter's house assignment failed", "H005", carpenter2.getAssignedHouse().getHid());
        assertEquals("Carpenter list mismatch", 2, house.getCarpenters().size());
        assertTrue("Carpenter list does not contain the second carpenter", house.getCarpenters().contains(carpenter2));
    }

    @Test
    public void testCarpenterFreedThenReassigned() {
        // Setup
        House house = new House("H006", 3, 1, 5, 200, 1050);
        Carpenter carpenter = new Carpenter("C06", "Nina", 26);

        house.addCarpenter(carpenter);  // Initial assign
        house.removeCarpenter(carpenter.getCid());  // Remove

        // Test logic
        boolean result = house.addCarpenter(carpenter);

        // Assertions
        assertTrue("Carpenter was not reassigned successfully", result);
        assertEquals("Carpenter's house assignment failed", "H006", carpenter.getAssignedHouse().getHid());
        assertTrue("Carpenter list does not contain the carpenter", house.getCarpenters().contains(carpenter));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.021

OK (5 tests)


*/