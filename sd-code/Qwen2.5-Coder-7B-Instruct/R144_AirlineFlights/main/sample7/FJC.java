import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an airport with a unique ID and a city it serves.
 */
class Airport {
    private String id;
    private City city;

public Airport() {
    }
    public Airport(String id, City city) {
        this.id = id;
        this.city = city;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}

/**
 * Represents a city that is served by one or more airports.
 */
class City {
    private String name;

public City() {
    }
    public City(String name) {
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
 * Represents a flight with a unique ID, departure and arrival airports, departure and arrival times, and an optional list of stopovers.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private boolean isOpenForBooking;

public Flight() {
        this.isOpenForBooking = true;
        this.stopovers = new ArrayList<>();
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.isOpenForBooking = true;
        this.stopovers = new ArrayList<>();
    }

    // Getters and Setters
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
     * Adds a stopover to the flight.
     * @param stopover The stopover to add.
     * @return true if the stopover was added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().isAfter(stopover.getArrivalTime()) ||
            stopover.getDepartureTime().isAfter(departureTime) ||
            stopover.getArrivalTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove.
     * @return true if the stopover was removed successfully, false otherwise.
     */
    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }
}

/**
 * Represents a stopover with a departure and arrival airport and times.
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

/**
 * Represents a reservation with a unique ID, a flight, a passenger, and a status.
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

    // Getters and Setters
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

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }
}

/**
 * Represents an airline that manages flights, bookings, and reservations.
 */
class Airline {
    private List<Flight> flights;
    private List<Reservation> reservations;

    public Airline() {
        this.flights = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // Getters and Setters
    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Publishes a flight for booking.
     * @param flight The flight to publish.
     * @return true if the flight was published successfully, false otherwise.
     */
    public boolean publishFlight(Flight flight) {
        if (!flight.isOpenForBooking() ||
            !flight.getDepartureTime().isAfter(LocalDateTime.now()) ||
            !flight.getArrivalTime().isAfter(flight.getDepartureTime()) ||
            flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false;
        }
        flights.add(flight);
        return true;
    }

    /**
     * Creates a booking for passengers on a flight.
     * @param flightId The ID of the flight.
     * @param passengerNames The list of passenger names.
     * @return true if the booking was created successfully, false otherwise.
     */
    public boolean createBooking(String flightId, List<String> passengerNames) {
        Flight flight = flights.stream().filter(f -> f.getId().equals(flightId) && f.isOpenForBooking()).findFirst().orElse(null);
        if (flight == null || passengerNames.contains(null) || passengerNames.stream().distinct().count() != passengerNames.size() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        for (String passengerName : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), flight, passengerName);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Confirms or cancels an existing reservation in a booking.
     * @param reservationId The ID of the reservation.
     * @param isConfirmed true to confirm the reservation, false to cancel it.
     * @return true if the reservation was confirmed or canceled successfully, false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean isConfirmed) {
        Reservation reservation = reservations.stream().filter(r -> r.getId().equals(reservationId)).findFirst().orElse(null);
        if (reservation != null && LocalDateTime.now().isBefore(reservation.getFlight().getDepartureTime())) {
            reservation.setConfirmed(isConfirmed);
            return true;
        }
        return false;
    }

    /**
     * Closes an open flight.
     * @param flightId The ID of the flight.
     * @return true if the flight was closed successfully, false otherwise.
     */
    public boolean closeFlight(String flightId) {
        Flight flight = flights.stream().filter(f -> f.getId().equals(flightId) && f.isOpenForBooking()).findFirst().orElse(null);
        if (flight != null && LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            flight.setOpenForBooking(false);
            for (Reservation reservation : reservations.stream().filter(r -> r.getFlight().getId().equals(flightId)).collect(Collectors.toList())) {
                if (reservation.isConfirmed()) {
                    reservation.setConfirmed(false);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @return An array of confirmed reservation IDs, or null if none exist.
     */
    public List<String> getConfirmedReservations(String flightId) {
        Flight flight = flights.stream().filter(f -> f.getId().equals(flightId) && f.isOpenForBooking()).findFirst().orElse(null);
        if (flight != null) {
            return reservations.stream().filter(r -> r.getFlight().getId().equals(flightId) && r.isConfirmed()).map(Reservation::getId).collect(Collectors.toList());
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:23:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
