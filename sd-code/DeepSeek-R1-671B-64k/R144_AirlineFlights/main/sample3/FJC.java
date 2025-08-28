```java
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents the status of a flight (OPEN or CLOSED).
 */
enum FlightStatus {
    OPEN, CLOSED
}

/**
 * Represents the status of a reservation (PENDING, CONFIRMED, CANCELED).
 */
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents an airport with a unique identifier and the cities it serves.
 */
class Airport {
    private String id;
    private List<String> cities;

public Airport() {
        this.cities = new ArrayList<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new ArrayList<>();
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
 * Represents a stopover at an airport during a flight.
 */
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
 * Represents a flight with a unique identifier, departure/arrival details, status, stopovers, and reservations.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

public Flight() {
    }
    public Flight(String id) {
        this.id = id;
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
     * Adds a reservation to the flight and sets the back-reference.
     *
     * @param reservation the reservation to add
     */
    public void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
            reservation.setFlight(this);
        }
    }

    /**
     * Removes a reservation from the flight and clears the back-reference.
     *
     * @param reservation the reservation to remove
     */
    public void removeReservation(Reservation reservation) {
        if (reservation != null && reservations.remove(reservation)) {
            reservation.setFlight(null);
        }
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
    private Booking booking;

public Reservation() {
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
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

    /**
     * Sets the flight for this reservation and updates the bidirectional relationship.
     *
     * @param flight the flight to set
     */
    public void setFlight(Flight flight) {
        if (this.flight != null) {
            this.flight.removeReservation(this);
        }
        this.flight = flight;
        if (flight != null) {
            flight.addReservation(this);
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

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a booking made by a customer for one or more passengers on a flight.
 */
class Booking {
    private String id;
    private String customer;
    private List<Reservation> reservations = new ArrayList<>();
    private LocalDateTime bookingTime;

public Booking() {
        this.bookingTime = LocalDateTime.now();
    }
    public Booking(String id, String customer) {
        this.id = id;
        this.customer = customer;
        this.bookingTime = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    /**
     * Adds a reservation to the booking and sets the back-reference.
     *
     * @param reservation the reservation to add
     */
    public void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
            reservation.setBooking(this);
        }
    }
}

/**
 * Represents an airline that manages flights and handles operations.
 */
class Airline {
    private Map<String, Flight> flights = new HashMap<>();
    private Map<String, Reservation> reservations = new HashMap<>();

    /**
     * Adds a flight to the airline's system.
     *
     * @param flight the flight to add
     */
public Airline() {
    }
    public void addFlight(Flight flight) {
        if (flight != null) {
            flights.put(flight.getId(), flight);
        }
    }

    /**
     * Publishes a flight to make it available for booking.
     * Validates flight details and temporal consistency before publishing.
     *
     * @param flightId the ID of the flight to publish
     * @return true if the flight was successfully published, false otherwise
     */
    public boolean publishFlight(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime departureTime = flight.getDepartureTime();
        LocalDateTime arrivalTime = flight.getArrivalTime();

        // Validate required fields
        if (departureTime == null || arrivalTime == null ||
            flight.getDepartureAirport() == null || flight.getArrivalAirport() == null) {
            return false;
        }

        // Validate temporal consistency
        if (!now.isBefore(departureTime) || !departureTime.isBefore(arrivalTime)) {
            return false;
        }

        // Validate route integrity
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false;
        }

        // Check flight status
        if (flight.getStatus() == FlightStatus.OPEN) {
            return false; // Already published
        }

        flight.setStatus(FlightStatus.OPEN);
        return true;
    }

    /**
     * Creates a booking for passengers on a flight.
     * Validates flight status, temporal constraints, and passenger uniqueness.
     *
     * @param flightId        the ID of the flight to book
     * @param customer        the customer making the booking
     * @param passengerNames the list of passenger names
     * @return true if the booking was successfully created, false otherwise
     */
    public boolean createBooking(String flightId, String customer, List<String> passengerNames) {
        Flight flight = flights.get(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        // Check for duplicate passengers in the request
        long distinctCount = passengerNames.stream().distinct().count();
        if (distinctCount != passengerNames.size()) {
            return false;
        }

        // Check for existing reservations with the same passenger names
        for (String name : passengerNames) {
            for (Reservation reservation : flight.getReservations()) {
                if (reservation.getPassengerName().equals(name) &&
                    (reservation.getStatus() == ReservationStatus.PENDING ||
                     reservation.getStatus() == ReservationStatus.CONFIRMED)) {
                    return false;
                }
            }
        }

        // Create booking and reservations
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, customer);

        for (String passengerName : passengerNames) {
            String reservationId = UUID.randomUUID().toString();
            Reservation reservation = new Reservation(reservationId, passengerName);
            reservation.setFlight(flight);
            reservation.setBooking(booking);
            booking.addReservation(reservation);
            reservations.put(reservationId, reservation);
        }

        return true;
    }

    /**
     * Updates the status of a reservation (confirm or cancel).
     * Validates flight status, temporal constraints, and reservation state transitions.
     *
     * @param reservationId the ID of the reservation to update
     * @param newStatus     the new status (CONFIRMED or CANCELED)
     * @return true if the update was successful, false otherwise
     */
    public boolean updateReservationStatus(String reservationId, ReservationStatus newStatus) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation == null) {
            return false;
        }

        Flight flight = reservation.getFlight();
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        ReservationStatus currentStatus = reservation.getStatus();

        // Validate state transition
        if (newStatus == ReservationStatus.CONFIRMED) {
            if (currentStatus != ReservationStatus.PENDING) {
                return false;
            }
        } else if (newStatus == ReservationStatus.CANCELED) {
            if (currentStatus != ReservationStatus.PENDING && currentStatus != ReservationStatus.CONFIRMED) {
                return false;
            }
        } else {
            return false; // Only CONFIRMED and CANCELED allowed
        }

        reservation.setStatus(newStatus);
        return true;
    }

    /**
     * Closes an open flight and cancels all confirmed reservations.
     * Validates flight status and temporal constraints.
     *
     * @param flightId the ID of the flight to close
     * @return true if the flight was successfully closed, false otherwise
     */
    public boolean closeFlight(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        flight.setStatus(FlightStatus.CLOSED);

        // Cancel all confirmed reservations
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }

        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for a specific flight.
     * Only returns results if the flight is currently open.
     *
     * @param flightId the ID of the flight
     * @return list of confirmed reservation IDs, or null if flight isn't open or no reservations exist
     */
    public List<String> getConfirmedReservationsForFlight(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || flight.getStatus() != FlightStatus.OPEN) {
            return null;
        }

        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(reservation.getId());
            }
        }

        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Adds a stopover to a flight's route.
     * Validates temporal constraints, airport validity, and schedule integrity.
     *
     * @param flightId  the ID of the flight
     * @param stopover  the stopover to add
     * @return true if the stopover was successfully added, false otherwise
     */
    public boolean addStopoverToFlight(String flightId, Stopover stopover) {
        Flight flight = flights.get(flightId);
        if (flight == null || stopover == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        Airport airport = stopover.getAirport();
        if (airport == null || airport.getCities().isEmpty()) {
            return false;
        }

        List<Stopover> tempStopovers = new ArrayList<>(flight.getStopovers());
        tempStopovers.add(stopover);

        if (!validateStopoverChain(flight, tempStopovers)) {
            return false;
        }

        flight.getStopovers().add(stopover);
        return true;
    }

    /**
     * Removes a stopover from a flight's route.
     * Validates temporal constraints and schedule integrity.
     *
     * @param flightId  the ID of the flight
     * @param stopover  the stopover to remove
     * @return true if the stopover was successfully removed, false otherwise
     */
    public boolean removeStopoverFromFlight(String flightId, Stopover stopover) {
        Flight flight = flights.get(flightId);
        if (flight == null || stopover == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false;
        }

        if (!flight.getStopovers().contains(stopover)) {
            return false;
        }

        List<Stopover> tempStopovers = new ArrayList<>(flight.getStopovers());
        tempStopovers.remove(stopover);

        if (!validateStopoverChain(flight, tempStopovers)) {
            return false;
        }

        flight.getStopovers().remove(stopover);
        return true;
    }

    /**
     * Validates the temporal consistency of a flight's stopover chain.
     * Ensures stopovers fit within the flight's schedule and maintain proper order.
     *
     * @param flight     the flight to validate
     * @param stopovers  the list of stopovers to validate
     * @return true if the stopover chain is valid, false otherwise
     */
    private boolean validateStopoverChain(Flight flight, List<Stopover> stopovers) {
        // Sort stopovers by arrival time
        List<Stopover> sorted = new ArrayList<>(stopovers);
        sorted.sort(Comparator.comparing(Stopover::getArrivalTime));

        LocalDateTime lastEvent = flight.getDepartureTime();

        for (Stopover stopover : sorted) {
            // Validate stopover times
            if (!stopover.getArrivalTime().isAfter(lastEvent) ||
                !stop
/*=== COMPILE LOG ===
2025-07-01 17:15:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:1: 错误: 非法字符: '`'
```java
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:1: 错误: 非法字符: '`'
```java
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:1: 错误: 非法字符: '`'
```java
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:2: 错误: 需要 class、interface、enum 或 record
import java.time.LocalDateTime;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:3: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:4: 错误: 需要 class、interface、enum 或 record
import java.util.Collections;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:5: 错误: 需要 class、interface、enum 或 record
import java.util.Comparator;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:6: 错误: 需要 class、interface、enum 或 record
import java.util.HashMap;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:7: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:8: 错误: 需要 class、interface、enum 或 record
import java.util.Map;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:9: 错误: 需要 class、interface、enum 或 record
import java.util.Objects;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:10: 错误: 需要 class、interface、enum 或 record
import java.util.UUID;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R144_AirlineFlights_sample3\src\FJC.java:664: 错误: 进行语法分析时已到达文件结尾
                !stop
                     ^
13 个错误
=== END COMPILE LOG ===*/
