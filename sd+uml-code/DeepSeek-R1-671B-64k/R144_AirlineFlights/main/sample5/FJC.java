import java.util.*;
import java.util.stream.Collectors;

// Enum for reservation status
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

// City representation
class City {
    // No attributes defined in model
}

// Airport class
class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<City> getCities() {
        return servesForCities;
    }

    public void addCity(City city) {
        servesForCities.add(city);
    }
}

// Stopover class
class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;
    private Flight flight;  // Back-reference to Flight

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

// Flight class
class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    public Airport getArrialAirport() {
        return arrialAirport;
    }

    public void setArrialAirport(Airport arrialAirport) {
        this.arrialAirport = arrialAirport;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a reservation to this flight while maintaining bidirectional relationship.
     * @param reservation Reservation to add
     */
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        reservation.setFlight(this);
    }

    /**
     * Retrieves confirmed reservation IDs for this flight if open for booking.
     * @return List of confirmed reservation IDs, or null if none exist or flight not open
     */
    public List<String> getConfirmedReservationIds() {
        if (!openForBooking) {
            return null;
        }
        List<String> ids = reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
        return ids.isEmpty() ? null : ids;
    }

    /**
     * Adds a stopover after validating time constraints and airport validity.
     * @param stop Stopover to add
     * @param now Current time
     * @return true if successfully added, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime) || stop.getAirport().getCities().isEmpty()) {
            return false;
        }
        if (stop.getArrivalTime().before(departureTime) ||
            stop.getDepartureTime().after(arrivalTime) ||
            stop.getArrivalTime().after(stop.getDepartureTime())) {
            return false;
        }
        stop.setFlight(this);
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover if flight hasn't departed.
     * @param stop Stopover to remove
     * @param now Current time
     * @return true if successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false;
        }
        boolean removed = stopovers.remove(stop);
        if (removed) {
            stop.setFlight(null);
        }
        return removed;
    }
}

// Passenger class
class Passenger {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

// Reservation class
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

// Booking class
class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation with pending status.
     * @param flight Target flight
     * @param passengerName Passenger name
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (now.after(flight.getDepartureTime()) || !flight.isOpenForBooking()) {
            return false;
        }
        Passenger passenger = new Passenger();
        passenger.setName(passengerName);
        
        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setPassenger(passenger);
        
        flight.addReservation(reservation);
        reservations.add(reservation);
        return true;
    }
}

// Customer class
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates booking with reservations for passengers.
     * @param flight Target flight
     * @param now Current time
     * @param passengerNames List of passenger names
     * @return true if booking successful, false otherwise
     */
    public boolean createBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        // Check for duplicate passengers
        Set<String> existingPassengers = flight.getReservations().stream()
            .filter(r -> r.getStatus() != ReservationStatus.CANCELED)
            .map(r -> r.getPassenger().getName())
            .collect(Collectors.toSet());
        
        if (passengerNames.stream().anyMatch(existingPassengers::contains)) {
            return false;
        }
        
        Booking booking = new Booking();
        booking.setCustomer(this);
        bookings.add(booking);
        
        for (String name : passengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Confirms a pending reservation.
     * @param reservationId Reservation ID
     * @param now Current time
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CONFIRMED, now);
    }

    /**
     * Cancels a reservation.
     * @param reservationId Reservation ID
     * @param now Current time
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CANCELED, now);
    }

    // Helper method for status updates
    private boolean updateReservationStatus(String reservationId, ReservationStatus newStatus, Date now) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (now.after(flight.getDepartureTime()) || !flight.isOpenForBooking()) {
            return false;
        }
        
        reservation.setStatus(newStatus);
        return true;
    }

    // Helper to find reservation in customer's bookings
    private Reservation findReservation(String reservationId) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationId))
            .findFirst()
            .orElse(null);
    }
}

// Airline class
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
     * Publishes a flight if valid and not already published.
     * @param flight Flight to publish
     * @param now Current time
     * @return true if published, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) return false;
        if (flight.getDepartureAirport() == flight.getArrialAirport()) return false;
        if (now.after(flight.getDepartureTime()) || 
            flight.getDepartureTime().after(flight.getArrivalTime())) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes a flight and cancels all confirmed reservations.
     * @param flightId Flight ID
     * @param now Current time
     * @return true if closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        flight.setOpenForBooking(false);
        flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(r -> r.setStatus(ReservationStatus.CANCELED));
        
        return true;
    }

    // Helper to find flight by ID
    private Flight findFlightById(String id) {
        return flights.stream()
            .filter(f -> f.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    /**
     * Searches flights (minimal implementation).
     * @param origin Origin city name
     * @param dest Destination city name
     * @param date Departure date
     * @return List of matching flights (empty due to model limitations)
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Implementation constrained by model limitations
        return new ArrayList<>();
    }
}