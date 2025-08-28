import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents an Airport with a unique ID.
 */
 class Airport {
    private String id;
    private String name;
    private List<City> cities = new ArrayList<>();

public Airport() {
    }
    public Airport(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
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

    public List<City> getCities() {
        return cities;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    public void addCity(City city) {
        cities.add(city);
    }

    public void removeCity(City city) {
        cities.remove(city);
    }
}

/**
 * Represents a City with a unique ID.
 */
 class City {
    private String id;
    private String name;

public City() {
    }
    public City(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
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

/**
 * Represents a Flight with a unique ID.
 */
 class Flight {
    private String id;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private boolean isOpenForBooking;

public Flight() {
        this.isOpenForBooking = true;
    }
    public Flight(String id, LocalDateTime departureTime, LocalDateTime arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.isOpenForBooking = true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public boolean isOpenForBooking() {
        return isOpenForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        isOpenForBooking = openForBooking;
    }

    /**
     * Publish a flight for booking.
     * @param currentTime Current time.
     * @return True if successful, false otherwise.
     */
    public boolean publish(LocalDateTime currentTime) {
        if (currentTime.isAfter(departureTime) || departureTime.isAfter(arrivalTime) || departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        return true;
    }

    /**
     * Close an open flight.
     * @return True if successful, false otherwise.
     */
    public boolean close() {
        if (isOpenForBooking) {
            isOpenForBooking = false;
            return true;
        }
        return false;
    }

    /**
     * Add a stopover to a flight.
     * @param stopover Stopover to add.
     * @return True if successful, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (isOpenForBooking && stopover.getDepartureTime().isBefore(departureTime) && stopover.getArrivalTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Delete a stopover from a flight.
     * @param stopover Stopover to delete.
     * @return True if successful, false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @return List of confirmed reservation IDs, or null if none exist.
     */
    public List<String> getConfirmedReservations() {
        // Assume reservations are managed separately
        return null;
    }
}

/**
 * Represents a Reservation with a unique ID.
 */
 class Reservation {
    private String id;
    private Passenger passenger;
    private Flight flight;
    private boolean isConfirmed;

public Reservation() {
        this.isConfirmed = false;
    }
    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.isConfirmed = false;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }

    /**
     * Confirm an existing reservation.
     * @return True if successful, false otherwise.
     */
    public boolean confirm() {
        if (!isConfirmed && !flight.isOpenForBooking()) {
            isConfirmed = true;
            return true;
        }
        return false;
    }

    /**
     * Cancel an existing reservation.
     * @return True if successful, false otherwise.
     */
    public boolean cancel() {
        if (isConfirmed) {
            isConfirmed = false;
            return true;
        }
        return false;
    }
}

/**
 * Represents a Passenger with a name.
 */
 class Passenger {
    private String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a Stopover with a departure and arrival time.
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

    // Getters and Setters
    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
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
/*=== COMPILE LOG ===
2025-06-30 00:19:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
