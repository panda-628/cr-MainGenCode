import java.util.ArrayList;
import java.util.List;
import java.util.Date;

/**
 * Represents an airline that manages flights.
 */
 class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    /**
     * Returns the list of flights.
     * @return List<Flight>
     */
    public List<Flight> getFlights() {
        return flights;
    }

    /**
     * Adds a new flight to the list.
     * @param f The flight to add.
     * @return boolean
     */
    public boolean addFlight(Flight f) {
        this.flights.add(f);
        return true;
    }

    /**
     * Removes a flight from the list.
     * @param f The flight to remove.
     * @return boolean
     */
    public boolean removeFlight(Flight f) {
        this.flights.remove(f);
        return true;
    }

    /**
     * Publishes a flight if it's valid and open for booking.
     * @param f The flight to publish.
     * @param now Current date.
     * @return boolean
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.openForBooking) {
            return false;
        }

        if (!isValidTemporalFlight(f, now)) {
            return false;
        }

        return true;
    }

    private boolean isValidTemporalFlight(Flight f, Date now) {
        return now.getTimeValue() < f.departureTime.getTimeValue() &&
               f.departureTime.getTimeValue() < f.arrivalTime.getTimeValue();
    }
}

/**
 * Represents a flight.
 */
 class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, boolean openForBooking, Date departureTime, Date arrivalTime,
                 Airport departureAirport, Airport arrivalAirport, List<Stopover> stopovers,
                 List<Reservation> reservations) {
        this.id = id;
        this.openForBooking = openForBooking;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = stopovers;
        this.reservations = reservations;
    }

    /**
     * Adds a stopover to the flight.
     * @param stop The stopover to add.
     * @param now Current date.
     * @return boolean
     */
    public boolean addStopover(Stopover stop, Date now) {
        this.stopovers.add(stop);
        return true;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now Current date.
     * @return boolean
     */
    public boolean removeStopover(Stopover stop, Date now) {
        this.stopovers.remove(stop);
        return true;
    }

    /**
     * Gets the confirmed reservations.
     * @return List<Reservation>
     */
    public List<Reservation> getConfirmedReservations() {
        return this.reservations;
    }

    /**
     * Sets the departure time.
     * @param departureTime The new departure time.
     * @return boolean
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime The new arrival time.
     * @return boolean
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Sets the departure airport.
     * @param departureAirport The new departure airport.
     * @return boolean
     */
    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    /**
     * Sets the arrival airport.
     * @param arrivalAirport The new arrival airport.
     * @return boolean
     */
    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }
}

/**
 * Represents a stopover in a flight.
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

    /**
     * Sets the departure time.
     * @param departureTime The new departure time.
     * @return boolean
     */
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Sets the arrival time.
     * @param arrivalTime The new arrival time.
     * @return boolean
     */
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Sets the airport.
     * @param airport The new airport.
     * @return boolean
     */
    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

/**
 * Represents an airport that serves cities.
 */
 class Airport {
    private String id;
    private List<City> cities;

    public Airport(String id, List<City> cities) {
        this.id = id;
        this.cities = cities;
    }

    /**
     * Adds a city to the list.
     * @param city The city to add.
     * @return boolean
     */
    public boolean addCity(City city) {
        this.cities.add(city);
        return true;
    }

    /**
     * Sets the cities.
     * @param cities The new list of cities.
     * @return boolean
     */
    public void setCities(List<City> cities) {
        this.cities = cities;
    }
}

/**
 * Represents a customer who can add bookings.
 */
 class Customer {
    private List<Booking> bookings;

    public Customer() {
        this bookings = new ArrayList<>();
    }

    /**
     * Adds a booking for a list of passengers.
     * @param flight The flight to book.
     * @param passengers The list of passenger names.
     * @param now Current date.
     * @return boolean
     */
    public boolean addBooking(Flight flight, List<String> passengers, Date now) {
        if (!flight.openForBooking) {
            return false;
        }

        for (String passenger : passengers) {
            if (passenger == null || passenger.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    /**
     * Confirms a reservation for a specific passenger.
     * @param reservationID The ID of the reservation to confirm.
     * @param now Current date.
     * @return boolean
     */
    public boolean confirm(int reservationID, Date now) {
        for (Reservation reservation : this.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.PENDING) {
                return this.createReservation(flight, passenger, now);
            }
        }
        return false;
    }

    /**
     * Cancels a reservation for a specific passenger.
     * @param reservationID The ID of the reservation to cancel.
     * @param now Current date.
     * @return boolean
     */
    public boolean cancel(int reservationID, Date now) {
        for (Reservation reservation : this.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.PENDING) {
                return this.cancelReservation(reservationID, now);
            }
        }
        return false;
    }
}

/**
 * Represents a booking created by a customer.
 */
 class Booking {
    private Flight flight;
    private Passenger passenger;
    private Date now;
    private List<Reservation> reservations;

    public Booking(Flight flight, Passenger passenger, Date now, List<Reservation> reservations) {
        this.flight = flight;
        this.passenger = passenger;
        this.now = now;
        this.reservations = reservations;
    }

    /**
     * Sets the flight.
     * @param flight The flight to set.
     * @return boolean
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    /**
     * Sets the passenger.
     * @param passenger The passenger to set.
     * @return boolean
     */
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    /**
     * Sets the current date.
     * @param now The current date.
     * @return boolean
     */
    public void setNow(Date now) {
        this.now = now;
    }

    /**
     * Sets the reservations.
     * @param reservations The list of reservations.
     * @return boolean
     */
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}

/**
 * Represents a reservation for a flight.
 */
 enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/**
 * Represents a reservation.
 */
 class Reservation {
    private int id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(int id, Passenger passenger, Flight flight, ReservationStatus status) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
    }

    /**
     * Sets the ID.
     * @param id The ID to set.
     * @return boolean
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the status.
     * @param status The new status.
     * @return boolean
     */
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    /**
     * Sets the passenger.
     * @param passenger The passenger to set.
     * @return boolean
     */
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    /**
     * Sets the flight.
     * @param flight The flight to set.
     * @return boolean
     */
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}