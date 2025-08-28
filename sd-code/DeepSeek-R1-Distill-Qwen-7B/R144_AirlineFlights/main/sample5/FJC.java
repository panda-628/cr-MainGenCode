package airline management;

import java.util.*;

 class Flight {
    private String flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private DateTime departureTime;
    private DateTime arrivalTime;
    private List<Stopover> stopovers;
    private String status;

    public Flight(String flightId) {
        this.flightId = flightId;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getDepartureAirport() {
        return departureAirport.getId();
    }

    public void setDepartureAirport(Airport airport) {
        this.departureAirport = airport;
    }

    public String getArrivalAirport() {
        return arrivalAirport.getId();
    }

    public void setArrivalAirport(Airport airport) {
        this.arrivalAirport = airport;
    }

    public DateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(DateTime time) {
        this.departureTime = time;
    }

    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(DateTime time) {
        this.arrivalTime = time;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean publish() {
        // Validate departure and arrival times
        if (!isTimeValid(departureTime) || !isTimeValid(arrivalTime)) {
            return false;
        }

        // Check if departure airport is not the same as arrival
        if (departureAirport.getId() == arrivalAirport.getId()) {
            return false;
        }

        // Check if flight is already published
        if (getStatus() != null && getStatus().equals("PENDING")) {
            return false;
        }

        // Publish the flight
        setStatus("PENDING");
        return true;
    }

    public boolean createBooking(Passenger[] passengers) {
        // Check if flight is open (status is not PENDING)
        if (getStatus() == "PENDING") {
            return false;
        }

        // Check if current time is before departure
        DateTime currentTime = new DateTime();
        if (!currentTime.isBefore(departureTime)) {
            return false;
        }

        // Check for duplicate passengers
        Set<String> passengerIds = new HashSet<>();
        for (Passenger passenger : passengers) {
            if (passengerIds.contains(passenger.getId())) {
                return false;
            }
            passengerIds.add(passenger.getId());
        }

        // Create a new booking for each passenger
        List<Reservation> reservations = new ArrayList<>();
        for (Passenger passenger : passengers) {
            reservations.add(new Reservation(passenger, flightId, getDepartureTime(), getArrivalTime()));
        }

        // Update flight status to PENDING
        setStatus("PENDING");

        return true;
    }

    public boolean confirmReservation(String reservationId) {
        // Check if flight is open (status is not PENDING)
        if (getStatus() != "PENDING") {
            return false;
        }

        // Check if the reservation exists
        for (Reservation reservation : getReservations()) {
            if (reservation.getId().equals(reservationId)) {
                // Update the reservation status to CONFIRMED
                setReservationStatus(reservationId, "CONFIRMED");
                return true;
            }
        }

        return false;
    }

    public boolean cancelReservation(String reservationId) {
        // Check if flight is open (status is not PENDING)
        if (getStatus() != "PENDING") {
            return false;
        }

        // Check if the reservation is in PENDING status
        for (Reservation reservation : getReservations()) {
            if (reservation.getId().equals(reservationId)) {
                // Update the reservation status to CLOSED
                setReservationStatus(reservationId, "CLOSED");
                return true;
            }
        }

        return false;
    }

    public boolean closeFlight() {
        // Check if flight is open (status is not PENDING)
        if (getStatus() != "PENDING") {
            return false;
        }

        // Change flight status to CLOSED
        setStatus("CLOSED");

        // Cancel all confirmed reservations
        List<Reservation> confirmedReservations = getConfirmedReservations();
        for (Reservation reservation : confirmedReservations) {
            cancelReservation(reservation.getId());
        }

        return true;
    }

    public List<String> retrieveConfirmedReservations(Flight flight) {
        // Check if flight exists
        if (flight == null || !hasFlight(flight.getFlightId())) {
            return null;
        }

        // Check if flight is open (status is not PENDING)
        if (getStatus() != "PENDING") {
            return null;
        }

        // Get all reservations for the flight
        List<Reservation> reservations = new ArrayList<>();
        for (Reservation reservation : getReservations()) {
            if (flight.getStopoverIds().contains(reservation.getStopoverId())) {
                reservations.add(reservation);
            }
        }

        return reservations;
    }

    public static DateTime isTimeValid(DateTime time) {
        // Implementation to validate time format and values
        // This is a placeholder and should be replaced with actual validation logic
        return true;
    }
}

 class Stopover {
    private String stopoverId;
    private DateTime departureTime;
    private DateTime arrivalTime;
    private Airport airportId;

public Stopover() {
    }
    public Stopover(String stopoverId) {
        this.stopoverId = stopoverId;
    }

    public String getStopoverId() {
        return stopoverId;
    }

    public void setStopoverId(String stopoverId) {
        this.stopoverId = stopoverId;
    }

    public DateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(DateTime departureTime) {
        this.departureTime = departureTime;
    }

    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(DateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirportId() {
        return airportId;
    }

    public void setAirportId(Airport airportId) {
        this.airportId = airportId;
    }

    public boolean isStopoverValid(Flight flight) {
        // Check if departure time is before arrival time
        if (getDepartureTime().getTime() >= getArrivalTime().getTime()) {
            return false;
        }

        // Check if departure airport is the same as flight's departure airport
        if (getAirportId().getId() != flight.getDepartureAirport().getId()) {
            return false;
        }

        // Check if arrival airport is the same as flight's arrival airport
        if (getAirportId().getId() != flight.getArrivalAirport().getId()) {
            return false;
        }

        return true;
    }
}

 class Passenger {
    private String id;
    private String name;

public Passenger() {
    }
    public Passenger(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Reservation {
    private String passengerId;
    private String flightId;
    private List<Stopover> stopovers;
    private String status;

public Reservation() {
        this.stopovers = new ArrayList<>();
        this.status = "PENDING";
    }
    public Reservation(String passengerId, String flightId, DateTime departureTime, DateTime arrivalTime) {
        this.passengerId = passengerId;
        this.flightId = flightId;
        this.stopovers = new ArrayList<>();
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "PENDING";
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isReservationValid(Flight flight) {
        // Check if stopover times fit within the flight's schedule
        if (!isStopoverValid(flight)) {
            return false;
        }

        // Check if the stopover is within the flight's departure and arrival times
        DateTime earliestStopover = getDepartureTime();
        DateTime latestStopover = getArrivalTime();

        for (Stopover stopover : getStopovers()) {
            if (stopover.getDepartureTime().getTime() < earliestStopover.getTime()) {
                return false;
            }
            if (stopover.getArrivalTime().getTime() > latestStopover.getTime()) {
                return false;
            }
        }

        return true;
    }

    public boolean isReservationDuplicate(Passenger[] passengers) {
        // Check if any passenger in the reservation is duplicated
        for (Passenger passenger : passengers) {
            if (passenger.getId().equals(getPassengerId())) {
                return true;
            }
        }
        return false;
    }
}

 class FlightManager {
    private List<Flight> flights = new ArrayList<>();

public FlightManager() {
    }
    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public boolean publishFlights() {
        // Placeholder logic for batch publication
        return false;
    }

    public boolean createBookings(Passenger[] passengers) {
        // Placeholder logic for batch booking
        return false;
    }

    public boolean confirmReservations(String[] reservationIds) {
        // Placeholder logic for batch confirmation
        return false;
    }

    public boolean cancelReservations(String[] reservationIds) {
        // Placeholder logic for batch cancellation
        return false;
    }

    public boolean closeFlights() {
        // Placeholder logic for batch closing
        return false;
    }

    public List<String> retrieveConfirmedReservations(String[] flightIds) {
        // Placeholder logic for batch retrieval
        return new ArrayList<>();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample5\src\FJC.java:1: 错误: 需要';'
package airline management;
               ^
1 个错误
=== END COMPILE LOG ===*/
