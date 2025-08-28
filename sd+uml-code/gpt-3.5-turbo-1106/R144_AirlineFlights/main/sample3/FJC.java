import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an airline that manages its flights.
 */
class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publish a flight for booking after validating its parameters.
     * @param flight The flight to be published.
     * @param now The current date and time.
     * @return true if the flight was published successfully; false otherwise.
     */
    public boolean publishFlight(Flight flight, Date now) {
        // Implement validation logic here
        if (flight.isOpenForBooking() &&
            flight.getDepartureTime().after(now) &&
            flight.getArrivalTime().after(flight.getDepartureTime()) &&
            !flight.getDepartureAirport().getId().equals(flight.getArrialAirport().getId())) {
            flight.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
     * @return true if the flight was closed successfully; false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllReservations();
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin city.
     * @param dest The destination city.
     * @param date The date of travel.
     * @return A list of flights matching the search criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.getDepartureAirport().getId().equals(origin) &&
                flight.getArrialAirport().getId().equals(dest) &&
                flight.getDepartureTime().equals(date)) {
                result.add(flight);
            }
        }
        return result;
    }
}

/**
 * Represents a flight with various properties and methods for managing reservations and stopovers.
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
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

    public Airport getArrialAirport() {
        return arrialAirport;
    }

    public void setArrialAirport(Airport arrialAirport) {
        this.arrialAirport = arrialAirport;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Add a stopover to the flight if it meets the scheduling requirements.
     * @param stop The stopover to add.
     * @param now The current date and time.
     * @return true if the stopover was added successfully; false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) &&
            stop.getArrivalTime().after(stop.getDepartureTime()) &&
            stop.getAirport().getId() != this.departureAirport.getId() &&
            stop.getAirport().getId() != this.arrialAirport.getId()) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current date and time.
     * @return true if the stopover was removed successfully; false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Get all confirmed reservations for this flight.
     * @return A list of confirmed reservation IDs, or null if none exist.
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
     * Cancel all reservations associated with this flight.
     */
    public void cancelAllReservations() {
        for (Reservation reservation : reservations) {
            reservation.setStatus(ReservationStatus.CANCELED);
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

/**
 * Represents an airport that serves cities.
 */
class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public String getId() {
        return id;
    }

    public List<City> getCities() {
        return servesForCities;
    }

    public void addCity(City city) {
        servesForCities.add(city);
    }
}

/**
 * Represents a customer who can make bookings.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for the customer for a specific flight.
     * @param flight The flight for booking.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking was created successfully; false otherwise.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false; // If any reservation fails, booking fails
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation by its ID.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current date and time.
     * @return true if the reservation was confirmed successfully; false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getFlight().getDepartureTime().after(now)) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation by its ID.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current date and time.
     * @return true if the reservation was canceled successfully; false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getFlight().getDepartureTime().after(now)) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a passenger with a name.
 */
class Passenger {
    private String name;

    public String getName() {
        return name;
    }

    public Passenger(String name) {
        this.name = name;
    }
}

/**
 * Represents a booking made by a customer for a flight.
 */
class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a flight and a passenger.
     * @param flight The flight for the reservation.
     * @param passengerName The name of the passenger.
     * @param now The current date and time.
     * @return true if the reservation was created successfully; false otherwise.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
            for (Reservation res : reservations) {
                if (res.getPassenger().getName().equals(passengerName)) {
                    return false; // Duplicate passenger
                }
            }
            String reservationId = generateUniqueId(); // Unique ID generation logic
            Passenger passenger = new Passenger(passengerName);
            Reservation reservation = new Reservation(reservationId, ReservationStatus.PENDING, passenger, flight);
            reservations.add(reservation);
            flight.getReservations().add(reservation); // Maintain bidirectional reference
            return true;
        }
        return false;
    }

    private String generateUniqueId() {
        return "RES" + System.currentTimeMillis(); // Simple unique ID generation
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
 * Represents a reservation for a passenger on a flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, ReservationStatus status, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
    }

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