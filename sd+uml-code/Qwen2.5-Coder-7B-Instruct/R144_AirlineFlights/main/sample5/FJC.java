import java.util.*;

/**
 * Represents an airline with multiple flights.
 */
 class Airline {
    private List<Flight> flights = new ArrayList<>();

    /**
     * Returns a list of all flights.
     * @return List of flights.
     */
    public List<Flight> getFlights() {
        return flights;
    }

    /**
     * Adds a flight to the airline.
     * @param f Flight to add.
     */
    public void addFlight(Flight f) {
        flights.add(f);
    }

    /**
     * Removes a flight from the airline.
     * @param f Flight to remove.
     */
    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publishes a flight for booking.
     * @param f Flight to publish.
     * @param now Current date and time.
     * @return True if the flight is published successfully, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getId() == null || f.getDepartureAirport() == null || f.getArrivalAirport() == null || f.getDepartureTime() == null || f.getArrivalTime() == null) {
            return false;
        }
        if (f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().equals(f.getArrivalAirport())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight.
     * @param flightId Flight ID to close.
     * @param now Current date and time.
     * @return True if the flight is closed successfully, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight f : flights) {
            if (f.getId().equals(flightId) && f.isOpenForBooking() && f.getDepartureTime().after(now)) {
                f.setOpenForBooking(false);
                for (Reservation r : f.getReservations()) {
                    if (r.getStatus() == ReservationStatus.CONFIRMED) {
                        r.setStatus(ReservationStatus.CANCELED);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Searches for flights based on origin, destination, and date.
     * @param origin Origin city.
     * @param dest Destination city.
     * @param date Departure date.
     * @return List of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.isOpenForBooking() && f.getDepartureTime().after(date) && f.getDepartureAirport().getCities().contains(origin) && f.getArrivalAirport().getCities().contains(dest)) {
                result.add(f);
            }
        }
        return result;
    }
}

/**
 * Represents a flight with departure and arrival details.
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

    /**
     * Returns the flight ID.
     * @return Flight ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the flight ID.
     * @param id Flight ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns whether the flight is open for booking.
     * @return True if the flight is open for booking, false otherwise.
     */
    public boolean isOpenForBooking() {
        return openForBooking;
    }

    /**
     * Sets whether the flight is open for booking.
     * @param openForBooking Whether the flight is open for booking.
     */
    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Returns the departure time.
     * @return Departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param departureTime Departure time.
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns the arrival time.
     * @return Arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime Arrival time.
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the departure airport.
     * @return Departure airport.
     */
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    /**
     * Sets the departure airport.
     * @param departureAirport Departure airport.
     */
    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
        this.departureAirport.addCity(departureAirport.getId());
    }

    /**
     * Returns the arrival airport.
     * @return Arrival airport.
     */
    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    /**
     * Sets the arrival airport.
     * @param arrivalAirport Arrival airport.
     */
    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
        this.arrivalAirport.addCity(arrivalAirport.getId());
    }

    /**
     * Returns the list of stopovers.
     * @return List of stopovers.
     */
    public List<Stopover> getStopovers() {
        return stopovers;
    }

    /**
     * Returns the list of reservations.
     * @return List of reservations.
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a stopover to the flight.
     * @param stop Stopover to add.
     * @param now Current date and time.
     * @return True if the stopover is added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(stop.getArrivalTime()) || stop.getDepartureTime().before(now) || stop.getDepartureTime().after(this.getArrivalTime())) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop Stopover to remove.
     * @param now Current date and time.
     * @return True if the stopover is removed successfully, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.contains(stop) && stop.getDepartureTime().after(now)) {
            stopovers.remove(stop);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of confirmed reservations.
     * @return List of confirmed reservations.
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

/**
 * Represents a stopover on a flight.
 */
class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    /**
     * Returns the departure time.
     * @return Departure time.
     */
    public Date getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     * @param departureTime Departure time.
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns the arrival time.
     * @return Arrival time.
     */
    public Date getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime Arrival time.
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the airport.
     * @return Airport.
     */
    public Airport getAirport() {
        return airport;
    }

    /**
     * Sets the airport.
     * @param airport Airport.
     */
    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

/**
 * Represents an airport with multiple cities served.
 */
class Airport {
    private String id;
    private List<String> servesForCities = new ArrayList<>();

    /**
     * Returns the airport ID.
     * @return Airport ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the airport ID.
     * @param id Airport ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the list of cities served by the airport.
     * @return List of cities served by the airport.
     */
    public List<String> getCities() {
        return servesForCities;
    }

    /**
     * Adds a city served by the airport.
     * @param city City served by the airport.
     */
    public void addCity(String city) {
        if (!servesForCities.contains(city)) {
            servesForCities.add(city);
        }
    }
}

/**
 * Represents a customer with multiple bookings.
 */
class Customer {
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Returns the list of bookings.
     * @return List of bookings.
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking for a flight with multiple passengers.
     * @param f Flight to book.
     * @param now Current date and time.
     * @param listOfPassengerNames List of passenger names.
     * @return True if the booking is created successfully, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || listOfPassengerNames == null || listOfPassengerNames.isEmpty()) {
            return false;
        }
        Booking booking = new Booking();
        for (String name : listOfPassengerNames) {
            if (booking.createReservation(f, name, now)) {
                booking.getReservations().add(new Reservation());
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation.
     * @param reservationID Reservation ID to confirm.
     * @param now Current date and time.
     * @return True if the reservation is confirmed successfully, false otherwise.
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
     * Cancels a reservation.
     * @param reservationID Reservation ID to cancel.
     * @param now Current date and time.
     * @return True if the reservation is canceled successfully, false otherwise.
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

/**
 * Represents a passenger with a name.
 */
class Passenger {
    private String name;

    /**
     * Returns the passenger name.
     * @return Passenger name.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a booking with multiple reservations.
 */
class Booking {
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Returns the list of reservations.
     * @return List of reservations.
     */
    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a flight and passenger.
     * @param f Flight to book.
     * @param passenger Passenger name.
     * @param now Current date and time.
     * @return True if the reservation is created successfully, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (f.getDepartureTime().before(now) || f.getReservations().stream().anyMatch(r -> r.getPassenger().getName().equals(passenger))) {
            return false;
        }
        reservations.add(new Reservation());
        return true;
    }
}

/**
 * Represents a reservation with a status, passenger, and flight.
 */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    /**
     * Returns the reservation ID.
     * @return Reservation ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the reservation ID.
     * @param id Reservation ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the status of the reservation.
     * @return Status of the reservation.
     */
    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the reservation.
     * @param status Status of the reservation.
     */
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    /**
     * Returns the passenger for the reservation.
     * @return Passenger for the reservation.
     */
    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Sets the passenger for the reservation.
     * @param passenger Passenger for the reservation.
     */
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    /**
     * Returns the flight for the reservation.
     * @return Flight for the reservation.
     */
    public Flight getFlight() {
        return flight;
    }

    /**
     * Sets the flight for the reservation.
     * @param flight Flight for the reservation.
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

/**
 * Enum representing the status of a reservation.
 */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}