import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airline that manages flights.
 */
class Airline {
    private List<Flight> flights = new ArrayList<>();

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
     * @param f the flight to be published
     * @param now the current date and time
     * @return true if the flight was successfully published; false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        // Validate departure and arrival times
        if (f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || 
            f.getDepartureAirport().equals(f.getArrialAirport()) || !f.isOpenForBooking()) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId the ID of the flight to close
     * @param now the current date and time
     * @return true if the flight was successfully closed; false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && 
                flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllConfirmedReservations();
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin the origin city
     * @param dest the destination city
     * @param date the date of travel
     * @return a list of matching flights
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.matchesSearchCriteria(origin, dest, date)) {
                result.add(flight);
            }
        }
        return result;
    }
}

/**
 * Represents a flight with its details.
 */
class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id) {
        this.id = id;
        this.openForBooking = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public boolean isOpenForBooking() { return openForBooking; }
    public void setOpenForBooking(boolean openForBooking) { this.openForBooking = openForBooking; }
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrialAirport() { return arrialAirport; }
    public void setArrialAirport(Airport arrialAirport) { this.arrialAirport = arrialAirport; }
    public List<Stopover> getStopovers() { return stopovers; }
    public List<Reservation> getReservations() { return reservations; }

    /**
     * Adds a stopover to the flight.
     * @param stop the stopover to be added
     * @param now the current date and time
     * @return true if the stopover was successfully added; false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && 
            stop.getArrivalTime().after(stop.getDepartureTime()) &&
            stop.getAirport() != null) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop the stopover to be removed
     * @param now the current date and time
     * @return true if the stopover was successfully removed; false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Gets all confirmed reservations for this flight.
     * @return a list of confirmed reservations
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(reservation);
            }
        }
        return confirmed;
    }

    /**
     * Matches search criteria.
     * @param origin the origin city
     * @param dest the destination city
     * @param date the date of travel
     * @return true if the flight matches the criteria; false otherwise
     */
    public boolean matchesSearchCriteria(String origin, String dest, Date date) {
        // Implement logic to check if the flight matches the criteria
        return true; // Placeholder logic
    }

    /**
     * Cancels all confirmed reservations.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }
}

/**
 * Represents a stopover in a flight.
 */
class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    // Getters and Setters
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}

/**
 * Represents an airport.
 */
class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    // Getters and Setters
    public String getId() { return id; }
    public List<City> getCities() { return servesForCities; }
    public void addCity(City c) { servesForCities.add(c); }
}

/**
 * Represents a customer who manages bookings.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a booking for a flight with passenger names.
     * @param f the flight to book
     * @param now the current date and time
     * @param listOfPassengerNames the list of passenger names
     * @return true if booking was successful; false otherwise
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        // Implement booking logic with validation
        return true; // Placeholder logic
    }

    /**
     * Confirms a reservation.
     * @param reservationID the ID of the reservation to confirm
     * @param now the current date and time
     * @return true if confirmation was successful; false otherwise
     */
    public boolean confirm(String reservationID, Date now) {
        // Implement confirmation logic
        return true; // Placeholder logic
    }

    /**
     * Cancels a reservation.
     * @param reservationID the ID of the reservation to cancel
     * @param now the current date and time
     * @return true if cancellation was successful; false otherwise
     */
    public boolean cancel(String reservationID, Date now) {
        // Implement cancellation logic
        return true; // Placeholder logic
    }
}

/**
 * Represents a passenger.
 */
class Passenger {
    private String name;

    public String getName() {
        return name;
    }
}

/**
 * Represents a booking for a customer.
 */
class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a passenger on a flight.
     * @param f the flight for the reservation
     * @param passenger the passenger's name
     * @param now the current date and time
     * @return true if the reservation was created successfully; false otherwise
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        // Implement reservation creation logic
        return true; // Placeholder logic
    }
}

/**
 * Represents the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/**
 * Represents a reservation for a flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    // Getters and Setters
    public String getId() { return id; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }
}