import java.util.*;
import java.text.ParseException;
import static org.junit.Assert.*;
import org.junit.Test;
public class DriverStopOverlapTest {

    @Test
    public void tc1_sharedStopInIndirectTrips() throws ParseException {
        // Setup for Test Case 1 - Shared stop in indirect trips
        Driver driverD3 = new Driver();

        Trip tripA1 = new Trip();
        List<Stop> stopsA1 = new ArrayList<>();
        stopsA1.add(createStop("CityX"));
        stopsA1.add(createStop("CityY"));
        tripA1.setStops(stopsA1);

        Trip tripA2 = new Trip();
        List<Stop> stopsA2 = new ArrayList<>();
        stopsA2.add(createStop("CityY"));
        stopsA2.add(createStop("CityZ"));
        tripA2.setStops(stopsA2);

        assertTrue("Expected common stop in trips A1 and A2",
                driverD3.checkStopOverlap(tripA1, tripA2));
    }

    @Test
    public void tc2_noCommonStopsInIndirectTrips() throws ParseException {
        // Setup for Test Case 2 - No common stops in indirect trips
        Driver driverD4 = new Driver();

        Trip tripB1 = new Trip();
        List<Stop> stopsB1 = new ArrayList<>();
        stopsB1.add(createStop("CityM"));
        stopsB1.add(createStop("CityN"));
        tripB1.setStops(stopsB1);

        Trip tripB2 = new Trip();
        List<Stop> stopsB2 = new ArrayList<>();
        stopsB2.add(createStop("CityP"));
        stopsB2.add(createStop("CityQ"));
        tripB2.setStops(stopsB2);

        assertFalse("Expected no common stops between trips B1 and B2",
                driverD4.checkStopOverlap(tripB1, tripB2));
    }

    @Test
    public void tc3_emptyStopListsComparison() throws ParseException {
        // Setup for Test Case 3 - Empty stop lists comparison
        Driver driver = new Driver();

        Trip tripC1 = new Trip();
        tripC1.setStops(new ArrayList<>());

        Trip tripC2 = new Trip();
        tripC2.setStops(new ArrayList<>());

        assertFalse("Expected no common stops with empty lists",
                driver.checkStopOverlap(tripC1, tripC2));
    }

    @Test
    public void tc4_multipleSharedStopsDetection() throws ParseException {
        // Setup for Test Case 4 - Multiple shared stops detection
        Driver driver = new Driver();

        Trip tripD1 = new Trip();
        List<Stop> stopsD1 = new ArrayList<>();
        stopsD1.add(createStop("A"));
        stopsD1.add(createStop("B"));
        stopsD1.add(createStop("C"));
        tripD1.setStops(stopsD1);

        Trip tripD2 = new Trip();
        List<Stop> stopsD2 = new ArrayList<>();
        stopsD2.add(createStop("X"));
        stopsD2.add(createStop("B"));
        stopsD2.add(createStop("C"));
        tripD2.setStops(stopsD2);

        assertTrue("Expected shared stops 'B' and 'C' between trips D1 and D2",
                driver.checkStopOverlap(tripD1, tripD2));
    }

    @Test
    public void tc5_caseSensitiveStopComparison() throws ParseException {
        // Setup for Test Case 5 - Case-sensitive stop comparison
        Driver driver = new Driver();

        Trip tripE1 = new Trip();
        List<Stop> stopsE1 = new ArrayList<>();
        stopsE1.add(createStop("Boston"));
        tripE1.setStops(stopsE1);

        Trip tripE2 = new Trip();
        List<Stop> stopsE2 = new ArrayList<>();
        stopsE2.add(createStop("boston"));
        tripE2.setStops(stopsE2);

        assertFalse("Expected no common stops due to case sensitivity",
                driver.checkStopOverlap(tripE1, tripE2));
    }

    private Stop createStop(String stopStation) {
        Stop stop = new Stop();
        stop.setStopStation(stopStation);
        return stop;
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
 * Time: 0.008
 * 
 * OK (5 tests)
 * 
 * 
 */