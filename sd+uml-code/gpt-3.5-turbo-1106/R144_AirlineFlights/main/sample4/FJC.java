import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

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
     * @param now The current timestamp for validation.
     * @return true if the flight is published successfully; otherwise, false.
     */
    public boolean publishFlight(Flight f, Date now) {
        Date departureTime = f.getDepartureTime();
        Date arrivalTime = f.getArrivalTime();
        
        // Validate timestamps and airports
        if (departureTime.after(now) && arrivalTime.after(departureTime) &&
            !f.getDepartureAirport().getId().equals(f.getArrialAirport().getId()) &&
            f.isOpenForBooking()) {
            f.setOpenForBooking(true);
            return true;
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current timestamp for validation.
     * @return true if the flight is closed successfully; otherwise, false.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && 
                flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllConfirmedReservations();
                return true;
            }
        }
        return false;
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Implementation for searching flights can be added here
        return null; // Placeholder for actual implementation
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

    public Flight(String id) {
        this.id = id;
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

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date t) {
        this.departureTime = t;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date t) {
        this.arrivalTime = t;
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

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current time.
     * @return true if the stopover is added successfully; otherwise, false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        // Validate stopover times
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
     * @param stop The stopover to remove.
     * @param now The current time.
     * @return true if the stopover is removed successfully; otherwise, false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        return stopovers.remove(stop);
    }

    /**
     * Retrieves confirmed reservations for the flight.
     * @return a list of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(reservation);
            }
        }
        return confirmed;
    }

    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }
}

class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date d) {
        this.departureTime = d;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date d) {
        this.arrivalTime = d;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport a) {
        this.airport = a;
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

class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking for passengers on a flight.
     * @param f The flight to book.
     * @param now The current timestamp for validation.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is created successfully; otherwise, false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String passengerName : listOfPassengerNames) {
            if (!booking.createReservation(f, passengerName, now)) {
                return false; // Failed to create reservation
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirms a reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current timestamp for validation.
     * @return true if the reservation is confirmed successfully; otherwise, false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) &&
                    reservation.getStatus() == ReservationStatus.PENDING) {
                    if (reservation.getFlight().getDepartureTime().after(now)) {
                        reservation.setStatus(ReservationStatus.CONFIRMED);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Cancels a reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current timestamp for validation.
     * @return true if the reservation is canceled successfully; otherwise, false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) &&
                    reservation.getStatus() == ReservationStatus.PENDING) {
                    if (reservation.getFlight().getDepartureTime().after(now)) {
                        reservation.setStatus(ReservationStatus.CANCELED);
                        return true;
                    }
                }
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
     * Creates a reservation for a passenger.
     * @param f The flight for the reservation.
     * @param passenger The name of the passenger.
     * @param now The current timestamp for validation.
     * @return true if the reservation is created successfully; otherwise, false.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        if (f.isOpenForBooking() && f.getDepartureTime().after(now)) {
            for (Reservation r : reservations) {
                if (r.getPassenger().getName().equals(passenger)) {
                    return false; // Duplicate passenger
                }
            }
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), ReservationStatus.PENDING, new Passenger(passenger), f);
            reservations.add(reservation);
            return true;
        }
        return false;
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