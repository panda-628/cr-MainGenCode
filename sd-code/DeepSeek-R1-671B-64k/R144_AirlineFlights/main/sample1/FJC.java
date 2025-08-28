import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Enum representing the status of a flight.
 */
enum FlightStatus {
    DRAFT, OPEN, CLOSED
}

/**
 * Enum representing the status of a reservation.
 */
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents an airport with a unique ID and cities it serves.
 */
class Airport {
    private String id;
    private List<String> cities;

public Airport() {
        this.cities = new ArrayList<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getCities() {
        return cities;
    }

    public void setCities(List<String> cities) {
        this.cities = cities;
    }

    public void addCity(String city) {
        cities.add(city);
    }

    public void removeCity(String city) {
        cities.remove(city);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Airport airport = (Airport) o;
        return Objects.equals(id, airport.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a stopover in a flight route.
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

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Stopover stopover = (Stopover) o;
        return Objects.equals(airport, stopover.airport) &&
                Objects.equals(arrivalTime, stopover.arrivalTime) &&
                Objects.equals(departureTime, stopover.departureTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(airport, arrivalTime, departureTime);
    }
}

/**
 * Represents a flight with unique ID, airports, schedule, status, and
 * reservations.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private FlightStatus status = FlightStatus.DRAFT;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
            LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // Getters and Setters
public Flight() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    // Helper methods for bidirectional relationships
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setFlight(this);
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
        reservation.setFlight(null);
    }

    public void addStopover(Stopover stopover) {
        stopovers.add(stopover);
    }

    public void removeStopover(Stopover stopover) {
        stopovers.remove(stopover);
    }
}

/**
 * Represents a reservation with unique ID, passenger, flight, and status.
 */
class Reservation {
    private String id;
    private String passengerName;
    private Flight flight;
    private ReservationStatus status;

public Reservation() {
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
        this.status = ReservationStatus.PENDING;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        // Handle bidirectional relationship
        if (this.flight != null) {
            this.flight.getReservations().remove(this);
        }
        this.flight = flight;
        if (flight != null && !flight.getReservations().contains(this)) {
            flight.addReservation(this);
        }
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

/**
 * Manages airline operations including flights, airports, and reservations.
 */
class AirlineSystem {
    private List<Flight> flights = new ArrayList<>();
    private List<Airport> airports = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    // Getters for collections
public AirlineSystem() {
    }
    public List<Flight> getFlights() {
        return flights;
    }

    public List<Airport> getAirports() {
        return airports;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Publish a flight for booking.
     * Confirms valid timestamp format (yyyy-MM-dd HH:mm:ss), checks temporal
     * consistency (current < departure < arrival),
     * and route integrity (departure ≠ arrival airport). Flight must be in DRAFT
     * status.
     *
     * @param flightId the ID of the flight to publish
     * @return true if successfully published, false otherwise
     */
    public boolean publishFlight(String flightId) {
        Flight flight = findFlight(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.DRAFT) {
            return false;
        }

        // Validate timestamp format
        if (!isValidTimestamp(flight.getDepartureTime()) || !isValidTimestamp(flight.getArrivalTime())) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (flight.getDepartureTime().isBefore(now) ||
                !flight.getDepartureTime().isBefore(flight.getArrivalTime())) {
            return false;
        }

        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }

        flight.setStatus(FlightStatus.OPEN);
        return true;
    }

    private boolean isValidTimestamp(LocalDateTime time) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formatted = time.format(formatter);
            // Validate by parsing back
            LocalDateTime.parse(formatted, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Create a booking with reservations for passengers on a flight.
     * Checks flight is OPEN, current time < departure time, and no duplicate
     * passengers on the flight.
     * Creates PENDING reservations for each passenger.
     *
     * @param flightId       the flight ID
     * @param passengerNames list of passenger names
     * @return true if booking created successfully, false otherwise
     */
    public boolean createBooking(String flightId, List<String> passengerNames) {
        Flight flight = findFlight(flightId);
        LocalDateTime now = LocalDateTime.now();

        if (flight == null || flight.getStatus() != FlightStatus.OPEN ||
                flight.getDepartureTime().isBefore(now) || passengerNames.isEmpty()) {
            return false;
        }

        // Check for duplicates in request
        Set<String> uniqueNames = new HashSet<>(passengerNames);
        if (uniqueNames.size() < passengerNames.size()) {
            return false;
        }

        // Check existing reservations for duplicates
        for (Reservation res : flight.getReservations()) {
            if (uniqueNames.contains(res.getPassengerName())) {
                return false;
            }
        }

        // Create reservations
        for (String name : passengerNames) {
            String id = UUID.randomUUID().toString();
            Reservation reservation = new Reservation(id, name);
            reservation.setFlight(flight);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Confirm or cancel a reservation.
     * Checks flight is OPEN, not departed, and reservation exists.
     *
     * @param reservationId the reservation ID
     * @param confirm       true to confirm, false to cancel
     * @return true if operation successful, false otherwise
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) {
            return false;
        }

        Flight flight = reservation.getFlight();
        LocalDateTime now = LocalDateTime.now();

        if (flight == null || flight.getStatus() != FlightStatus.OPEN ||
                flight.getDepartureTime().isBefore(now)) {
            return false;
        }

        reservation.setStatus(confirm ? ReservationStatus.CONFIRMED : ReservationStatus.CANCELED);
        return true;
    }

    /**
     * Close an open flight and cancel all confirmed reservations.
     * Verifies flight is OPEN and not departed.
     *
     * @param flightId the flight ID
     * @return true if flight closed successfully, false otherwise
     */
    public boolean closeFlight(String flightId) {
        Flight flight = findFlight(flightId);
        LocalDateTime now = LocalDateTime.now();

        if (flight == null || flight.getStatus() != FlightStatus.OPEN ||
                flight.getDepartureTime().isBefore(now)) {
            return false;
        }

        flight.setStatus(FlightStatus.CLOSED);
        for (Reservation res : flight.getReservations()) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    /**
     * Retrieve confirmed reservation IDs for a flight.
     * Flight must be OPEN.
     *
     * @param flightId the flight ID
     * @return list of reservation IDs or null if none found
     */
    public List<String> getConfirmedReservationsForFlight(String flightId) {
        Flight flight = findFlight(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return null;
        }

        List<String> confirmedIds = new ArrayList<>();
        for (Reservation res : flight.getReservations()) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(res.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Add or delete a stopover on a flight.
     * Validates flight is OPEN, not departed, valid airport with cities, and
     * stopover times within flight schedule.
     *
     * @param flightId the flight ID
     * @param stopover the stopover to add/delete
     * @param add      true to add, false to delete
     * @return true if operation successful, false otherwise
     */
    public boolean addOrDeleteStopover(String flightId, Stopover stopover, boolean add) {
        Flight flight = findFlight(flightId);
        LocalDateTime now = LocalDateTime.now();

        if (flight == null || flight.getStatus() != FlightStatus.OPEN ||
                flight.getDepartureTime().isBefore(now)) {
            return false;
        }

        if (add) {
            // Validate airport
            Airport airport = stopover.getAirport();
            if (airport == null || airport.getCities().isEmpty() || !airports.contains(airport)) {
                return false;
            }

            // Validate stopover times
            if (stopover.getArrivalTime().isBefore(flight.getDepartureTime()) ||
                    stopover.getDepartureTime().isAfter(flight.getArrivalTime()) ||
                    !stopover.getArrivalTime().isBefore(stopover.getDepartureTime())) {
                return false;
            }

            flight.addStopover(stopover);
        } else {
            if (!flight.getStopovers().contains(stopover)) {
                return false;
            }
            flight.removeStopover(stopover);
        }
        return true;
    }

    // Helper methods
    private Flight findFlight(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId)) {
                return flight;
            }
        }
        return null;
    }

    private Reservation findReservation(String reservationId) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationId)) {
                return res;
            }
        }
        return null;
    }

    // Methods to manage system data
    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void addAirport(Airport airport) {
        airports.add(airport);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:40:06
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
