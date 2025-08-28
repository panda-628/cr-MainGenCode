import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 class Airline {
    private List<Flight> flights = new ArrayList<>();

    /**
     * Get the list of flights.
     * @return List of flights.
     */
    public List<Flight> getFlights() {
        return flights;
    }

    /**
     * Add a flight.
     * @param f Flight to be added.
     */
    public void addFlight(Flight f) {
        flights.add(f);
    }

    /**
     * Remove a flight.
     * @param f Flight to be removed.
     */
    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f Flight to be published.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().equals(f.getArrialAirport())) {
            return false;
        }
        if (!f.isOpenForBooking()) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId ID of the flight to be closed.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight f = findFlightById(flightId);
        if (f == null || !f.isOpenForBooking() || f.getDepartureTime().before(now)) {
            return false;
        }
        f.setOpenForBooking(false);
        for (Reservation r : f.getReservations()) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                r.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    /**
     * Search for flights based on origin, destination, and departure date.
     * @param origin Origin airport ID.
     * @param dest Destination airport ID.
     * @param date Departure date.
     * @return List of matching flights.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> results = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureTime().equals(date) && f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest)) {
                results.add(f);
            }
        }
        return results;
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
     * Get the flight id.
     * @return Flight id.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the flight id.
     * @param id Flight id to be set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the departure time.
     * @return Departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time.
     * @param t Departure time to be set.
     */
    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    /**
     * Get the arrival time.
     * @return Arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time.
     * @param t Arrival time to be set.
     */
    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
    }

    /**
     * Get the departure airport.
     * @return Departure airport.
     */
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    /**
     * Set the departure airport.
     * @param D Departure airport to be set.
     */
    public void setDepartureAirport(Airport D) {
        this.departureAirport = D;
    }

    /**
     * Get the arrival airport.
     * @return Arrival airport.
     */
    public Airport getArrialAirport() {
        return arrialAirport;
    }

    /**
     * Set the arrival airport.
     * @param A Arrival airport to be set.
     */
    public void setArrialAirport(Airport A) {
        this.arrialAirport = A;
    }

    /**
     * Get the stopovers.
     * @return List of stopovers.
     */
    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Get the reservations.
     * @return List of reservations.
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Add a stopover to the flight.
     * @param stop Stopover to be added.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(stop.getArrivalTime()) || stop.getDepartureTime().before(now) || stop.getArrivalTime().after(getArrivalTime())) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop Stopover to be removed.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (!stopovers.contains(stop) || stop.getDepartureTime().before(now)) {
            return false;
        }
        stopovers.remove(stop);
        return true;
    }

    /**
     * Get confirmed reservations for the flight.
     * @return List of confirmed reservations.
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
     * Check if the flight is open for booking.
     * @return true if open for booking, false otherwise.
     */
    public boolean isOpenForBooking() {
        return openForBooking;
    }

    /**
     * Set the open for booking status.
     * @param openForBooking Status to be set.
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
     * @return Departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time.
     * @param d Departure time to be set.
     */
    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    /**
     * Get the arrival time.
     * @return Arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time.
     * @param d Arrival time to be set.
     */
    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    /**
     * Get the airport.
     * @return Airport.
     */
    public Airport getAirport() {
        return airport;
    }

    /**
     * Set the airport.
     * @param a Airport to be set.
     */
    public void setAirport(Airport a) {
        this.airport = a;
    }
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    /**
     * Get the airport id.
     * @return Airport id.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the airport id.
     * @param id Airport id to be set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the list of cities served by this airport.
     * @return List of cities.
     */
    public List<City> getCities() {
        return servesForCities;
    }

    /**
     * Add a city to this airport.
     * @param c City to be added.
     */
    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    // No additional properties or methods needed for now.
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Get the list of bookings.
     * @return List of bookings.
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for the customer.
     * @param f Flight for the booking.
     * @param now Current time.
     * @param listOfPassengerNames List of passenger names.
     * @return true if successful, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (f.isOpenForBooking() && !f.getDepartureTime().before(now)) {
            Booking booking = new Booking();
            for (String name : listOfPassengerNames) {
                if (!booking.createReservation(f, name, now)) {
                    return false;
                }
            }
            bookings.add(booking);
            return true;
        }
        return false;
    }

    /**
     * Confirm a reservation.
     * @param reservationID ID of the reservation to be confirmed.
     * @param now Current time.
     * @return true if successful, false otherwise.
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
     * @param reservationID ID of the reservation to be canceled.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() == ReservationStatus.PENDING) {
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
     * Get the passenger name.
     * @return Passenger name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the passenger name.
     * @param name Passenger name to be set.
     */
    public void setName(String name) {
        this.name = name;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Get the list of reservations.
     * @return List of reservations.
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a passenger on a flight.
     * @param f Flight for the reservation.
     * @param passenger Name of the passenger.
     * @param now Current time.
     * @return true if successful, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        Reservation r = new Reservation();
        r.setId(UUID.randomUUID().toString());
        r.setStatus(ReservationStatus.PENDING);
        r.setPassenger(new Passenger());
        r.getPassenger().setName(passenger);
        r.setFlight(f);
        reservations.add(r);
        return true;
    }
}

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    /**
     * Get the reservation id.
     * @return Reservation id.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the reservation id.
     * @param id Reservation id to be set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the reservation status.
     * @return Reservation status.
     */
    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Set the reservation status.
     * @param s Reservation status to be set.
     */
    public void setStatus(ReservationStatus s) {
        this.status = s;
    }

    /**
     * Get the passenger.
     * @return Passenger.
     */
    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Set the passenger.
     * @param passenger Passenger to be set.
     */
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    /**
     * Get the flight.
     * @return Flight.
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Set the flight.
     * @param flight Flight to be set.
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}