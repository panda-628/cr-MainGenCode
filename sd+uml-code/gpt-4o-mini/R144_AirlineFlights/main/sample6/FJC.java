import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airline that manages flights.
 */
class Airline {
    private List<Flight> flights;

    public Airline() {
        flights = new ArrayList<>();
    }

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
     * Publishes a flight for booking after validating its details.
     * @param f The flight to be published.
     * @param now The current date and time.
     * @return true if the flight was published successfully; false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || 
            f.getArrivalTime().before(f.getDepartureTime()) || 
            f.getDepartureAirport().equals(f.getArrialAirport())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight that has not yet departed.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
     * @return true if the flight was closed successfully; false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId) && f.isOpenForBooking() && 
                f.getDepartureTime().after(now)) {
                f.setOpenForBooking(false);
                f.cancelAllReservations();
                return true;
            }
        }
        return false;
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Example implementation that returns all matching flights
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureAirport().getId().equals(origin) && 
                f.getArrialAirport().getId().equals(dest) && 
                f.getDepartureTime().after(date)) {
                result.add(f);
            }
        }
        return result;
    }
}

/**
 * Represents a flight with various attributes.
 */
class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrialAirport, Date departureTime, Date arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrialAirport = arrialAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.openForBooking = false;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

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
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stop The stopover to add.
     * @param now The current date and time.
     * @return true if the stopover was added successfully; false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getArrivalTime().after(departureTime) && 
            stop.getDepartureTime().before(arrivalTime) && 
            stop.getAirport() != null) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current date and time.
     * @return true if the stopover was removed successfully; false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Cancels all reservations for this flight.
     */
    public void cancelAllReservations() {
        for (Reservation res : reservations) {
            res.setStatus(ReservationStatus.CANCELED);
        }
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     * @return A list of confirmed reservation IDs or null if none exist.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(res);
            }
        }
        return confirmed.isEmpty() ? null : confirmed;
    }
}

/**
 * Represents a stopover within a flight.
 */
class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Stopover(Date departureTime, Date arrivalTime, Airport airport) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.airport = airport;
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

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

/**
 * Represents an airport that serves multiple cities.
 */
class Airport {
    private String id;
    private List<City> servesForCities;

    public Airport(String id) {
        this.id = id;
        servesForCities = new ArrayList<>();
    }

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

/**
 * Represents a customer who makes bookings.
 */
class Customer {
    private List<Booking> bookings;

    public Customer() {
        bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a booking for a flight with a list of passenger names.
     * @param f The flight to book.
     * @param now The current date and time.
     * @param listOfPassengerNames The names of passengers.
     * @return true if the booking was successful; false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || now.after(f.getDepartureTime())) {
            return false;
        }

        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            booking.createReservation(f, name, now);
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current date and time.
     * @return true if the reservation was confirmed successfully; false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationID) && res.getFlight().getDepartureTime().after(now)) {
                    res.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancels a reservation by its ID.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current date and time.
     * @return true if the reservation was canceled successfully; false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationID) && res.getFlight().getDepartureTime().after(now)) {
                    res.setStatus(ReservationStatus.CANCELED);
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

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a booking that contains reservations.
 */
class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a flight with a passenger's name.
     * @param f The flight for the reservation.
     * @param passenger The name of the passenger.
     * @param now The current date and time.
     * @return true if the reservation was created successfully; false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (reservations.size() < 1) {
            for (Reservation res : reservations) {
                if (res.getPassenger().getName().equals(passenger)) {
                    return false; // Duplicate passenger
                }
            }

            Reservation newRes = new Reservation(UUID.randomUUID().toString(), new Passenger(passenger), f);
            newRes.setStatus(ReservationStatus.PENDING);
            reservations.add(newRes);
            f.getReservations().add(newRes); // Maintain relationship
            return true;
        }
        return false;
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
 * Represents a reservation with a passenger and associated flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.status = ReservationStatus.PENDING;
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