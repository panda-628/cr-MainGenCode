import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a flight with all its properties and related data.
 */
 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private List<Stopover> stopovers = new ArrayList<>();

    // Getters and Setters
public Flight() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }

    /**
     * Publish a flight for booking.
     * @return true if the operation is successful, false otherwise.
     * @throws IllegalArgumentException if the flight is already published.
     */
    public boolean publish() {
        if (this.status == FlightStatus.PUBLISHED) {
            throw new IllegalArgumentException("Flight is already published");
        }
        if (departureTime.isBefore(LocalDateTime.now()) || arrivalTime.isBefore(departureTime)) {
            return false;
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        this.status = FlightStatus.PUBLISHED;
        return true;
    }

    /**
     * Close an open flight.
     * @return true if the operation is successful, false otherwise.
     * @throws IllegalArgumentException if the flight is already closed.
     */
    public boolean close() {
        if (this.status == FlightStatus.CLOSED) {
            throw new IllegalArgumentException("Flight is already closed");
        }
        if (this.status == FlightStatus.PUBLISHED && departureTime.isAfter(LocalDateTime.now())) {
            this.status = FlightStatus.CLOSED;
            this.getStopovers().forEach(Stopover::cancel);
            return true;
        }
        return false;
    }

    /**
     * Add a stopover to the flight.
     * @param stopover the stopover to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().isBefore(departureTime) || stopover.getArrivalTime().isAfter(arrivalTime)) {
            return false;
        }
        if (stopovers.stream().anyMatch(s -> s.getArrivalTime().isAfter(stopover.getDepartureTime()))) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stopover the stopover to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    /**
     * Identify available reservations for the flight.
     * @return a list of confirmed reservation IDs.
     */
    public List<String> identifyAvailableReservations() {
        return getReservations().stream()
                .filter(Reservation::isConfirmed)
                .map(Reservation::getId)
                .collect(Collectors.toList());
    }
}

/**
 * Represents an airport with all its properties and related data.
 */
 class Airport {
    private String id;
    private String city;
    private List<Flight> flights = new ArrayList<>();

    // Getters and Setters
public Airport() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }

    /**
     * Add a flight to the airport.
     * @param flight the flight to add.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addFlight(Flight flight) {
        return flights.add(flight);
    }

    /**
     * Remove a flight from the airport.
     * @param flight the flight to remove.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeFlight(Flight flight) {
        return flights.remove(flight);
    }
}

/**
 * Represents a passenger with a name.
 */
 class Passenger {
    private String name;

    // Constructor and Getter
public Passenger() {
    }
    public Passenger(String name) { this.name = name; }
    public String getName() { return name; }
}

/**
 * Represents a reservation with all its properties and related data.
 */
 class Reservation {
    private String id;
    private Flight flight;
    private Passenger passenger;
    private ReservationStatus status;

    // Getters and Setters
public Reservation() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    /**
     * Confirm the reservation.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean confirm() {
        if (flight.getStatus() != FlightStatus.PUBLISHED || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CONFIRMED;
        return true;
    }

    /**
     * Cancel the reservation.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean cancel() {
        this.status = ReservationStatus.CANCELLED;
        return true;
    }

    /**
     * Check if the reservation is confirmed.
     * @return true if the reservation is confirmed, false otherwise.
     */
    public boolean isConfirmed() {
        return status == ReservationStatus.CONFIRMED;
    }
}

/**
 * Enum representing the status of a flight.
 */
enum FlightStatus {
    PUBLISHED,
    CLOSED
}

/**
 * Enum representing the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELLED
}
/*=== COMPILE LOG ===
2025-06-29 23:58:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:15: 错误: 找不到符号
    private List<Stopover> stopovers = new ArrayList<>();
                 ^
  符号:   类 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:30: 错误: 找不到符号
    public List<Stopover> getStopovers() { return stopovers; }
                ^
  符号:   类 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:31: 错误: 找不到符号
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
                                  ^
  符号:   类 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:74: 错误: 找不到符号
    public boolean addStopover(Stopover stopover) {
                               ^
  符号:   类 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:90: 错误: 找不到符号
    public boolean removeStopover(Stopover stopover) {
                                  ^
  符号:   类 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:63: 错误: 找不到符号
            this.getStopovers().forEach(Stopover::cancel);
                                        ^
  符号:   变量 Stopover
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample2\src\FJC.java:99: 错误: 找不到符号
        return getReservations().stream()
               ^
  符号:   方法 getReservations()
  位置: 类 Flight
7 个错误
=== END COMPILE LOG ===*/
