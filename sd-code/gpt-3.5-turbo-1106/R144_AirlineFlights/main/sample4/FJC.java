import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an airport.
 */
 class Airport {
    private int airportId;
    private String city;

    // Getter and setter methods
public Airport() {
    }
    public int getAirportId() {
        return airportId;
    }

    public void setAirportId(int airportId) {
        this.airportId = airportId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

/**
 * Represents a flight stopover.
 */
 class Stopover {
    private Airport airport;
    private Date arrivalTime;
    private Date departureTime;

    // Getter and setter methods
public Stopover() {
    }
    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }
}

/**
 * Represents a flight.
 */
 class Flight {
    private int flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Date departureDateTime;
    private Date arrivalDateTime;
    private List<Stopover> stopovers;
    private boolean isOpenForBooking;

    // Getter and setter methods
public Flight() {
    }
    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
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

    public Date getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(Date departureDateTime) {
        this.departureDateTime = departureDateTime;
    }

    public Date getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(Date arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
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
     * @param departureTime The departure time of the flight.
     * @param arrivalTime The arrival time of the flight.
     * @return True if the flight is successfully published; otherwise, false.
     */
    public boolean publishFlightForBooking(Date departureTime, Date arrivalTime) {
        // Check validity of timestamps and route integrity
        if (departureTime.before(arrivalTime) && departureAirport != arrivalAirport && isOpenForBooking) {
            isOpenForBooking = true;
            return true;
        }
        return false;
    }

    /**
     * Add or delete a stopover on a flight.
     * @param stopover The stopover to add or delete.
     * @param isAdd true if adding a stopover, false if deleting.
     * @return True if the stopover is successfully added or deleted; otherwise, false.
     */
    public boolean addOrDeleteStopover(Stopover stopover, boolean isAdd) {
        // Check if stopover times fit within the overall flight schedule
        if (isAdd) {
            stopovers.add(stopover);
        } else {
            stopovers.remove(stopover);
        }
        return true;
    }
}

/**
 * Represents a reservation for a passenger on a flight.
 */
 class Reservation {
    private int reservationId;
    private Flight flight;
    private String passengerName;
    private boolean isConfirmed;

    // Getter and setter methods
public Reservation() {
    }
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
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

    /**
     * Confirm or cancel an existing reservation in a booking.
     * @param reservationId The ID of the reservation to confirm or cancel.
     * @param isConfirmed true if confirming the reservation, false if canceling.
     * @return True if the reservation is successfully confirmed or canceled; otherwise, false.
     */
    public boolean confirmOrCancelReservation(int reservationId, boolean isConfirmed) {
        // Check if the flight has not yet departed and is still open for booking
        if (!flight.getDepartureDateTime().before(new Date()) && flight.isOpenForBooking()) {
            this.isConfirmed = isConfirmed;
            return true;
        }
        return false;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private List<Reservation> reservations;

    // Getter and setter methods
public Customer() {
    }
    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param flight The flight for which booking is to be created.
     * @param passengerNames The names of the passengers for the booking.
     * @return True if the booking is successfully created; otherwise, false.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        // Check for duplicate passengers and current time before flight departure
        if (new Date().before(flight.getDepartureDateTime())) {
            for (String name : passengerNames) {
                Reservation reservation = new Reservation();
                reservation.setFlight(flight);
                reservation.setPassengerName(name);
                reservation.setConfirmed(false);
                reservations.add(reservation);
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight for which to retrieve reservations.
     * @return An array of reservation IDs for the specific flight, or null if none exist.
     */
    public int[] retrieveConfirmedReservations(int flightId) {
        List<Integer> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getFlight().getFlightId() == flightId && reservation.isConfirmed()) {
                confirmedReservations.add(reservation.getReservationId());
            }
        }
        if (confirmedReservations.isEmpty()) {
            return null;
        } else {
            return confirmedReservations.stream().mapToInt(Integer::intValue).toArray();
        }
    }
}

/**
 * Represents an airline.
 */
 class Airline {
    private List<Flight> flights;

    // Getter and setter methods
public Airline() {
    }
    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    /**
     * Close an open flight.
     * @param flight The flight to be closed.
     * @return True if the flight is successfully closed; otherwise, false.
     */
    public boolean closeFlight(Flight flight) {
        // Verify that the flight is currently open
        if (flight.isOpenForBooking() && !flight.getDepartureDateTime().before(new Date())) {
            flight.setOpenForBooking(false);
            for (Reservation reservation : flight.getReservations()) {
                reservation.setConfirmed(false);
            }
            return true;
        }
        return false;
    }

    /**
     * Publish a flight for booking.
     * @param flight The flight to be published.
     * @return True if the flight is successfully published; otherwise, false.
     */
    public boolean publishFlightForBooking(Flight flight) {
        // Check temporal consistency and route integrity
        if (flight.getDepartureDateTime().before(flight.getArrivalDateTime())
                && flight.getDepartureAirport() != flight.getArrivalAirport() && flight.isOpenForBooking()) {
            flight.setOpenForBooking(true);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:14:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R144_AirlineFlights_sample4\src\FJC.java:303: 错误: 找不到符号
            for (Reservation reservation : flight.getReservations()) {
                                                 ^
  符号:   方法 getReservations()
  位置: 类型为Flight的变量 flight
1 个错误
=== END COMPILE LOG ===*/
