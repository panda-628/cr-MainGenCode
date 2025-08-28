import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status; // "open" or "closed"
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  String departureTimeStr, String arrivalTimeStr) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = LocalDateTime.parse(departureTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.arrivalTime = LocalDateTime.parse(arrivalTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.status = "open";
        this.stopovers = new ArrayList<>();
    }

    /**
     * Publish a flight for booking.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight() {
        LocalDateTime now = LocalDateTime.now();
        if (!this.status.equals("open")) return false;
        if (this.departureAirport.equals(this.arrivalAirport)) return false;
        if (!(now.isBefore(this.departureTime) && this.departureTime.isBefore(this.arrivalTime))) return false;
        this.status = "published";
        return true;
    }

    /**
     * Close an open flight.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (!this.status.equals("open")) return false;
        this.status = "closed";
        return true;
    }

    /**
     * Add a stopover to the flight.
     * @param stopover The stopover to add.
     * @return true if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (!this.status.equals("open")) return false;
        if (stopover.getArrivalTime().isBefore(this.departureTime) || 
            stopover.getDepartureTime().isAfter(this.arrivalTime)) return false;
        this.stopovers.add(stopover);
        return true;
    }

    /**
     * Delete a stopover from the flight.
     * @param stopover The stopover to delete.
     * @return true if the stopover is successfully deleted, false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        if (!this.status.equals("open")) return false;
        return this.stopovers.remove(stopover);
    }

    // Getters and Setters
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
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
}

class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private String status; // "pending", "confirmed", "canceled"

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.status = "pending";
    }

    /**
     * Confirm the reservation.
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirm() {
        if (!this.status.equals("pending")) return false;
        this.status = "confirmed";
        return true;
    }

    /**
     * Cancel the reservation.
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancel() {
        if (!this.status.equals("pending") && !this.status.equals("confirmed")) return false;
        this.status = "canceled";
        return true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

class Booking {
    private String id;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id) {
        this.id = id;
        this.reservations = new ArrayList<>();
    }

    /**
     * Create a booking for passengers on a flight.
     * @param passengerNames List of passenger names.
     * @param flight The flight to book.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(List<String> passengerNames, Flight flight) {
        if (!flight.getStatus().equals("open")) return false;
        if (LocalDateTime.now().isAfter(flight.getDepartureTime())) return false;
        Set<String> uniqueNames = new HashSet<>(passengerNames);
        if (uniqueNames.size() != passengerNames.size()) return false;

        for (String name : passengerNames) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), flight, name);
            this.reservations.add(reservation);
        }
        return true;
    }

    /**
     * Confirm a reservation in the booking.
     * @param reservationId The ID of the reservation to confirm.
     * @return true if the reservation is successfully confirmed, false otherwise.
     */
    public boolean confirmReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                return reservation.confirm();
            }
        }
        return false;
    }

    /**
     * Cancel a reservation in the booking.
     * @param reservationId The ID of the reservation to cancel.
     * @return true if the reservation is successfully canceled, false otherwise.
     */
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                return reservation.cancel();
            }
        }
        return false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}

class Airport {
    private String id;
    private List<String> servedCities;

public Airport() {
        this.servedCities = new ArrayList<>();
    }
    public Airport(String id) {
        this.id = id;
        this.servedCities = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<String> getServedCities() { return servedCities; }
    public void setServedCities(List<String> servedCities) { this.servedCities = servedCities; }
}

class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Stopover(Airport airport, String arrivalTimeStr, String departureTimeStr) {
        this.airport = airport;
        this.arrivalTime = LocalDateTime.parse(arrivalTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.departureTime = LocalDateTime.parse(departureTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // Getters and Setters
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
}
/*=== COMPILE LOG ===
2025-06-29 10:12:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
