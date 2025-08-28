import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

 enum FlightStatus {
    OPEN,
    CLOSED
}

 enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airport {
    private String id;
    private String name;

public Airport() {
    }
    public Airport(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime arrivalTime, LocalDateTime departureTime) {
        this.airport = airport;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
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
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = FlightStatus.CLOSED;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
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

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Publishes the flight for booking if it meets all the criteria.
     * @return true if successful, false otherwise
     * @see #publishFlight
     */
    public boolean publishFlight() {
        if (this.status == FlightStatus.OPEN) {
            return false;
        }
        if (LocalDateTime.now().isAfter(this.departureTime) || this.departureTime.isAfter(this.arrivalTime)) {
            return false;
        }
        if (this.departureAirport.getId().equals(this.arrivalAirport.getId())) {
            return false;
        }
        this.status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Adds a stopover to the flight if it meets the criteria.
     * @param stopover the stopover to add
     * @return true if successful, false otherwise
     */
    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(this.departureTime)) {
            return false;
        }
        if (stopover.getArrivalTime().isBefore(this.departureTime) || stopover.getDepartureTime().isAfter(this.arrivalTime)) {
            return false;
        }
        if (stopover.getArrivalTime().isAfter(stopover.getDepartureTime())) {
            return false;
        }
        if (stopover.getAirport() == null || stopover.getAirport().getId() == null) {
            return false;
        }
        this.stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight if the flight hasn't departed.
     * @param stopover the stopover to remove
     * @return true if successful, false otherwise
     */
    public boolean deleteStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(this.departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * @return true if successful, false otherwise
     */
    public boolean closeFlight() {
        if (this.status != FlightStatus.OPEN) {
            return false;
        }
        this.status = FlightStatus.CLOSED;
        for (Reservation res : this.reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.cancel();
            }
        }
        return true;
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     * @return array of reservation IDs or null if none exist
     */
    public String[] retrieveAllConfirmedReservations() {
        if (this.status != FlightStatus.OPEN) {
            return null;
        }
        List<String> confirmed = new ArrayList<>();
        for (Reservation res : this.reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(res.getId());
            }
        }
        if (confirmed.isEmpty()) {
            return null;
        }
        return confirmed.toArray(new String[0]);
    }
}

class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private ReservationStatus status;
    private Booking booking;

public Reservation() {
        this.id = UUID.randomUUID().toString();
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(Booking booking, Flight flight, String passengerName) {
        this.booking = booking;
        this.flight = flight;
        this.passengerName = passengerName;
        this.id = UUID.randomUUID().toString();
        this.status = ReservationStatus.PENDING;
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

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    /**
     * Confirms the reservation if the flight is open and hasn't departed.
     * @return true if successful, false otherwise
     */
    public boolean confirm() {
        if (this.flight.getStatus() != FlightStatus.OPEN || LocalDateTime.now().isAfter(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CONFIRMED;
        return true;
    }

    /**
     * Cancels the reservation if the flight is open and hasn't departed.
     * @return true if successful, false otherwise
     */
    public boolean cancel() {
        if (this.flight.getStatus() != FlightStatus.OPEN || LocalDateTime.now().isAfter(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CANCELED;
        return true;
    }
}

class Booking {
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

    public void addReservation(Reservation res) {
        this.reservations.add(res);
    }

    public void removeReservation(Reservation res) {
        this.reservations.remove(res);
    }
}

class Customer {
    private String id;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.bookings = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Creates a booking for the specified flight and passengers.
     * @param flight the flight to book
     * @param passengers list of passenger names
     * @return true if booking was successful, false otherwise
     */
    public boolean createBooking(Flight flight, List<String> passengers) {
        if (flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }
        if (LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        for (Reservation res : flight.getReservations()) {
            if (passengers.contains(res.getPassengerName())) {
                return false;
            }
        }
        Booking booking = new Booking(this, flight);
        this.bookings.add(booking);
        for (String name : passengers) {
            Reservation res = new Reservation(booking, flight, name);
            booking.getReservations().add(res);
            flight.getReservations().add(res);
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:18:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
