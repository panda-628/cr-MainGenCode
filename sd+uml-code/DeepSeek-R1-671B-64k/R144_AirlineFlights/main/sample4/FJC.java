import java.util.*;

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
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
        return servesForCities;
    }

    public void addCity(City city) {
        if (!servesForCities.contains(city)) {
            servesForCities.add(city);
        }
    }
}

class City {
    private String name;

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Stopover {
    private Date arrivalTime;
    private Date departureTime;
    private Airport airport;

    public Stopover(Date arrivalTime, Date departureTime, Airport airport) {
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.airport = airport;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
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
    private Airport arrivalAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id) {
        this.id = id;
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

    public void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
            reservation.setFlight(this);
        }
    }

    public void removeReservation(Reservation reservation) {
        if (reservation != null && reservations.remove(reservation)) {
            reservation.setFlight(null);
        }
    }

    /**
     * Adds a stopover to the flight after validating temporal constraints and airport validity.
     * @param stop The stopover to add
     * @param now The current time
     * @return true if the stopover was successfully added, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false; // Flight has already departed
        }
        if (stop == null || stop.getAirport() == null || stop.getArrivalTime() == null || stop.getDepartureTime() == null) {
            return false;
        }
        if (stop.getAirport().getCities().isEmpty()) {
            return false; // Airport must serve at least one city
        }
        if (stop.getArrivalTime().before(departureTime) || 
            stop.getArrivalTime().after(arrivalTime) || 
            stop.getDepartureTime().before(stop.getArrivalTime()) || 
            stop.getDepartureTime().after(arrivalTime)) {
            return false; // Stopover times must fit within flight schedule
        }
        if (stop.getAirport().equals(departureAirport) || stop.getAirport().equals(arrivalAirport)) {
            return false; // Stopover airport must be different from endpoints
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover from the flight if the flight hasn't departed.
     * @param stop The stopover to remove
     * @param now The current time
     * @return true if the stopover was successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false; // Flight has already departed
        }
        return stopovers.remove(stop);
    }

    /**
     * Gets all confirmed reservations for this flight.
     * @return List of confirmed reservations, or empty list if none
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(r);
            }
        }
        return confirmed;
    }

    /**
     * Retrieves IDs of all confirmed reservations for this flight, provided the flight is open.
     * @return List of reservation IDs, or null if flight is closed or no confirmed reservations
     */
    public List<String> getConfirmedReservationIds() {
        if (!openForBooking) {
            return null;
        }
        List<String> ids = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                ids.add(r.getId());
            }
        }
        return ids.isEmpty() ? null : ids;
    }
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        if (flight != null && !flights.contains(flight)) {
            flights.add(flight);
        }
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publishes a flight to make it available for bookings after validating constraints.
     * @param f Flight to publish
     * @param now Current time
     * @return true if flight was successfully published, false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.isOpenForBooking()) {
            return false; // Already published
        }
        if (f.getDepartureTime() == null || f.getArrivalTime() == null) {
            return false; // Missing timestamps
        }
        if (now.after(f.getDepartureTime()) || 
            f.getDepartureTime().after(f.getArrivalTime())) {
            return false; // Temporal violation
        }
        if (f.getDepartureAirport() == null || 
            f.getArrivalAirport() == null || 
            f.getDepartureAirport().equals(f.getArrivalAirport())) {
            return false; // Route violation
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight, cancels all confirmed reservations.
     * @param flightId ID of flight to close
     * @param now Current time
     * @return true if flight was successfully closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId)) {
                if (!f.isOpenForBooking() || now.after(f.getDepartureTime())) {
                    return false; // Cannot close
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
        return false; // Flight not found
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Placeholder implementation - would match origin/dest/date
        return new ArrayList<>();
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

    public Reservation(String id) {
        this.id = id;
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
    private String id;
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a new reservation in this booking.
     * @param flight Flight to book
     * @param passengerName Name of passenger
     * @param now Current time
     * @return true if reservation was created, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (flight == null || !flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        Reservation reservation = new Reservation(UUID.randomUUID().toString());
        reservation.setPassenger(new Passenger(passengerName));
        reservation.setFlight(flight);
        flight.addReservation(reservation);
        reservations.add(reservation);
        return true;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a new booking with reservations for each passenger.
     * @param flight Flight to book
     * @param now Current time
     * @param passengerNames List of passenger names
     * @return true if booking was created, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (flight == null || !flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false; // Duplicate passengers
        }
        Booking booking = new Booking(UUID.randomUUID().toString(), this);
        for (String name : passengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false;
            }
        }
        bookings.add(booking);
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

    /**
     * Confirms a pending reservation.
     * @param reservationId ID of reservation to confirm
     * @param now Current time
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        Reservation res = findReservation(reservationId);
        if (res == null || res.getStatus() != ReservationStatus.PENDING) {
            return false;
        }
        Flight flight = res.getFlight();
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        res.setStatus(ReservationStatus.CONFIRMED);
        return true;
    }

    /**
     * Cancels a reservation.
     * @param reservationId ID of reservation to cancel
     * @param now Current time
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        Reservation res = findReservation(reservationId);
        if (res == null) {
            return false;
        }
        Flight flight = res.getFlight();
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        res.setStatus(ReservationStatus.CANCELED);
        return true;
    }
}