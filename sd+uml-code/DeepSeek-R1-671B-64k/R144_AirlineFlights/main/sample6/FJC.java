import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

// === Enum Definitions ===
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

// === Class Definitions ===
class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publish a flight for booking if valid.
     * @param flight Flight to publish
     * @param now Current timestamp
     * @return true if published, false otherwise
     */
    public boolean publishFlight(Flight flight, LocalDateTime now) {
        // Check if flight is already published or invalid
        if (flight.isOpenForBooking() || 
            flight.getDepartureTime() == null || 
            flight.getArrivalTime() == null) {
            return false;
        }
        
        // Validate timestamps: now < departure < arrival
        if (now.isAfter(flight.getDepartureTime()) || 
            flight.getDepartureTime().isAfter(flight.getArrivalTime())) {
            return false;
        }
        
        // Ensure departure and arrival airports are different
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight and cancel all confirmed reservations.
     * @param flightId ID of the flight to close
     * @param now Current timestamp
     * @return true if closed, false otherwise
     */
    public boolean closeFlight(String flightId, LocalDateTime now) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking() || 
            now.isAfter(flight.getDepartureTime())) {
            return false;
        }
        
        flight.setOpenForBooking(false);
        // Cancel all confirmed reservations
        flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(r -> r.setStatus(ReservationStatus.CANCELED));
        return true;
    }

    private Flight findFlightById(String flightId) {
        return flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isOpenForBooking() { return openForBooking; }
    public void setOpenForBooking(boolean open) { this.openForBooking = open; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime time) { this.departureTime = time; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime time) { this.arrivalTime = time; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport airport) { this.departureAirport = airport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport airport) { this.arrivalAirport = airport; }
    public List<Stopover> getStopovers() { return stopovers; }
    public List<Reservation> getReservations() { return reservations; }

    /**
     * Add a stopover if valid and before departure.
     * @param stop Stopover to add
     * @param now Current timestamp
     * @return true if added, false otherwise
     */
    public boolean addStopover(Stopover stop, LocalDateTime now) {
        if (now.isAfter(departureTime) || 
            !isStopoverValid(stop) || 
            stop.getAirport().getCities().isEmpty()) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover if before departure.
     * @param stop Stopover to remove
     * @param now Current timestamp
     * @return true if removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, LocalDateTime now) {
        if (now.isAfter(departureTime)) {
            return false;
        }
        return stopovers.remove(stop);
    }

    /**
     * Get confirmed reservation IDs if flight is open.
     * @return Array of reservation IDs or null
     */
    public String[] getConfirmedReservationIds() {
        if (!openForBooking) return null;
        List<String> ids = reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
        return ids.isEmpty() ? null : ids.toArray(new String[0]);
    }

    /**
     * Check if a passenger is already booked.
     * @param passengerName Name of the passenger
     * @return true if passenger exists, false otherwise
     */
    public boolean hasPassenger(String passengerName) {
        return reservations.stream()
            .anyMatch(r -> 
                r.getPassenger().getName().equals(passengerName) && 
                (r.getStatus() == ReservationStatus.PENDING || 
                 r.getStatus() == ReservationStatus.CONFIRMED));
    }

    /**
     * Validate stopover times against flight schedule.
     * @param stop Stopover to validate
     * @return true if valid, false otherwise
     */
    private boolean isStopoverValid(Stopover stop) {
        return departureTime.isBefore(stop.getArrivalTime()) &&
               stop.getArrivalTime().isBefore(stop.getDepartureTime()) &&
               stop.getDepartureTime().isBefore(arrivalTime);
    }

    // Helper to add reservation and maintain bidirectional link
    void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }
}

class Stopover {
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport airport;

    // Getters and Setters
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime time) { this.departureTime = time; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime time) { this.arrivalTime = time; }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<City> getCities() { return servesForCities; }
    public void addCity(City city) { servesForCities.add(city); }
}

class City {
    // Simplified; can be extended with attributes if needed
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() { return bookings; }

    /**
     * Create a booking with reservations for passengers.
     * @param flight Flight to book
     * @param now Current timestamp
     * @param passengerNames List of passenger names
     * @return true if booked, false otherwise
     */
    public boolean addBooking(Flight flight, LocalDateTime now, List<String> passengerNames) {
        // Validate flight and time
        if (!flight.isOpenForBooking() || now.isAfter(flight.getDepartureTime())) {
            return false;
        }

        // Check for duplicate passengers in request
        Set<String> uniqueNames = new HashSet<>(passengerNames);
        if (uniqueNames.size() != passengerNames.size()) {
            return false;
        }

        // Check if passengers are already booked
        for (String name : passengerNames) {
            if (flight.hasPassenger(name)) {
                return false;
            }
        }

        Booking booking = new Booking(this);
        bookings.add(booking);
        for (String name : passengerNames) {
            booking.createReservation(flight, name, now);
        }
        return true;
    }

    /**
     * Confirm a reservation if valid.
     * @param reservationId ID of the reservation
     * @param now Current timestamp
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, LocalDateTime now) {
        return updateReservationStatus(reservationId, ReservationStatus.CONFIRMED, now);
    }

    /**
     * Cancel a reservation if valid.
     * @param reservationId ID of the reservation
     * @param now Current timestamp
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, LocalDateTime now) {
        return updateReservationStatus(reservationId, ReservationStatus.CANCELED, now);
    }

    private boolean updateReservationStatus(String reservationId, ReservationStatus status, LocalDateTime now) {
        Reservation reservation = findReservationById(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (now.isAfter(flight.getDepartureTime()) || !flight.isOpenForBooking()) {
            return false;
        }
        
        reservation.setStatus(status);
        return true;
    }

    private Reservation findReservationById(String reservationId) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationId))
            .findFirst()
            .orElse(null);
    }
}

class Passenger {
    private String name;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() { return reservations; }

    /**
     * Create a reservation and add to flight.
     * @param flight Flight to reserve
     * @param passengerName Name of the passenger
     * @param now Current timestamp
     * @return true if created, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName, LocalDateTime now) {
        if (now.isAfter(flight.getDepartureTime())) {
            return false;
        }

        Passenger passenger = new Passenger();
        passenger.setName(passengerName);

        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setPassenger(passenger);
        reservation.setFlight(flight);  // Sets bidirectional link

        reservations.add(reservation);
        flight.addReservation(reservation);  // Add to flight's list
        return true;
    }
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    
    /**
     * Set the flight and maintain bidirectional link.
     * @param flight Flight to associate
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
        if (flight != null && !flight.getReservations().contains(this)) {
            flight.addReservation(this);
        }
    }
}