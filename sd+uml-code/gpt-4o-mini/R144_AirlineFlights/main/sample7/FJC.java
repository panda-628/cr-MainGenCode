import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
     * Publishes a flight for booking after validating its details.
     * @param f The flight to be published.
     * @param now The current time for validation.
     * @return true if the flight is published successfully, otherwise false.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.isOpenForBooking() && f.getDepartureTime().after(now) &&
            f.getArrivalTime().after(f.getDepartureTime()) &&
            !f.getDepartureAirport().equals(f.getArrialAirport())) {
            f.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Closes an open flight and cancels all confirmed reservations.
     * @param flightId The ID of the flight to be closed.
     * @param now The current time for validation.
     * @return true if the flight is closed successfully, otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllConfirmedReservations();
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a flight with various properties and methods for managing reservations.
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

    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport D) {
        this.departureAirport = D;
    }

    public Airport getArrialAirport() {
        return arrialAirport;
    }

    public void setArrialAirport(Airport A) {
        this.arrialAirport = A;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stop The stopover to be added.
     * @param now The current time for validation.
     * @return true if the stopover is added successfully, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && 
            stop.getDepartureTime().before(arrivalTime) && 
            stop.getAirport() != null) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop The stopover to be removed.
     * @param now The current time for validation.
     * @return true if the stopover is removed successfully, otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.contains(stop)) {
            stopovers.remove(stop);
            return true;
        }
        return false;
    }

    /**
     * Cancels all confirmed reservations for this flight.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
    }

    /**
     * Retrieves confirmed reservations for the flight if it's open for bookings.
     * @return A list of confirmed reservation IDs if available, otherwise null.
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(res.getId());
            }
        }
        return confirmedIds;
    }
}

/**
 * Represents a stopover with its airport and timings.
 */
class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport a) {
        this.airport = a;
    }
}

/**
 * Represents an airport that serves multiple cities.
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

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

/**
 * Represents a customer who can book flights.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a booking for the customer.
     * @param f The flight for booking.
     * @param now The current time for validation.
     * @param listOfPassengerNames The list of passengers for the booking.
     * @return true if booking is created successfully, otherwise false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking()) {
            return false;
        }
        
        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(f, name, now)) {
                return false; // Duplicate passenger or other validation failed
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current time for validation.
     * @return true if the reservation is confirmed successfully, otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationID) && res.getStatus() == ReservationStatus.PENDING) {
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
     * @param now The current time for validation.
     * @return true if the reservation is canceled successfully, otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationID) && res.getStatus() == ReservationStatus.PENDING) {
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
 * Represents a booking made by a customer.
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
     * Creates a reservation for a passenger on the flight.
     * @param f The flight for the reservation.
     * @param passenger The passenger's name.
     * @param now The current time for validation.
     * @return true if the reservation is created successfully, otherwise false.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (reservations.stream().anyMatch(r -> r.getPassenger().getName().equals(passenger))) {
            return false; // Duplicate passenger
        }

        Reservation res = new Reservation(passenger, f);
        reservations.add(res);
        return true;
    }
}

/**
 * Enum representing the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/**
 * Represents a reservation for a flight and a passenger.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String passengerName, Flight flight) {
        this.id = generateUniqueId();
        this.status = ReservationStatus.PENDING;
        this.passenger = new Passenger(passengerName);
        this.flight = flight;
        flight.getReservations().add(this); // Add back-reference
    }

    private String generateUniqueId() {
        return String.valueOf(System.currentTimeMillis()); // Simple unique ID generation for illustration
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