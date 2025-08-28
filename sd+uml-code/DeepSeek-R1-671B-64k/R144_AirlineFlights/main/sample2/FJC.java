import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

 class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        if (!flights.contains(flight)) {
            flights.add(flight);
        }
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publishes a flight to make it available for bookings.
     * Validates departure/arrival timestamps, ensures temporal consistency (currentTime < departure < arrival),
     * checks departure and arrival airports are different, and verifies the flight is unpublished and open.
     * 
     * @param flight The flight to be published
     * @param currentTime The current timestamp to validate against
     * @return true if the flight was successfully published, false otherwise
     */
    public boolean publishFlight(Flight flight, Date currentTime) {
        if (flight == null) return false;
        
        // Check if flight is already published
        if (flight.isOpenForBooking()) {
            return false;
        }
        
        // Validate timestamps
        Date departure = flight.getDepartureTime();
        Date arrival = flight.getArrivalTime();
        if (departure == null || arrival == null) {
            return false;
        }
        
        // Check temporal consistency
        if (currentTime.after(departure) || departure.after(arrival)) {
            return false;
        }
        
        // Check route integrity
        Airport depAirport = flight.getDepartureAirport();
        Airport arrAirport = flight.getArrivalAirport();
        if (depAirport == null || arrAirport == null || 
            depAirport.equals(arrAirport)) {
            return false;
        }
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight before departure, canceling all confirmed reservations.
     * 
     * @param flightId The ID of the flight to close
     * @param currentTime The current timestamp to validate against
     * @return true if the flight was closed successfully, false otherwise
     */
    public boolean closeFlight(String flightId, Date currentTime) {
        Flight flight = findFlightById(flightId);
        if (flight == null) return false;
        
        if (!flight.isOpenForBooking() || 
            currentTime.after(flight.getDepartureTime())) {
            return false;
        }
        
        flight.setOpenForBooking(false);
        for (Reservation res : flight.getReservations()) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    private Flight findFlightById(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId)) {
                return flight;
            }
        }
        return null;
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

    public Flight(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public boolean isOpenForBooking() { return openForBooking; }
    public void setOpenForBooking(boolean open) { this.openForBooking = open; }
    
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date time) { this.departureTime = time; }
    
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date time) { this.arrivalTime = time; }
    
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport airport) { this.departureAirport = airport; }
    
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport airport) { this.arrivalAirport = airport; }
    
    public List<Stopover> getStopovers() { return stopovers; }
    public List<Reservation> getReservations() { return reservations; }

    /**
     * Adds a reservation to this flight, maintaining bidirectional links.
     * 
     * @param reservation The reservation to add
     */
    public void addReservation(Reservation reservation) {
        if (reservation == null || reservations.contains(reservation)) return;
        reservations.add(reservation);
        if (reservation.getFlight() != this) {
            reservation.setFlight(this);
        }
    }

    /**
     * Removes a reservation from this flight, maintaining bidirectional links.
     * 
     * @param reservation The reservation to remove
     */
    public void removeReservation(Reservation reservation) {
        if (reservation == null) return;
        reservations.remove(reservation);
        if (reservation.getFlight() == this) {
            reservation.setFlight(null);
        }
    }

    /**
     * Adds a stopover to this flight after validating pre-departure status,
     * airport validity, and temporal fit within the flight schedule.
     * 
     * @param stop The stopover to add
     * @param currentTime The current timestamp to validate against
     * @return true if the stopover was added successfully, false otherwise
     */
    public boolean addStopover(Stopover stop, Date currentTime) {
        if (stop == null || currentTime.after(departureTime)) return false;
        
        // Validate airport serves cities
        if (stop.getAirport() == null || 
            stop.getAirport().getCities().isEmpty()) {
            return false;
        }
        
        // Validate stopover times fit within flight
        Date stopArrival = stop.getArrivalTime();
        Date stopDeparture = stop.getDepartureTime();
        if (stopArrival == null || stopDeparture == null ||
            departureTime.after(stopArrival) || 
            stopArrival.after(stopDeparture) || 
            stopDeparture.after(arrivalTime)) {
            return false;
        }
        
        stopovers.add(stop);
        return true;
    }

    /**
     * Deletes a stopover from this flight if pre-departure.
     * 
     * @param stop The stopover to delete
     * @param currentTime The current timestamp to validate against
     * @return true if the stopover was removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date currentTime) {
        if (stop == null || currentTime.after(departureTime)) return false;
        return stopovers.remove(stop);
    }

    /**
     * Retrieves IDs of all confirmed reservations for this flight.
     * Only returns data if the flight is currently open for booking.
     * 
     * @return List of confirmed reservation IDs, or null if flight is closed or none exist
     */
    public List<String> getConfirmedReservationIds() {
        if (!openForBooking) return null;
        
        List<String> ids = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                ids.add(res.getId());
            }
        }
        return ids.isEmpty() ? null : ids;
    }
}

 class Stopover {
    private Date arrivalTime;
    private Date departureTime;
    private Airport airport;

    // Getters and Setters
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date time) { this.arrivalTime = time; }
    
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date time) { this.departureTime = time; }
    
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}

 class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public Airport(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
    public List<City> getCities() { return servesForCities; }
    
    public void addCity(City city) {
        if (city != null && !servesForCities.contains(city)) {
            servesForCities.add(city);
        }
    }
}

 class City {
    // City details can be extended as needed
}

 class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking for passengers on a flight.
     * Validates flight status, pre-departure timing, and passenger uniqueness.
     * 
     * @param flight The flight to book
     * @param currentTime Current timestamp for validation
     * @param passengerNames List of passenger names
     * @return true if booking succeeded, false otherwise
     */
    public boolean addBooking(Flight flight, Date currentTime, List<String> passengerNames) {
        if (flight == null || passengerNames == null || passengerNames.isEmpty() || 
            !flight.isOpenForBooking() || currentTime.after(flight.getDepartureTime())) {
            return false;
        }
        
        // Check for duplicate names in the request
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false;
        }
        
        // Check for existing passengers on the flight
        Set<String> existingPassengers = new HashSet<>();
        for (Reservation res : flight.getReservations()) {
            existingPassengers.add(res.getPassenger().getName());
        }
        for (String name : passengerNames) {
            if (existingPassengers.contains(name)) {
                return false;
            }
        }
        
        Booking booking = new Booking(this);
        bookings.add(booking);
        for (String name : passengerNames) {
            booking.createReservation(flight, name, currentTime);
        }
        return true;
    }

    /**
     * Confirms a pending reservation if valid.
     * 
     * @param reservationId ID of the reservation to confirm
     * @param currentTime Timestamp for validation
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, Date currentTime) {
        return updateReservationStatus(reservationId, ReservationStatus.CONFIRMED, currentTime);
    }

    /**
     * Cancels a reservation if valid.
     * 
     * @param reservationId ID of the reservation to cancel
     * @param currentTime Timestamp for validation
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, Date currentTime) {
        return updateReservationStatus(reservationId, ReservationStatus.CANCELED, currentTime);
    }

    private boolean updateReservationStatus(String reservationId, ReservationStatus status, Date currentTime) {
        Reservation res = findReservation(reservationId);
        if (res == null) return false;
        
        Flight flight = res.getFlight();
        if (flight == null || !flight.isOpenForBooking() || 
            currentTime.after(flight.getDepartureTime())) {
            return false;
        }
        
        res.setStatus(status);
        return true;
    }

    private Reservation findReservation(String reservationId) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    return res;
                }
            }
        }
        return null;
    }
}

 class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    // Getters
    public List<Reservation> getReservations() { return reservations; }
    public Customer getCustomer() { return customer; }

    /**
     * Creates a reservation for a passenger on a flight.
     * 
     * @param flight The flight to reserve
     * @param passengerName Name of the passenger
     * @param currentTime Timestamp for validation
     * @return true if reservation was created, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName, Date currentTime) {
        if (flight == null || passengerName == null || 
            !flight.isOpenForBooking() || currentTime.after(flight.getDepartureTime())) {
            return false;
        }
        
        Passenger passenger = new Passenger(passengerName);
        String id = UUID.randomUUID().toString();
        Reservation res = new Reservation(id, passenger, flight, this);
        reservations.add(res);
        flight.addReservation(res);
        return true;
    }
}

 class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

 enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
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
        setFlight(flight);
        setBooking(booking);
        this.status = ReservationStatus.PENDING;
    }

    // Getters and Setters
    public String getId() { return id; }
    
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    
    public Passenger getPassenger() { return passenger; }
    
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) {
        if (this.flight == flight) return;
        if (this.flight != null) {
            this.flight.removeReservation(this);
        }
        this.flight = flight;
        if (flight != null) {
            flight.addReservation(this);
        }
    }
    
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) {
        if (this.booking == booking) return;
        if (this.booking != null) {
            this.booking.getReservations().remove(this);
        }
        this.booking = booking;
        if (booking != null && !booking.getReservations().contains(this)) {
            booking.getReservations().add(this);
        }
    }
}