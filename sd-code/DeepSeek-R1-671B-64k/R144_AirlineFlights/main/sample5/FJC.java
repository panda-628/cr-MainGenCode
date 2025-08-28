import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

enum FlightStatus {
    OPEN, CLOSED
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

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
}

class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private Flight flight;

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

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private ReservationStatus status;
    private Booking booking;

public Reservation() {
        this.id = UUID.randomUUID().toString();
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String passengerName) {
        this.id = UUID.randomUUID().toString();
        this.passengerName = passengerName;
        this.status = ReservationStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}

class Booking {
    private String id;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.id = UUID.randomUUID().toString();
        this.reservations = new ArrayList<>();
    }
    public Booking(Flight flight) {
        this.id = UUID.randomUUID().toString();
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setBooking(this);
    }
}

class Flight {
    private String id;
    private FlightStatus status;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

public Flight() {
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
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

    public void addStopover(Stopover stopover) {
        stopover.setFlight(this);
        stopovers.add(stopover);
    }

    public void removeStopover(Stopover stopover) {
        stopovers.remove(stopover);
        stopover.setFlight(null);
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setFlight(this);
    }
}

 class AirlineSystem {
    private List<Flight> flights;
    private List<Booking> bookings;
    private Map<String, Reservation> reservationMap;

    public AirlineSystem() {
        this.flights = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.reservationMap = new HashMap<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public Map<String, Reservation> getReservationMap() {
        return reservationMap;
    }

    public void setReservationMap(Map<String, Reservation> reservationMap) {
        this.reservationMap = reservationMap;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    /**
     * Publishes a flight to make it available for bookings after validating:
     * - Flight status must not be already OPEN
     * - Valid departure/arrival timestamps
     * - Temporal consistency: current time < departure time < arrival time
     * - Route integrity: departure and arrival airports are different
     * 
     * @param flight The flight to be published
     * @return true if successful, false otherwise
     */
    public boolean publishFlight(Flight flight) {
        // Check if flight is already open
        if (flight.getStatus() == FlightStatus.OPEN) {
            return false;
        }

        // Check valid departure/arrival times
        LocalDateTime now = LocalDateTime.now();
        if (flight.getDepartureTime() == null || flight.getArrivalTime() == null) {
            return false;
        }

        // Temporal consistency
        if (!now.isBefore(flight.getDepartureTime()) || 
            !flight.getDepartureTime().isBefore(flight.getArrivalTime())) {
            return false;
        }

        // Route integrity
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }

        flight.setStatus(FlightStatus.OPEN);
        return true;
    }

    /**
     * Creates a booking for multiple passengers on a flight after validating:
     * - Flight is OPEN
     * - Current time before flight departure
     * - No duplicate passenger names on the flight
     * 
     * @param flight The flight to book
     * @param passengerNames List of passengers for booking
     * @return true if booking successful, false otherwise
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        // Validate flight status
        if (flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }

        // Validate booking before departure
        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        // Check for duplicate passengers
        List<String> existingPassengers = flight.getReservations().stream()
            .map(Reservation::getPassengerName)
            .collect(Collectors.toList());

        for (String name : passengerNames) {
            if (existingPassengers.contains(name)) {
                return false;
            }
        }

        // Create new booking
        Booking booking = new Booking(flight);
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(name);
            reservation.setFlight(flight);
            booking.addReservation(reservation);
            flight.addReservation(reservation);
            reservationMap.put(reservation.getId(), reservation);
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms or cancels a reservation after validating:
     * - Flight has not departed and is still OPEN
     * - Reservation exists
     * 
     * @param reservationId ID of reservation to update
     * @param confirm true to confirm, false to cancel
     * @return true if successful, false otherwise
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = reservationMap.get(reservationId);
        if (reservation == null) {
            return false;
        }

        Flight flight = reservation.getFlight();
        LocalDateTime now = LocalDateTime.now();

        // Validate flight status and departure time
        if (flight.getStatus() != FlightStatus.OPEN || 
            !now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        reservation.setStatus(confirm ? ReservationStatus.CONFIRMED : ReservationStatus.CANCELED);
        return true;
    }

    /**
     * Closes an open flight and cancels all confirmed reservations
     * 
     * @param flight Flight to close
     * @return true if successful, false otherwise
     */
    public boolean closeFlight(Flight flight) {
        // Validate flight status and departure time
        if (flight.getStatus() != FlightStatus.OPEN || 
            !LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            return false;
        }

        flight.setStatus(FlightStatus.CLOSED);
        
        // Cancel all confirmed reservations
        flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(r -> r.setStatus(ReservationStatus.CANCELED));
            
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for a flight if it's OPEN
     * 
     * @param flightId Flight ID to search
     * @return Array of reservation IDs or null if none
     */
    public String[] retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);

        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return null;
        }

        List<String> confirmedIds = flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());

        return confirmedIds.isEmpty() ? null : confirmedIds.toArray(new String[0]);
    }

    /**
     * Adds a stopover to a flight after validating:
     * - Flight hasn't departed
     * - Stopover times fit within flight schedule
     * - Stopover airport serves valid cities
     * 
     * @param flight Flight to update
     * @param stopover Stopover to add
     * @return true if successful, false otherwise
     */
    public boolean addStopover(Flight flight, Stopover stopover) {
        // Validate flight hasn't departed
        if (!LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            return false;
        }

        // Validate stopover times
        if (stopover.getArrivalTime().isBefore(flight.getDepartureTime()) ||
            stopover.getDepartureTime().isAfter(flight.getArrivalTime()) ||
            !stopover.getArrivalTime().isBefore(stopover.getDepartureTime())) {
            return false;
        }

        // Validate stopover airport
        if (stopover.getAirport().getCities().isEmpty()) {
            return false;
        }

        flight.addStopover(stopover);
        return true;
    }

    /**
     * Deletes a stopover from a flight before departure
     * 
     * @param flight Flight to update
     * @param stopover Stopover to remove
     * @return true if successful, false otherwise
     */
    public boolean deleteStopover(Flight flight, Stopover stopover) {
        if (!LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            return false;
        }

        if (flight.getStopovers().contains(stopover)) {
            flight.removeStopover(stopover);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:37:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
