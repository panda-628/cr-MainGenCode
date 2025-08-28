import java.util.*;
import java.util.stream.Collectors;

// Represents an airport serving multiple cities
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

    public void addCity(City city) {
        this.servesForCities.add(city);
    }
}

// Represents a city served by an airport
class City {
    private String name;

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Represents a stopover in a flight's journey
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

// Represents a flight with its details and status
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
     * Adds a stopover to the flight if it doesn't already exist and fits within the schedule.
     *
     * @param stopover The stopover to add
     * @param now      The current date/time
     * @return true if successfully added, false otherwise
     */
    public boolean addStopover(Stopover stopover, Date now) {
        if (now.after(this.departureTime)) {
            return false;
        }
        if (stopover.getDepartureTime().before(this.departureTime) ||
                stopover.getArrivalTime().after(this.arrivalTime)) {
            return false;
        }
        if (!stopovers.contains(stopover)) {
            this.stopovers.add(stopover);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight if it exists and the flight hasn't departed.
     *
     * @param stopover The stopover to remove
     * @param now      The current date/time
     * @return true if successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(this.departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     *
     * @return List of confirmed Reservation objects
     */
    public List<Reservation> getConfirmedReservations() {
        return this.reservations.stream()
                .filter(reservation -> reservation.getStatus() == ReservationStatus.CONFIRMED)
                .collect(Collectors.toList());
    }

    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
    }
}

// Represents a customer who can make bookings
class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Adds a new booking for the specified flight and passengers.
     *
     * @param flight              The flight to book
     * @param now                 Current date/time
     * @param passengerNames      List of passenger names
     * @return true if booking was successful, false otherwise
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }

        // Check for duplicate passengers
        Set<String> existingPassengers = flight.getReservations().stream()
                .map(reservation -> reservation.getPassenger().getName())
                .collect(Collectors.toSet());
        for (String name : passengerNames) {
            if (existingPassengers.contains(name)) {
                return false;
            }
        }

        Booking booking = new Booking(this, flight, now, passengerNames);
        this.bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation by its ID.
     *
     * @param reservationId The ID of the reservation to confirm
     * @param now           Current date/time
     * @return true if confirmed successfully, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            Reservation reservation = booking.getReservations().stream()
                    .filter(r -> r.getId().equals(reservationId))
                    .findFirst()
                    .orElse(null);
            if (reservation != null) {
                return reservation.confirm(now);
            }
        }
        return false;
    }

    /**
     * Cancels a reservation by its ID.
     *
     * @param reservationId The ID of the reservation to cancel
     * @param now           Current date/time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            Reservation reservation = booking.getReservations().stream()
                    .filter(r -> r.getId().equals(reservationId))
                    .findFirst()
                    .orElse(null);
            if (reservation != null) {
                return reservation.cancel(now);
            }
        }
        return false;
    }
}

// Represents a passenger with a name
class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Represents a booking made by a customer
class Booking {
    private Customer customer;
    private Flight flight;
    private List<Reservation> reservations;

    public Booking(Customer customer, Flight flight, Date now, List<String> passengerNames) {
        this.customer = customer;
        this.flight = flight;
        this.reservations = new ArrayList<>();
        this.createReservations(passengerNames);
    }

    private void createReservations(List<String> passengerNames) {
        for (String name : passengerNames) {
            Reservation reservation = new Reservation(
                    UUID.randomUUID().toString(),
                    ReservationStatus.PENDING,
                    new Passenger(name),
                    this.flight
            );
            this.reservations.add(reservation);
            this.flight.addReservation(reservation);
        }
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

// Represents a reservation for a passenger on a flight
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, ReservationStatus status,
                       Passenger passenger, Flight flight) {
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

    /**
     * Confirms this reservation if the flight hasn't departed.
     *
     * @param now Current date/time
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(Date now) {
        if (now.after(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CONFIRMED;
        return true;
    }

    /**
     * Cancels this reservation if the flight hasn't departed.
     *
     * @param now Current date/time
     * @return true if canceled, false otherwise
     */
    public boolean cancel(Date now) {
        if (now.after(this.flight.getDepartureTime())) {
            return false;
        }
        this.status = ReservationStatus.CANCELED;
        return true;
    }
}

// Enum for reservation status
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

// Represents an airline managing flights
class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        this.flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        this.flights.remove(flight);
    }

    /**
     * Publishes a flight for booking if it meets all criteria.
     *
     * @param flight The flight to publish
     * @param now    Current date/time
     * @return true if published successfully, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) {
            return false;
        }
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        if (flight.getDepartureTime().after(flight.getArrivalTime())) {
            return false;
        }
        if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes a flight and cancels all its confirmed reservations.
     *
     * @param flightId Flight ID to close
     * @param now      Current date/time
     * @return true if closed successfully, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flightToClose = this.flights.stream()
                .filter(flight -> flight.getId().equals(flightId))
                .findFirst()
                .orElse(null);
        if (flightToClose == null || !flightToClose.isOpenForBooking()) {
            return false;
        }
        flightToClose.setOpenForBooking(false);
        for (Reservation reservation : flightToClose.getReservations()) {
            reservation.cancel(now);
        }
        return true;
    }

    /**
     * Searches for flights based on origin, destination, and date.
     *
     * @param origin   Departure city/airport
     * @param dest     Destination city/airport
     * @param date     Date of travel
     * @return List of matching flights
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return this.flights.stream()
                .filter(flight -> {
                    Airport departure = flight.getDepartureAirport();
                    Airport arrival = flight.getArrivalAirport();
                    return departure.getCities().stream()
                                    .anyMatch(city -> city.getName().equals(origin)) &&
                           arrival.getCities().stream()
                                    .anyMatch(city -> city.getName().equals(dest)) &&
                           new Date(date.getTime()).before(flight.getDepartureTime());
                })
                .collect(Collectors.toList());
    }
}