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
        if (flight.isOpenForBooking() && !flight.isPublished()) {
            if (flight.validateTimes(now) && flight.validateRoute()) {
                flight.setPublished(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current time.
     * @return true if the flight is successfully closed, otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
                flight.closeFlight(now);
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID.
     * @param dest The destination airport ID.
     * @param date The search date.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> matchingFlights = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.getDepartureAirport().getId().equals(origin) && flight.getArrialAirport().getId().equals(dest) && flight.getDepartureTime().after(date)) {
                matchingFlights.add(flight);
            }
        }
        return matchingFlights;
    }
}

class Flight {
    private String id;
    private boolean openForBooking = true;
    private boolean published = false;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
    private List<Stopover> stopovers = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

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

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    /**
     * Validate the flight times.
     * @param now The current time.
     * @return true if the times are valid, otherwise false.
     */
    public boolean validateTimes(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime);
    }

    /**
     * Validate the flight route.
     * @return true if the route is valid, otherwise false.
     */
    public boolean validateRoute() {
        return !departureAirport.equals(arrialAirport);
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current time.
     * @return true if the stopover is successfully added, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.before(departureTime) && stop.getDepartureTime().after(departureTime) && stop.getArrivalTime().before(arrivalTime)) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current time.
     * @return true if the stopover is successfully removed, otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.before(departureTime) && stop.getDepartureTime().after(departureTime) && stop.getArrivalTime().before(arrivalTime)) {
            stopovers.remove(stop);
            return true;
        }
        return false;
    }

    /**
     * Get all confirmed reservations for the flight.
     * @return A list of confirmed reservation IDs.
     */
    public List<String> getConfirmedReservations() {
        List<String> confirmedReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedReservations.add(reservation.getId());
            }
        }
        return confirmedReservations;
    }

    /**
     * Close the flight and cancel all confirmed reservations.
     * @param now The current time.
     */
    public void closeFlight(Date now) {
        openForBooking = false;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
     * Create a booking for passengers on a flight.
     * @param flight The flight to book.
     * @param now The current time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is successfully created, otherwise false.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
            Set<String> uniquePassengers = new HashSet<>(listOfPassengerNames);
            if (uniquePassengers.size() == listOfPassengerNames.size()) {
                Booking booking = new Booking(this);
                for (String passengerName : listOfPassengerNames) {
                    if (!booking.createReservation(flight, passengerName, now)) {
                        return false;
                    }
                }
                bookings.add(booking);
                return true;
            }
        }
        return false;
    }

    /**
     * Confirm an existing reservation in a booking.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current time.
     * @return true if the reservation is successfully confirmed, otherwise false.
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
     * Cancel an existing reservation in a booking.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current time.
     * @return true if the reservation is successfully canceled, otherwise false.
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
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
            for (Reservation reservation : reservations) {
                if (reservation.getPassenger().getName().equals(passengerName)) {
                    return false; // Duplicate passenger
                }
            }
            Reservation reservation = new Reservation(flight, new Passenger(passengerName));
            reservations.add(reservation);
            flight.getReservations().add(reservation);
            return true;
        }
        return false;
    }

    /**
     * Confirm an existing reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current time.
     * @return true if the reservation is successfully confirmed, otherwise false.
     */
    public boolean confirmReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && now.before(reservation.getFlight().getDepartureTime())) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel an existing reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current time.
     * @return true if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancelReservation(String reservationID, Date now) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationID) && now.before(reservation.getFlight().getDepartureTime())) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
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
    private ReservationStatus status = ReservationStatus.PENDING;
    private Passenger passenger;
    private Flight flight;

    public Reservation(Flight flight, Passenger passenger) {
        this.id = UUID.randomUUID().toString();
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