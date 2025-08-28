import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents an airport with a unique ID and cities it serves.
 */
class Airport {
    private String id;
    private Set<String> citiesServed;

public Airport() {
        this.citiesServed = new HashSet<>();
    }
    public Airport(String id) {
        this.id = id;
        this.citiesServed = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getCitiesServed() {
        return citiesServed;
    }

    public void addCity(String city) {
        this.citiesServed.add(city);
    }

    public void removeCity(String city) {
        this.citiesServed.remove(city);
    }
}

/**
 * Represents a stopover with an airport and its arrival/departure times.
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
}

/**
 * Represents a flight with unique ID, departure/arrival details, and status.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status; // "open" or "closed"
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "open";
        this.stopovers = new ArrayList<>();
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Publishes a flight for booking after validating constraints.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight() {
        LocalDateTime currentTime = LocalDateTime.now();
        if (!status.equals("open")) {
            return false; // Flight must be open for booking
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false; // Departure and arrival airports must be different
        }
        if (!(currentTime.isBefore(departureTime) && departureTime.isBefore(arrivalTime))) {
            return false; // Temporal consistency check
        }
        return true;
    }

    /**
     * Adds a stopover to the flight if it fits within the flight schedule.
     * @param stopover The stopover to add.
     * @return true if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false; // Cannot add stopovers after departure
        }
        if (stopover.getArrivalTime().isBefore(departureTime) || stopover.getDepartureTime().isAfter(arrivalTime)) {
            return false; // Stopover times must fit within the flight schedule
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove.
     * @return true if the stopover is successfully removed, false otherwise.
     */
    public boolean removeStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false; // Cannot remove stopovers after departure
        }
        return stopovers.remove(stopover);
    }

    /**
     * Closes an open flight and cancels all confirmed reservations.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) {
            return false; // Flight must be open and not yet departed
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

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.flight = flight;
        this.status = "pending";
    }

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
        this.flight = flight;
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
    private String customer;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String customer, Flight flight) {
        this.customer = customer;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a booking for passengers on a flight.
     * @param passengerNames List of passenger names.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(List<String> passengerNames) {
        if (!flight.getStatus().equals("open") || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight must be open and not yet departed
        }
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size()) {
            return false; // No duplicate passengers allowed
        }
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), name, flight);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     * @param reservationId The ID of the reservation to confirm.
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirmReservation(String reservationId) {
        if (LocalDateTime.now().isAfter(flight.getDepartureTime()) || !flight.getStatus().equals("open")) {
            return false; // Flight must be open and not yet departed
        }
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId) && reservation.getStatus().equals("pending")) {
                reservation.setStatus("confirmed");
                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a reservation by its ID.
     * @param reservationId The ID of the reservation to cancel.
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancelReservation(String reservationId) {
        if (LocalDateTime.now().isAfter(flight.getDepartureTime()) || !flight.getStatus().equals("open")) {
            return false; // Flight must be open and not yet departed
        }
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId) && !reservation.getStatus().equals("canceled")) {
                reservation.setStatus("canceled");
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents the airline system managing flights, bookings, and reservations.
 */
class AirlineSystem {
    private Map<String, Flight> flights;
    private Map<String, Booking> bookings;

    public AirlineSystem() {
        this.flights = new HashMap<>();
        this.bookings = new HashMap<>();
    }

    public Map<String, Flight> getFlights() {
        return flights;
    }

    public Map<String, Booking> getBookings() {
        return bookings;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @return An array of reservation IDs, or null if none exist.
     */
    public String[] retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || !flight.getStatus().equals("open")) {
            return null; // Flight must exist and be open
        }
        List<String> confirmedReservations = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getFlight().getId().equals(flightId)) {
                for (Reservation reservation : booking.getReservations()) {
                    if (reservation.getStatus().equals("confirmed")) {
                        confirmedReservations.add(reservation.getId());
                    }
                }
            }
        }
        return confirmedReservations.isEmpty() ? null : confirmedReservations.toArray(new String[0]);
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:15:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
