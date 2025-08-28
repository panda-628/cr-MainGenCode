import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 enum FlightStatus {
    OPEN, CLOSED
}

 enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

 class Airport {
    private String id;
    private List<String> cities = new ArrayList<>();

public Airport() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<String> getCities() { return cities; }
    public void setCities(List<String> cities) { this.cities = cities; }
}

 class Stopover {
    private Airport airport;
    private String arrivalTime;
    private String departureTime;

public Stopover() {
    }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
}

 class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private ReservationStatus status;

    private static int idCounter = 0;

public Reservation() {
    }
    public static String generateUniqueId() {
        return "RES" + (idCounter++);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
}

 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private FlightStatus status;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    /**
     * Creates bookings for passengers on this flight.
     * @param passengerNames List of passenger names for the booking
     * @param airline Airline instance to register reservations
     * @return true if booking is successful, false otherwise
     */
    public boolean createBooking(List<String> passengerNames, Airline airline) {
        if (status != FlightStatus.OPEN) return false;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(departureTime, formatter);
            if (!now.isBefore(depTime)) return false;
        } catch (DateTimeParseException e) {
            return false;
        }

        for (String name : passengerNames) {
            for (Reservation res : reservations) {
                if (res.getPassengerName().equals(name)) return false;
            }
        }

        for (String name : passengerNames) {
            Reservation reservation = new Reservation();
            reservation.setId(Reservation.generateUniqueId());
            reservation.setPassengerName(name);
            reservation.setFlight(this);
            reservation.setStatus(ReservationStatus.PENDING);
            reservations.add(reservation);
            airline.addReservation(reservation);
        }
        return true;
    }

    /**
     * Closes the flight and cancels confirmed reservations.
     * @return true if closure is successful, false otherwise
     */
    public boolean closeFlight() {
        if (status != FlightStatus.OPEN) return false;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(departureTime, formatter);
            if (!now.isBefore(depTime)) return false;
        } catch (DateTimeParseException e) {
            return false;
        }

        status = FlightStatus.CLOSED;
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for this flight.
     * @return List of reservation IDs if flight is open and reservations exist, null otherwise
     */
    public List<String> getConfirmedReservationIds() {
        if (status != FlightStatus.OPEN) return null;

        List<String> confirmedIds = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(res.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Adds a stopover to the flight schedule.
     * @param stopover Stopover to add
     * @return true if addition is successful, false otherwise
     */
    public boolean addStopover(Stopover stopover) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(departureTime, formatter);
            if (!now.isBefore(depTime)) return false;

            LocalDateTime stopArr = LocalDateTime.parse(stopover.getArrivalTime(), formatter);
            LocalDateTime stopDep = LocalDateTime.parse(stopover.getDepartureTime(), formatter);
            LocalDateTime arrTime = LocalDateTime.parse(arrivalTime, formatter);

            if (!stopArr.isAfter(depTime) || !stopArr.isBefore(arrTime)) return false;
            if (!stopDep.isAfter(stopArr) || !stopDep.isBefore(arrTime)) return false;

            Airport stopAirport = stopover.getAirport();
            if (stopAirport.getId().equals(departureAirport.getId()) || 
                stopAirport.getId().equals(arrivalAirport.getId()) || 
                stopAirport.getCities().isEmpty()) {
                return false;
            }

            stopovers.add(stopover);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Deletes a stopover from the flight schedule.
     * @param airport Airport of the stopover
     * @param arrivalTime Arrival time at the stopover
     * @param departureTime Departure time from the stopover
     * @return true if deletion is successful, false otherwise
     */
    public boolean deleteStopover(Airport airport, String arrivalTime, String departureTime) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(this.departureTime, formatter);
            if (!now.isBefore(depTime)) return false;

            for (Stopover stop : stopovers) {
                if (stop.getAirport().getId().equals(airport.getId()) &&
                    stop.getArrivalTime().equals(arrivalTime) &&
                    stop.getDepartureTime().equals(departureTime)) {
                    stopovers.remove(stop);
                    return true;
                }
            }
            return false;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

 class Airline {
    private List<Flight> flights = new ArrayList<>();
    private Map<String, Reservation> reservationMap = new HashMap<>();

public Airline() {
    }
    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }
    public Map<String, Reservation> getReservationMap() { return reservationMap; }
    public void setReservationMap(Map<String, Reservation> reservationMap) { this.reservationMap = reservationMap; }

    public void addReservation(Reservation res) {
        reservationMap.put(res.getId(), res);
    }

    /**
     * Publishes a flight for booking.
     * @param flight Flight to publish
     * @return true if publication is successful, false otherwise
     */
    public boolean publishFlight(Flight flight) {
        if (flight.getStatus() == FlightStatus.OPEN) return false;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(flight.getDepartureTime(), formatter);
            LocalDateTime arrTime = LocalDateTime.parse(flight.getArrivalTime(), formatter);

            if (!depTime.isBefore(arrTime) || !now.isBefore(depTime)) return false;
        } catch (DateTimeParseException e) {
            return false;
        }

        if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false;
        }

        flight.setStatus(FlightStatus.OPEN);
        if (!flights.contains(flight)) {
            flights.add(flight);
        }
        return true;
    }

    /**
     * Confirms or cancels a reservation.
     * @param reservationId ID of the reservation
     * @param confirm true to confirm, false to cancel
     * @return true if operation is successful, false otherwise
     */
    public boolean confirmReservation(String reservationId, boolean confirm) {
        Reservation res = reservationMap.get(reservationId);
        if (res == null) return false;

        Flight flight = res.getFlight();
        if (flight.getStatus() != FlightStatus.OPEN) return false;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime depTime = LocalDateTime.parse(flight.getDepartureTime(), formatter);
            if (!now.isBefore(depTime)) return false;
        } catch (DateTimeParseException e) {
            return false;
        }

        res.setStatus(confirm ? ReservationStatus.CONFIRMED : ReservationStatus.CANCELED);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:47:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
