import java.util.*;
import java.util.stream.Collectors;

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publishes a flight for booking after validating conditions.
     * @param flight The flight to be published
     * @param now Current system time
     * @return true if flight is successfully published, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        // Check if flight is already open
        if (flight.isOpenForBooking()) {
            return false;
        }
        
        // Check temporal consistency: now < departure < arrival
        if (!now.before(flight.getDepartureTime()) ||
            !flight.getDepartureTime().before(flight.getArrivalTime())) {
            return false;
        }
        
        // Check route integrity
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight before departure and cancels confirmed reservations.
     * @param flightId ID of the flight to close
     * @param now Current system time
     * @return true if flight is successfully closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId)) {
                if (!f.isOpenForBooking() || !now.before(f.getDepartureTime())) {
                    return false;
                }
                f.setOpenForBooking(false);
                for (Reservation r : f.getReservations()) {
                    if (r.getStatus() == ReservationStatus.CONFIRMED) {
                        r.setStatus(ReservationStatus.CANCELED);
                    }
                }
                return true;
            }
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

    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport d) {
        this.departureAirport = d;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport a) {
        this.arrivalAirport = a;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation r) {
        reservations.add(r);
    }

    public void removeReservation(Reservation r) {
        reservations.remove(r);
    }

    /**
     * Adds a stopover after validating schedule and airport validity.
     * @param stop Stopover to be added
     * @param now Current system time
     * @return true if stopover is successfully added, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (!now.before(departureTime)) {
            return false;
        }
        if (stop.getArrivalTime().before(departureTime) || 
            stop.getArrivalTime().after(arrivalTime) ||
            stop.getDepartureTime().before(stop.getArrivalTime()) ||
            stop.getDepartureTime().after(arrivalTime)) {
            return false;
        }
        if (stop.getAirport().getCities().isEmpty()) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover before flight departure.
     * @param stop Stopover to be removed
     * @param now Current system time
     * @return true if stopover is successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (!now.before(departureTime)) {
            return false;
        }
        return stopovers.remove(stop);
    }

    /**
     * Retrieves confirmed reservations for this flight when open.
     * @return List of reservation IDs or null if flight is not open
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) {
            return null;
        }
        return reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport a) {
        this.airport = a;
    }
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

    public void addCity(City c) {
        servesForCities.add(c);
    }

    public void removeCity(City c) {
        servesForCities.remove(c);
    }
}

class City {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking with pending reservations for passengers.
     * @param flight Flight to be booked
     * @param now Current system time
     * @param passengerNames List of passenger names
     * @return true if booking is successful, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || !now.before(flight.getDepartureTime())) {
            return false;
        }
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false; // Duplicate passengers
        }
        
        Booking booking = new Booking(this);
        bookings.add(booking);
        for (String name : passengerNames) {
            booking.createReservation(flight, name, now);
        }
        return true;
    }

    /**
     * Confirms a pending reservation after validation.
     * @param reservationId ID of reservation to confirm
     * @param now Current system time
     * @return true if confirmation is successful, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        Reservation r = findReservation(reservationId);
        return updateReservationStatus(r, ReservationStatus.CONFIRMED, now);
    }

    /**
     * Cancels a reservation after validation.
     * @param reservationId ID of reservation to cancel
     * @param now Current system time
     * @return true if cancellation is successful, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        Reservation r = findReservation(reservationId);
        return updateReservationStatus(r, ReservationStatus.CANCELED, now);
    }

    private Reservation findReservation(String reservationId) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationId)) {
                    return r;
                }
            }
        }
        return null;
    }

    private boolean updateReservationStatus(Reservation r, ReservationStatus status, Date now) {
        if (r == null || 
            r.getStatus() != ReservationStatus.PENDING || 
            !r.getFlight().isOpenForBooking() ||
            !now.before(r.getFlight().getDepartureTime())) {
            return false;
        }
        r.setStatus(status);
        return true;
    }
}

class Passenger {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
     * Creates a new reservation for a passenger.
     * @param flight Flight being reserved
     * @param passengerName Name of passenger
     * @param now Current system time
     * @return true if reservation is created, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (!flight.isOpenForBooking() || !now.before(flight.getDepartureTime())) {
            return false;
        }
        Passenger passenger = new Passenger();
        passenger.setName(passengerName);
        
        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setPassenger(passenger);
        reservation.setFlight(flight);
        
        reservations.add(reservation);
        flight.addReservation(reservation);
        return true;
    }
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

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

    public void setStatus(ReservationStatus s) {
        this.status = s;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}