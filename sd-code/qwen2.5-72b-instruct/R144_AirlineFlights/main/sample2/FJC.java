import java.util.*;

/**
 * Represents an Airport with its unique ID and served cities.
 */
class Airport {
    private String id;
    private Set<String> cities;

public Airport() {
        this.cities = new HashSet<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public Set<String> getCities() {
        return cities;
    }

    public void addCity(String city) {
        cities.add(city);
    }

    public void removeCity(String city) {
        cities.remove(city);
    }
}

/**
 * Represents a Stopover with its airport, arrival, and departure times.
 */
class Stopover {
    private String id;
    private Airport airport;
    private String arrivalTime;
    private String departureTime;

public Stopover() {
    }
    public Stopover(String id, Airport airport, String arrivalTime, String departureTime) {
        this.id = id;
        this.airport = airport;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }

    public String getId() {
        return id;
    }

    public Airport getAirport() {
        return airport;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }
}

/**
 * Represents a Flight with its details and reservations.
 */
class Flight {
    private String id;
    private String departureTime;
    private String arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String status; // "open", "closed"
    private List<Stopover> stopovers;

    public Flight(String id, String departureTime, String arrivalTime, Airport departureAirport,
            Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.status = "open";
        this.stopovers = new ArrayList<>();
    }

    /**
     * Publishes the flight for booking.
     * 
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight() {
        if (!"open".equals(status)) {
            return false; // Flight already published or closed
        }
        if (!isValidTimestamp(departureTime) || !isValidTimestamp(arrivalTime)) {
            return false; // Invalid timestamps
        }
        if (!isTemporalConsistent()) {
            return false; // Temporal inconsistency
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false; // Route integrity violation
        }
        return true;
    }

    private boolean isValidTimestamp(String timestamp) {
        // Validate yyyy-MM-dd HH:mm:ss format
        return timestamp.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
    }

    private boolean isTemporalConsistent() {
        // Compare current time < departureTime < arrivalTime
        return departureTime.compareTo(arrivalTime) < 0;
    }

    /**
     * Closes the flight if it hasn't departed.
     * 
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (!"open".equals(status)) {
            return false; // Flight already closed
        }
        status = "closed";
        return true;
    }

    /**
     * Adds a stopover to the flight.
     * 
     * @param stopover The stopover to add.
     * @return true if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if ("closed".equals(status)) {
            return false; // Flight is closed
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Deletes a stopover from the flight.
     * 
     * @param stopoverId The ID of the stopover to delete.
     * @return true if the stopover is successfully deleted, false otherwise.
     */
    public boolean deleteStopover(String stopoverId) {
        if ("closed".equals(status)) {
            return false; // Flight is closed
        }
        return stopovers.removeIf(s -> s.getId().equals(stopoverId));
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }
}

/**
 * Represents a Reservation for a passenger on a flight.
 */
class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private String status; // "pending", "confirmed", "canceled"

    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.status = "pending";
    }

    /**
     * Confirms the reservation.
     * 
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirmReservation() {
        if (!"pending".equals(status)) {
            return false; // Already confirmed or canceled
        }
        status = "confirmed";
        return true;
    }

    /**
     * Cancels the reservation.
     * 
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancelReservation() {
        if (!"pending".equals(status) && !"confirmed".equals(status)) {
            return false; // Already canceled
        }
        status = "canceled";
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
 * Represents a Booking made by a customer.
 */
class Booking {
    private String id;
    private String customer;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id, String customer) {
        this.id = id;
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    /**
     * Creates a booking for passengers on a flight.
     * 
     * @param flight         The flight to book.
     * @param passengerNames The list of passenger names.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        if (!"open".equals(flight.getStatus())) {
            return false; // Flight not open for booking
        }
        if (new HashSet<>(passengerNames).size() != passengerNames.size()) {
            return false; // Duplicate passengers
        }
        for (String passenger : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), flight, passenger);
            reservations.add(reservation);
        }
        return true;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

/**
 * Represents an Airline managing flights and bookings.
 */
class Airline {
    private Map<String, Flight> flights;

    public Airline() {
        this.flights = new HashMap<>();
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * 
     * @param flightId The ID of the flight.
     * @return An array of confirmed reservation IDs, or null if none exist.
     */
    public String[] retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.get(flightId);
        if (flight == null || !"open".equals(flight.getStatus())) {
            return null; // Flight not found or not open
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if ("confirmed".equals(reservation.getStatus())) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds.toArray(new String[0]);
    }

    public Map<String, Flight> getFlights() {
        return flights;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 09:43:57
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-
 * instruct\R144_AirlineFlights_sample2\src\FJC.java:276: 错误: 找不到符号
 * for (Reservation reservation : flight.getReservations()) {
 * ^
 * 符号: 方法 getReservations()
 * 位置: 类型为Flight的变量 flight
 * 1 个错误
 * === END COMPILE LOG ===
 */
