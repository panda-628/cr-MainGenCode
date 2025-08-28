import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airport with its unique ID and the city it serves.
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

/**
 * Represents a stopover in a flight with departure and arrival airports and times.
 */
class Stopover {
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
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

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
}

/**
 * Represents a flight with its details and status.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private FlightStatus status;
    private boolean published;
    private List<Booking> bookings;

 enum FlightStatus {
        OPEN, CLOSED
    }

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.status = FlightStatus.OPEN;
        this.published = false;
        this.bookings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Publishes the flight for booking if it meets all the criteria.
     * @return true if successful, false otherwise.
     */
    public boolean publishForBooking() {
        if (this.published) {
            return false;
        }
        LocalDateTime currentTime = LocalDateTime.now();
        if (!currentTime.isBefore(this.departureTime) || !this.departureTime.isBefore(this.arrivalTime)) {
            return false;
        }
        if (this.departureAirport.getId().equals(this.arrivalAirport.getId())) {
            return false;
        }
        this.published = true;
        this.status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stopover The stopover to add.
     * @return true if successful, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(this.departureTime)) {
            return false;
        }
        if (!(this.departureTime.isBefore(stopover.getDepartureTime()) && stopover.getArrivalTime().isBefore(this.arrivalTime))) {
            return false;
        }
        if (stopover.getDepartureAirport().getCity() == null || stopover.getArrivalAirport().getCity() == null) {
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
    public boolean removeStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(this.departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * @return true if successful, false otherwise.
     */
    public boolean closeFlight() {
        if (this.status != FlightStatus.OPEN) {
            return false;
        }
        this.status = FlightStatus.CLOSED;
        for (Booking booking : this.bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getStatus() == Reservation.ReservationStatus.CONFIRMED) {
                    reservation.cancel();
                }
            }
        }
        return true;
    }

    /**
     * Retrieves all confirmed reservation IDs for this flight.
     * @return List of reservation IDs, or null if none.
     */
    public List<String> retrieveConfirmedReservations() {
        if (this.status != FlightStatus.OPEN) {
            return null;
        }
        List<String> reservationIds = new ArrayList<>();
        for (Booking booking : this.bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getStatus() == Reservation.ReservationStatus.CONFIRMED) {
                    reservationIds.add(reservation.getId());
                }
            }
        }
        return reservationIds.isEmpty() ? null : reservationIds;
    }

    /**
     * Creates a booking for the given customer and passengers.
     * @param customer The customer making the booking.
     * @param passengers List of passenger names.
     * @return true if successful, false otherwise.
     */
    public boolean createBooking(Customer customer, List<String> passengers) {
        if (this.status != FlightStatus.OPEN) {
            return false;
        }
        if (LocalDateTime.now().isAfter(this.departureTime)) {
            return false;
        }
        // Check for duplicate passengers
        List<String> existingPassengers = new ArrayList<>();
        for (Booking booking : this.bookings) {
            for (Reservation reservation : booking.getReservations()) {
                existingPassengers.add(reservation.getPassengerName());
            }
        }
        for (String passenger : passengers) {
            if (existingPassengers.contains(passenger)) {
                return false;
            }
        }
        // Create a new booking
        Booking booking = new Booking(customer, this);
        for (String passenger : passengers) {
            Reservation reservation = new Reservation();
            reservation.setFlight(this);
            reservation.setPassengerName(passenger);
            reservation.setStatus(Reservation.ReservationStatus.PENDING);
            reservation.setId(UUID.randomUUID().toString());
            booking.addReservation(reservation);
        }
        this.bookings.add(booking);
        return true;
    }
}

/**
 * Represents a reservation for a passenger on a flight.
 */
class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private ReservationStatus status;

 enum ReservationStatus {
        PENDING, CONFIRMED, CANCELED
    }

    public Reservation() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    /**
     * Confirms the reservation if the flight is still open and hasn't departed.
     * @return true if successful, false otherwise.
     */
    public boolean confirm() {
        if (this.flight.getStatus() != Flight.FlightStatus.OPEN || 
            LocalDateTime.now().isAfter(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CONFIRMED;
        return true;
    }

    /**
     * Cancels the reservation if the flight hasn't departed.
     * @return true if successful, false otherwise.
     */
    public boolean cancel() {
        if (LocalDateTime.now().isAfter(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CANCELED;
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
        this.reservations = new ArrayList<>();
    }
    public Booking(Customer customer, Flight flight) {
        this.customer = customer;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
    }
}

/**
 * Represents a customer with a name.
 */
class Customer {
    private String name;

public Customer() {
    }
    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:24:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
