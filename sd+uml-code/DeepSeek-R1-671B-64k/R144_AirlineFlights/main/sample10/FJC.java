import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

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

class City {
    // Implementation depends on additional requirements
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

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
     * Adds a stopover to this flight after validating constraints.
     * 
     * @param stop The stopover to be added
     * @param now The current time for validation
     * @return true if stopover was successfully added, false otherwise
     * @throws IllegalArgumentException if stopover times are invalid or airport has no cities
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false; // Flight has already departed
        }
        
        if (stop.getAirport() == null || stop.getAirport().getCities().isEmpty()) {
            throw new IllegalArgumentException("Stopover airport must serve at least one city");
        }
        
        if (stop.getArrivalTime() == null || stop.getDepartureTime() == null ||
            stop.getArrivalTime().after(stop.getDepartureTime()) ||
            stop.getArrivalTime().before(departureTime) ||
            stop.getDepartureTime().after(arrivalTime)) {
            throw new IllegalArgumentException("Invalid stopover times");
        }
        
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover from this flight.
     * 
     * @param stop The stopover to be removed
     * @param now The current time for validation
     * @return true if stopover was successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false; // Flight has already departed
        }
        return stopovers.remove(stop);
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     * 
     * @return List of confirmed reservations, or empty list if none exist
     */
    public List<Reservation> getConfirmedReservations() {
        return reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .collect(Collectors.toList());
    }
    
    // Helper method to add reservation (maintains bidirectional relationship)
    void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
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

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a new reservation for this booking.
     * 
     * @param flight Flight to reserve
     * @param passengerName Name of passenger
     * @param now Current time for validation
     * @return true if reservation was created successfully
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (now.after(flight.getDepartureTime())) {
            return false; // Flight has already departed
        }
        
        Passenger passenger = new Passenger(passengerName);
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, flight);
        reservations.add(reservation);
        flight.addReservation(reservation); // Maintain bidirectional relationship
        return true;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a new booking for this customer.
     * 
     * @param flight Flight to book
     * @param now Current time for validation
     * @param passengerNames List of passenger names
     * @return true if booking was created successfully
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false; // Flight not available or has departed
        }
        
        // Check for duplicate passengers
        boolean hasDuplicates = passengerNames.stream()
            .distinct()
            .count() != passengerNames.size();
        
        if (hasDuplicates) {
            return false;
        }

        // Check existing reservations for duplicates
        for (String name : passengerNames) {
            boolean passengerExists = flight.getReservations().stream()
                .anyMatch(r -> r.getPassenger().getName().equals(name));
            if (passengerExists) {
                return false;
            }
        }

        Booking booking = new Booking(this);
        for (String name : passengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false;
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a pending reservation.
     * 
     * @param reservationID ID of reservation to confirm
     * @param now Current time for validation
     * @return true if reservation was successfully confirmed
     */
    public boolean confirm(String reservationID, Date now) {
        Reservation reservation = findReservation(reservationID);
        if (reservation == null || 
            !reservation.getFlight().isOpenForBooking() ||
            now.after(reservation.getFlight().getDepartureTime()) ||
            reservation.getStatus() != ReservationStatus.PENDING) {
            return false;
        }
        reservation.setStatus(ReservationStatus.CONFIRMED);
        return true;
    }

    /**
     * Cancels a reservation.
     * 
     * @param reservationID ID of reservation to cancel
     * @param now Current time for validation
     * @return true if reservation was successfully canceled
     */
    public boolean cancel(String reservationID, Date now) {
        Reservation reservation = findReservation(reservationID);
        if (reservation == null || 
            now.after(reservation.getFlight().getDepartureTime())) {
            return false;
        }
        reservation.setStatus(ReservationStatus.CANCELED);
        return true;
    }
    
    // Helper to find reservation in customer's bookings
    private Reservation findReservation(String reservationID) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationID))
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
     * Publishes a flight to make it available for bookings.
     * 
     * @param flight Flight to publish
     * @param now Current time for validation
     * @return true if flight was successfully published
     * @throws IllegalArgumentException if flight data is invalid
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) {
            return false; // Already published
        }
        
        if (flight.getDepartureAirport() == null || 
            flight.getArrialAirport() == null ||
            flight.getDepartureAirport().equals(flight.getArrialAirport())) {
            throw new IllegalArgumentException("Invalid airport configuration");
        }
        
        if (flight.getDepartureTime() == null || 
            flight.getArrivalTime() == null ||
            now.after(flight.getDepartureTime()) ||
            flight.getDepartureTime().after(flight.getArrivalTime())) {
            throw new IllegalArgumentException("Invalid flight schedule");
        }
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes a flight and cancels all confirmed reservations.
     * 
     * @param flightId ID of flight to close
     * @param now Current time for validation
     * @return true if flight was successfully closed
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

    /**
     * Retrieves confirmed reservation IDs for a specific flight.
     * 
     * @param flightId ID of flight to query
     * @return List of reservation IDs if flight is open, null otherwise
     */
    public List<String> getConfirmedReservationIdsForFlight(String flightId) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking()) {
            return null;
        }
        
        List<String> confirmedIds = flight.getConfirmedReservations().stream()
            .map(Reservation::getId)
            .collect(Collectors.toList());
            
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
    
    // Helper to find flight by ID
    private Flight findFlightById(String flightId) {
        return flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);
    }
}