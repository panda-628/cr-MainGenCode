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

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getServedCities() {
        return servedCities;
    }

    public void addServedCity(String city) {
        servedCities.add(city);
    }
}

/**
 * Represents a stopover with an airport and arrival/departure times.
 */
class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Stopover(Airport airport, String arrivalTime, String departureTime) {
        this.airport = airport;
        this.arrivalTime = LocalDateTime.parse(arrivalTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.departureTime = LocalDateTime.parse(departureTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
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
 * Represents a flight with unique ID, departure/arrival details, status, and stopovers.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status; // "open" or "closed"
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

public Flight() {
        this.status = "open";
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, String departureTime, String arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = LocalDateTime.parse(departureTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.arrivalTime = LocalDateTime.parse(arrivalTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.status = "open";
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
    }
}

/**
 * Represents a reservation for a single passenger on a flight.
 */
class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private String status; // "pending", "confirmed", or "canceled"

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.status = "pending";
    }

    public String getId() {
        return id;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a booking made by a customer for multiple passengers on a flight.
 */
class Booking {
    private String id;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id, Flight flight) {
        this.id = id;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Flight getFlight() {
        return flight;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }
}

/**
 * Main orchestrator for managing flights, bookings, and reservations.
 */
 class AirlineSystem {
    private Map<String, Flight> flights;
    private Map<String, Reservation> reservations;
    private Map<String, Booking> bookings;
    private int reservationCounter;

    public AirlineSystem() {
        this.flights = new HashMap<>();
        this.reservations = new HashMap<>();
        this.bookings = new HashMap<>();
        this.reservationCounter = 1;
    }

    /**
     * Publishes a flight for booking after validation.
     * @param flight The flight to publish.
     * @return True if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight(Flight flight) {
        if (flight.getStatus().equals("closed")) {
            return false; // Flight is already closed
        }
        if (!validateFlight(flight)) {
            return false; // Validation failed
        }
        flights.put(flight.getId(), flight);
        return true;
    }

    /**
     * Validates a flight's temporal consistency and route integrity.
     * @param flight The flight to validate.
     * @return True if valid, false otherwise.
     */
    private boolean validateFlight(Flight flight) {
        LocalDateTime now = LocalDateTime.now();
        if (flight.getDepartureTime().isBefore(now) || flight.getArrivalTime().isBefore(flight.getDepartureTime())) {
            return false; // Temporal inconsistency
        }
        if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false; // Route integrity violation
        }
        return true;
    }

    /**
     * Creates a booking for passengers on a flight.
     * @param flightId The ID of the flight.
     * @param passengerNames The list of passenger names.
     * @return True if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(String flightId, List<String> passengerNames) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return false; // Flight not found or not open
        }
        if (LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight has already departed
        }
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size()) {
            return false; // Duplicate passengers
        }

        Booking booking = new Booking("booking_" + UUID.randomUUID(), flight);
        for (String passengerName : passengerNames) {
            String reservationId = "reservation_" + reservationCounter++;
            Reservation reservation = new Reservation(reservationId, flight, passengerName);
            booking.addReservation(reservation);
            flight.addReservation(reservation);
            reservations.put(reservationId, reservation);
        }
        bookings.put(booking.getId(), booking);
        return true;
    }

    /**
     * Confirms or cancels an existing reservation in a booking.
     * @param reservationId The ID of the reservation.
     * @param confirm True to confirm, false to cancel.
     * @return True if successful, false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation == null) {
            return false; // Reservation not found
        }
        Flight flight = reservation.getFlight();
        if (!flight.getStatus().equals("open") || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight is closed or has departed
        }
        if (confirm) {
            reservation.setStatus("confirmed");
        } else {
            reservation.setStatus("canceled");
        }
        return true;
    }

    /**
     * Closes an open flight and cancels confirmed reservations.
     * @param flightId The ID of the flight.
     * @return True if successful, false otherwise.
     */
    public boolean closeFlight(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return false; // Flight not found or not open
        }
        if (LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight has already departed
        }
        flight.setStatus("closed");
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus().equals("confirmed")) {
                reservation.setStatus("canceled");
            }
        }
        return true;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @return An array of reservation IDs, or null if none exist.
     */
    public String[] getConfirmedReservations(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return null; // Flight not found or not open
        }
        List<String> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus().equals("confirmed")) {
                confirmedReservations.add(reservation.getId());
            }
        }
        return confirmedReservations.isEmpty() ? null : confirmedReservations.toArray(new String[0]);
    }

    /**
     * Adds or deletes a stopover on a flight.
     * @param flightId The ID of the flight.
     * @param airport The airport for the stopover.
     * @param arrivalTime The arrival time of the stopover.
     * @param departureTime The departure time of the stopover.
     * @param add True to add, false to delete.
     * @return True if successful, false otherwise.
     */
    public boolean addOrDeleteStopover(String flightId, Airport airport, String arrivalTime, String departureTime, boolean add) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return false; // Flight not found or not open
        }
        if (LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight has already departed
        }
        LocalDateTime parsedArrivalTime = LocalDateTime.parse(arrivalTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime parsedDepartureTime = LocalDateTime.parse(departureTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (parsedArrivalTime.isBefore(flight.getDepartureTime()) || parsedDepartureTime.isAfter(flight.getArrivalTime())) {
            return false; // Stopover times invalid
        }

        if (add) {
            flight.getStopovers().add(new Stopover(airport, arrivalTime, departureTime));
        } else {
            flight.getStopovers().removeIf(stopover -> stopover.getAirport().getId().equals(airport.getId()));
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:14:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
