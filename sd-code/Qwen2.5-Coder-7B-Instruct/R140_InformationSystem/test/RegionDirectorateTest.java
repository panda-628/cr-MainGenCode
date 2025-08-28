import org.junit.Test;
import static org.junit.Assert.*;
public class RegionDirectorateTest {

    // Test Case 1: Valid Directorate Assignment
    @Test
    public void testValidDirectorateAssignment() {
        // Setup
        Region centralRegion = new Region();

        // Action
        boolean result = centralRegion.changeDirectorate("RD-101", "Central Region");

        // Assertions
        assertTrue("Valid directorate assignment should return true", result);
        assertNotNull("Directorate should be set", centralRegion.getDirectorate());
        assertEquals("Directorate code should match", "RD-101", centralRegion.getDirectorate().getCode());
        assertEquals("Directorate wording should match", "Central Region", centralRegion.getDirectorate().getWording());
    }

    // Test Case 2: Duplicate Directorate Assignment (should now return true as per
    // new requirement)
    @Test
    public void testDuplicateDirectorateAssignment() {
        // Setup
        Region northeastRegion = new Region();
        northeastRegion.changeDirectorate("RD-102", "Central Region");

        // Action
        boolean result = northeastRegion.changeDirectorate("RD-103", "Central Region");

        // Assertions
        assertTrue("Changing to different code with same wording should return true", result);
        assertEquals("Directorate code should be updated", "RD-103", northeastRegion.getDirectorate().getCode());
        assertEquals("Directorate wording should remain", "Central Region",
                northeastRegion.getDirectorate().getWording());
    }

    // Test Case 3: Invalid Directorate Code
    @Test
    public void testInvalidDirectorateCode() {
        // Setup
        Region southwestRegion = new Region();

        // Action - null code
        boolean result = southwestRegion.changeDirectorate(null, "Central Region");

        // Assertions
        assertFalse("Null code should return false", result);
        assertNull("Directorate should not be set", southwestRegion.getDirectorate());

        // Additional test for empty code
        result = southwestRegion.changeDirectorate("", "Central Region");
        assertFalse("Empty code should return false", result);
    }

    // Test Case 4: Change Existed Directorate
    @Test
    public void testChangeExistingDirectorate() {
        // Setup
        Region southwestRegion = new Region();
        southwestRegion.changeDirectorate("RD-101", "Central Region");

        // Action
        boolean result = southwestRegion.changeDirectorate("RD-0101", "Central Region");

        // Assertions
        assertTrue("Changing to new valid code should return true", result);
        assertEquals("Directorate code should be updated", "RD-0101", southwestRegion.getDirectorate().getCode());
        assertEquals("Directorate wording should remain", "Central Region",
                southwestRegion.getDirectorate().getWording());
    }

    // Test Case 5: Change Directorate multiple times
    @Test
    public void testMultipleDirectorateChanges() {
        // Setup
        Region southwestRegion = new Region();

        // First change
        boolean firstChange = southwestRegion.changeDirectorate("RD-101", "Central Region");
        assertTrue(firstChange);

        // Second change
        boolean secondChange = southwestRegion.changeDirectorate("RD-0101", "Central Region");
        assertTrue(secondChange);

        // Third change (final test action)
        boolean thirdChange = southwestRegion.changeDirectorate("RD-01010", "West Region");

        // Assertions
        assertTrue("Final change should succeed", thirdChange);
        assertEquals("Final code should match", "RD-01010", southwestRegion.getDirectorate().getCode());
        assertEquals("Final wording should match", "West Region", southwestRegion.getDirectorate().getWording());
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