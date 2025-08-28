import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
     * @param f Flight to be published.
     * @param now Current date for validation.
     * @return true if the flight is published successfully, false otherwise.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.isPublished()) {
            return false; // Flight can't be published
        }
        if (!f.hasValidTimes(now)) {
            return false; // Time validation failed
        }
        f.setPublished(true);
        return true; // Successfully published
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now Current date for validation.
     * @return true if the flight is closed successfully, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllConfirmedReservations(); // Cancel all confirmed reservations
                return true;
            }
        }
        return false; // Flight not found or cannot be closed
    }

    // Additional methods like searchFlights can be implemented here
}

class Flight {
    private String id;
    private boolean openForBooking;
    private boolean published;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.openForBooking = true;
        this.published = false;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // Getters and Setters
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
     * Check if flight times are valid.
     * @param now Current date for validation.
     * @return true if valid, false otherwise.
     */
    public boolean hasValidTimes(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime) &&
               !departureAirport.equals(arrivalAirport);
    }

    /**
     * Add a stopover to the flight.
     * @param stop Stopover to be added.
     * @param now Current date for validation.
     * @return true if the stopover is added successfully, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (!now.before(departureTime) || !stop.isValid(departureTime, arrivalTime)) {
            return false; // Stopover cannot be added
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop Stopover to be removed.
     * @param now Current date for validation.
     * @return true if the stopover is removed successfully, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (!now.before(departureTime)) {
            return false; // Cannot remove after flight has departed
        }
        stopovers.remove(stop);
        return true;
    }

    /**
     * Cancel all confirmed reservations.
     */
    public void cancelAllConfirmedReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
    }

    /**
     * Retrieve confirmed reservations for this flight.
     * @return List of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(res);
            }
        }
        return confirmed;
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

    /**
     * Check if the stopover is valid within the flight schedule.
     * @param flightDeparture Flight's departure time.
     * @param flightArrival Flight's arrival time.
     * @return true if valid, false otherwise.
     */
    public boolean isValid(Date flightDeparture, Date flightArrival) {
        return departureTime.after(flightDeparture) && arrivalTime.before(flightArrival);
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
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param f Flight to book.
     * @param now Current date for validation.
     * @param listOfPassengerNames List of passenger names.
     * @return true if the booking is created successfully, false otherwise.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || now.after(f.getDepartureTime())) {
            return false; // Flight cannot be booked
        }

        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(f, name, now)) {
                return false; // Duplicate or invalid passenger
            }
        }
        bookings.add(booking);
        return true; // Booking created successfully
    }

    /**
     * Confirm a reservation.
     * @param reservationID Reservation ID to confirm.
     * @param now Current date for validation.
     * @return true if the reservation is confirmed successfully, false otherwise.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            if (booking.confirmReservation(reservationID, now)) {
                return true; // Confirmation successful
            }
        }
        return false; // Reservation not found
    }

    /**
     * Cancel a reservation.
     * @param reservationID Reservation ID to cancel.
     * @param now Current date for validation.
     * @return true if the reservation is canceled successfully, false otherwise.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            if (booking.cancelReservation(reservationID, now)) {
                return true; // Cancellation successful
            }
        }
        return false; // Reservation not found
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
     * Create a reservation for a passenger on a flight.
     * @param f Flight to reserve.
     * @param passenger Name of the passenger.
     * @param now Current date for validation.
     * @return true if the reservation is created successfully, false otherwise.
     */
    public boolean createReservation(Flight f, String passenger, Date now) {
        for (Reservation res : reservations) {
            if (res.getPassenger().getName().equals(passenger)) {
                return false; // Duplicate passenger
            }
        }
        Reservation reservation = new Reservation(f, new Passenger(passenger), now);
        reservations.add(reservation);
        return true; // Reservation created successfully
    }

    /**
     * Confirm a reservation by ID.
     * @param reservationID Reservation ID to confirm.
     * @param now Current date for validation.
     * @return true if the reservation is confirmed successfully, false otherwise.
     */
    public boolean confirmReservation(String reservationID, Date now) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationID) && !res.getFlight().getDepartureTime().before(now)) {
                res.setStatus(ReservationStatus.CONFIRMED);
                return true; // Confirmation successful
            }
        }
        return false; // Reservation not found or flight already departed
    }

    /**
     * Cancel a reservation by ID.
     * @param reservationID Reservation ID to cancel.
     * @param now Current date for validation.
     * @return true if the reservation is canceled successfully, false otherwise.
     */
    public boolean cancelReservation(String reservationID, Date now) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationID) && !res.getFlight().getDepartureTime().before(now)) {
                res.setStatus(ReservationStatus.CANCELED);
                return true; // Cancellation successful
            }
        }
        return false; // Reservation not found or flight already departed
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

    public Reservation(Flight flight, Passenger passenger, Date now) {
        this.flight = flight;
        this.passenger = passenger;
        this.status = ReservationStatus.PENDING;
        this.id = generateUniqueId(); // Assume there's a method to generate unique IDs
    }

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

    private String generateUniqueId() {
        // Implement unique ID generation logic
        return String.valueOf(System.currentTimeMillis()); // Simple example, not production-ready
    }
}