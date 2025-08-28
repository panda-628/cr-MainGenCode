import java.util.*;
import java.util.Date;

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to be published.
     * @param now The current date and time.
     * @return true if the flight is published successfully, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().equals(f.getArrialAirport())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current date and time.
     * @return true if the flight is closed successfully, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight f = findFlightById(flightId);
        if (f == null || !f.isOpenForBooking() || f.getDepartureTime().before(now)) {
            return false;
        }
        f.setOpenForBooking(false);
        f.getReservations().forEach(r -> r.setStatus(ReservationStatus.CANCELED));
        return true;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID.
     * @param dest The destination airport ID.
     * @param date The date of the flight.
     * @return A list of flights that match the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> matchingFlights = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().equals(date)) {
                matchingFlights.add(f);
            }
        }
        return matchingFlights;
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

    // Getters and Setters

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
        return Collections.unmodifiableList(stopovers);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to be added.
     * @param now The current date and time.
     * @return true if the stopover is added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().before(now) || stop.getArrivalTime().before(stop.getDepartureTime()) || stop.getArrivalTime().after(getArrivalTime())) {
            return false;
        }
        stopovers.add(stop);
        stop.setFlight(this);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to be removed.
     * @param now The current date and time.
     * @return true if the stopover is removed successfully, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.remove(stop)) {
            stop.setFlight(null);
            return true;
        }
        return false;
    }

    /**
     * Get confirmed reservations for the flight.
     * @return A list of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmedReservations = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedReservations.add(r);
            }
        }
        return confirmedReservations;
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    // Getters and Setters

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

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    private Flight flight;
}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    // Getters and Setters

    public String getId() {
        return id;
    }

    public List<City> getCities() {
        return Collections.unmodifiableList(servesForCities);
    }

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    // No methods needed as it's just a container for data.
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    // Getters and Setters

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    /**
     * Add a booking for a specific flight.
     * @param f The flight to be booked.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is added successfully, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now)) {
            return false;
        }
        for (String name : listOfPassengerNames) {
            if (!f.getReservations().stream().anyMatch(r -> r.getPassenger().getName().equals(name))) {
                Booking booking = new Booking(this);
                for (String passengerName : listOfPassengerNames) {
                    booking.createReservation(f, passengerName, now);
                }
                bookings.add(booking);
                return true;
            }
        }
        return false;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to be confirmed.
     * @param now The current date and time.
     * @return true if the reservation is confirmed successfully, false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        Reservation r = findReservationById(reservationID);
        if (r != null && r.getStatus() == ReservationStatus.PENDING && r.getFlight().getDepartureTime().after(now)) {
            r.setStatus(ReservationStatus.CONFIRMED);
            return true;
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to be canceled.
     * @param now The current date and time.
     * @return true if the reservation is canceled successfully, false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        Reservation r = findReservationById(reservationID);
        if (r != null && r.getFlight().getDepartureTime().after(now)) {
            r.setStatus(ReservationStatus.CANCELED);
            return true;
        }
        return false;
    }

    private Reservation findReservationById(String reservationID) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID)) {
                    return r;
                }
            }
        }
        return null;
    }
}

class Passenger {
    private String name;

    // Getters and Setters

    public String getName() {
        return name;
    }
}

class Booking {
    private String id = UUID.randomUUID().toString();
    private ReservationStatus status = ReservationStatus.PENDING;
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    // Getters and Setters

    public String getId() {
        return id;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    /**
     * Create a reservation for a specific passenger on a flight.
     * @param f The flight to be booked.
     * @param passenger The passenger name.
     * @param now The current date and time.
     * @return true if the reservation is created successfully, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (f.getDepartureTime().before(now)) {
            return false;
        }
        Passenger p = new Passenger();
        p.setName(passenger);
        Reservation r = new Reservation(p, f, this);
        reservations.add(r);
        return true;
    }
}

class Reservation {
    private String id = UUID.randomUUID().toString();
    private ReservationStatus status = ReservationStatus.PENDING;
    private Passenger passenger;
    private Flight flight;
    private Customer customer;

    // Getters and Setters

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

    public Customer getCustomer() {
        return customer;
    }
}