import static org.junit.Assert.*;
import java.util.*;
public class AgencyPersonnelManagementTest {

    @org.junit.Test
    public void tc1_AddUniquePersonnel() {
        // Setup: Create Agency "A6" and Personnel "P3"
        Agency agencyA6 = new Agency();
        Personnel personnelP3 = new Personnel("P3", "John Doe");

        // Action: Add Personnel "P3" to Agency "A6"
        boolean result = agencyA6.addEmployee(personnelP3);

        // Assertions
        assertTrue("Personnel P3 should be added successfully.", result);
        assertEquals("Agency A6 should have 1 employee.", 1, agencyA6.getEmployees().size());
        assertEquals("Personnel ID mismatch.", "P3", agencyA6.getEmployees().get(0).getId());
    }

    @org.junit.Test
    public void tc2_AddDuplicatePersonnel() {
        // Setup: Create Agency "A7" with existing Personnel "P4"
        Agency agencyA7 = new Agency();
        Personnel personnelP4 = new Personnel("P4", "Jane Smith");
        agencyA7.addEmployee(personnelP4);

        // Action: Attempt to add duplicate Personnel "P4" to Agency "A7"
        boolean result = agencyA7.addEmployee(personnelP4);

        // Assertions
        assertFalse("Attempting to add duplicate personnel P4 should fail.", result);
        assertEquals("Agency A7 should still have 1 employee.", 1, agencyA7.getEmployees().size());
    }

    @org.junit.Test
    public void tc3_RemoveExistingPersonnel() {
        // Setup: Create Agency "A8" with Personnel "P5"
        Agency agencyA8 = new Agency();
        Personnel personnelP5 = new Personnel("P5", "Alice Johnson");
        agencyA8.addEmployee(personnelP5);

        // Action: Remove Personnel "P5"
        boolean result = agencyA8.removeEmployee(personnelP5.getId());

        // Assertions
        assertTrue("Personnel P5 should be removed successfully.", result);
        assertEquals("Agency A8 should have no employees.", 0, agencyA8.getEmployees().size());
    }

    @org.junit.Test
    public void tc4_RemoveFromWrongAgency() {
        // Setup: Create Agency "A9" with Personnel "P6" and empty Agency "A10"
        Agency agencyA9 = new Agency();
        Agency agencyA10 = new Agency();
        Personnel personnelP6 = new Personnel("P6", "Bob Lee");
        agencyA9.addEmployee(personnelP6);

        // Action: Attempt to remove "P6" from Agency "A10"
        boolean result = agencyA10.removeEmployee(personnelP6.getId());

        // Assertions
        assertFalse("Removing P6 from the wrong agency (A10) should fail.", result);
        assertEquals("Agency A9 should still have 1 employee.", 1, agencyA9.getEmployees().size());
        assertEquals("Agency A10 should remain empty.", 0, agencyA10.getEmployees().size());
    }

    @org.junit.Test
    public void tc5_AddAndRemovePersonnel() {
        // Setup: Create Agencies "A6", "A8", "A9", "A16", "A18", "A19"
        Agency agencyA6 = new Agency();
        Agency agencyA8 = new Agency();
        Agency agencyA9 = new Agency();
        Agency agencyA16 = new Agency();
        Agency agencyA18 = new Agency();
        Agency agencyA19 = new Agency();

        // Add Personnel "P3", "P4", "P5" to Agency "A6"
        Personnel personnelP3 = new Personnel("P3", "John Doe");
        Personnel personnelP4 = new Personnel("P4", "Jane Smith");
        Personnel personnelP5 = new Personnel("P5", "Alice Johnson");
        assertTrue("Personnel P3 should be added to A6.", agencyA6.addEmployee(personnelP3));
        assertTrue("Personnel P4 should be added to A6.", agencyA6.addEmployee(personnelP4));
        assertTrue("Personnel P5 should be added to A6.", agencyA6.addEmployee(personnelP5));

        // Attempt to add duplicate Personnel "P3" to Agency "A6"
        assertFalse("Duplicate Personnel P3 should not be added to A6.", agencyA6.addEmployee(personnelP3));

        // Attempt to remove Personnel "P3" from wrong Agency "A16"
        assertFalse("Removing P3 from wrong agency A16 should fail.", agencyA16.removeEmployee(personnelP3.getId()));

        // Remove Personnel "P3" from Agency "A6"
        assertTrue("Personnel P3 should be removed from A6.", agencyA6.removeEmployee(personnelP3.getId()));
        assertEquals("Agency A6 should have 2 employees after removing P3.", 2, agencyA6.getEmployees().size());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.014

OK (5 tests)


*/