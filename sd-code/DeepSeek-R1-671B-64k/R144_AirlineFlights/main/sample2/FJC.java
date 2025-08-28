import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents an airport with a unique ID and the cities it serves.
 */
 class Airport {
    private String id;
    private Set<String> cities;

public Airport() {
    }
    public Airport(String id, Set<String> cities) {
        this.id = id;
        this.cities = new HashSet<>(cities);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getCities() {
        return new HashSet<>(cities);
    }

    public void setCities(Set<String> cities) {
        this.cities = new HashSet<>(cities);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airport airport = (Airport) o;
        return Objects.equals(id, airport.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a stopover in a flight route with arrival and departure times.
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

    // Getters and Setters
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
}

/**
 * Enumeration of reservation statuses: PENDING, CONFIRMED, CANCELED.
 */
 enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

/**
 * Represents a flight reservation for a single passenger.
 */
 class Reservation {
    private String id;
    private Flight flight;
    private String bookingId;
    private String passengerName;
    private ReservationStatus status;

public Reservation() {
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String id, Flight flight, String bookingId, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.status = ReservationStatus.PENDING;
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

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

/**
 * Represents a flight with stopovers and reservations.
 */
 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean published;
    private boolean open;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                 LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.published = false;
        this.open = false;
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

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public List<Stopover> getStopovers() {
        return new ArrayList<>(stopovers);
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = new ArrayList<>(stopovers);
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = new ArrayList<>(reservations);
    }

    /**
     * Checks if the flight has departed based on current time.
     * @return true if the flight has departed, false otherwise.
     */
    public boolean isDeparted() {
        return LocalDateTime.now().isAfter(departureTime);
    }

    /**
     * Publishes the flight for booking after validating timestamps, temporal consistency, and route.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publish() {
        if (published) {
            return false; // Flight already published
        }
        if (departureTime.isAfter(arrivalTime)) {
            return false; // Departure after arrival
        }
        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(departureTime)) {
            return false; // Current time not before departure
        }
        if (departureAirport.equals(arrivalAirport)) {
            return false; // Departure and arrival airports are the same
        }
        published = true;
        open = true;
        return true;
    }

    /**
     * Creates a booking with reservations for multiple passengers on this flight.
     * @param passengerNames List of passenger names for the booking.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(List<String> passengerNames) {
        if (!open || isDeparted()) {
            return false; // Flight not open or departed
        }
        Set<String> nameSet = new HashSet<>();
        for (String name : passengerNames) {
            if (nameSet.contains(name)) {
                return false; // Duplicate in passenger list
            }
            nameSet.add(name);
            if (hasPassenger(name)) {
                return false; // Passenger already has reservation
            }
        }
        String bookingId = UUID.randomUUID().toString();
        for (String name : passengerNames) {
            String reservationId = UUID.randomUUID().toString();
            Reservation reservation = new Reservation(reservationId, this, bookingId, name);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Helper method to check if a passenger has any reservation on this flight.
     * @param passengerName Name of the passenger to check.
     * @return true if passenger has a reservation, false otherwise.
     */
    private boolean hasPassenger(String passengerName) {
        for (Reservation r : reservations) {
            if (r.getPassengerName().equals(passengerName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Confirms a pending reservation.
     * @param reservationId ID of the reservation to confirm.
     * @return true if reservation is confirmed, false otherwise.
     */
    public boolean confirmReservation(String reservationId) {
        if (isDeparted() || !open) {
            return false;
        }
        for (Reservation r : reservations) {
            if (r.getId().equals(reservationId) && r.getStatus() == ReservationStatus.PENDING) {
                r.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a reservation.
     * @param reservationId ID of the reservation to cancel.
     * @return true if reservation is canceled, false otherwise.
     */
    public boolean cancelReservation(String reservationId) {
        if (isDeparted() || !open) {
            return false;
        }
        for (Reservation r : reservations) {
            if (r.getId().equals(reservationId) && r.getStatus() != ReservationStatus.CANCELED) {
                r.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * @return true if flight is closed successfully, false otherwise.
     */
    public boolean closeFlight() {
        if (!open) {
            return false; // Flight already closed
        }
        if (isDeparted()) {
            return false; // Cannot close departed flight
        }
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                r.setStatus(ReservationStatus.CANCELED);
            }
        }
        open = false;
        return true;
    }

    /**
     * Retrieves all confirmed reservation IDs for this flight.
     * @return List of confirmed reservation IDs, or null if none exist or flight is closed.
     */
    public List<String> getConfirmedReservations() {
        if (!open) {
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
     * Adds a stopover to the flight after validation.
     * @param stopover Stopover to add.
     * @return true if stopover is added, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (isDeparted()) {
            return false;
        }
        Airport airport = stopover.getAirport();
        if (airport == null || airport.getCities().isEmpty()) {
            return false; // Invalid airport
        }
        List<Stopover> tempStopovers = new ArrayList<>(stopovers);
        tempStopovers.add(stopover);
        if (!isValidStopoverChain(tempStopovers)) {
            return false; // Invalid stopover chain
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Validates the stopover chain for temporal consistency.
     * @param stopoverList List of stopovers to validate.
     * @return true if the stopover chain is valid, false otherwise.
     */
    private boolean isValidStopoverChain(List<Stopover> stopoverList) {
        Collections.sort(stopoverList, Comparator.comparing(Stopover::getArrivalTime));
        LocalDateTime current = departureTime;
        for (Stopover s : stopoverList) {
            if (!s.getArrivalTime().isAfter(current) || 
                !s.getDepartureTime().isAfter(s.getArrivalTime()) ||
                s.getArrivalTime().isAfter(arrivalTime) ||
                s.getDepartureTime().isAfter(arrivalTime)) {
                return false;
            }
            current = s.getDepartureTime();
        }
        return true;
    }

    /**
     * Deletes a stopover from the flight.
     * @param airport Airport of the stopover.
     * @param arrivalTime Arrival time of the stopover.
     * @param departureTime Departure time of the stopover.
     * @return true if stopover is deleted, false otherwise.
     */
    public boolean deleteStopover(Airport airport, LocalDateTime arrivalTime, LocalDateTime departureTime) {
        if (isDeparted()) {
            return false;
        }
        Iterator<Stopover> iter = stopovers.iterator();
        while (iter.hasNext()) {
            Stopover s = iter.next();
            if (s.getAirport().equals(airport) && 
                s.getArrivalTime().equals(arrivalTime) && 
                s.getDepartureTime().equals(departureTime)) {
                iter.remove();
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:48:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
