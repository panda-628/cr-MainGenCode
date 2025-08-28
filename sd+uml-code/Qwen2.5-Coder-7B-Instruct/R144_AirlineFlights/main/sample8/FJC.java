import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    /**
     * Returns a list of all flights.
     * @return List of flights
     */
    public List<Flight> getFlights() {
        return flights;
    }

    /**
     * Adds a flight to the list.
     * @param f Flight to add
     */
    public void addFlight(Flight f) {
        flights.add(f);
    }

    /**
     * Removes a flight from the list.
     * @param f Flight to remove
     */
    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publishes a flight for booking.
     * @param f Flight to publish
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.isOpenForBooking() && f.getDepartureTime().after(now) && f.getArrivalTime().after(f.getDepartureTime()) && !f.getDepartureAirport().getId().equals(f.getArrialAirport().getId())) {
            f.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Closes a flight.
     * @param flightId Flight ID to close
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId) && f.isOpenForBooking() && f.getDepartureTime().after(now)) {
                f.setOpenForBooking(false);
                for (Reservation r : f.getReservations()) {
                    r.setStatus(ReservationStatus.CANCELED);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Searches for flights based on origin, destination, and date.
     * @param origin Origin airport ID
     * @param dest Destination airport ID
     * @param date Date of flight
     * @return List of flights
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().equals(date)) {
                result.add(f);
            }
        }
        return result;
    }
}

class Flight {
    private String id;
    private boolean openForBooking = true;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Returns the flight ID.
     * @return Flight ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the flight ID.
     * @param id Flight ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the departure time.
     * @return Departure time
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param t Departure time
     */
    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    /**
     * Returns the arrival time.
     * @return Arrival time
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param t Arrival time
     */
    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
    }

    /**
     * Returns the departure airport.
     * @return Departure airport
     */
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    /**
     * Sets the departure airport.
     * @param D Departure airport
     */
    public void setDepartureAirport(Airport D) {
        this.departureAirport = D;
    }

    /**
     * Returns the arrival airport.
     * @return Arrival airport
     */
    public Airport getArrialAirport() {
        return arrialAirport;
    }

    /**
     * Sets the arrival airport.
     * @param A Arrival airport
     */
    public void setArrialAirport(Airport A) {
        this.arrialAirport = A;
    }

    /**
     * Returns the list of stopovers.
     * @return List of stopovers
     */
    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Returns the list of reservations.
     * @return List of reservations
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a stopover to the flight.
     * @param stop Stopover to add
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && stop.getArrivalTime().after(stop.getDepartureTime())) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop Stopover to remove
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && stop.getArrivalTime().after(stop.getDepartureTime())) {
            stopovers.remove(stop);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of confirmed reservations.
     * @return List of confirmed reservations
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(r);
            }
        }
        return confirmed;
    }

    /**
     * Returns whether the flight is open for booking.
     * @return True if open for booking, false otherwise
     */
    public boolean isOpenForBooking() {
        return openForBooking;
    }

    /**
     * Sets whether the flight is open for booking.
     * @param openForBooking Open for booking status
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
     * Returns the departure time.
     * @return Departure time
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param d Departure time
     */
    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    /**
     * Returns the arrival time.
     * @return Arrival time
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param d Arrival time
     */
    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    /**
     * Returns the airport.
     * @return Airport
     */
    public Airport getAirport() {
        return airport;
    }

    /**
     * Sets the airport.
     * @param a Airport
     */
    public void setAirport(Airport a) {
        this.airport = a;
    }
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    /**
     * Returns the airport ID.
     * @return Airport ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the airport ID.
     * @param id Airport ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the list of cities served by the airport.
     * @return List of cities
     */
    public List<City> getCities() {
        return servesForCities;
    }

    /**
     * Adds a city to the list of cities served by the airport.
     * @param c City to add
     */
    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    // Implementation not provided
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Returns the list of bookings.
     * @return List of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a booking for a customer.
     * @param f Flight to book
     * @param now Current date and time
     * @param listOfPassengerNames List of passenger names
     * @return True if successful, false otherwise
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (f.isOpenForBooking() && now.before(f.getDepartureTime())) {
            Booking booking = new Booking();
            for (String name : listOfPassengerNames) {
                if (!booking.getReservations().stream().anyMatch(r -> r.getPassenger().getName().equals(name))) {
                    if (booking.createReservation(f, name, now)) {
                        bookings.add(booking);
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Confirms a reservation.
     * @param reservationID Reservation ID to confirm
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() == ReservationStatus.PENDING && r.getFlight().getDepartureTime().after(now)) {
                    r.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancels a reservation.
     * @param reservationID Reservation ID to cancel
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() != ReservationStatus.CANCELED && r.getFlight().getDepartureTime().after(now)) {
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
     * Returns the passenger's name.
     * @return Passenger's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the passenger's name.
     * @param name Passenger's name
     */
    public void setName(String name) {
        this.name = name;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Returns the list of reservations.
     * @return List of reservations
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a passenger on a flight.
     * @param f Flight to book
     * @param passenger Passenger's name
     * @param now Current date and time
     * @return True if successful, false otherwise
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        Passenger p = new Passenger();
        p.setName(passenger);
        Reservation r = new Reservation();
        r.setId(UUID.randomUUID().toString());
        r.setStatus(ReservationStatus.PENDING);
        r.setPassenger(p);
        r.setFlight(f);
        reservations.add(r);
        return true;
    }
}

class Reservation {
    private String id;
    private ReservationStatus status = ReservationStatus.PENDING;
    private Passenger passenger;
    private Flight flight;

    /**
     * Returns the reservation ID.
     * @return Reservation ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the reservation ID.
     * @param id Reservation ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the reservation status.
     * @return Reservation status
     */
    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Sets the reservation status.
     * @param s Reservation status
     */
    public void setStatus(ReservationStatus s) {
        this.status = s;
    }

    /**
     * Returns the passenger.
     * @return Passenger
     */
    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Sets the passenger.
     * @param p Passenger
     */
    public void setPassenger(Passenger p) {
        this.passenger = p;
    }

    /**
     * Returns the flight.
     * @return Flight
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Sets the flight.
     * @param f Flight
     */
    public void setFlight(Flight f) {
        this.flight = f;
    }
}