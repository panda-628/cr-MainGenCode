import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class RegionManagementTest {

    @Test
    public void tc1_AddUniqueAgencyToRegion() {
        // Test Case 1: Add Unique Agency to Region

        // Setup: Create Region "North" with no agencies
        Region region = new Region();
        region.setDirectorate(new RegionalDirectorate());
        region.setAgencies(new ArrayList<>());

        // Prepare Agency "A1"
        Agency agencyA1 = new Agency();

        // Action: Add Agency "A1" to Region "North"
        boolean result = region.addAgency(agencyA1);

        // Assertions
        assertTrue("Adding unique agency should return true", result);
        assertEquals("Region should have one agency after addition", 1, region.getAgencies().size());
        assertSame("Added agency should match expected agency", agencyA1, region.getAgencies().get(0));
    }

    @Test
    public void tc2_AddDuplicateAgencyToSameRegion() {
        // Test Case 2: Add Duplicate Agency to Same Region

        // Setup: Create Region "East" with existing Agency "A2"
        Region region = new Region();
        region.setDirectorate(new RegionalDirectorate());
        Agency agencyA2 = new Agency();
        region.addAgency(agencyA2);

        // Action: Attempt to add Agency "A2" to Region "East"
        boolean result = region.addAgency(agencyA2);

        // Assertions
        assertFalse("Adding duplicate agency should return false", result);
        assertEquals("Region should still have one agency after duplicate addition attempt", 1,
                region.getAgencies().size());
    }

    @Test
    public void tc3_RemoveExistingAgencyWithPersonnel() {
        // Test Case 3: Remove Existing Agency with Personnel

        // Setup: Create Region "West" with Agency "A3"
        Region region = new Region();
        region.setDirectorate(new RegionalDirectorate());
        Agency agencyA3 = new Agency();
        region.addAgency(agencyA3);

        // Add Personnel "P1" and "P2" to Agency "A3"
        Personnel p1 = new Personnel("P1", "John Doe");
        Personnel p2 = new Personnel("P2", "Jane Smith");
        agencyA3.addEmployee(p1);
        agencyA3.addEmployee(p2);

        // Action: Remove Agency "A3" from Region "West"
        boolean result = region.removeAgency(agencyA3);

        // Assertions
        assertTrue("Removing existing agency should return true", result);
        assertEquals("Region should have no agencies after removal", 0, region.getAgencies().size());
    }

    @Test
    public void tc4_RemoveNonExistentAgency() {
        // Test Case 4: Remove Non-Existent Agency

        // Setup: Create Region "South" with Agency "A4"
        Region regionSouth = new Region();
        regionSouth.setDirectorate(new RegionalDirectorate());
        Agency agencyA4 = new Agency();

        regionSouth.addAgency(agencyA4);

        // Attempt to remove a non-existent agency (not added to region)
        Agency nonExistentAgency = new Agency();
        boolean result = regionSouth.removeAgency(nonExistentAgency);

        // Assertions
        assertFalse("Removing non-existent agency should return false", result);
        assertEquals("Region should still have one agency after failed removal attempt", 1,
                regionSouth.getAgencies().size());
    }

    @Test
    public void tc5_MultipleOperations() {
        // Test Case 5: Multiple operations

        // 1. Create Region "South" with Agency "A4"
        Region regionSouth = new Region();
        regionSouth.setDirectorate(new RegionalDirectorate());
        Agency agencyA4 = new Agency();
        regionSouth.addAgency(agencyA4);

        // 2. Create Region "Weat" with Agency "A5"
        Region regionWeat = new Region();
        regionWeat.setDirectorate(new RegionalDirectorate());
        Agency agencyA5 = new Agency();
        regionWeat.addAgency(agencyA5);

        // 3. Add Agency "A6" to Region "South"
        Agency agencyA6 = new Agency();
        boolean addA6Result = regionSouth.addAgency(agencyA6);
        assertTrue("Adding unique agency A6 should succeed", addA6Result);
        assertEquals("South region should have 2 agencies", 2, regionSouth.getAgencies().size());

        // 4. Add Agency "A7" to Region "Weat"
        Agency agencyA7 = new Agency();
        boolean addA7Result = regionWeat.addAgency(agencyA7);
        assertTrue("Adding unique agency A7 should succeed", addA7Result);
        assertEquals("Weat region should have 2 agencies", 2, regionWeat.getAgencies().size());

        // Action: Remove Agency "A6" from Region "South"
        boolean removeResult = regionSouth.removeAgency(agencyA6);

        // Verify removal
        assertTrue("Removal of existing agency should succeed", removeResult);
        assertEquals("South region should have 1 agency after removal", 1, regionSouth.getAgencies().size());
        assertFalse("South region should no longer contain A6", regionSouth.getAgencies().contains(agencyA6));

        // Verify other regions unaffected
        assertEquals("Weat region should still have 2 agencies", 2, regionWeat.getAgencies().size());
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * ....
 * Time: 0.012
 * 
 * OK (4 tests)
 * 
 * 
 */