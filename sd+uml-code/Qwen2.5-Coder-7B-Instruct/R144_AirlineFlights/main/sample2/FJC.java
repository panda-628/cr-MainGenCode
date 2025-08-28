import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

class ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    /**
     * Get all flights.
     * @return List of flights.
     */
    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    /**
     * Add a flight.
     * @param f The flight to add.
     */
    public void addFlight(Flight f) {
        flights.add(f);
    }

    /**
     * Remove a flight.
     * @param f The flight to remove.
     */
    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to publish.
     * @param now The current date and time.
     * @return True if the flight was published successfully, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking()) {
            return false;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (dateFormat.format(f.getDepartureTime()).compareTo(dateFormat.format(now)) <= 0 ||
            dateFormat.format(f.getArrivalTime()).compareTo(dateFormat.format(now)) <= 0) {
            return false;
        }
        if (f.getDepartureAirport().getId().equals(f.getArrialAirport().getId())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
     * @return True if the flight was closed successfully, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight f = findFlightById(flightId);
        if (f == null || !f.isOpenForBooking()) {
            return false;
        }
        if (f.getDepartureTime().compareTo(now) <= 0) {
            return false;
        }
        f.setOpenForBooking(false);
        for (Reservation res : f.getReservations()) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID.
     * @param dest The destination airport ID.
     * @param date The date of the flight.
     * @return List of flights that match the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureAirport().getId().equals(origin) &&
                f.getArrialAirport().getId().equals(dest) &&
                f.getDepartureTime().compareTo(date) >= 0) {
                result.add(f);
            }
        }
        result.sort(Comparator.comparing(Flight::getDepartureTime));
        return result;
    }

    private Flight findFlightById(String flightId) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId)) {
                return f;
            }
        }
        return null;
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Get the flight ID.
     * @return The flight ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the flight ID.
     * @param id The flight ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the departure time.
     * @return The departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time.
     * @param t The departure time.
     */
    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    /**
     * Get the arrival time.
     * @return The arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time.
     * @param t The arrival time.
     */
    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
    }

    /**
     * Get the departure airport.
     * @return The departure airport.
     */
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    /**
     * Set the departure airport.
     * @param d The departure airport.
     */
    public void setDepartureAirport(Airport d) {
        this.departureAirport = d;
    }

    /**
     * Get the arrival airport.
     * @return The arrival airport.
     */
    public Airport getArrialAirport() {
        return arrialAirport;
    }

    /**
     * Set the arrival airport.
     * @param a The arrival airport.
     */
    public void setArrialAirport(Airport a) {
        this.arrialAirport = a;
    }

    /**
     * Get the stopovers.
     * @return The stopovers.
     */
    public List<Stopover> getStopovers() {
        return new ArrayList<>(stopovers);
    }

    /**
     * Get the reservations.
     * @return The reservations.
     */
    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Add a stopover.
     * @param stop The stopover to add.
     * @param now The current date and time.
     * @return True if the stopover was added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().compareTo(now) >= 0 &&
            stop.getArrivalTime().compareTo(stop.getDepartureTime()) > 0 &&
            stop.getArrivalTime().compareTo(this.getDepartureTime()) <= 0 &&
            stop.getArrivalTime().compareTo(this.getArrivalTime()) >= 0) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Remove a stopover.
     * @param stop The stopover to remove.
     * @param now The current date and time.
     * @return True if the stopover was removed successfully, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.remove(stop)) {
            return true;
        }
        return false;
    }

    /**
     * Get confirmed reservations.
     * @return The confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> result = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                result.add(res);
            }
        }
        return result;
    }

    /**
     * Check if the flight is open for booking.
     * @return True if the flight is open for booking, false otherwise.
     */
    public boolean isOpenForBooking() {
        return openForBooking;
    }

    /**
     * Set the flight open status.
     * @param openForBooking The open status.
     */
    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    /**
     * Get the departure time.
     * @return The departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time.
     * @param d The departure time.
     */
    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    /**
     * Get the arrival time.
     * @return The arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time.
     * @param d The arrival time.
     */
    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    /**
     * Get the airport.
     * @return The airport.
     */
    public Airport getAirport() {
        return airport;
    }

    /**
     * Set the airport.
     * @param a The airport.
     */
    public void setAirport(Airport a) {
        this.airport = a;
    }
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    /**
     * Get the airport ID.
     * @return The airport ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the airport ID.
     * @param id The airport ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the cities served by this airport.
     * @return The cities.
     */
    public List<City> getCities() {
        return new ArrayList<>(servesForCities);
    }

    /**
     * Add a city served by this airport.
     * @param c The city to add.
     */
    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    // City class implementation
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Get the bookings of this customer.
     * @return The bookings.
     */
    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    /**
     * Add a booking for this customer.
     * @param f The flight for the booking.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return True if the booking was added successfully, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (f.getDepartureTime().compareTo(now) <= 0) {
            return false;
        }
        if (new HashSet<>(listOfPassengerNames).size() != listOfPassengerNames.size()) {
            return false;
        }
        Booking booking = new Booking();
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(f, name, now)) {
                return false;
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The reservation ID.
     * @param now The current date and time.
     * @return True if the reservation was confirmed successfully, false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() == ReservationStatus.PENDING) {
                    r.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The reservation ID.
     * @param now The current date and time.
     * @return True if the reservation was canceled successfully, false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() != ReservationStatus.CANCELED) {
                    r.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
    }
}

class Passenger {
    private String name;

    /**
     * Get the name of the passenger.
     * @return The name.
     */
    public String getName() {
        return name;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Get the reservations in this booking.
     * @return The reservations.
     */
    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Create a reservation in this booking.
     * @param f The flight for the reservation.
     * @param passenger The passenger name.
     * @param now The current date and time.
     * @return True if the reservation was created successfully, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        Reservation res = new Reservation();
        res.setId(UUID.randomUUID().toString());
        res.setStatus(ReservationStatus.PENDING);
        res.setPassenger(new Passenger(passenger));
        res.setFlight(f);
        reservations.add(res);
        return true;
    }
}

class Reservation {
    private String id;
    private ReservationStatus status = ReservationStatus.PENDING;
    private Passenger passenger;
    private Flight flight;

    /**
     * Get the reservation ID.
     * @return The reservation ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the reservation ID.
     * @param id The reservation ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the reservation status.
     * @return The reservation status.
     */
    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Set the reservation status.
     * @param s The reservation status.
     */
    public void setStatus(ReservationStatus s) {
        this.status = s;
    }

    /**
     * Get the passenger.
     * @return The passenger.
     */
    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Set the passenger.
     * @param p The passenger.
     */
    public void setPassenger(Passenger p) {
        this.passenger = p;
    }

    /**
     * Get the flight.
     * @return The flight.
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Set the flight.
     * @param f The flight.
     */
    public void setFlight(Flight f) {
        this.flight = f;
    }
}