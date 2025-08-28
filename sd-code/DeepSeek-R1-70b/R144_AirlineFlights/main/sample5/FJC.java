import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Represents an airport serving a city.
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

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

/**
 * Represents a stopover in a flight.
 */
class Stopover {
    private String airportId;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(String airportId, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.airportId = airportId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    // Getters and Setters
    public String getAirportId() { return airportId; }
    public void setAirportId(String airportId) { this.airportId = airportId; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
}

/**
 * Represents a flight with its details and status.
 */
class Flight {
    private String id;
    private FlightStatus status;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private List<Booking> bookings;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.status = FlightStatus.CREATED;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    /**
     * Publishes the flight for booking if all conditions are met.
     * @return true if successful, false otherwise
     */
    public boolean publishFlight() {
        // Check if already published or status is not CREATED
        if (status != FlightStatus.CREATED) {
            return false;
        }
        
        // Validate departure and arrival times
        if (departureTime == null || arrivalTime == null) {
            return false;
        }
        
        // Ensure departure is before arrival
        if (departureTime.isAfter(arrivalTime)) {
            return false;
        }
        
        // Check route integrity
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        
        status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Creates a booking for the given passenger names.
     * @param customer The customer making the booking
     * @param passengers List of passenger names
     * @return true if booking is successful, false otherwise
     */
    public boolean createBooking(Customer customer, List<String> passengers) {
        // Check if flight is open
        if (status != FlightStatus.OPEN) {
            return false;
        }
        
        // Validate current time is before departure
        LocalDateTime currentTime = LocalDateTime.now();
        if (currentTime.isAfter(departureTime)) {
            return false;
        }
        
        // Check for duplicate passengers
        Set<String> existingPassengers = new HashSet<>();
        for (Booking booking : bookings) {
            existingPassengers.addAll(booking.getReservations().stream()
                    .map(reservation -> reservation.getPassengerName())
                    .toList());
        }
        if (!passengers.stream().allMatch(p -> !existingPassengers.contains(p))) {
            return false;
        }
        
        // Create new booking
        Booking booking = new Booking(UUID.randomUUID().toString(), customer, this);
        for (String passenger : passengers) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, ReservationStatus.PENDING);
            booking.addReservation(reservation);
        }
        bookings.add(booking);
        return true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public FlightStatus getStatus() { return status; }
    public Airport getDepartureAirport() { return departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public List<Stopover> getStopovers() { return stopovers; }
    public List<Booking> getBookings() { return bookings; }

    public void setStatus(FlightStatus status) { this.status = status; }
}

enum FlightStatus {
    CREATED, OPEN, CLOSED, DEPARTED
}

/**
 * Represents a customer who can make bookings.
 */
class Customer {
    private String id;
    private String name;

public Customer() {
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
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
    public Booking(String id, Customer customer, Flight flight) {
        this.id = id;
        this.customer = customer;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
    }

    // Getters and Setters
    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Flight getFlight() { return flight; }
    public List<Reservation> getReservations() { return reservations; }
}

/**
 * Represents a reservation for a single passenger.
 */
class Reservation {
    private String id;
    private String passengerName;
    private ReservationStatus status;

public Reservation() {
    }
    public Reservation(String id, String passengerName, ReservationStatus status) {
        this.id = id;
        this.passengerName = passengerName;
        this.status = status;
    }

    public boolean confirm() {
        // Check if flight has not departed
        Flight flight = getBooking().getFlight();
        if (flight.getStatus() == FlightStatus.DEPARTED) {
            return false;
        }
        status = ReservationStatus.CONFIRMED;
        return true;
    }

    public boolean cancel() {
        // Check if flight is still open
        Flight flight = getBooking().getFlight();
        if (flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }
        status = ReservationStatus.CANCELED;
        return true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getPassengerName() { return passengerName; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    private Booking getBooking() {
        // Assuming this method exists to retrieve the booking this reservation belongs to
        return null;
    }
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}
/*=== COMPILE LOG ===
2025-06-29 21:13:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
