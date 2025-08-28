import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents an airport with a unique ID, a city, and a list of flights.
 */
 class Airport {
    private String id;
    private String city;
    private List<Flight> flights;

    // Constructors, getters, and setters
public Airport() {
        this.flights = new ArrayList<>();
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
        this.flights = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    /**
     * Add a flight to the airport.
     * @param flight The flight to add.
     * @return true if the flight is added successfully, false otherwise.
     */
    public boolean addFlight(Flight flight) {
        if (!flights.contains(flight)) {
            flights.add(flight);
            return true;
        }
        return false;
    }

    /**
     * Remove a flight from the airport.
     * @param flight The flight to remove.
     * @return true if the flight is removed successfully, false otherwise.
     */
    public boolean removeFlight(Flight flight) {
        return flights.remove(flight);
    }
}

/**
 * Represents a flight with a unique ID, departure and arrival airports, departure and arrival times, and a list of stopovers.
 */
 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;
    private boolean isOpenForBooking;

    // Constructors, getters, and setters
public Flight() {
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.isOpenForBooking = true;
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.isOpenForBooking = true;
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

    public boolean isOpenForBooking() {
        return isOpenForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.isOpenForBooking = openForBooking;
    }

    /**
     * Add a stopover to this flight.
     * @param stopover The stopover to add.
     * @return true if the stopover is added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stopover) {
        if (!stopovers.contains(stopover)) {
            stopovers.add(stopover);
            return true;
        }
        return false;
    }

    /**
     * Delete a stopover from this flight.
     * @param stopover The stopover to remove.
     * @return true if the stopover is removed successfully, false otherwise.
     */
    public boolean deleteStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    /**
     * Publish this flight for booking.
     * @return true if the flight is published successfully, false otherwise.
     */
    public boolean publish() {
        if (departureTime.isAfter(LocalDateTime.now()) && !departureTime.isBefore(arrivalTime) && !departureAirport.getId().equals(arrivalAirport.getId())) {
            this.isOpenForBooking = true;
            return true;
        }
        return false;
    }

    /**
     * Close this flight.
     * @return true if the flight is closed successfully, false otherwise.
     */
    public boolean close() {
        if (isOpenForBooking) {
            this.isOpenForBooking = false;
            this.reservations.forEach(reservation -> reservation.setConfirmed(false));
            return true;
        }
        return false;
    }
}

/**
 * Represents a stopover on a flight with a departure and arrival time.
 */
 class Stopover {
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    // Constructors, getters, and setters
public Stopover() {
    }
    public Stopover(LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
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
 * Represents a reservation on a flight by a passenger with a unique ID and a status (pending or confirmed).
 */
 class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private boolean isConfirmed;

    // Constructors, getters, and setters
public Reservation() {
        this.isConfirmed = false;
    }
    public Reservation(String id, Flight flight, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.passengerName = passengerName;
        this.isConfirmed = false;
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

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }
}

/**
 * Represents a customer with a list of bookings.
 */
 class Customer {
    private List<Booking> bookings;

    // Constructors, getters, and setters
    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Make a booking for a customer.
     * @param flight The flight to book.
     * @param passengerNames A list of passenger names.
     * @return true if the booking is made successfully, false otherwise.
     */
    public boolean makeBooking(Flight flight, List<String> passengerNames) {
        if (flight.isOpenForBooking() && LocalDateTime.now().isBefore(flight.getDepartureTime())) {
            Booking booking = new Booking();
            for (String passengerName : passengerNames) {
                if (!booking.getPassengerNames().contains(passengerName)) {
                    booking.getPassengerNames().add(passengerName);
                    Reservation reservation = new Reservation(UUID.randomUUID().toString(), flight, passengerName);
                    flight.getReservations().add(reservation);
                }
            }
            this.bookings.add(booking);
            return true;
        }
        return false;
    }
}

/**
 * Represents a booking for a customer with a list of reservations.
 */
 class Booking {
    private List<String> passengerNames;
    private List<Reservation> reservations;

    // Constructors, getters, and setters
    public Booking() {
        this.passengerNames = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public List<String> getPassengerNames() {
        return passengerNames;
    }

    public void setPassengerNames(List<String> passengerNames) {
        this.passengerNames = passengerNames;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    /**
     * Confirm an existing reservation.
     * @param reservationId The ID of the reservation to confirm.
     * @return true if the reservation is confirmed successfully, false otherwise.
     */
    public boolean confirmReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                reservation.setConfirmed(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel an existing reservation.
     * @param reservationId The ID of the reservation to cancel.
     * @return true if the reservation is canceled successfully, false otherwise.
     */
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                reservation.setConfirmed(false);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:28:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
