import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a city served by airports
 */
class City {
    // City can be extended with additional attributes as needed
}

/**
 * Represents an airport with unique ID and served cities
 */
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
        return servesForCities;
    }

    public void addCity(City city) {
        servesForCities.add(city);
    }
}

/**
 * Represents reservation status options
 */
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents a passenger with name identifier
 */
class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a flight stopover
 */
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

/**
 * Represents a flight reservation
 */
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

/**
 * Represents a booking containing multiple reservations
 */
class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        Passenger passenger = new Passenger(passengerName);
        String reservationId = UUID.randomUUID().toString();
        Reservation reservation = new Reservation(reservationId, passenger, flight);
        flight.addReservation(reservation);
        reservations.add(reservation);
        return true;
    }
}

/**
 * Represents a flight
 */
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

    // Getters and Setters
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
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    /**
     * Add a stopover to the flight
     * @param stop Stopover to add
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) return false;
        if (stop.getArrivalTime().before(departureTime) || 
            stop.getArrivalTime().after(arrivalTime)) return false;
        if (stop.getDepartureTime().before(stop.getArrivalTime()) || 
            stop.getDepartureTime().after(arrivalTime)) return false;
        if (stop.getAirport().getCities().isEmpty()) return false;
        
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight
     * @param stop Stopover to remove
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) return false;
        return stopovers.remove(stop);
    }

    /**
     * Get confirmed reservations for this flight
     * @return List of confirmed reservation IDs or null if none
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) return null;
        
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(res.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Check if passenger exists in non-canceled reservations
     * @param passengerName Passenger name to check
     * @return true if passenger exists, false otherwise
     */
    public boolean hasPassenger(String passengerName) {
        for (Reservation res : reservations) {
            if (res.getStatus() != ReservationStatus.CANCELED && 
                res.getPassenger().getName().equals(passengerName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an airline managing flights
 */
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
     * Publish a flight for booking
     * @param flight Flight to publish
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) return false;
        if (now.after(flight.getDepartureTime())) return false;
        if (flight.getDepartureTime().after(flight.getArrivalTime())) return false;
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) return false;
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight
     * @param flightId Flight ID to close
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking()) return false;
        if (now.after(flight.getDepartureTime())) return false;
        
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

/**
 * Represents a customer making bookings
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Create a booking for passengers on a flight
     * @param flight Flight to book
     * @param now Current time
     * @param passengerNames List of passenger names
     * @return true if successful, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking()) return false;
        if (now.after(flight.getDepartureTime())) return false;
        
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) return false;
        
        for (String name : passengerNames) {
            if (flight.hasPassenger(name)) return false;
        }
        
        Booking booking = new Booking(this);
        bookings.add(booking);
        for (String name : passengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Confirm a reservation
     * @param reservationId Reservation ID to confirm
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        Reservation res = findReservation(reservationId);
        if (res == null) return false;
        if (!res.getFlight().isOpenForBooking()) return false;
        if (now.after(res.getFlight().getDepartureTime())) return false;
        
        res.setStatus(ReservationStatus.CONFIRMED);
        return true;
    }

    /**
     * Cancel a reservation
     * @param reservationId Reservation ID to cancel
     * @param now Current time
     * @return true if successful, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        Reservation res = findReservation(reservationId);
        if (res == null) return false;
        if (!res.getFlight().isOpenForBooking()) return false;
        if (now.after(res.getFlight().getDepartureTime())) return false;
        
        res.setStatus(ReservationStatus.CANCELED);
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