import java.util.Date;
import java.util.ArrayList;
import java.util.List;

/** Represents an airline that manages flights. */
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
     * Publish a flight for booking.
     * @param f The flight to be published.
     * @param now The current time for validation.
     * @return true if the flight is successfully published; otherwise false.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.isPublished()) {
            return false;
        }
        if (f.getDepartureTime().before(now) || 
            f.getArrivalTime().before(f.getDepartureTime()) || 
            f.getDepartureAirport().equals(f.getArrialAirport())) {
            return false;
        }
        f.setPublished(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current time for validation.
     * @return true if the flight is successfully closed; otherwise false.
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
     * Search for flights based on origin, destination, and date.
     * @param origin The origin city.
     * @param dest The destination city.
     * @param date The date of travel.
     * @return A list of available flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> results = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.isOpenForBooking() && 
                flight.getDepartureAirport().getId().equals(origin) && 
                flight.getArrialAirport().getId().equals(dest)) {
                results.add(flight);
            }
        }
        return results;
    }
}

/** Represents a flight with its details and reservations. */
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

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrialAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrialAirport = arrialAirport;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.openForBooking = true;
        this.published = false;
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
     * Add a stopover to the flight.
     * @param stop The stopover to be added.
     * @param now The current time for validation.
     * @return true if the stopover is added successfully; otherwise false.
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
     * Remove a stopover from the flight.
     * @param stop The stopover to be removed.
     * @param now The current time for validation.
     * @return true if the stopover is removed successfully; otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.before(departureTime)) {
            return stopovers.remove(stop);
        }
        return false;
    }

    /**
     * Cancel all confirmed reservations associated with this flight.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }

    /**
     * Retrieve all confirmed reservations for this flight.
     * @return A list of confirmed reservations or null if none exist.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(reservation);
            }
        }
        return confirmed.isEmpty() ? null : confirmed;
    }
}

/** Represents a stopover in a flight. */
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

/** Represents an airport that serves multiple cities. */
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

/** Represents a customer who can make bookings. */
class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for the customer.
     * @param f The flight for the booking.
     * @param now The current time for validation.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is created successfully; otherwise false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || now.after(f.getDepartureTime())) {
            return false;
        }
        Booking booking = new Booking(this);
        boolean allAdded = true;
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(f, name, now)) {
                allAdded = false;
            }
        }
        if (allAdded) {
            bookings.add(booking);
            return true;
        }
        return false;
    }

    /**
     * Confirm or cancel an existing reservation.
     * @param reservationID The ID of the reservation.
     * @param now The current time for validation.
     * @return true if the reservation is successfully confirmed or canceled; otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    now.before(reservation.getFlight().getDepartureTime())) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && 
                    now.before(reservation.getFlight().getDepartureTime())) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
    }
}

/** Represents a passenger. */
class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/** Represents a booking made by a customer. */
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
     * @param f The flight for the reservation.
     * @param passenger The name of the passenger.
     * @param now The current time for validation.
     * @return true if the reservation is created successfully; otherwise false.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (now.after(f.getDepartureTime())) {
            return false; // Cannot book past departure time
        }
        for (Reservation reservation : reservations) {
            if (reservation.getPassenger().getName().equals(passenger)) {
                return false; // Duplicate passenger
            }
        }
        Reservation newReservation = new Reservation(passenger, f);
        reservations.add(newReservation);
        f.getReservations().add(newReservation); // maintain bidirectional relationship
        return true;
    }
}

/** Represents a reservation made for a flight. */
class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String passengerName, Flight flight) {
        this.id = generateUniqueId();
        this.status = ReservationStatus.PENDING;
        this.passenger = new Passenger(passengerName);
        this.flight = flight;
    }

    private String generateUniqueId() {
        // Simple unique ID generation logic
        return String.valueOf(System.currentTimeMillis());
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

/** Enum representing the status of a reservation. */
enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

/** Represents a city served by an airport. */
class City {
    // Implementation for City can be added as needed
}