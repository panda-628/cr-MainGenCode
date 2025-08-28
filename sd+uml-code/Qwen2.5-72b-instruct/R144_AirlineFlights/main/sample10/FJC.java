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
     * @param flight The flight to be published.
     * @param now The current date and time.
     * @return True if the flight is successfully published, otherwise false.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking() || !flight.isValidTimes(now)) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current date and time.
     * @return True if the flight is successfully closed, otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        Optional<Flight> flightOptional = flights.stream().filter(f -> f.getId().equals(flightId)).findFirst();
        if (flightOptional.isPresent()) {
            Flight flight = flightOptional.get();
            if (flight.isOpenForBooking() && !flight.isDeparted(now)) {
                flight.setOpenForBooking(false);
                flight.cancelAllConfirmedReservations();
                return true;
            }
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID.
     * @param dest The destination airport ID.
     * @param date The date of the flight.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
                .filter(f -> f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().after(date))
                .collect(Collectors.toList());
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
     * Check if the flight has valid departure and arrival times.
     * @param now The current date and time.
     * @return True if the times are valid, otherwise false.
     */
    public boolean isValidTimes(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime) && !departureAirport.equals(arrialAirport);
    }

    /**
     * Check if the flight has departed.
     * @param now The current date and time.
     * @return True if the flight has departed, otherwise false.
     */
    public boolean isDeparted(Date now) {
        return now.after(departureTime);
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to be added.
     * @param now The current date and time.
     * @return True if the stopover is successfully added, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (isDeparted(now) || !openForBooking) {
            return false;
        }
        if (stop.getDepartureTime().before(departureTime) || stop.getArrivalTime().after(arrivalTime)) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to be removed.
     * @param now The current date and time.
     * @return True if the stopover is successfully removed, otherwise false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (isDeparted(now) || !openForBooking) {
            return false;
        }
        return stopovers.remove(stop);
    }

    /**
     * Get all confirmed reservations for the flight.
     * @return A list of confirmed reservations.
     */
    public List<Reservation> getConfirmedReservations() {
        return reservations.stream().filter(r -> r.getStatus() == ReservationStatus.CONFIRMED).collect(Collectors.toList());
    }

    /**
     * Cancel all confirmed reservations for the flight.
     */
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking for a customer.
     * @param flight The flight to be booked.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return True if the booking is successfully created, otherwise false.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        if (!flight.isOpenForBooking() || flight.isDeparted(now) || hasDuplicatePassengers(flight, listOfPassengerNames)) {
            return false;
        }
        Booking booking = new Booking(this);
        for (String passengerName : listOfPassengerNames) {
            if (!booking.createReservation(flight, passengerName, now)) {
                return false;
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to be confirmed.
     * @param now The current date and time.
     * @return True if the reservation is successfully confirmed, otherwise false.
     */
    public boolean confirm(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = getReservationById(reservationID);
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (reservation.getFlight().isDeparted(now) || !reservation.getFlight().isOpenForBooking()) {
                return false;
            }
            reservation.setStatus(ReservationStatus.CONFIRMED);
            return true;
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to be canceled.
     * @param now The current date and time.
     * @return True if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = getReservationById(reservationID);
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (reservation.getFlight().isDeparted(now) || !reservation.getFlight().isOpenForBooking()) {
                return false;
            }
            reservation.setStatus(ReservationStatus.CANCELED);
            return true;
        }
        return false;
    }

    private Optional<Reservation> getReservationById(String reservationID) {
        return bookings.stream()
                .flatMap(booking -> booking.getReservations().stream())
                .filter(reservation -> reservation.getId().equals(reservationID))
                .findFirst();
    }

    private boolean hasDuplicatePassengers(Flight flight, List<String> listOfPassengerNames) {
        Set<String> uniquePassengers = new HashSet<>(flight.getReservations().stream()
                .map(reservation -> reservation.getPassenger().getName())
                .collect(Collectors.toList()));
        uniquePassengers.addAll(listOfPassengerNames);
        return uniquePassengers.size() != (flight.getReservations().size() + listOfPassengerNames.size());
    }
}

class Passenger {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
     * @param flight The flight for the reservation.
     * @param passengerName The name of the passenger.
     * @param now The current date and time.
     * @return True if the reservation is successfully created, otherwise false.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (!flight.isOpenForBooking() || flight.isDeparted(now)) {
            return false;
        }
        Passenger passenger = new Passenger();
        passenger.setName(passengerName);
        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setPassenger(passenger);
        reservation.setFlight(flight);
        reservations.add(reservation);
        return true;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}