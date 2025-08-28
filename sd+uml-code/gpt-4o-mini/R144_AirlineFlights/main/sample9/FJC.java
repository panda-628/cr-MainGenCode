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
     * @return true if the flight is published successfully, otherwise false.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.isOpenForBooking() && f.isValidDepartureArrival(now)) {
            f.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Closes an open flight if it has not yet departed.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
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

    /**
     * Searches for flights based on origin, destination, and date.
     * @param origin The origin city.
     * @param dest The destination city.
     * @param date The date of travel.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Placeholder for search logic
        return new ArrayList<>();
    }
}

/**
 * Represents a flight which can be booked by customers.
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

    public Flight(String id) {
        this.id = id;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.openForBooking = false;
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
     * Validates the flight's departure and arrival times.
     * @param now The current date and time.
     * @return true if valid, otherwise false.
     */
    public boolean isValidDepartureArrival(Date now) {
        return departureTime != null && arrivalTime != null &&
                now.before(departureTime) && departureTime.before(arrivalTime) &&
                !departureAirport.equals(arrivalAirport);
    }

    /**
     * Adds a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current date and time.
     * @return true if the stopover is added successfully, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && 
            stop.getArrivalTime().after(stop.getDepartureTime()) &&
            stop.getAirport().servesForCities.contains(departureAirport.getCities())) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current date and time.
     * @return true if the stopover is removed successfully, otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Cancels all confirmed reservations for this flight.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     * @return list of confirmed reservations.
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
 * Represents an airport that serves various cities.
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
 * Represents a customer who can book flights.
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
     * Creates a booking for passengers on a specific flight.
     * @param f The flight to book.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if booking is successful, otherwise false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String passengerName : listOfPassengerNames) {
            if (!booking.createReservation(f, passengerName, now)) {
                return false; // Booking failed
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current date and time.
     * @return true if confirmation is successful, otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getStatus() == ReservationStatus.PENDING) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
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
     * @return true if cancellation is successful, otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getStatus() == ReservationStatus.PENDING) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a passenger of a flight.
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
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a passenger on a specific flight.
     * @param f The flight for reservation.
     * @param passengerName The name of the passenger.
     * @param now The current date and time.
     * @return true if reservation is created successfully, otherwise false.
     */
    public boolean createReservation(Flight f, String passengerName, Date now) {
        // Check for duplicate passengers
        for (Reservation res : reservations) {
            if (res.getPassenger().getName().equals(passengerName)) {
                return false; // Duplicate passenger
            }
        }

        // Create new reservation
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), new Passenger(passengerName), f);
        if (f.isOpenForBooking() && now.before(f.getDepartureTime())) {
            reservations.add(reservation);
            return true;
        }
        return false;
    }
}

/**
 * Represents the status of a reservation.
 */
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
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
        this.passenger = passenger;
        this.flight = flight;
        this.status = ReservationStatus.PENDING; // Default status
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