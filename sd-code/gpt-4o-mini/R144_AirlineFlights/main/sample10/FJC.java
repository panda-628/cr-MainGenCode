import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an airline that manages flights and bookings.
 */
class Airline {
    private List<Flight> flights = new ArrayList<>();

    /**
     * Publish a flight for booking.
     * @param flight The flight to be published.
     * @return true if the flight is successfully published, otherwise false.
     */
public Airline() {
    }
    public boolean publishFlight(Flight flight) {
        if (flight.isOpenForBooking() && flight.validateFlight()) {
            flights.add(flight);
            flight.setPublished(true);
            return true;
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flight The flight to be closed.
     * @return true if the flight is successfully closed, otherwise false.
     */
    public boolean closeFlight(Flight flight) {
        if (flight.isOpenForBooking() && !flight.hasDeparted()) {
            flight.setOpenForBooking(false);
            flight.cancelAllConfirmedReservations();
            return true;
        }
        return false;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param flight The flight for booking.
     * @param passengerNames A list of passenger names.
     * @return true if the booking is successfully created, otherwise false.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        return flight.createReservations(passengerNames);
    }
}

/**
 * Represents a flight with its details.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private boolean openForBooking;
    private boolean published;
    private List<Reservation> reservations = new ArrayList<>();
    private List<Airport> stopovers = new ArrayList<>();

    // Constructors, Getters and Setters

    /**
     * Validate the flight's departure and arrival times.
     * @return true if valid, otherwise false.
     */
    public boolean validateFlight() {
        // Implement validation logic
        // Validate format, order of times, and airports
        return true; // Placeholder
    }

    /**
     * Create reservations for passengers if conditions are met.
     * @param passengerNames A list of passenger names.
     * @return true if successfully created, otherwise false.
     */
    public boolean createReservations(List<String> passengerNames) {
        if (!openForBooking || hasDeparted()) {
            return false;
        }
        
        List<String> existingPassengerNames = new ArrayList<>();
        for (Reservation res : reservations) {
            existingPassengerNames.add(res.getPassengerName());
        }

        for (String name : passengerNames) {
            if (existingPassengerNames.contains(name)) {
                return false; // Duplicate name found
            }
            // Create reservation
            Reservation res = new Reservation(name, this);
            reservations.add(res);
        }
        return true;
    }

    /**
     * Check if the flight has departed.
     * @return true if the flight has departed, otherwise false.
     */
    public boolean hasDeparted() {
        // Implement logic to compare times
        return false; // Placeholder
    }

    /**
     * Cancel all confirmed reservations.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation res : reservations) {
            res.cancel();
        }
    }

    /**
     * Add a stopover to the flight.
     * @param airport The stopover airport.
     * @param departureTime The departure time of the stopover.
     * @param arrivalTime The arrival time of the stopover.
     * @return true if the stopover is successfully added, otherwise false.
     */
    public boolean addStopover(Airport airport, String departureTime, String arrivalTime) {
        // Implement logic to check if times fit within flight schedule
        stopovers.add(airport);
        return true; // Placeholder
    }

    /**
     * Remove a stopover from the flight.
     * @param airport The stopover airport to be removed.
     * @return true if the stopover is successfully removed, otherwise false.
     */
    public boolean removeStopover(Airport airport) {
        return stopovers.remove(airport);
    }

    // Getters and Setters
}

/**
 * Represents a reservation for a passenger on a flight.
 */
class Reservation {
    private static int idCounter = 0;
    private int id;
    private String passengerName;
    private Flight flight;
    private boolean confirmed;

public Reservation() {
        this.id = ++idCounter;
        this.confirmed = false;
    }
    public Reservation(String passengerName, Flight flight) {
        this.id = ++idCounter;
        this.passengerName = passengerName;
        this.flight = flight;
        this.confirmed = false;
    }

    /**
     * Confirm the reservation.
     * @return true if confirmed, otherwise false.
     */
    public boolean confirm() {
        if (!flight.hasDeparted()) {
            this.confirmed = true;
            return true;
        }
        return false;
    }

    /**
     * Cancel the reservation.
     * @return true if canceled, otherwise false.
     */
    public boolean cancel() {
        this.confirmed = false;
        return true;
    }

    public String getPassengerName() {
        return passengerName;
    }
}

/**
 * Represents an airport.
 */
class Airport {
    private String id;
    private String city;

    // Constructors, Getters and Setters
public Airport() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:58:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample10\src\FJC.java:18: 错误: 找不到符号
        if (flight.isOpenForBooking() && flight.validateFlight()) {
                  ^
  符号:   方法 isOpenForBooking()
  位置: 类型为Flight的变量 flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample10\src\FJC.java:20: 错误: 找不到符号
            flight.setPublished(true);
                  ^
  符号:   方法 setPublished(boolean)
  位置: 类型为Flight的变量 flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample10\src\FJC.java:32: 错误: 找不到符号
        if (flight.isOpenForBooking() && !flight.hasDeparted()) {
                  ^
  符号:   方法 isOpenForBooking()
  位置: 类型为Flight的变量 flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample10\src\FJC.java:33: 错误: 找不到符号
            flight.setOpenForBooking(false);
                  ^
  符号:   方法 setOpenForBooking(boolean)
  位置: 类型为Flight的变量 flight
4 个错误
=== END COMPILE LOG ===*/
