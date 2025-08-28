import java.util.*;
import java.util.stream.Collectors;

// Enums
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

// Classes
class City {
    // City can be extended with attributes as needed
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public Airport(String id) {
        this.id = id;
    }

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
        this.servesForCities.add(city);
    }

    public boolean servesCities() {
        return !servesForCities.isEmpty();
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Stopover(Date arrivalTime, Date departureTime, Airport airport) {
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.airport = airport;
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

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.status = ReservationStatus.PENDING;
    }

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

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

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
     * Creates a new reservation for this booking
     * @param flight Flight to reserve
     * @param passengerName Name of passenger
     * @return true if reservation created successfully, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName) {
        Passenger passenger = new Passenger(passengerName);
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, flight);
        if (flight.addReservation(reservation)) {
            this.reservations.add(reservation);
            return true;
        }
        return false;
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.openForBooking = false; // Initially not open for booking
    }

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

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a reservation to this flight and maintains bidirectional association
     * @param reservation Reservation to add
     * @return true if added successfully, false if duplicate passenger exists
     */
    public boolean addReservation(Reservation reservation) {
        // Check for existing passenger with same name
        boolean passengerExists = reservations.stream()
            .anyMatch(r -> r.getPassenger().getName().equals(reservation.getPassenger().getName()));
        
        if (passengerExists) {
            return false;
        }
        reservations.add(reservation);
        reservation.setFlight(this);
        return true;
    }

    /**
     * Removes a reservation from this flight
     * @param reservation Reservation to remove
     */
    public void removeReservation(Reservation reservation) {
        if (reservations.remove(reservation)) {
            reservation.setFlight(null);
        }
    }

    /**
     * Adds a stopover to this flight after validating time constraints and airport validity
     * @param stop Stopover to add
     * @param now Current time
     * @return true if stopover added successfully, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) return false;
        
        Date stopArrival = stop.getArrivalTime();
        Date stopDeparture = stop.getDepartureTime();
        
        // Validate time sequence: departure < stopArrival < stopDeparture < arrival
        boolean validTiming = departureTime.before(stopArrival) && 
                             stopArrival.before(stopDeparture) && 
                             stopDeparture.before(arrivalTime);
        
        if (!validTiming || !stop.getAirport().servesCities()) {
            return false;
        }
        
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover from this flight
     * @param stop Stopover to remove
     * @param now Current time
     * @return true if removed successfully, false if flight has departed
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) return false;
        return stopovers.remove(stop);
    }

    /**
     * Retrieves all confirmed reservations for this flight
     * @return List of confirmed reservation IDs, or null if flight not open
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) return null;
        
        List<String> confirmedIds = reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
            
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking for passengers on a flight
     * @param flight Flight to book
     * @param now Current time
     * @param passengerNames List of passenger names
     * @return true if booking created successfully, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        // Validate flight status and departure time
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        // Check for duplicate names in request
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false;
        }
        
        Booking booking = new Booking(this);
        for (String name : passengerNames) {
            if (!booking.createReservation(flight, name)) {
                // Rollback created reservations
                booking.getReservations().forEach(r -> flight.removeReservation(r));
                return false;
            }
        }
        
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a pending reservation
     * @param reservationId ID of reservation to confirm
     * @param now Current time
     * @return true if confirmed successfully, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CONFIRMED, now);
    }

    /**
     * Cancels an existing reservation
     * @param reservationId ID of reservation to cancel
     * @param now Current time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CANCELED, now);
    }

    // Helper method to update reservation status
    private boolean updateReservationStatus(String reservationId, ReservationStatus status, Date now) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (now.after(flight.getDepartureTime()) || !flight.isOpenForBooking()) {
            return false;
        }
        
        reservation.setStatus(status);
        return true;
    }

    // Helper to find a reservation across all bookings
    private Reservation findReservation(String reservationId) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationId))
            .findFirst()
            .orElse(null);
    }
}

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
     * Publishes a flight for booking after validating constraints
     * @param flight Flight to publish
     * @param now Current time
     * @return true if published successfully, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        // Validate flight status (must be unpublished)
        if (flight.isOpenForBooking()) return false;
        
        // Validate temporal consistency
        if (now.after(flight.getDepartureTime()) || 
            flight.getDepartureTime().after(flight.getArrivalTime())) {
            return false;
        }
        
        // Validate route integrity
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight and cancels confirmed reservations
     * @param flightId ID of flight to close
     * @param now Current time
     * @return true if closed successfully, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);
            
        if (flight == null || !flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        flight.setOpenForBooking(false);
        
        // Cancel confirmed reservations
        flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(r -> r.setStatus(ReservationStatus.CANCELED));
            
        return true;
    }
    
    // Other methods like searchFlights would go here
}