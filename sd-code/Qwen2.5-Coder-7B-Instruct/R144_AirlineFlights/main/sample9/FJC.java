import java.time.LocalDateTime;
import java.util.*;

 class Flight {
    private String id;
    private String departureAirportId;
    private String arrivalAirportId;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers = new ArrayList<>();
    private String status;
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id, String departureAirportId, String arrivalAirportId, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirportId = departureAirportId;
        this.arrivalAirportId = arrivalAirportId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "open";
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDepartureAirportId() { return departureAirportId; }
    public void setDepartureAirportId(String departureAirportId) { this.departureAirportId = departureAirportId; }
    public String getArrivalAirportId() { return arrivalAirportId; }
    public void setArrivalAirportId(String arrivalAirportId) { this.arrivalAirportId = arrivalAirportId; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    /**
     * Publish a flight for booking.
     * @return true if the flight is published successfully, false otherwise.
     */
    public boolean publish() {
        if (status.equals("closed")) return false;
        if (!LocalDateTime.now().isBefore(departureTime)) return false;
        if (departureAirportId.equals(arrivalAirportId)) return false;
        return true;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param passengers List of passenger names.
     * @return true if the booking is created successfully, false otherwise.
     */
    public boolean createBooking(List<String> passengers) {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) return false;
        if (reservations.stream().map(Reservation::getPassengerName).anyMatch(passengers::contains)) return false;
        for (String passenger : passengers) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Close an open flight.
     * @return true if the flight is closed successfully, false otherwise.
     */
    public boolean closeFlight() {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) return false;
        status = "closed";
        reservations.forEach(Reservation::cancel);
        return true;
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @return List of confirmed reservation IDs, or null if none exist.
     */
    public List<String> getConfirmedReservations() {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) return null;
        return reservations.stream().filter(Reservation::isConfirmed).map(Reservation::getId).collect(Collectors.toList());
    }

    /**
     * Add or delete a stopover on a flight.
     * @param airportId ID of the airport for the stopover.
     * @param departureTime Departure time for the stopover.
     * @param arrivalTime Arrival time for the stopover.
     * @return true if the stopover is added or removed successfully, false otherwise.
     */
    public boolean addStopover(String airportId, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        if (!status.equals("open") || LocalDateTime.now().isAfter(departureTime)) return false;
        Stopover stopover = new Stopover(airportId, departureTime, arrivalTime);
        stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover) {
        if (!status.equals("open") || LocalDateTime.now().isAfter(stopover.getDepartureTime())) return false;
        return stopovers.remove(stopover);
    }
}

class Airport {
    private String id;
    private List<City> cities = new ArrayList<>();

public Airport() {
    }
    public Airport(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<City> getCities() { return cities; }
    public void setCities(List<City> cities) { this.cities = cities; }

    public void addCity(City city) {
        cities.add(city);
    }

    public void removeCity(City city) {
        cities.remove(city);
    }
}

class City {
    private String id;
    private List<Airport> airports = new ArrayList<>();

public City() {
    }
    public City(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<Airport> getAirports() { return airports; }
    public void setAirports(List<Airport> airports) { this.airports = airports; }

    public void addAirport(Airport airport) {
        airports.add(airport);
    }

    public void removeAirport(Airport airport) {
        airports.remove(airport);
    }
}

class Passenger {
    private String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

class Reservation {
    private String id;
    private String passengerName;
    private boolean isConfirmed;

public Reservation() {
        this.isConfirmed = false;
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
        this.isConfirmed = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public boolean isConfirmed() { return isConfirmed; }
    public void setConfirmed(boolean confirmed) { isConfirmed = confirmed; }

    public void confirm() {
        if (!isConfirmed) isConfirmed = true;
    }

    public void cancel() {
        isConfirmed = false;
    }
}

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
/*=== COMPILE LOG ===
2025-06-29 23:58:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample9\src\FJC.java:84: 错误: 找不到符号
        return reservations.stream().filter(Reservation::isConfirmed).map(Reservation::getId).collect(Collectors.toList());
                                                                                                      ^
  符号:   变量 Collectors
  位置: 类 Flight
1 个错误
=== END COMPILE LOG ===*/
