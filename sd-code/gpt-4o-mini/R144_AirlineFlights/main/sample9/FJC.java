import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents an airport with a unique ID and cities served.
 */
class Airport {
    private String id;
    private List<String> cities;

public Airport() {
        this.cities = new ArrayList<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new ArrayList<>();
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
        this.cities.add(city);
    }
}

/**
 * Represents a flight with details about departure, arrival, and stopovers.
 */
class Flight {
    private String flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private boolean isOpen;

    public Flight(String flightId, Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.flightId = flightId;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }

public Flight() {
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
    }
    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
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

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    /**
     * Publishes the flight for booking after validating its details.
     * @return true if the flight is successfully published; otherwise, false.
     */
    public boolean publish() {
        if (!isOpen || departureAirport.equals(arrivalAirport)
                || LocalDateTime.now().isAfter(departureTime)
                || departureTime.isAfter(arrivalTime)) {
            return false;
        }
        isOpen = true;
        return true;
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover The stopover to add.
     * @return true if the stopover is added successfully; otherwise, false.
     */
    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().isBefore(departureTime) ||
            stopover.getArrivalTime().isAfter(arrivalTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove.
     * @return true if the stopover is removed successfully; otherwise, false.
     */
    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }
}

/**
 * Represents a stopover during a flight.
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
 * Represents a reservation for a passenger on a flight.
 */
class Reservation {
    private String reservationId;
    private String passengerName;
    private boolean isConfirmed;

public Reservation() {
    }
    public Reservation(String reservationId, String passengerName) {
        this.reservationId = reservationId;
        this.passengerName = passengerName;
        this.isConfirmed = false; // Initially pending
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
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

    public void confirm() {
        this.isConfirmed = true;
    }

    public void cancel() {
        this.isConfirmed = false;
    }
}

/**
 * Represents a booking for a specific flight.
 */
class Booking {
    private List<Reservation> reservations;

    public Booking() {
        this.reservations = new ArrayList<>();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public boolean addReservation(Reservation reservation) {
        for (Reservation r : reservations) {
            if (r.getPassengerName().equals(reservation.getPassengerName())) {
                return false; // Duplicate passenger
            }
        }
        reservations.add(reservation);
        return true;
    }

    public boolean confirmReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                reservation.confirm();
                return true;
            }
        }
        return false;
    }

    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                reservation.cancel();
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents an airline that manages flights and bookings.
 */
class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public boolean publishFlight(Flight flight) {
        if (flights.contains(flight)) {
            return flight.publish();
        }
        return false;
    }

    public boolean createBooking(Flight flight, List<String> passengerNames) {
        if (!flight.isOpen() || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
            return false;
        }
        
        Booking booking = new Booking();
        for (String name : passengerNames) {
            String reservationId = generateUniqueId(); // Generate a unique ID for each reservation
            Reservation reservation = new Reservation(reservationId, name);
            if (!booking.addReservation(reservation)) {
                return false; // Duplicate passenger
            }
        }
        return true; // Booking created successfully
    }

    public boolean closeFlight(Flight flight) {
        if (flight.isOpen() && LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            flight.setOpen(false);
            // Logic to cancel all confirmed reservations can be added here
            return true;
        }
        return false;
    }

    public List<String> retrieveConfirmedReservations(String flightId) {
        for (Flight flight : flights) {
            if (flight.getFlightId().equals(flightId) && flight.isOpen()) {
                List<String> confirmedReservations = new ArrayList<>();
                for (Reservation reservation : flight.getReservations()) {
                    if (reservation.isConfirmed()) {
                        confirmedReservations.add(reservation.getReservationId());
                    }
                }
                return confirmedReservations.isEmpty() ? null : confirmedReservations;
            }
        }
        return null;
    }

    private String generateUniqueId() {
        // Placeholder for unique ID generation logic
        return String.valueOf(System.currentTimeMillis());
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:58:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample9\src\FJC.java:335: 错误: 找不到符号
                for (Reservation reservation : flight.getReservations()) {
                                                     ^
  符号:   方法 getReservations()
  位置: 类型为Flight的变量 flight
1 个错误
=== END COMPILE LOG ===*/
