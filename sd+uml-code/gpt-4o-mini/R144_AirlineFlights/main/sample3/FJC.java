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
     * Publish a flight for booking by validating its details.
     * @param f the flight to be published
     * @param now the current time for validation
     * @return true if the flight is successfully published, false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) ||
            f.getArrivalTime().before(f.getDepartureTime()) ||
            f.getDepartureAirport() == f.getArrivalAirport()) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight and cancel all confirmed reservations.
     * @param flightId the ID of the flight to close
     * @param now the current time for validation
     * @return true if the flight is successfully closed, false otherwise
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

    // Search Flights method omitted for brevity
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
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Flight(String id) {
        this.id = id;
        this.openForBooking = false;
    }

    public String getId() {
        return id;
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
     * @param stop the stopover to add
     * @param now the current time for validation
     * @return true if the stopover is successfully added, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(this.departureTime) &&
            stop.getArrivalTime().before(this.arrivalTime) &&
            stop.getAirport() != this.departureAirport && 
            stop.getAirport() != this.arrivalAirport) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop the stopover to remove
     * @param now the current time for validation
     * @return true if the stopover is successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Cancel all confirmed reservations for the flight.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }

    /**
     * Retrieve all confirmed reservations for this flight.
     * @return a list of confirmed reservation IDs or null if none exist
     */
    public List<String> getConfirmedReservations() {
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

/**
 * Represents a stopover for a flight.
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
 * Represents an airport with its served cities.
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
 * Represents a customer who can make bookings.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for passengers on a flight.
     * @param f the flight for booking
     * @param now the current time for validation
     * @param listOfPassengerNames the list of passenger names
     * @return true if the booking is successful, false otherwise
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
     * Confirm a reservation by its ID.
     * @param reservationID the ID of the reservation to confirm
     * @param now the current time for validation
     * @return true if the reservation is confirmed, false otherwise
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    reservation.getStatus() != ReservationStatus.CANCELED) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation by its ID.
     * @param reservationID the ID of the reservation to cancel
     * @param now the current time for validation
     * @return true if the reservation is canceled, false otherwise
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    reservation.getStatus() == ReservationStatus.PENDING) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a booking containing multiple reservations for a customer.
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
     * Create a reservation for a flight and passenger.
     * @param f the flight for the reservation
     * @param passenger the name of the passenger
     * @param now the current time for validation
     * @return true if the reservation is created successfully, false otherwise
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        // Ensure no duplicate passengers in the booking
        for (Reservation reservation : reservations) {
            if (reservation.getPassenger().getName().equals(passenger)) {
                return false;
            }
        }
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), new Passenger(passenger), f);
        reservations.add(reservation);
        return true;
    }
}

/**
 * Represents a reservation made for a flight.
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

/**
 * Represents a passenger in the reservation system.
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
 * Enum representing the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/**
 * Represents a City served by an airport.
 */
class City {
    // City properties can be defined here
}