import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airport with its unique identifier and the city it serves.
 */
class Airport {
    private String id;
    private String city;

public Airport() {
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

/**
 * Represents a stopover in a flight, including arrival and departure times and the airport.
 */
class Stopover {
    private Airport airport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // Getters and setters
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
}

/**
 * Represents a reservation for a passenger on a specific flight.
 */
class Reservation {
    private String id;
    private String status; // pending, confirmed, canceled
    private String passenger;
    private Flight flight;
    private Booking booking;

    public Reservation() {
        this.id = UUID.randomUUID().toString();
        this.status = "pending";
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPassenger() { return passenger; }
    public void setPassenger(String passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    /**
     * Confirms the reservation.
     * @return true if successful, false otherwise.
     */
    public boolean confirm() {
        this.status = "confirmed";
        return true;
    }

    /**
     * Cancels the reservation.
     * @return true if successful, false otherwise.
     */
    public boolean cancel() {
        this.status = "canceled";
        return true;
    }
}

/**
 * Represents a booking made by a customer for a flight.
 */
class Booking {
    private String id;
    private Customer customer;
    private Flight flight;
    private List<Reservation> reservations;

    public Booking() {
        this.id = UUID.randomUUID().toString();
        this.reservations = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}

/**
 * Represents a customer who can make bookings.
 */
class Customer {
    private String name;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.bookings = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
}

/**
 * Represents a flight with its details and operations.
 */
class Flight {
    private String id;
    private String status; // open, closed, etc.
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;
    private List<Booking> bookings;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.status = "closed"; // default status
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Publishes the flight for booking.
     * Checks that departure and arrival times are valid, current time is before departure,
     * departure is before arrival, and departure airport is different from arrival.
     * Flight must not be already published.
     * @return true if successful, false otherwise.
     */
    public boolean publishFlight() {
        if (this.status.equals("open")) {
            return false;
        }
        if (departureTime == null || arrivalTime == null) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(departureTime) || !departureTime.isBefore(arrivalTime)) {
            return false;
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        this.status = "open";
        return true;
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover The stopover to add.
     * @return true if successful, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        if (stopover.getArrivalTime().isAfter(this.arrivalTime) ||
            stopover.getDepartureTime().isBefore(this.departureTime)) {
            return false;
        }
        if (stopover.getDepartureTime().isAfter(stopover.getArrivalTime())) {
            return false;
        }
        if (stopover.getAirport() == null || stopover.getAirport().getCity() == null) {
            return false;
        }
        this.stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove.
     * @return true if successful, false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * @return true if successful, false otherwise.
     */
    public boolean closeFlight() {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        this.status = "closed";
        for (Reservation res : this.reservations) {
            if (res.getStatus().equals("confirmed")) {
                res.cancel();
            }
        }
        return true;
    }

    /**
     * Creates a booking for the given customer and passengers.
     * @param customer The customer making the booking.
     * @param passengers List of passenger names.
     * @return true if successful, false otherwise.
     */
    public boolean createBooking(Customer customer, List<String> passengers) {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        List<String> existingPassengers = new ArrayList<>();
        for (Reservation res : this.reservations) {
            existingPassengers.add(res.getPassenger());
        }
        for (String passenger : passengers) {
            if (existingPassengers.contains(passenger)) {
                return false;
            }
        }
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setFlight(this);
        this.bookings.add(booking);
        for (String passenger : passengers) {
            Reservation res = new Reservation();
            res.setPassenger(passenger);
            res.setFlight(this);
            res.setBooking(booking);
            this.reservations.add(res);
            booking.getReservations().add(res);
        }
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     * @param reservation The reservation to confirm.
     * @return true if successful, false otherwise.
     */
    public boolean confirmReservation(Reservation reservation) {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        if (reservation.getFlight() != this) {
            return false;
        }
        reservation.confirm();
        return true;
    }

    /**
     * Cancels a reservation by its ID.
     * @param reservation The reservation to cancel.
     * @return true if successful, false otherwise.
     */
    public boolean cancelReservation(Reservation reservation) {
        if (!this.status.equals("open")) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime)) {
            return false;
        }
        if (reservation.getFlight() != this) {
            return false;
        }
        reservation.cancel();
        return true;
    }

    /**
     * Retrieves all confirmed reservation IDs for this flight.
     * @return List of confirmed reservation IDs, or null if none.
     */
    public List<String> getConfirmedReservations() {
        if (!this.status.equals("open")) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation res : this.reservations) {
            if (res.getStatus().equals("confirmed")) {
                confirmedIds.add(res.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:07:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
