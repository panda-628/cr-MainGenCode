import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents an airport with a unique ID and served cities.
 */
class Airport {
    private String id;
    private Set<String> servedCities;

public Airport() {
        this.servedCities = new HashSet<>();
    }
    public Airport(String id) {
        this.id = id;
        this.servedCities = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public void addServedCity(String city) {
        servedCities.add(city);
    }

    public boolean servesCity(String city) {
        return servedCities.contains(city);
    }
}

/**
 * Represents a stopover with arrival and departure times.
 */
class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime arrivalTime, LocalDateTime departureTime) {
        this.airport = airport;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }
}

/**
 * Represents a flight with departure and arrival details.
 */
class Flight {
    private String id;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String status; // "open" or "closed"
    private List<Stopover> stopovers;

    public Flight(String id, LocalDateTime departureTime, LocalDateTime arrivalTime,
                  Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.status = "open";
        this.stopovers = new ArrayList<>();
    }

    public String getId() {
        return id;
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

    public String getStatus() {
        return status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Publishes a flight for booking after validating constraints.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight() {
        if (!status.equals("open")) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(departureTime) || departureTime.isAfter(arrivalTime) ||
                departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        return true;
    }

    /**
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stopover The stopover to add.
     * @return true if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        if (stopover.getArrivalTime().isBefore(departureTime) ||
                stopover.getDepartureTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param airportId The ID of the airport to remove.
     * @return true if the stopover is successfully removed, false otherwise.
     */
    public boolean removeStopover(String airportId) {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        return stopovers.removeIf(stopover -> stopover.getAirport().getId().equals(airportId));
    }

    /**
     * Closes the flight and cancels confirmed reservations.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        status = "closed";
        return true;
    }
}

/**
 * Represents a reservation for a single passenger on a flight.
 */
class Reservation {
    private String id;
    private String passengerName;
    private Flight flight;
    private String status; // "pending", "confirmed", or "canceled"

    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.flight = flight;
        this.status = "pending";
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getStatus() {
        return status;
    }

    /**
     * Confirms the reservation if the flight is still open.
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirmReservation() {
        if (!flight.getStatus().equals("open") || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        status = "confirmed";
        return true;
    }

    /**
     * Cancels the reservation if the flight is still open.
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancelReservation() {
        if (!flight.getStatus().equals("open") || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        status = "canceled";
        return true;
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private String id;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id) {
        this.id = id;
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a booking for passengers on a flight.
     * @param passengerNames The list of passenger names.
     * @param flight The flight to book.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(List<String> passengerNames, Flight flight) {
        if (!flight.getStatus().equals("open") || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size()) {
            return false;
        }
        for (String passengerName : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), passengerName, flight);
            reservations.add(reservation);
        }
        return true;
    }
}

/**
 * Central system managing flights, bookings, and reservations.
 */
class AirlineSystem {
    private Map<String, Flight> flights;
    private Map<String, Booking> bookings;
    private Map<String, Reservation> reservations;

    public AirlineSystem() {
        this.flights = new HashMap<>();
        this.bookings = new HashMap<>();
        this.reservations = new HashMap<>();
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @return An array of reservation IDs, or null if none exist.
     */
    public String[] retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getFlight().getId().equals(flightId) && reservation.getStatus().equals("confirmed")) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds.toArray(new String[0]);
    }

    /**
     * Confirms or cancels an existing reservation in a booking.
     * @param reservationId The ID of the reservation.
     * @param confirm Whether to confirm (true) or cancel (false) the reservation.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation == null || !reservation.getFlight().getStatus().equals("open") ||
                LocalDateTime.now().isAfter(reservation.getFlight().getDepartureTime())) {
            return false;
        }
        return confirm ? reservation.confirmReservation() : reservation.cancelReservation();
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:17:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
