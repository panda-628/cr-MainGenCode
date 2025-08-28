import static org.junit.Assert.*;
import org.junit.Test;

import java.util.*;
public class RegionTest {

    // Test Case 1: Multi-Agency Region Calculation
    @Test
    public void testMultiAgencyRegionCalculation() {
        // Setup
        Region metroRegion = new Region();
        Agency a11 = createAgencyWithPersonnel(3);
        Agency a12 = createAgencyWithPersonnel(5);
        Agency a13 = createAgencyWithPersonnel(2);

        metroRegion.addAgency(a11);
        metroRegion.addAgency(a12);
        metroRegion.addAgency(a13);

        // Action & Assert
        assertEquals(10, metroRegion.calculateTotalPersonnel());
    }

    // Test Case 2: Empty Region Calculation
    @Test
    public void testEmptyRegionCalculation() {
        // Setup
        Region ruralRegion = new Region();

        // Action & Assert
        assertEquals(0, ruralRegion.calculateTotalPersonnel());
    }

    // Test Case 3: Single Agency Boundary
    @Test
    public void testSingleAgencyBoundary() {
        // Setup
        Region urbanRegion = new Region();
        Agency a14 = createAgencyWithPersonnel(1);
        urbanRegion.addAgency(a14);

        // Action & Assert
        assertEquals(1, urbanRegion.calculateTotalPersonnel());
    }

    // Test Case 4: Agency Removal Calculation
    @Test
    public void testAgencyRemovalCalculation() {
        // Setup
        Region metroRegion = new Region();
        Agency a11 = createAgencyWithPersonnel(3);
        Agency a12 = createAgencyWithPersonnel(5);
        Agency a13 = createAgencyWithPersonnel(2);

        metroRegion.addAgency(a11);
        metroRegion.addAgency(a12);
        metroRegion.addAgency(a13);

        // Remove agency
        metroRegion.removeAgency(a12);

        // Action & Assert
        assertEquals(5, metroRegion.calculateTotalPersonnel());
    }

    // Test Case 5: Agency Addition Calculation
    @Test
    public void testAgencyAdditionCalculation() {
        // Setup
        Region metroRegion = new Region();
        Agency a11 = createAgencyWithPersonnel(3);
        Agency a12 = createAgencyWithPersonnel(5);
        Agency a13 = createAgencyWithPersonnel(2);
        Agency a1 = createAgencyWithPersonnel(1);

        metroRegion.addAgency(a11);
        metroRegion.addAgency(a12);
        metroRegion.addAgency(a13);

        // Add new agency
        metroRegion.addAgency(a1);

        // Action & Assert
        assertEquals(11, metroRegion.calculateTotalPersonnel());
    }

    // Helper method to create agency with specified number of personnel
    private Agency createAgencyWithPersonnel(int count) {
        Agency agency = new Agency();
        for (int i = 0; i < count; i++) {
            agency.addEmployee(new Personnel("P" + i, "Person " + i));
        }
        return agency;
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.015

OK (5 tests)


*/