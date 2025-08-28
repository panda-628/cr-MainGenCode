import static org.junit.Assert.*;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class FlightStopoverTest {

    @Test
    public void tc1_addFirstStopoverInsideJourneyWindow() {
        // Setup
        Airline airline = new Airline();

        // Create cities
        City cityN = new City();
        City cityO = new City();
        City cityP = new City();

        // Create airports and associate cities
        Airport departureAirport = new Airport("AP28");
        departureAirport.addCity(cityN);
        Airport arrivalAirport = new Airport("AP29");
        arrivalAirport.addCity(cityO);

        Flight flight = new Flight(
                "F601",
                new Date(2025 - 1900, 4 - 1, 20, 10, 0),
                new Date(2025 - 1900, 4 - 1, 20, 15, 0),
                departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Airport stopoverAirport = new Airport("AP30");
        stopoverAirport.addCity(cityP);
        Stopover stopover = new Stopover(
                new Date(2025 - 1900, 4 - 1, 20, 12, 0),
                new Date(2025 - 1900, 4 - 1, 20, 12, 40),
                stopoverAirport);

        // Test
        boolean result = flight.addStopover(stopover, new Date(2025 - 1900, 4 - 1, 19, 9, 0));

        // Assertions
        assertTrue("Stopover should be added successfully.", result);
    }

    @Test
    public void tc2_stopoverTimeOutsideWindow() {
        // Setup
        Airline airline = new Airline();

        // Create cities
        City cityQ = new City();
        City cityR = new City();
        City cityS = new City();

        // Create airports and associate cities
        Airport departureAirport = new Airport("AP32");
        departureAirport.addCity(cityQ);
        Airport arrivalAirport = new Airport("AP33");
        arrivalAirport.addCity(cityR);
        Flight flight = new Flight(
                "F602",
                new Date(2025 - 1900, 5 - 1, 10, 9, 0),
                new Date(2025 - 1900, 5 - 1, 10, 14, 0),
                departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);
        airline.addFlight(flight);

        Airport stopoverAirport = new Airport("AP31");
        stopoverAirport.addCity(cityS);
        Stopover stopover = new Stopover(
                new Date(2025 - 1900, 5 - 1, 10, 16, 0),
                new Date(2025 - 1900, 5 - 1, 10, 17, 0),
                stopoverAirport);

        // Test
        boolean result = flight.addStopover(stopover, new Date(2025 - 1900, 5 - 1, 9, 11, 0));

        // Assertions
        assertFalse("Stopover should not be added as it falls outside the flight window.", result);
    }

    @Test
    public void tc3_deleteExistingStopover() {
        // Setup
        Airline airline = new Airline();

        // Create cities
        City cityT = new City();
        City cityU = new City();
        City cityV = new City();

        // Create airports and associate cities
        Airport departureAirport = new Airport("AP35");
        departureAirport.addCity(cityU);
        Airport arrivalAirport = new Airport("AP36");
        arrivalAirport.addCity(cityV);
        Flight flight = new Flight(
                "F603",
                new Date(2025 - 1900, 6 - 1, 15, 11, 0),
                new Date(2025 - 1900, 6 - 1, 15, 18, 0),
                departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);

        Airport stopoverAirport = new Airport("AP34");
        stopoverAirport.addCity(cityT);
        Stopover stopover = new Stopover(
                new Date(2025 - 1900, 6 - 1, 15, 13, 0),
                new Date(2025 - 1900, 6 - 1, 15, 13, 45),
                stopoverAirport);

        flight.addStopover(stopover, new Date(2025 - 1900, 6 - 1, 14, 0, 0));
        airline.addFlight(flight);

        // Test
        boolean result = flight.removeStopover(stopover, new Date(2025 - 1900, 6 - 1, 14, 10, 0));

        // Assertions
        assertTrue("Existing stopover should be removed successfully.", result);
    }

    @Test
    public void tc4_flightClosedPreventsModification() {
        // Setup
        Airline airline = new Airline();

        // Create cities
        City cityW = new City();
        City cityX = new City();
        City cityY = new City();

        // Create airports and associate cities
        Airport departureAirport = new Airport("AP38");
        departureAirport.addCity(cityX);
        Airport arrivalAirport = new Airport("AP39");
        arrivalAirport.addCity(cityY);
        Flight flight = new Flight(
                "F604",
                new Date(2025 - 1900, 7 - 1, 20, 12, 0),
                new Date(2025 - 1900, 7 - 1, 20, 17, 0),
                departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(false);
        airline.addFlight(flight);

        Airport stopoverAirport = new Airport("AP37");
        stopoverAirport.addCity(cityW);
        Stopover stopover = new Stopover(
                new Date(2025 - 1900, 7 - 1, 20, 13, 30),
                new Date(2025 - 1900, 7 - 1, 20, 14, 0),
                stopoverAirport);

        // Test
        boolean result = flight.addStopover(stopover, new Date(2025 - 1900, 7 - 1, 10, 9, 0));

        // Assertions
        assertFalse("Stopover should not be added as the flight is closed for booking.", result);
    }

    @Test
    public void tc5_attemptRemovalAfterDeparture() {
        // Setup
        Airline airline = new Airline();

        // Create cities
        City cityBB = new City();
        City cityCC = new City();
        City cityDD = new City();

        // Create airports and associate cities
        Airport departureAirport = new Airport("AP43");
        departureAirport.addCity(cityCC);
        Airport arrivalAirport = new Airport("AP44");
        arrivalAirport.addCity(cityDD);
        Flight flight = new Flight(
                "F606",
                new Date(2025 - 1900, 12 - 1, 9, 18, 0),
                new Date(2025 - 1900, 12 - 1, 10, 0, 0),
                departureAirport,
                arrivalAirport);
        flight.setOpenForBooking(true);

        Airport stopoverAirport = new Airport("AP42");
        stopoverAirport.addCity(cityBB);
        Stopover stopover = new Stopover(
                new Date(2025 - 1900, 12 - 1, 9, 20, 0),
                new Date(2025 - 1900, 12 - 1, 9, 20, 45),
                stopoverAirport);

        flight.addStopover(stopover, new Date(2025 - 1900, 12 - 1, 9, 18, 50));
        airline.addFlight(flight);

        // Test
        boolean result = flight.removeStopover(stopover, new Date(2025 - 1900, 12 - 1, 9, 20, 50));

        // Assertions
        assertFalse("Stopover should not be removed as the flight has already departed.", result);
    }
}

/*
compile_result:
注: D:\eclipse-workshop\testCase\src\test\java\FlightStopoverTest.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。



run_result:
JUnit version 4.13.2
.....
Time: 0.021

OK (5 tests)


*/