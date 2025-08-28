import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an airline that manages flights and reservations.
 */
class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    /**
     * Publish a flight for booking.
     * @param flight The flight to be published.
     * @return true if the flight was published successfully; false otherwise.
     */
    public boolean publishFlight(Flight flight) {
        LocalDateTime now = LocalDateTime.now();
        if (flight.isOpenForBooking() && flight.getDepartureTime().isAfter(now) &&
            flight.getArrivalTime().isAfter(flight.getDepartureTime()) &&
            !flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            flight.setPublished(true);
            return true;
        }
        return false;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param flight The flight to book.
     * @param passengerNames The list of passenger names.
     * @return true if the booking was created successfully; false otherwise.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        return flight.createReservations(passengerNames);
    }

    /**
     * Close an open flight.
     * @param flight The flight to close.
     * @return true if the flight was closed successfully; false otherwise.
     */
    public boolean closeFlight(Flight flight) {
        if (flight.isOpenForBooking() && LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            flight.setOpenForBooking(false);
            flight.cancelAllConfirmedReservations();
            return true;
        }
        return false;
    }
}

/**
 * Represents a flight with its details.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean openForBooking;
    private boolean published;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

public Flight() {
        this.openForBooking = true;
        this.published = false;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.openForBooking = true;
        this.published = false;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // Getters and setters...

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    /**
     * Create reservations for passengers.
     * @param passengerNames The list of passenger names.
     * @return true if reservations were created successfully; false otherwise.
     */
    public boolean createReservations(List<String> passengerNames) {
        List<String> existingPassengerNames = new ArrayList<>();
        for (Reservation reservation : reservations) {
            existingPassengerNames.add(reservation.getPassengerName());
        }
        for (String name : passengerNames) {
            if (existingPassengerNames.contains(name)) {
                return false; // Duplicate passenger found
            }
        }
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(name, this);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Retrieves confirmed reservations for this flight.
     * @return An array of reservation IDs if any; null otherwise.
     */
    public List<String> getConfirmedReservations() {
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.isConfirmed()) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Cancels all confirmed reservations.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.isConfirmed()) {
                reservation.cancel();
            }
        }
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover The stopover to add.
     * @return true if the stopover was added successfully; false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().isBefore(arrivalTime) &&
            stopover.getArrivalTime().isAfter(departureTime)) {
            stopovers.add(stopover);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove.
     * @return true if the stopover was removed successfully; false otherwise.
     */
    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }
}

/**
 * Represents a reservation for a flight.
 */
class Reservation {
    private static int idCounter = 0;
    private String id;
    private String passengerName;
    private Flight flight;
    private boolean confirmed;

public Reservation() {
        this.id = "RES" + (++idCounter);
        this.confirmed = false;
    }
    public Reservation(String passengerName, Flight flight) {
        this.id = "RES" + (++idCounter);
        this.passengerName = passengerName;
        this.flight = flight;
        this.confirmed = false;
    }

    // Getters and setters...

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    /**
     * Confirms the reservation.
     * @return true if confirmation was successful; false if already confirmed.
     */
    public boolean confirm() {
        if (!confirmed && LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            confirmed = true;
            return true;
        }
        return false;
    }

    /**
     * Cancels the reservation.
     * @return true if cancellation was successful; false if already canceled or confirmed.
     */
    public boolean cancel() {
        if (confirmed) {
            confirmed = false;
            return true;
        }
        return false;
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

    // Getters and setters...

    public String getId() {
        return id;
    }

    public String getCity() {
        return city;
    }
}

/**
 * Represents a stopover in a flight.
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

    // Getters and setters...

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
2025-06-30 10:27:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
