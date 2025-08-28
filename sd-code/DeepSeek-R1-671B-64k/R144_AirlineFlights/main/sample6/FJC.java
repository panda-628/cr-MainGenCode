import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents the status of a flight.
 */
enum FlightStatus {
    CREATED, OPEN, CLOSED
}

/**
 * Represents the status of a reservation.
 */
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents an airport with a unique ID and cities it serves.
 */
 class Airport {
    private String id;
    private List<String> cities = new ArrayList<>();

public Airport() {
    }
    public Airport(String id) {
        this.id = id;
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

    public void addCity(String city) {
        cities.add(city);
    }

    public void removeCity(String city) {
        cities.remove(city);
    }
}

/**
 * Represents a stopover at an airport with arrival and departure times.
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
 * Represents a flight reservation for a passenger.
 */
 class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private String customer;
    private ReservationStatus status = ReservationStatus.PENDING;

public Reservation() {
        this.id = UUID.randomUUID().toString();
    }
    public Reservation(Flight flight, String passengerName, String customer) {
        this.id = UUID.randomUUID().toString();
        this.flight = flight;
        this.passengerName = passengerName;
        this.customer = customer;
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

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

/**
 * Represents a flight with departure, arrival, stopovers, and reservations.
 */
 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status = FlightStatus.CREATED;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                 LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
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
     * Publishes the flight for booking after validating constraints.
     * 
     * @return true if flight is successfully published, false otherwise.
     */
    public boolean publish() {
        LocalDateTime now = LocalDateTime.now();
        if (status != FlightStatus.CREATED || 
            departureAirport.equals(arrivalAirport) || 
            now.isAfter(departureTime) || 
            departureTime.isAfter(arrivalTime)) {
            return false;
        }
        status = FlightStatus.OPEN;
        return true;
    }

    /**
     * Creates a booking for a customer with multiple passengers.
     * 
     * @param customer The customer making the booking.
     * @param passengerNames List of passenger names.
     * @return true if booking is successful, false otherwise.
     */
    public boolean createBooking(String customer, List<String> passengerNames) {
        LocalDateTime now = LocalDateTime.now();
        if (status != FlightStatus.OPEN || now.isAfter(departureTime)) {
            return false;
        }

        for (String name : passengerNames) {
            for (Reservation r : reservations) {
                if (r.getPassengerName().equals(name) && r.getStatus() != ReservationStatus.CANCELED) {
                    return false;
                }
            }
        }

        for (String name : passengerNames) {
            Reservation reservation = new Reservation(this, name, customer);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * 
     * @return true if flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        LocalDateTime now = LocalDateTime.now();
        if (status != FlightStatus.OPEN || now.isAfter(departureTime)) {
            return false;
        }
        status = FlightStatus.CLOSED;
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                r.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for this flight.
     * 
     * @return List of reservation IDs if any exist, otherwise null.
     */
    public List<String> getConfirmedReservations() {
        if (status != FlightStatus.OPEN) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(r.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Adds a stopover to the flight after validating constraints.
     * 
     * @param stopover The stopover to add.
     * @return true if stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(departureTime) || 
            stopover.getAirport().getCities().isEmpty() || 
            stopover.getArrivalTime().isBefore(departureTime) || 
            stopover.getArrivalTime().isAfter(arrivalTime) || 
            stopover.getDepartureTime().isBefore(stopover.getArrivalTime()) || 
            stopover.getDepartureTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Deletes a stopover from the flight.
     * 
     * @param stopover The stopover to delete.
     * @return true if stopover is successfully deleted, false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(departureTime)) {
            return false;
        }
        return stopovers.remove(stopover);
    }
}

/**
 * Manages airline operations including reservation management.
 */
 class AirlineSystem {
    private List<Flight> flights = new ArrayList<>();

public AirlineSystem() {
    }
    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    /**
     * Finds a reservation by ID across all flights.
     * 
     * @param reservationId The ID of the reservation to find.
     * @return The reservation if found, otherwise null.
     */
    public Reservation findReservation(String reservationId) {
        for (Flight flight : flights) {
            for (Reservation res : flight.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    return res;
                }
            }
        }
        return null;
    }

    /**
     * Confirms or cancels a reservation after validation.
     * 
     * @param reservationId The ID of the reservation.
     * @param confirm true to confirm, false to cancel.
     * @return true if operation is successful, false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) {
            return false;
        }
        Flight flight = reservation.getFlight();
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(flight.getDepartureTime()) || flight.getStatus() != FlightStatus.OPEN) {
            return false;
        }
        reservation.setStatus(confirm ? ReservationStatus.CONFIRMED : ReservationStatus.CANCELED);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:59:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
