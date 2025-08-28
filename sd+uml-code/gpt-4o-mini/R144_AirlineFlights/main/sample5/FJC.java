import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airline that manages flights and bookings.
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
     * Publishes a flight for booking after validating its details.
     * @param f the flight to be published
     * @param now the current time
     * @return true if the flight is successfully published; false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.isPublished()) {
            return false;
        }
        if (!f.validateFlightDetails(now)) {
            return false;
        }
        f.setPublished(true);
        return true;
    }

    /**
     * Closes an open flight that has not yet departed.
     * @param flightId the ID of the flight to be closed
     * @param now the current time
     * @return true if the flight is successfully closed; false otherwise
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
     * Searches for flights from origin to destination on a specific date.
     * @param origin the origin city
     * @param dest the destination city
     * @param date the date of travel
     * @return a list of flights that match the search criteria
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> availableFlights = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.isOpenForBooking() && flight.getDepartureAirport().servesCity(origin) 
                && flight.getArrialAirport().servesCity(dest) && flight.getDepartureTime().equals(date)) {
                availableFlights.add(flight);
            }
        }
        return availableFlights;
    }
}

/**
 * Represents a flight with unique identifiers and associated details.
 */
class Flight {
    private String id;
    private boolean openForBooking;
    private boolean published;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrialAirport, Date departureTime, Date arrivalTime) {
        this.id = id;
        this.openForBooking = true;
        this.published = false;
        this.departureAirport = departureAirport;
        this.arrialAirport = arrialAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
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
     * Validates the flight details before publishing.
     * @param now the current time
     * @return true if the flight details are valid; false otherwise
     */
    public boolean validateFlightDetails(Date now) {
        return departureTime != null && arrivalTime != null && 
               departureTime.after(now) &&
               departureTime.before(arrivalTime) && 
               !departureAirport.equals(arrialAirport);
    }

    /**
     * Adds a stopover to the flight if it fits within the schedule.
     * @param stop the stopover to be added
     * @param now the current time
     * @return true if the stopover is successfully added; false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && 
            stop.getDepartureTime().before(arrivalTime) && 
            stop.getArrivalTime().after(stop.getDepartureTime())) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop the stopover to be removed
     * @param now the current time
     * @return true if the stopover is successfully removed; false otherwise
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
     * @return a list of confirmed reservations
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedReservations.add(reservation);
            }
        }
        return confirmedReservations;
    }
}

/**
 * Represents a stopover in the flight schedule.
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

    /**
     * Checks if the airport serves a specific city.
     * @param cityName the name of the city to check
     * @return true if the airport serves the city; false otherwise
     */
    public boolean servesCity(String cityName) {
        for (City city : servesForCities) {
            if (city.getName().equals(cityName)) {
                return true;
            }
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
     * Adds a new booking for the customer.
     * @param f the flight to book
     * @param now the current time
     * @param listOfPassengerNames the list of passenger names
     * @return true if the booking is successfully created; false otherwise
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        if (booking.createReservations(f, listOfPassengerNames, now)) {
            bookings.add(booking);
            return true;
        }
        return false;
    }

    /**
     * Confirms a reservation by ID.
     * @param reservationID the ID of the reservation to confirm
     * @param now the current time
     * @return true if the reservation is successfully confirmed; false otherwise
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
     * Cancels a reservation by ID.
     * @param reservationID the ID of the reservation to cancel
     * @param now the current time
     * @return true if the reservation is successfully canceled; false otherwise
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
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates reservations for passengers on a flight.
     * @param f the flight for which to create reservations
     * @param passengerNames the list of passenger names
     * @param now the current time
     * @return true if reservations are successfully created; false otherwise
     */
    public boolean createReservations(Flight f, List<String> passengerNames, Date now) {
        for (String name : passengerNames) {
            if (!createReservation(f, name, now)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Creates a single reservation for a passenger.
     * @param f the flight for which to create the reservation
     * @param passengerName the name of the passenger
     * @param now the current time
     * @return true if the reservation is successfully created; false otherwise
     */
    public boolean createReservation(Flight f, String passengerName, Date now) {
        if (f.isOpenForBooking() && f.getDepartureTime().after(now)) {
            Passenger passenger = new Passenger(passengerName);
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, f);
            reservations.add(reservation);
            f.getReservations().add(reservation);
            return true;
        }
        return false;
    }

    /**
     * Confirms a reservation by ID.
     * @param reservationID the ID of the reservation to confirm
     * @param now the current time
     * @return true if the reservation is successfully confirmed; false otherwise
     */
    public boolean confirmReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking() && reservation.getFlight().getDepartureTime().after(now)) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a reservation by ID.
     * @param reservationID the ID of the reservation to cancel
     * @param now the current time
     * @return true if the reservation is successfully canceled; false otherwise
     */
    public boolean cancelReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking() && reservation.getFlight().getDepartureTime().after(now)) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a reservation made for a passenger on a flight.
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
 * Enumeration for reservation statuses.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED;
}

/**
 * Represents a city served by an airport.
 */
class City {
    private String name;

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}