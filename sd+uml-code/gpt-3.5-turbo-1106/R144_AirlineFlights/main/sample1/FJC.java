import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airline {
    private List<Flight> flights;

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to be published.
     * @param now The current date and time.
     * @return True if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current date and time.
     * @return True if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport code.
     * @param dest The destination airport code.
     * @param date The date of the flight.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Implementation logic here
        return new ArrayList<>(); // Placeholder return
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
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

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to be added.
     * @param now The current date and time.
     * @return True if the stopover is successfully added, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to be removed.
     * @param now The current date and time.
     * @return True if the stopover is successfully removed, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Get all confirmed reservations for the flight.
     * @return A list of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        // Implementation logic here
        return new ArrayList<>(); // Placeholder return
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

class Airport {
    private String id;
    private List<City> servesForCities;

    public String getId() {
        return id;
    }

    public List<City> getCities() {
        return servesForCities;
    }

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {}

class Customer {
    private List<Booking> bookings;

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for passengers on a flight.
     * @param f The flight to book.
     * @param now The current date and time.
     * @param listOfPassengerNames List of passenger names.
     * @return True if the booking is successful, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current date and time.
     * @return True if the reservation is confirmed, false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current date and time.
     * @return True if the reservation is canceled, false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }
}

class Passenger {
    private String name;

    public String getName() {
        return name;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a passenger on a flight.
     * @param f The flight for reservation.
     * @param passenger The name of the passenger.
     * @param now The current date and time.
     * @return True if the reservation is successfully created, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        // Implementation logic here
        return true; // Placeholder return
    }
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public String getId() {
        return id;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }
}