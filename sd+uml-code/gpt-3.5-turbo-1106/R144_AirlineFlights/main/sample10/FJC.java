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
        this.flights = new ArrayList<>();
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
     * Publishes a flight for booking.
     * 
     * @param f   The flight to be published.
     * @param now The current date and time for validation.
     * @return true if the flight is published successfully; otherwise false.
     */
    public boolean publishFlight(Flight f, Date now) {
        // Validate the flight's departure and arrival times
        if (f.isValidForPublication(now)) {
            f.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Closes an open flight.
     * 
     * @param flightId The ID of the flight to be closed.
     * @param now      The current date and time for validation.
     * @return true if the flight is closed successfully; otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                flight.setOpenForBooking(false);
                // Cancel all confirmed reservations
                for (Reservation reservation : flight.getReservations()) {
                    if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                        reservation.setStatus(ReservationStatus.CANCELED);
                    }
                }
                return true;
            }
        }
        return false;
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
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Date departureTime, Date arrivalTime,
                  Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.openForBooking = false;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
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

    public void setDepartureAirport(Airport d) {
        this.departureAirport = d;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport a) {
        this.arrivalAirport = a;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Validates if the flight can be published.
     * 
     * @param now The current date and time for validation.
     * @return true if valid for publication; otherwise false.
     */
    public boolean isValidForPublication(Date now) {
        return openForBooking == false &&
               departureTime.after(now) &&
               arrivalTime.after(departureTime) &&
               !departureAirport.equals(arrivalAirport);
    }

    /**
     * Adds a stopover to the flight.
     * 
     * @param stop The stopover to be added.
     * @param now  The current date and time for validation.
     * @return true if the stopover is added successfully; otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(departureTime) && 
            stop.getArrivalTime().before(arrivalTime) &&
            stop.getAirport() != null) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * 
     * @param stop The stopover to be removed.
     * @param now  The current date and time for validation.
     * @return true if the stopover is removed successfully; otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Retrieves confirmed reservations for the flight.
     * 
     * @return List of confirmed reservation IDs.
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
}

/**
 * Represents a stopover in a flight.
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
    private List<City> servesForCities;

    public Airport(String id) {
        this.id = id;
        this.servesForCities = new ArrayList<>();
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
 * Represents a booking made by a customer.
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
     * Creates a reservation for a passenger on a flight.
     * 
     * @param f          The flight for which the reservation is made.
     * @param passenger  The name of the passenger.
     * @param now        The current date and time for validation.
     * @return true if the reservation is created successfully; otherwise false.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (f.isOpenForBooking() && now.before(f.getDepartureTime())) {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), 
                                    new Passenger(passenger), f);
            reservations.add(reservation);
            f.getReservations().add(reservation);
            return true;
        }
        return false;
    }
}

/**
 * Represents a customer who can make bookings.
 */
class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a booking for the customer.
     * 
     * @param f                  The flight to book.
     * @param now                The current date and time for validation.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if booking is successful; otherwise false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(f, name, now)) {
                return false; // Booking fails if any reservation cannot be created
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation by ID.
     * 
     * @param reservationID The ID of the reservation to confirm.
     * @param now          The current date and time for validation.
     * @return true if the reservation is confirmed; otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    now.before(reservation.getFlight().getDepartureTime())) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancels a reservation by ID.
     * 
     * @param reservationID The ID of the reservation to cancel.
     * @param now          The current date and time for validation.
     * @return true if the reservation is canceled; otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    now.before(reservation.getFlight().getDepartureTime())) {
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

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED;
}

/**
 * Represents a reservation for a flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = ReservationStatus.PENDING;
        this.passenger = passenger;
        this.flight = flight;
    }

    public String getId() {
        return id;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus s) {
        this.status = s;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }
}