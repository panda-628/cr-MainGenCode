import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Represents an airline that manages flights, bookings, and reservations.
 */
 class Airline {
    private List<Flight> flights = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Publishes a flight to make it available for bookings after validating:
     * - Timestamps are in valid format (handled by LocalDateTime)
     * - Temporal consistency: current time < departure < arrival
     * - Route integrity: departure and arrival airports differ
     * - Flight must be unpublished and in open status
     * 
     * @param flight The flight to be published
     * @return true if successfully published, false otherwise
     */
public Airline() {
    }
    public boolean publishFlight(Flight flight) {
        if (flight.publish()) {
            flights.add(flight);
            return true;
        }
        return false;
    }

    /**
     * Creates a booking for passengers on a flight after validating:
     * - Flight is open and departure is in the future
     * - No duplicate passenger names in the request
     * - No existing active reservation for same passenger on this flight
     * 
     * @param flight The flight to book
     * @param customerId Customer identifier
     * @param passengerNames List of passenger names
     * @return true if booking successful, false otherwise
     */
    public boolean createBooking(Flight flight, String customerId, List<String> passengerNames) {
        // Validate flight status and time
        if (flight.getStatus() != FlightStatus.OPEN || 
            flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            return false;
        }

        // Check for duplicate names in request
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false;
        }

        // Check for existing reservations
        for (String name : passengerNames) {
            if (flight.hasActiveReservationForPassenger(name)) {
                return false;
            }
        }

        // Create booking and reservations
        Booking booking = new Booking(UUID.randomUUID().toString(), customerId);
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(
                UUID.randomUUID().toString(), 
                flight, 
                name, 
                ReservationStatus.PENDING,
                booking
            );
            flight.addReservation(reservation);
            booking.addReservation(reservation);
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms or cancels a reservation after validating:
     * - Flight is still open and hasn't departed
     * - Reservation exists
     * - Confirm only allowed for PENDING reservations
     * - Cancel allowed for PENDING or CONFIRMED reservations
     * 
     * @param reservationId ID of the reservation to update
     * @param isConfirm true to confirm, false to cancel
     * @return true if update successful, false otherwise
     */
    public boolean updateReservation(String reservationId, boolean isConfirm) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;

        Flight flight = reservation.getFlight();
        if (flight.getStatus() != FlightStatus.OPEN || 
            flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            return false;
        }

        if (isConfirm) {
            return reservation.confirm();
        } else {
            return reservation.cancel();
        }
    }

    /**
     * Closes an open flight after validating:
     * - Flight is currently open
     * - Departure time is in the future
     * Automatically cancels all confirmed reservations.
     * 
     * @param flight Flight to close
     * @return true if closed successfully, false otherwise
     */
    public boolean closeFlight(Flight flight) {
        if (flight.getStatus() != FlightStatus.OPEN || 
            flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            return false;
        }
        flight.setStatus(FlightStatus.CLOSED);
        flight.cancelAllConfirmedReservations();
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for a flight after validating:
     * - Flight exists and is open
     * 
     * @param flightId ID of the flight to query
     * @return List of confirmed reservation IDs, or null if none exist
     */
    public List<String> getConfirmedReservations(String flightId) {
        Flight flight = findFlight(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return null;
        }
        return flight.getConfirmedReservationIds();
    }

    // Helper methods
    private Flight findFlight(String flightId) {
        return flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);
    }

    private Reservation findReservation(String reservationId) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationId))
            .findFirst()
            .orElse(null);
    }
}

/**
 * Represents a flight with route, schedule, and booking status.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private List<Reservation> reservations = new ArrayList<>();
    private List<Stopover> stopovers = new ArrayList<>();

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    /**
     * Publishes the flight after validating:
     * - Temporal consistency: current < departure < arrival
     * - Route integrity: departure ≠ arrival airport
     * - Must be unpublished
     * 
     * @return true if published, false otherwise
     */
public Flight() {
    }
    public boolean publish() {
        LocalDateTime now = LocalDateTime.now();
        // Validate timestamps
        if (departureTime == null || arrivalTime == null) return false;
        
        // Check temporal consistency
        if (!now.isBefore(departureTime) || 
            !departureTime.isBefore(arrivalTime)) {
            return false;
        }
        
        // Check route integrity
        if (departureAirport == null || arrivalAirport == null || 
            departureAirport.equals(arrivalAirport)) {
            return false;
        }
        
        // Ensure flight isn't already published
        if (status != null) return false;
        
        status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Adds a reservation to this flight and sets back-reference.
     * 
     * @param reservation Reservation to add
     */
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setFlight(this);
    }

    /**
     * Checks if passenger has active reservation (pending/confirmed).
     * 
     * @param passengerName Name to check
     * @return true if active reservation exists, false otherwise
     */
    public boolean hasActiveReservationForPassenger(String passengerName) {
        return reservations.stream()
            .anyMatch(r -> 
                r.getPassengerName().equals(passengerName) && 
                (r.getStatus() == ReservationStatus.PENDING || 
                 r.getStatus() == ReservationStatus.CONFIRMED)
            );
    }

    /**
     * Cancels all confirmed reservations on this flight.
     */
    public void cancelAllConfirmedReservations() {
        reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(Reservation::cancel);
    }

    /**
     * Gets IDs of all confirmed reservations.
     * 
     * @return List of reservation IDs or null if none
     */
    public List<String> getConfirmedReservationIds() {
        List<String> ids = reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
        return ids.isEmpty() ? null : ids;
    }

    /**
     * Adds a stopover after validating:
     * - Flight hasn't departed
     * - Stopover times fit within flight schedule
     * - Airport serves valid cities
     * 
     * @param stopover Stopover to add
     * @return true if added, false otherwise
     */
    public boolean addStopover(Stopover stopover) {
        // Check flight hasn't departed
        if (departureTime.isBefore(LocalDateTime.now())) return false;
        
        // Validate times
        if (stopover.getArrivalTime().isBefore(departureTime) || 
            stopover.getDepartureTime().isAfter(arrivalTime) ||
            !stopover.getArrivalTime().isBefore(stopover.getDepartureTime())) {
            return false;
        }
        
        // Check airport validity
        if (stopover.getAirport() == null || 
            stopover.getAirport().getCitiesServed().isEmpty()) {
            return false;
        }
        
        stopovers.add(stopover);
        return true;
    }

    /**
     * Deletes a stopover after validating flight hasn't departed.
     * 
     * @param stopover Stopover to remove
     * @return true if removed, false otherwise
     */
    public boolean deleteStopover(Stopover stopover) {
        if (departureTime.isBefore(LocalDateTime.now())) return false;
        return stopovers.remove(stopover);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        return Objects.equals(id, flight.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Airport {
    private String id;
    private List<City> citiesServed = new ArrayList<>();

public Airport() {
    }
    public Airport(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<City> getCitiesServed() { return citiesServed; }
    public void setCitiesServed(List<City> citiesServed) { this.citiesServed = citiesServed; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airport airport = (Airport) o;
        return Objects.equals(id, airport.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class City {
    private String name;

public City() {
    }
    public City(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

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

    // Getters and setters
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
}

class Booking {
    private String id;
    private String customerId;
    private List<Reservation> reservations = new ArrayList<>();

public Booking() {
    }
    public Booking(String id, String customerId) {
        this.id = id;
        this.customerId = customerId;
    }

    /**
     * Adds a reservation to this booking and sets back-reference.
     * 
     * @param reservation Reservation to add
     */
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setBooking(this);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}

class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private ReservationStatus status;
    private Booking booking;

    public Reservation(String id, Flight flight, String passengerName, 
                       ReservationStatus status, Booking booking) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.status = status;
        this.booking = booking;
    }

    /**
     * Confirms the reservation if currently pending.
     * 
     * @return true if confirmed, false otherwise
     */
public Reservation() {
    }
    public boolean confirm() {
        if (status == ReservationStatus.PENDING) {
            status = ReservationStatus.CONFIRMED;
            return true;
        }
        return false;
    }

    /**
     * Cancels the reservation if not already canceled.
     * 
     * @return true if canceled, false otherwise
     */
    public boolean cancel() {
        if (status != ReservationStatus.CANCELLED) {
            status = ReservationStatus.CANCELLED;
            return true;
        }
        return false;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }
}

enum FlightStatus {
    OPEN, CLOSED
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELLED
}
/*=== COMPILE LOG ===
2025-07-01 17:44:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
