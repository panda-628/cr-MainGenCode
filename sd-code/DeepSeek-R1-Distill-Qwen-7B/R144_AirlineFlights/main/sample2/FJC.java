package airline management system;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a flight with its details and stops.
 */
 class Flight {
    private String flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private List<Stop> stops;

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
        return departureAirport.getAirportId();
    }

    public void setDepartureAirport(Airport airport) {
        this.departureAirport = airport;
    }

    public String getArrivalAirport() {
        return arrivalAirport.getAirportId();
    }

    public void setArrivalAirport(Airport airport) {
        this.arrivalAirport = airport;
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

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Publishes the flight if it meets all criteria.
     */
    public boolean publish() {
        // Check if flight is already published
        if (getFlightId().contains("PUBLISHED")) {
            return false;
        }

        // Check if departure time is after current time
        if (!isFutureTime(getDepartureTime())) {
            return false;
        }

        // Check if departure and arrival airports are different
        if (getDepartureAirport().getAirportId().equals(getArrivalAirport().getAirportId())) {
            return false;
        }

        // Check if arrival time is after departure time
        if (!isFutureTime(getArrivalTime())) {
            return false;
        }

        // Check if flight's current time is before departure time
        if (currentTime() >= getDepartureTime()) {
            return false;
        }

        // Add flight to system
        addStop(new Stop(getDepartureAirport(), getDepartureTime(), getArrivalAirport(), getArrivalTime()));

        return true;
    }

    /**
     * Creates a new booking for a flight with a list of passengers.
     */
    public boolean createBooking(Customer customer, List<String> passengers) {
        // Check if there are duplicate passengers
        for (String passenger : passengers) {
            if (customer.getPassengers().contains(passenger)) {
                throw new IllegalArgumentException("Duplicate passenger: " + passenger);
            }
        }

        // Check if current time is before flight's departure time
        if (currentTime() >= getDepartureTime()) {
            throw new IllegalArgumentException("Booking cannot be made after flight departure.");
        }

        // Create a new booking
        return true;
    }

    /**
     * Confirms or cancels a reservation in a booking.
     */
    public boolean confirmOrCancelReservation(String reservationId) {
        // Check if flight is still open
        if (!isFlightOpen()) {
            return false;
        }

        // Update the reservation status
        return true;
    }

    /**
     * Closes the flight and cancels all reservations.
     */
    public boolean closeFlight() {
        // Update flight status to closed
        setStatus("CLOSED");

        // Iterate through all bookings and cancel reservations
        for (Booking booking : getBookings()) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getStatus().equals("PENDING")) {
                    cancellation(reservation);
                }
            }
        }

        return true;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     */
    public List<String> getConfirmedReservations(Flight flight) {
        // Check if flight is open
        if (!isFlightOpen()) {
            return null;
        }

        // Filter confirmed reservations
        List<Reservation> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus().equals("CONFIRMED")) {
                confirmedReservations.add(reservation.getPassenger().getPassengerId());
            }
        }

        return confirmedReservations;
    }

    /**
     * Adds or deletes a stop on a flight.
     */
    public boolean addOrRemoveStop(Airport airport, String departureTime, String arrivalTime) {
        // Check if flight is open
        if (!isFlightOpen()) {
            return false;
        }

        // Check if the stop fits within the flight schedule
        if (!flightIsFull()) {
            Stop stop = new Stop(airport, departureTime, arrivalTime);
            if (addStop(stop)) {
                return true;
            }
        }

        return false;
    }

    private boolean isFlightOpen() {
        return !getFlightId().contains("PUBLISHED");
    }

    private boolean isFutureTime(String time) {
        return time != null && isFutureTimeHelper(time);
    }

    private boolean isFutureTimeHelper(String time) {
        if (time == null) {
            return false;
        }
        try {
            java.util.Date date = java.util.Date.parse(time);
            java.util.Date now = java.util.Date.now();
            return date.getTime() > now.getTime();
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean flightIsFull() {
        return getStops().size() > 0;
    }
}

/**
 * Represents a stop on a flight with its airport, departure and arrival times.
 */
 class Stop {
    private String airport;
    private String departureTime;
    private String arrivalTime;

public Stop() {
    }
    public Stop(String airport, String departureTime, String arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public String getAirport() {
        return airport;
    }

    public void setAirport(String airport) {
        this.airport = airport;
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
}

/**
 * Represents a customer who can create bookings.
 */
 class Customer {
    private String customerId;
    private List<Booking> bookings;

public Customer() {
    }
    public Customer(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Creates a new booking for a flight with a list of passengers.
     */
    public boolean createBooking(List<String> passengers) {
        // Check if there are duplicate passengers
        for (String passenger : passengers) {
            if (passengers.contains(passenger)) {
                throw new IllegalArgumentException("Duplicate passenger: " + passenger);
            }
        }

        // Check if current time is before flight's departure time
        if (currentTime() >= getDepartureTime()) {
            throw new IllegalArgumentException("Booking cannot be made after flight departure.");
        }

        // Create a new booking
        return true;
    }

    /**
     * Confirms or cancels a reservation in a booking.
     */
    public boolean confirmOrCancelReservation(String reservationId) {
        // Check if flight is still open
        if (!isFlightOpen()) {
            return false;
        }

        // Update the reservation status
        return true;
    }

    /**
     * Closes the flight and cancels all reservations.
     */
    public boolean closeFlight() {
        // Update flight status to closed
        setStatus("CLOSED");

        // Iterate through all bookings and cancel reservations
        for (Booking booking : getBookings()) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getStatus().equals("PENDING")) {
                    cancellation(reservation);
                }
            }
        }

        return true;
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     */
    public List<String> getConfirmedReservations(Flight flight) {
        // Check if flight is open
        if (!isFlightOpen()) {
            return null;
        }

        // Filter confirmed reservations
        List<Reservation> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus().equals("CONFIRMED")) {
                confirmedReservations.add(reservation.getPassenger().getPassengerId());
            }
        }

        return confirmedReservations;
    }

    private void cancellation(Reservation reservation) {
        // Implementation of cancellation logic
    }

    private boolean isFlightOpen() {
        return !getBookings().stream().anyMatch(booking -> !booking.isFlightOpen());
    }

    private boolean isFutureTime(String time) {
        return time != null && isFutureTimeHelper(time);
    }

    private boolean isFutureTimeHelper(String time) {
        if (time == null) {
            return false;
        }
        try {
            java.util.Date date = java.util.Date.parse(time);
            java.util.Date now = java.util.Date.now();
            return date.getTime() > now.getTime();
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

/**
 * Represents a booking with a flight and a list of reservations.
 */
 class Booking {
    private String flightId;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
    }
    public Booking(String flightId) {
        this.flightId = flightId;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Creates a new booking with a flight and a list of reservations.
     */
    public boolean createBooking(Flight flight, List<Reservation> reservations) {
        // Check if there are duplicate passengers
        for (Reservation reservation : reservations) {
            if (reservation.getPassenger().getPassengerId() == null) {
                throw new IllegalArgumentException("Passenger has no ID");
            }
            if (passengers.contains(reservation.getPassenger().getPassengerId())) {
                throw new IllegalArgumentException("Duplicate passenger ID: " + passengerId);
            }
        }

        // Check if current time is before flight's departure time
        if (currentTime() >= flight.getDepartureTime()) {
            throw new IllegalArgumentException("Booking cannot be made after flight departure.");
        }

        // Create a new booking
        return true;
    }

    private void createReservation(String passengerId, int passengerIndex, String flightId) {
        // Implementation of creating a reservation
    }

    private boolean isFlightOpen() {
        return !getFlight().isFlightOpen();
    }

    private boolean isFutureTime(String time) {
        return time != null && isFutureTimeHelper(time);
    }

    private boolean isFutureTimeHelper(String time) {
        if (time == null) {
            return false;
        }
        try {
            java.util.Date date = java.util.Date.parse(time);
            java.util.Date now = java.util.Date.now();
            return date.getTime() > now.getTime();
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

/**
 * Represents a reservation with a passenger, flight, and status.
 */
 class Reservation {
    private String passengerId;
    private int passengerIndex;
    private Flight flight;
    private String status;

public Reservation() {
    }
    public Reservation(String passengerId, int passengerIndex, Flight flight, String status) {
        this.passengerId = passengerId;
        this.passengerIndex = passengerIndex;
        this.flight = flight;
        this.status = status;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public int getPassengerIndex() {
        return passengerIndex;
    }

    public void setPassengerIndex(int passengerIndex) {
        this.passengerIndex = passengerIndex;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a flight booking with its flight and list of passengers.
 */
 class FlightBooking {
    private Flight flight;
    private List<Passenger> passengers;

public FlightBooking() {
    }
    public FlightBooking(Flight flight, List<Passenger> passengers) {
        this.flight = flight;
        this.passengers = passengers;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }

    public boolean isAvailable() {
        // Check if flight is open and no reservations
        return isFlightOpen() && getPassengers().isEmpty();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample2\src\FJC.java:1: 错误: 需要';'
package airline management system;
               ^
1 个错误
=== END COMPILE LOG ===*/
