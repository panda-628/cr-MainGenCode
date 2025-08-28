import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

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
     * Publish a flight for booking.
     * @param f the flight to publish
     * @param now the current date and time
     * @return true if the flight was successfully published, otherwise false
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().equals(f.getArrivalAirport())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId the ID of the flight to close
     * @param now the current date and time
     * @return true if the flight was successfully closed, otherwise false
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
     * @param origin the departure city
     * @param dest the arrival city
     * @param date the date of travel
     * @return a list of available flights that match the criteria
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> availableFlights = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.getDepartureAirport().getId().equals(origin) && flight.getArrialAirport().getId().equals(dest) && flight.isOpenForBooking()) {
                availableFlights.add(flight);
            }
        }
        return availableFlights;
    }
}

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
     * Add a stopover to the flight.
     * @param stop the stopover to add
     * @param now the current date and time
     * @return true if the stopover was successfully added, otherwise false
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(departureTime) && stop.getArrivalTime().before(arrivalTime) &&
            !stop.getAirport().equals(departureAirport) && !stop.getAirport().equals(arrialAirport)) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop the stopover to remove
     * @param now the current date and time
     * @return true if the stopover was successfully removed, otherwise false
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Cancel all reservations associated with this flight.
     */
    public void cancelAllReservations() {
        for (Reservation reservation : reservations) {
            reservation.setStatus(ReservationStatus.CANCELED);
        }
    }

    /**
     * Retrieve all confirmed reservations for this flight.
     * @return a list of confirmed reservation IDs, or null if none exist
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

class City {
    private String name;

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Customer {
    private List<Booking> bookings;

    public Customer() {
        bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for a flight.
     * @param f the flight to book
     * @param now the current date and time
     * @param listOfPassengerNames the names of passengers
     * @return true if the booking was successfully created, otherwise false
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        if (booking.createReservation(f, listOfPassengerNames, now)) {
            bookings.add(booking);
            return true;
        }
        return false;
    }

    /**
     * Confirm a reservation.
     * @param reservationID the ID of the reservation to confirm
     * @param now the current date and time
     * @return true if the reservation was successfully confirmed, otherwise false
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            if (booking.confirmReservation(reservationID, now)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID the ID of the reservation to cancel
     * @param now the current date and time
     * @return true if the reservation was successfully canceled, otherwise false
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            if (booking.cancelReservation(reservationID, now)) {
                return true;
            }
        }
        return false;
    }
}

class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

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
     * Create a reservation for a passenger.
     * @param f the flight for the reservation
     * @param passengerName the name of the passenger
     * @param now the current date and time
     * @return true if the reservation was successfully created, otherwise false
     */
    public boolean createReservation(Flight f, List<String> passengerNames, Date now) {
        for (String name : passengerNames) {
            if (reservations.stream().anyMatch(r -> r.getPassenger().getName().equals(name))) {
                return false; // Duplicate passenger
            }
        }
        for (String name : passengerNames) {
            Passenger passenger = new Passenger(name);
            Reservation reservation = new Reservation(this, passenger, f);
            reservations.add(reservation);
        }
        return true;
    }

    /**
     * Confirm a reservation by ID.
     * @param reservationID the ID of the reservation
     * @param now the current date and time
     * @return true if the reservation was successfully confirmed, otherwise false
     */
    public boolean confirmReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking()) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel a reservation by ID.
     * @param reservationID the ID of the reservation
     * @param now the current date and time
     * @return true if the reservation was successfully canceled, otherwise false
     */
    public boolean cancelReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking()) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(Booking booking, Passenger passenger, Flight flight) {
        this.id = generateReservationId();
        this.status = ReservationStatus.PENDING;
        this.passenger = passenger;
        this.flight = flight;
    }

    private String generateReservationId() {
        // Generate a unique ID for the reservation
        return "RES-" + System.currentTimeMillis();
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