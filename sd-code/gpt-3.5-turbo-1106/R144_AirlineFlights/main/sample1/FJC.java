import java.util.ArrayList;
import java.util.List;

 class Airport {
    private int airportId;
    private String city;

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

 class Flight {
    private int flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private List<Reservation> reservations;
    private List<Stopover> stopovers;
    private boolean isOpenForBooking;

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

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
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
     * @param departureTime The departure time of the flight
     * @param arrivalTime The arrival time of the flight
     * @return true if the flight is successfully published, otherwise false
     */
    public boolean publishFlightForBooking(String departureTime, String arrivalTime) {
        // Implementation logic
        return true; // Placeholder return
    }

    /**
     * Create a booking for passengers on a flight.
     * @param passengers List of passengers' names
     * @return true if the booking is successfully created, otherwise false
     */
    public boolean createBooking(List<String> passengers) {
        // Implementation logic
        return true; // Placeholder return
    }

    /**
     * Close an open flight.
     * @return true if the flight is successfully closed, otherwise false
     */
    public boolean closeFlight() {
        // Implementation logic
        return true; // Placeholder return
    }

    /**
     * Retrieve all confirmed reservations for a specific flight
     * @return List of reservation IDs, or null if none exist
     */
    public List<Integer> getConfirmedReservations() {
        // Implementation logic
        return new ArrayList<>(); // Placeholder return
    }

    /**
     * Add a stopover on a flight.
     * @param airport The airport for the stopover
     * @param arrivalTime The arrival time of the stopover
     * @param departureTime The departure time of the stopover
     * @return true if the stopover is successfully added, otherwise false
     */
    public boolean addStopover(Airport airport, String arrivalTime, String departureTime) {
        // Implementation logic
        return true; // Placeholder return
    }
}

 class Reservation {
    private int reservationId;
    private Flight flight;
    private String passengerName;
    private boolean isConfirmed;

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
     * @param reservationId The ID of the reservation to confirm or cancel
     * @return true if the reservation is successfully confirmed or canceled, otherwise false
     */
    public boolean confirmOrCancelReservation(int reservationId) {
        // Implementation logic
        return true; // Placeholder return
    }
}

 class Stopover {
    private Airport airport;
    private String arrivalTime;
    private String departureTime;

public Stopover() {
    }
    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:32:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
