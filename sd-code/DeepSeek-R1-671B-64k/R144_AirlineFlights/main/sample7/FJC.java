import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Represents an airport with a unique identifier and the cities it serves.
 */
 class Airport {
    private String id;
    private List<String> cities = new ArrayList<>();

public Airport() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getCities() {
        return cities;
    }

    public void setCities(List<String> cities) {
        this.cities = cities;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airport airport = (Airport) o;
        return Objects.equals(id, airport.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a flight's stopover at an airport with arrival and departure times.
 */
 class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stopover stopover = (Stopover) o;
        return Objects.equals(airport, stopover.airport) &&
                Objects.equals(arrivalTime, stopover.arrivalTime) &&
                Objects.equals(departureTime, stopover.departureTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(airport, arrivalTime, departureTime);
    }
}

/**
 * Represents the status of a flight: CREATED, OPEN, or CLOSED.
 */
 enum FlightStatus {
    CREATED, OPEN, CLOSED
}

/**
 * Represents the status of a reservation: PENDING, CONFIRMED, or CANCELED.
 */
 enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents a flight with unique id, airports, schedule, status, bookings, and stopovers.
 */
 class Flight {
    private String id;
    private FlightStatus status = FlightStatus.CREATED;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stopover> stopovers = new ArrayList<>();

public Flight() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    /**
     * Publishes the flight for booking after validating conditions.
     * <p>
     * The flight must be in CREATED status, have valid timestamps (departure before arrival),
     * different departure and arrival airports, and departure must be in the future.
     *
     * @return true if successfully published, false otherwise
     */
    public boolean publish() {
        if (status != FlightStatus.CREATED) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        if (departureTime.isBefore(now) || 
            !departureTime.isBefore(arrivalTime) || 
            departureAirport.equals(arrivalAirport)) {
            return false;
        }
        status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Creates a booking for passengers on this flight after validating conditions.
     * <p>
     * The flight must be OPEN, current time before departure, no duplicate passenger names 
     * in the request or existing non-canceled reservations.
     *
     * @param passengerNames list of passenger names for the booking
     * @return true if booking created successfully, false otherwise
     */
    public boolean createBooking(List<String> passengerNames) {
        if (status != FlightStatus.OPEN || LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        // Check duplicate names in request
        Set<String> nameSet = new HashSet<>(passengerNames);
        if (nameSet.size() != passengerNames.size()) {
            return false;
        }
        // Check duplicates in flight's existing reservations
        for (String name : passengerNames) {
            if (hasNonCanceledReservationForPassenger(name)) {
                return false;
            }
        }
        Booking booking = new Booking();
        booking.setId(UUID.randomUUID().toString());
        booking.setFlight(this);
        for (String name : passengerNames) {
            Reservation reservation = new Reservation();
            reservation.setId(UUID.randomUUID().toString());
            reservation.setPassengerName(name);
            reservation.setStatus(ReservationStatus.PENDING);
            reservation.setBooking(booking);
        }
        return true;
    }

    /**
     * Closes the flight if it's OPEN and hasn't departed.
     * <p>
     * Cancels all confirmed reservations and updates status to CLOSED.
     *
     * @return true if successfully closed, false otherwise
     */
    public boolean close() {
        if (status != FlightStatus.OPEN || LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        status = FlightStatus.CLOSED;
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getStatus() == ReservationStatus.CONFIRMED) {
                    res.systemCancel();
                }
            }
        }
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for this flight when OPEN.
     *
     * @return list of confirmed reservation IDs, or null if none exist or flight not OPEN
     */
    public List<String> getConfirmedReservationIds() {
        if (status != FlightStatus.OPEN) {
            return null;
        }
        List<String> result = new ArrayList<>();
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getStatus() == ReservationStatus.CONFIRMED) {
                    result.add(res.getId());
                }
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Adds a stopover to the flight before departure, validating times and airport.
     * <p>
     * Stopover times must be within flight schedule, arrival before departure, 
     * and airport must serve at least one city.
     *
     * @param stopover the stopover to add
     * @return true if successfully added, false otherwise
     */
    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        if (stopover.getAirport().getCities().isEmpty() || 
            !stopover.getArrivalTime().isBefore(stopover.getDepartureTime()) ||
            stopover.getArrivalTime().isBefore(departureTime) || 
            stopover.getDepartureTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Deletes a stopover from the flight before departure.
     *
     * @param stopover the stopover to remove
     * @return true if successfully removed, false otherwise
     */
    public boolean deleteStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        return stopovers.remove(stopover);
    }

    // Helper method to check for existing non-canceled passenger reservations
    private boolean hasNonCanceledReservationForPassenger(String passengerName) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getStatus() != ReservationStatus.CANCELED && 
                    res.getPassengerName().equals(passengerName)) {
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a booking containing multiple reservations for a single flight.
 */
 class Booking {
    private String id;
    private Flight flight;
    private List<Reservation> reservations = new ArrayList<>();

public Booking() {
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
        if (this.flight != null) {
            this.flight.getBookings().remove(this);
        }
        this.flight = flight;
        if (flight != null && !flight.getBookings().contains(this)) {
            flight.getBookings().add(this);
        }
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public void addReservation(Reservation reservation) {
        if (reservation.getBooking() != this) {
            reservation.setBooking(this);
        }
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
        if (reservation.getBooking() == this) {
            reservation.setBooking(null);
        }
    }
}

/**
 * Represents a reservation for a single passenger on a flight.
 */
 class Reservation {
    private String id;
    private Booking booking;
    private String passengerName;
    private ReservationStatus status;

public Reservation() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        if (this.booking == booking) {
            return;
        }
        Booking oldBooking = this.booking;
        this.booking = booking;
        if (oldBooking != null) {
            oldBooking.removeReservation(this);
        }
        if (booking != null && !booking.getReservations().contains(this)) {
            booking.addReservation(this);
        }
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
     * Customer-initiated update to confirm or cancel a reservation.
     * <p>
     * Validates flight is OPEN and hasn't departed, and reservation isn't already canceled.
     *
     * @param newStatus either CONFIRMED or CANCELED
     * @return true if status updated, false otherwise
     */
    public boolean customerUpdateStatus(ReservationStatus newStatus) {
        if (newStatus != ReservationStatus.CONFIRMED && 
            newStatus != ReservationStatus.CANCELED) {
            return false;
        }
        Flight flight = booking.getFlight();
        if (status == ReservationStatus.CANCELED || 
            flight.getStatus() != FlightStatus.OPEN ||
            LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        status = newStatus;
        return true;
    }

    /**
     * System-initiated cancellation without flight status/time checks.
     * Used when closing a flight.
     */
    public void systemCancel() {
        if (status != ReservationStatus.CANCELED) {
            status = ReservationStatus.CANCELED;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:43:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
