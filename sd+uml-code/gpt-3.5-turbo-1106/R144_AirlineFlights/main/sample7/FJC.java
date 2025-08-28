import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an airline that can manage flights.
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
     * Publish a flight for booking.
     * @param f the flight to be published
     * @param now the current time
     * @return true if the flight is successfully published, false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking()) {
            return false;
        }
        Date departureTime = f.getDepartureTime();
        Date arrivalTime = f.getArrivalTime();
        if (departureTime == null || arrivalTime == null || 
            !isValidTimeFormat(departureTime) || !isValidTimeFormat(arrivalTime) ||
            now.after(departureTime) || departureTime.after(arrivalTime) ||
            f.getDepartureAirport().equals(f.getArrivalAirport())) {
            return false;
        }
        f.setOpenForBooking(false);
        return true;
    }

    private boolean isValidTimeFormat(Date date) {
        // Implement time format validation if necessary
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId the ID of the flight to close
     * @param now the current time
     * @return true if the flight is successfully closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() 
                && now.before(flight.getDepartureTime())) {
                flight.setOpenForBooking(false);
                for (Reservation reservation : flight.getConfirmedReservations()) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination and date.
     * @param origin the departure city
     * @param dest the arrival city
     * @param date the departure date
     * @return a list of flights matching the criteria
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Logic for searching flights
        return new ArrayList<>(); // Placeholder return
    }
}

/**
 * Represents a flight with various attributes and reservations.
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
     * Add a stopover to the flight.
     * @param stop the stopover to be added
     * @param now the current time
     * @return true if the stopover was added successfully, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        Date stopDepartureTime = stop.getDepartureTime();
        Date stopArrivalTime = stop.getArrivalTime();
        if (now.after(stopDepartureTime) || stopDepartureTime.after(stopArrivalTime) ||
            stopDepartureTime.before(departureTime) || stopArrivalTime.after(arrivalTime)) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop the stopover to be removed
     * @param now the current time
     * @return true if the stopover was removed successfully, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.after(departureTime)) {
            return false;
        }
        return stopovers.remove(stop);
    }

    /**
     * Retrieve all confirmed reservations for this flight.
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
 * Represents an airport serving cities.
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
 * Represents a city.
 */
class City {
    // City attributes can be defined here
}

/**
 * Represents a customer who can book flights.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param f the flight to book
     * @param now the current time
     * @param listOfPassengerNames the names of the passengers
     * @return true if booking is successful, false otherwise
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || now.after(f.getDepartureTime())) {
            return false;
        }
        List<Passenger> passengers = new ArrayList<>();
        for (String name : listOfPassengerNames) {
            Passenger newPassenger = new Passenger(name);
            if (passengers.stream().anyMatch(p -> p.getName().equals(newPassenger.getName()))) {
                return false; // Duplicate passenger
            }
            passengers.add(newPassenger);
        }
        Booking booking = new Booking(this);
        for (Passenger passenger : passengers) {
            booking.createReservation(f, passenger.getName(), now);
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation by ID.
     * @param reservationID the ID of the reservation
     * @param now the current time
     * @return true if confirmed successfully, false otherwise
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) 
                    && reservation.getStatus() == ReservationStatus.PENDING) {
                    if (now.before(reservation.getFlight().getDepartureTime())) {
                        reservation.setStatus(ReservationStatus.CONFIRMED);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation by ID.
     * @param reservationID the ID of the reservation
     * @param now the current time
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) 
                    && reservation.getStatus() == ReservationStatus.CONFIRMED) {
                    if (now.before(reservation.getFlight().getDepartureTime())) {
                        reservation.setStatus(ReservationStatus.CANCELED);
                        return true;
                    }
                }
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
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a passenger on a flight.
     * @param f the flight for the reservation
     * @param passenger the name of the passenger
     * @param now the current time
     * @return true if reservation was created successfully, false otherwise
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        Reservation reservation = new Reservation(passenger, f);
        reservations.add(reservation);
        return true;
    }
}

/**
 * Represents the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/**
 * Represents a reservation for a flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String passengerName, Flight flight) {
        this.passenger = new Passenger(passengerName);
        this.flight = flight;
        this.status = ReservationStatus.PENDING;
        this.id = generateUniqueId();
        flight.getReservations().add(this); // Add reservation to flight
    }

    private String generateUniqueId() {
        // Generate a unique ID (e.g., UUID or similar logic)
        return String.valueOf(System.currentTimeMillis()); // Placeholder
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