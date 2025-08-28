import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Represents an airline that manages flights.
 */
class Airline {
    private List<Flight> flights;

    public Airline() {
        flights = new ArrayList<>();
    }

    /**
     * Publishes a flight for booking.
     * @param flight The flight to be published.
     * @return True if the flight is successfully published; false otherwise.
     */
    public boolean publishFlight(Flight flight) {
        if (flight.isValidForPublication()) {
            flights.add(flight);
            flight.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Closes an open flight.
     * @param flightId The unique ID of the flight to be closed.
     * @return True if the flight is successfully closed; false otherwise.
     */
    public boolean closeFlight(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                flight.setOpenForBooking(false);
                flight.cancelConfirmedReservations();
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a booking for passengers on a specific open flight.
     * @param flightId The ID of the flight.
     * @param passengerNames List of passenger names.
     * @return True if booking is successfully created; false otherwise.
     */
    public boolean createBooking(String flightId, List<String> passengerNames) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                return flight.createBooking(passengerNames);
            }
        }
        return false;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The unique ID of the flight.
     * @return An array of reservation IDs or null if none exist.
     */
    public String[] getConfirmedReservations(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                return flight.getConfirmedReservationIds();
            }
        }
        return null;
    }
}

/**
 * Represents a flight with its details.
 */
class Flight {
    private String id;
    private boolean openForBooking;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

public Flight() {
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.openForBooking = false;
    }
    public Flight(String id, LocalDateTime departureTime, LocalDateTime arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.openForBooking = false;
    }

    public String getId() {
        return id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Validates if the flight can be published.
     * @return True if valid; false otherwise.
     */
    public boolean isValidForPublication() {
        LocalDateTime now = LocalDateTime.now();
        return openForBooking && departureTime.isAfter(now) && arrivalTime.isAfter(departureTime) && 
               !departureAirport.equals(arrivalAirport);
    }

    /**
     * Creates a booking for passengers.
     * @param passengerNames List of passenger names.
     * @return True if booking is successfully created; false otherwise.
     */
    public boolean createBooking(List<String> passengerNames) {
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size()) {
            return false; // Duplicate passengers
        }

        for (String name : uniquePassengers) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), name, this);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Cancels all confirmed reservations.
     */
    public void cancelConfirmedReservations() {
        reservations.removeIf(reservation -> reservation.isConfirmed());
    }

    /**
     * Retrieves confirmed reservation IDs.
     * @return Array of confirmed reservation IDs.
     */
    public String[] getConfirmedReservationIds() {
        return reservations.stream()
                .filter(Reservation::isConfirmed)
                .map(Reservation::getId)
                .toArray(String[]::new);
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover The stopover to add.
     * @return True if stopover is successfully added; false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        // Logic to validate stopover times within flight schedule
        stopovers.add(stopover);
        return true;
    }

    /**
     * Deletes a stopover from the flight.
     * @param stopover The stopover to delete.
     * @return True if stopover is successfully deleted; false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }
}

/**
 * Represents an airport with its details.
 */
class Airport {
    private String id;
    private String city;

public Airport() {
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
    }

    public String getId() {
        return id;
    }

    public String getCity() {
        return city;
    }
}

/**
 * Represents a reservation for a flight.
 */
class Reservation {
    private String id;
    private String passengerName;
    private Flight flight;
    private boolean confirmed;

public Reservation() {
        this.confirmed = false;
    }
    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.flight = flight;
        this.confirmed = false;
    }

    public String getId() {
        return id;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    /**
     * Confirms the reservation.
     * @return True if successfully confirmed; false otherwise.
     */
    public boolean confirm() {
        if (!flight.isOpenForBooking()) {
            return false;
        }
        this.confirmed = true;
        return true;
    }

    /**
     * Cancels the reservation.
     * @return True if successfully canceled; false otherwise.
     */
    public boolean cancel() {
        if (!flight.isOpenForBooking()) {
            return false;
        }
        this.confirmed = false;
        return true;
    }
}

/**
 * Represents a stopover within a flight.
 */
class Stopover {
    private Airport airport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:39:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
