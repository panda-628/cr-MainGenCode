import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Test Suite: RegionRetrievePersonnelDetailsTest
public class RegionRetrievePersonnelDetailsTest {

    @Test
    public void tc1_DetailedListingForPopulatedRegion() {
        // Setup
        Region coastal = new Region();
        
        Agency a15 = new Agency();
        Personnel p8 = new Personnel("P8", "Person 8");
        Personnel p9 = new Personnel("P9", "Person 9");
        a15.addEmployee(p8);
        a15.addEmployee(p9);
        
        Agency a16 = new Agency();
        Personnel p10 = new Personnel("P10", "Person 10");
        a16.addEmployee(p10);
        
        coastal.addAgency(a15);
        coastal.addAgency(a16);

        // Action
        Map<Personnel, Agency> personnelDetails = coastal.retrievePersonnelDetails();

        // Assertions
        assertNotNull("Personnel details list should not be null", personnelDetails);
        assertEquals("Total personnel mismatch", 3, personnelDetails.size());
        assertEquals("Wrong agency for P8", a15, personnelDetails.get(p8));
        assertEquals("Wrong agency for P9", a15, personnelDetails.get(p9));
        assertEquals("Wrong agency for P10", a16, personnelDetails.get(p10));
    }

    @Test
    public void tc2_EmptyRegionListing() {
        // Setup
        Region mountain = new Region();

        // Action
        Map<Personnel, Agency> personnelDetails = mountain.retrievePersonnelDetails();

        // Assertions
        assertTrue("Personnel details list should be empty", personnelDetails.isEmpty());
    }

    @Test
    public void tc3_MixedAgencySizes() {
        // Setup
        Region plains = new Region();
        
        Agency a17 = new Agency();
        Personnel p18 = new Personnel("P18", "Person 18");
        Personnel p19 = new Personnel("P19", "Person 19");
        a17.addEmployee(p18);
        a17.addEmployee(p19);
        
        Agency a18 = new Agency(); // No personnel
        
        plains.addAgency(a17);
        plains.addAgency(a18);

        // Action
        Map<Personnel, Agency> personnelDetails = plains.retrievePersonnelDetails();

        // Assertions
        assertNotNull("Personnel details list should not be null", personnelDetails);
        assertEquals("Total personnel mismatch", 2, personnelDetails.size());
        assertEquals("Wrong agency for P18", a17, personnelDetails.get(p18));
        assertEquals("Wrong agency for P19", a17, personnelDetails.get(p19));
    }

    @Test
    public void tc4_EmptyRegionListingAfterPersonnelRemoval() {
        // Setup
        Region mountain = new Region();
        
        Agency a12 = new Agency();
        Personnel p20 = new Personnel("P20", "Person 20");
        a12.addEmployee(p20);
        
        mountain.addAgency(a12);

        // Remove personnel
        boolean removed = a12.removeEmployee("P20");
        assertTrue("Personnel removal should succeed", removed);

        // Action
        Map<Personnel, Agency> personnelDetails = mountain.retrievePersonnelDetails();

        // Assertions
        assertTrue("Personnel details list should be empty after personnel removal", personnelDetails.isEmpty());
    }

    @Test
    public void tc5_RecentlyAddedPersonnelVerification() {
        // Setup
        Region delta = new Region();
        
        Agency a23 = new Agency();
        delta.addAgency(a23);
        
        Personnel p22 = new Personnel("P22", "Person 22");
        Personnel p23 = new Personnel("P23", "Person 23");
        boolean addedP22 = a23.addEmployee(p22);
        boolean addedP23 = a23.addEmployee(p23);
        
        assertTrue("Adding Personnel P22 should succeed", addedP22);
        assertTrue("Adding Personnel P23 should succeed", addedP23);

        // Action
        Map<Personnel, Agency> personnelDetails = delta.retrievePersonnelDetails();

        // Assertions
        assertNotNull("Personnel details list should not be null", personnelDetails);
        assertEquals("Total personnel mismatch", 2, personnelDetails.size());
        assertEquals("Wrong agency for P22", a23, personnelDetails.get(p22));
        assertEquals("Wrong agency for P23", a23, personnelDetails.get(p23));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.013

OK (5 tests)


*/