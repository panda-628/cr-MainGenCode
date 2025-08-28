import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class City {
    // Simple city representation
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

    public List<City> getCities() {
        return Collections.unmodifiableList(servesForCities);
    }

    public void addCity(City city) {
        servesForCities.add(city);
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Stopover(Airport airport, Date arrivalTime, Date departureTime) {
        this.airport = airport;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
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
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;
    private Booking booking;

    public Reservation(String id, Passenger passenger, Flight flight, Booking booking) {
        this.id = id;
        this.passenger = passenger;
        this.status = ReservationStatus.PENDING;
        setFlight(flight);
        setBooking(booking);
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

    public void setFlight(Flight flight) {
        if (this.flight != null) {
            this.flight.removeReservation(this);
        }
        this.flight = flight;
        if (flight != null) {
            flight.addReservation(this);
        }
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public void addReservation(Reservation reservation) {
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
            reservation.setBooking(this);
        }
    }

    public void removeReservation(Reservation reservation) {
        if (reservations.remove(reservation)) {
            reservation.setBooking(null);
        }
    }
}

class Flight {
    private String id;
    private boolean openForBooking = false;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  Date departureTime, Date arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public String getId() {
        return id;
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
        return Collections.unmodifiableList(stopovers);
    }

    public void addStopover(Stopover stopover) {
        stopovers.add(stopover);
    }

    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public void addReservation(Reservation reservation) {
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
    }

    /**
     * Add a stopover to the flight after validating constraints.
     * @param stop The stopover to add
     * @param now Current time
     * @return true if stopover was added successfully, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) return false;
        
        Date stopArrival = stop.getArrivalTime();
        Date stopDeparture = stop.getDepartureTime();
        Airport airport = stop.getAirport();
        
        // Validate airport
        if (airport.getCities().isEmpty()) return false;
        
        // Validate stopover times
        if (!stopArrival.before(stopDeparture)) return false;
        if (!departureTime.before(stopArrival)) return false;
        if (!stopDeparture.before(arrivalTime)) return false;
        
        // Check overlap with existing stopovers
        for (Stopover existing : stopovers) {
            if (existing.getArrivalTime().after(stopArrival) && 
                existing.getDepartureTime().before(stopDeparture)) {
                return false;
            }
        }
        
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop Stopover to remove
     * @param now Current time
     * @return true if stopover was removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return now.before(departureTime) && stopovers.remove(stop);
    }

    /**
     * Get all confirmed reservation IDs for this flight.
     * @return List of reservation IDs if flight is open and reservations exist, 
     *         null otherwise
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) return null;
        
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(r.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

class Airline {
    private List<Flight> flights = new ArrayList<>();
    
    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }
    
    public void addFlight(Flight flight) {
        flights.add(flight);
    }
    
    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }
    
    /**
     * Publish a flight for booking after validating constraints.
     * @param flight Flight to publish
     * @param now Current timestamp
     * @return true if flight was published, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        // Validate flight status
        if (flight.isOpenForBooking()) return false;
        
        Date departure = flight.getDepartureTime();
        Date arrival = flight.getArrivalTime();
        Airport depAirport = flight.getDepartureAirport();
        Airport arrAirport = flight.getArrivalAirport();
        
        // Validate timestamps
        if (now.after(departure) || !departure.before(arrival)) return false;
        
        // Validate airport
        if (depAirport.equals(arrAirport)) return false;
        
        flight.setOpenForBooking(true);
        return true;
    }
    
    /**
     * Close an open flight and cancel all confirmed reservations.
     * @param flightId ID of flight to close
     * @param now Current timestamp
     * @return true if flight was closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking() || 
            now.after(flight.getDepartureTime())) {
            return false;
        }
        
        flight.setOpenForBooking(false);
        for (Reservation r : flight.getReservations()) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                r.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }
    
    private Flight findFlightById(String id) {
        for (Flight f : flights) {
            if (f.getId().equals(id)) return f;
        }
        return null;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();
    
    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }
    
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
    
    /**
     * Create a booking for passengers on a flight.
     * @param flight Target flight
     * @param now Current timestamp
     * @param passengerNames List of passenger names
     * @return true if booking was created, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        // Validate flight status
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        // Check for duplicate passengers
        Set<String> existingPassengers = new HashSet<>();
        for (Reservation r : flight.getReservations()) {
            if (r.getStatus() != ReservationStatus.CANCELED) {
                existingPassengers.add(r.getPassenger().getName());
            }
        }
        
        for (String name : passengerNames) {
            if (existingPassengers.contains(name)) return false;
        }
        
        Booking booking = new Booking(this);
        addBooking(booking);
        
        for (String name : passengerNames) {
            Passenger passenger = new Passenger(name);
            String reservationId = UUID.randomUUID().toString();
            Reservation reservation = new Reservation(
                reservationId, passenger, flight, booking
            );
        }
        return true;
    }
    
    /**
     * Confirm a pending reservation.
     * @param reservationId ID of reservation to confirm
     * @param now Current timestamp
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime()) ||
            reservation.getStatus() != ReservationStatus.PENDING) {
            return false;
        }
        
        reservation.setStatus(ReservationStatus.CONFIRMED);
        return true;
    }
    
    /**
     * Cancel a reservation.
     * @param reservationId ID of reservation to cancel
     * @param now Current timestamp
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime()) ||
            reservation.getStatus() == ReservationStatus.CANCELED) {
            return false;
        }
        
        reservation.setStatus(ReservationStatus.CANCELED);
        return true;
    }
    
    private Reservation findReservation(String id) {
        for (Booking booking : bookings) {
            for (Reservation r : booking.getReservations()) {
                if (r.getId().equals(id)) return r;
            }
        }
        return null;
    }
}