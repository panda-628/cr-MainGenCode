import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publish a flight for booking.
     * @param flight The flight to publish.
     * @param now The current time.
     * @return true if the flight is successfully published, otherwise false.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking() || !flight.hasValidTimes(now) || !flight.hasValidRoute()) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current time.
     * @return true if the flight is successfully closed, otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        Optional<Flight> flightOptional = flights.stream().filter(f -> f.getId().equals(flightId)).findFirst();
        if (flightOptional.isPresent()) {
            Flight flight = flightOptional.get();
            if (flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.getReservations().forEach(reservation -> reservation.setStatus(ReservationStatus.CANCELED));
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID.
     * @param dest The destination airport ID.
     * @param date The date to search for.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
                .filter(f -> f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().after(date))
                .toList();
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

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrialAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrialAirport = arrialAirport;
        this.openForBooking = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current time.
     * @return true if the stopover is successfully added, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (getDepartureTime().before(now) || getArrivalTime().before(now) || !hasValidTimes(stop)) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current time.
     * @return true if the stopover is successfully removed, otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (getDepartureTime().before(now) || getArrivalTime().before(now) || !hasValidTimes(stop)) {
            return false;
        }
        stopovers.remove(stop);
        return true;
    }

    /**
     * Get confirmed reservations for the flight.
     * @return A list of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        return reservations.stream().filter(reservation -> reservation.getStatus() == ReservationStatus.CONFIRMED).toList();
    }

    private boolean hasValidTimes(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime);
    }

    private boolean hasValidRoute() {
        return !departureAirport.equals(arrialAirport);
    }

    private boolean hasValidTimes(Stopover stop) {
        return getDepartureTime().before(stop.getDepartureTime()) && stop.getArrivalTime().before(getArrivalTime());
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
    private List<City> servesForCities = new ArrayList<>();

    public Airport(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<City> getCities() {
        return servesForCities;
    }

    public void addCity(City city) {
        servesForCities.add(city);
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
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for a flight.
     * @param flight The flight to book.
     * @param now The current time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is successfully added, otherwise false.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        if (!flight.isOpenForBooking() || flight.getDepartureTime().before(now) || hasDuplicatePassengers(flight, listOfPassengerNames)) {
            return false;
        }
        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false;
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current time.
     * @return true if the reservation is successfully confirmed, otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = getReservationById(reservationID);
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (reservation.getFlight().getDepartureTime().after(now) && reservation.getFlight().isOpenForBooking()) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current time.
     * @return true if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = getReservationById(reservationID);
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (reservation.getFlight().getDepartureTime().after(now) && reservation.getFlight().isOpenForBooking()) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }

    private Optional<Reservation> getReservationById(String reservationID) {
        for (Booking booking : bookings) {
            Optional<Reservation> reservationOptional = booking.getReservations().stream().filter(reservation -> reservation.getId().equals(reservationID)).findFirst();
            if (reservationOptional.isPresent()) {
                return reservationOptional;
            }
        }
        return Optional.empty();
    }

    private boolean hasDuplicatePassengers(Flight flight, List<String> passengerNames) {
        Set<String> uniqueNames = new HashSet<>(passengerNames);
        return uniqueNames.size() != passengerNames.size() || flight.getReservations().stream().anyMatch(reservation -> uniqueNames.contains(reservation.getPassenger().getName()));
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
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a passenger.
     * @param flight The flight to create the reservation for.
     * @param passengerName The name of the passenger.
     * @param now The current time.
     * @return true if the reservation is successfully created, otherwise false.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (!flight.isOpenForBooking() || flight.getDepartureTime().before(now)) {
            return false;
        }
        Passenger passenger = new Passenger(passengerName);
        Reservation reservation = new Reservation(generateUniqueID(), ReservationStatus.PENDING, passenger, flight);
        reservations.add(reservation);
        flight.getReservations().add(reservation);
        return true;
    }

    private String generateUniqueID() {
        return UUID.randomUUID().toString();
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

    public Reservation(String id, ReservationStatus status, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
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