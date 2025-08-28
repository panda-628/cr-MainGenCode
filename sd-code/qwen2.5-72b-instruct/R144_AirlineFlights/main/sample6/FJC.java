import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents an airport with a unique ID and served cities.
 */
class Airport {
    private String id;
    private Set<String> servedCities;

public Airport() {
        this.servedCities = new HashSet<>();
    }
    public Airport(String id) {
        this.id = id;
        this.servedCities = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public void addServedCity(String city) {
        servedCities.add(city);
    }

    public boolean servesCity(String city) {
        return servedCities.contains(city);
    }
}

/**
 * Represents a stopover with an airport and its arrival/departure times.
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

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }
}

/**
 * Represents a flight with departure/arrival details, status, and stopovers.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status; // "open" or "closed"
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "open";
        this.stopovers = new ArrayList<>();
    }

    /**
     * Publishes the flight for booking after validation.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight() {
        LocalDateTime currentTime = LocalDateTime.now();
        if (!status.equals("open")) {
            return false; // Flight is already published or closed
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false; // Route integrity check failed
        }
        if (!(currentTime.isBefore(departureTime) && departureTime.isBefore(arrivalTime))) {
            return false; // Temporal consistency check failed
        }
        return true;
    }

    /**
     * Closes the flight if it hasn't departed yet.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) {
            return false; // Flight is already closed or has departed
        }
        this.status = "closed";
        return true;
    }

    /**
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stopover The stopover to add.
     * @return true if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false; // Flight has already departed
        }
        if (stopover.getArrivalTime().isBefore(departureTime) || stopover.getDepartureTime().isAfter(arrivalTime)) {
            return false; // Stopover times do not fit within the schedule
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight by airport ID.
     * @param airportId The ID of the airport to remove.
     * @return true if the stopover is successfully removed, false otherwise.
     */
    public boolean removeStopover(String airportId) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false; // Flight has already departed
        }
        return stopovers.removeIf(stopover -> stopover.getAirport().getId().equals(airportId));
    }

    public String getStatus() {
        return status;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public boolean isClosed() {
        return status.equals("closed");
    }
}

/**
 * Represents a reservation for a single passenger on a flight.
 */
class Reservation {
    private String id;
    private String passengerName;
    private Flight flight;
    private String status; // "pending", "confirmed", or "canceled"

    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.flight = flight;
        this.status = "pending";
    }

    /**
     * Confirms the reservation if the flight is still open.
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirmReservation() {
        if (flight.isClosed() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight is closed or has departed
        }
        this.status = "confirmed";
        return true;
    }

    /**
     * Cancels the reservation if the flight is still open.
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancelReservation() {
        if (flight.isClosed() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight is closed or has departed
        }
        this.status = "canceled";
        return true;
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }
}

/**
 * Represents a booking made by a customer for one or more passengers on a flight.
 */
class Booking {
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(Flight flight) {
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    /**
     * Creates reservations for the given passengers.
     * @param passengerNames A list of passenger names.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(List<String> passengerNames) {
        if (flight.isClosed() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false; // Flight is closed or has departed
        }
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size()) {
            return false; // Duplicate passengers detected
        }
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), name, flight);
            reservations.add(reservation);
        }
        return true;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

/**
 * Orchestrates the airline system.
 */
class AirlineSystem {
    private Map<String, Flight> flights = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @return An array of confirmed reservation IDs, or null if none exist.
     */
public AirlineSystem() {
    }
    public String[] retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || flight.isClosed()) {
            return null; // Flight does not exist or is closed
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getStatus().equals("confirmed") && reservation.getFlight().getId().equals(flightId)) {
                    confirmedIds.add(reservation.getId());
                }
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds.toArray(new String[0]);
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:43:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R144_AirlineFlights_sample6\src\FJC.java:260: 错误: 找不到符号
                if (reservation.getStatus().equals("confirmed") && reservation.getFlight().getId().equals(flightId)) {
                                                                              ^
  符号:   方法 getFlight()
  位置: 类型为Reservation的变量 reservation
1 个错误
=== END COMPILE LOG ===*/
