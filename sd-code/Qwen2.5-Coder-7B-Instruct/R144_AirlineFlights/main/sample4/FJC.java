import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an airport with a unique ID and a city it serves.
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

    public String getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airport airport = (Airport) o;
        return id.equals(airport.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a city served by one or more airports.
 */
class City {
    private String name;
    private List<Airport> airports;

public City() {
        this.airports = new ArrayList<>();
    }
    public City(String name) {
        this.name = name;
        this.airports = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Airport> getAirports() {
        return airports;
    }

    public void addAirport(Airport airport) {
        airports.add(airport);
    }

    public boolean removeAirport(Airport airport) {
        return airports.remove(airport);
    }
}

/**
 * Represents a stopover on a flight with departure and arrival times.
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

    public Airport getAirport() {
        return airport;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stopover stopover = (Stopover) o;
        return airport.equals(stopover.airport) && departureTime.equals(stopover.departureTime)
                && arrivalTime.equals(stopover.arrivalTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(airport, departureTime, arrivalTime);
    }
}

/**
 * Represents a flight with a unique ID, departure and arrival airports, departure and arrival times, stopovers, and status.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private boolean isOpen;

public Flight() {
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }

    public String getId() {
        return id;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void addStopover(Stopover stopover) {
        stopovers.add(stopover);
    }

    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    public void publish() {
        if (isOpen && departureTime.isAfter(LocalDateTime.now()) && !departureAirport.equals(arrivalAirport)) {
            isOpen = false;
        }
    }

    public boolean confirmReservation(String reservationId) {
        // Logic to confirm a reservation
        return true;
    }

    public boolean cancelReservation(String reservationId) {
        // Logic to cancel a reservation
        return true;
    }

    public void close() {
        if (isOpen) {
            isOpen = false;
            // Logic to cancel all confirmed reservations
        }
    }

    public List<String> getConfirmedReservations() {
        // Logic to retrieve all confirmed reservations
        return new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        return id.equals(flight.id) && departureAirport.equals(flight.departureAirport)
                && arrivalAirport.equals(flight.arrivalAirport) && departureTime.equals(flight.departureTime)
                && arrivalTime.equals(flight.arrivalTime) && stopovers.equals(flight.stopovers)
                && isOpen == flight.isOpen;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, departureAirport, arrivalAirport, departureTime, arrivalTime, stopovers, isOpen);
    }
}

/**
 * Represents a reservation with a unique ID, associated flight, and passenger name.
 */
class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private boolean isConfirmed;

public Reservation() {
        this.isConfirmed = false;
    }
    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.isConfirmed = false;
    }

    public String getId() {
        return id;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation reservation = (Reservation) o;
        return id.equals(reservation.id) && flight.equals(reservation.flight)
                && passengerName.equals(reservation.passengerName) && isConfirmed == reservation.isConfirmed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, flight, passengerName, isConfirmed);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:26:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
