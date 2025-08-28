import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 class Flight {
    private int id;
    private String departureAirport;
    private String arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean openForBooking;
    private boolean closed;

    // Getter and Setter for all private properties

    /**
     * Publish a flight for booking.
     * @param currentTime The current time
     * @return true if the flight is successfully published for booking, otherwise false
     */
public Flight() {
    }
    public boolean publishFlight(LocalDateTime currentTime) {
        if (!openForBooking || closed) {
            return false;
        }
        if (currentTime.isBefore(departureTime) && departureTime.isBefore(arrivalTime) && !departureAirport.equals(arrivalAirport)) {
            openForBooking = true;
            return true;
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param currentTime The current time
     * @return true if the flight is successfully closed, otherwise false
     */
    public boolean closeFlight(LocalDateTime currentTime) {
        if (!openForBooking || closed || currentTime.isAfter(departureTime)) {
            return false;
        }
        openForBooking = false;
        closed = true;
        // Cancel every confirmed reservation
        return true;
    }

    /**
     * Add a stopover on a flight.
     * @param stopoverAirport The airport for the stopover
     * @param arrivalTime The arrival time for the stopover
     * @param departureTime The departure time for the stopover
     * @return true if the stopover is successfully added, otherwise false
     */
    public boolean addStopover(String stopoverAirport, LocalDateTime arrivalTime, LocalDateTime departureTime) {
        // Check if stopover times fit within the overall flight schedule
        // Check if the airport serves valid cities
        return true; // Placeholder implementation
    }

    /**
     * Delete a stopover on a flight.
     * @param stopoverAirport The airport for the stopover
     * @return true if the stopover is successfully deleted, otherwise false
     */
    public boolean deleteStopover(String stopoverAirport) {
        // Logic to delete the stopover
        return true; // Placeholder implementation
    }

    // Other methods and properties
}

 class Reservation {
    private int id;
    private int flightId;
    private String passengerName;
    private boolean confirmed;
    private boolean canceled;

    // Getter and Setter for all private properties

    /**
     * Create a booking for passengers on a flight.
     * @param passengers List of passengers names
     * @param currentTime The current time
     * @return true if the booking is successfully created, otherwise false
     */
public Reservation() {
    }
    public boolean createBooking(List<String> passengers, LocalDateTime currentTime) {
        // Check for duplicate passengers on the flight
        // Check if the current time is before the flight departure time
        // Generate a booking for the customer and create a reservation with a unique ID for each passenger
        // Each reservation is initially placed in “pending” status until the customer confirms it
        return true; // Placeholder implementation
    }

    /**
     * Confirm or cancel an existing reservation in a booking.
     * @param reservationId The ID of the reservation
     * @param currentTime The current time
     * @param flight The flight related to the reservation
     * @return true if the reservation is successfully confirmed or canceled, otherwise false
     */
    public boolean confirmOrCancelReservation(int reservationId, LocalDateTime currentTime, Flight flight) {
        // Check that the flight has not yet departed and is still open for booking
        // Confirm or cancel the reservation
        return true; // Placeholder implementation
    }

    // Other methods and properties
}

 class Airport {
    private int id;
    private String airportCode;
    private String city;

    // Getter and Setter for all private properties

    // Other methods and properties
public Airport() {
    }
}

 class Stopover {
    private String airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

    // Getter and Setter for all private properties

    // Other methods and properties
public Stopover() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:32:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
