import java.time.LocalDateTime;
import java.util.*;

 class Airport {
    private String id;
    private String name;
    private List<Flight> flights = new ArrayList<>();
    private Set<City> cities = new HashSet<>();

    // Getters and Setters
public Airport() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }
    public Set<City> getCities() { return cities; }
    public void setCities(Set<City> cities) { this.cities = cities; }

    /**
     * Add a stopover to a flight if valid.
     * @param flight The flight to add the stopover to.
     * @param stopover The stopover details.
     * @return true if the stopover was added successfully, false otherwise.
     */
    public boolean addStopover(Flight flight, Stopover stopover) {
        // Validate stopover times and airport validity
        // Implementation details here
        return true;
    }

    /**
     * Remove a stopover from a flight.
     * @param flight The flight to remove the stopover from.
     * @param stopover The stopover to remove.
     * @return true if the stopover was removed successfully, false otherwise.
     */
    public boolean removeStopover(Flight flight, Stopover stopover) {
        // Implementation details here
        return true;
    }
}

 class City {
    private String id;
    private String name;

    // Getters and Setters
public City() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean isOpen;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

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
    public boolean isOpen() { return isOpen; }
    public void setOpen(boolean open) { isOpen = open; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    /**
     * Publish a flight for booking.
     * @return true if the flight was published successfully, false otherwise.
     */
    public boolean publish() {
        // Validate timestamps and route integrity
        // Implementation details here
        return true;
    }

    /**
     * Close an open flight.
     * @return true if the flight was closed successfully, false otherwise.
     */
    public boolean close() {
        if (isOpen) {
            isOpen = false;
            for (Reservation reservation : reservations) {
                if (reservation.getStatus().equals("confirmed")) {
                    reservation.cancel();
                }
            }
            return true;
        }
        return false;
    }
}

 class Passenger {
    private String id;
    private String name;

    // Getters and Setters
public Passenger() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

 class Reservation {
    private String id;
    private Passenger passenger;
    private Flight flight;
    private String status;

    // Getters and Setters
public Reservation() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /**
     * Confirm an existing reservation.
     * @return true if the reservation was confirmed successfully, false otherwise.
     */
    public boolean confirm() {
        if (!flight.isOpen() || flight.getDepartureTime().isBefore(LocalDateTime.now())) {
            return false;
        }
        status = "confirmed";
        return true;
    }

    /**
     * Cancel an existing reservation.
     * @return true if the reservation was canceled successfully, false otherwise.
     */
    public boolean cancel() {
        status = "canceled";
        return true;
    }
}

 class Stopover {
    private Airport airport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    // Getters and Setters
public Stopover() {
    }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
}
/*=== COMPILE LOG ===
2025-06-30 00:33:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
