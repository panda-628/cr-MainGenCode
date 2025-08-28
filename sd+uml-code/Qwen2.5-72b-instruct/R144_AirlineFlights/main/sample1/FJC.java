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
     * @param now The current time.
     * @return True if the flight is successfully published, otherwise false.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking() || !flight.hasValidTimes(now) || !flight.hasValidRoute()) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current time.
     * @return True if the flight is successfully closed, otherwise false.
     */
    public boolean closeFlight(String flightId, Date now) {
        Optional<Flight> optionalFlight = flights.stream().filter(f -> f.getId().equals(flightId)).findFirst();
        if (optionalFlight.isPresent()) {
            Flight flight = optionalFlight.get();
            if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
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
     * @param date The search date.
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
    private boolean openForBooking = false;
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
     * @param now The current time.
     * @return True if the times are valid, otherwise false.
     */
    public boolean hasValidTimes(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime);
    }

    /**
     * Check if the flight has a valid route.
     * @return True if the route is valid, otherwise false.
     */
    public boolean hasValidRoute() {
        return !departureAirport.getId().equals(arrialAirport.getId());
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to be added.
     * @param now The current time.
     * @return True if the stopover is successfully added, otherwise false.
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
     * @param stop The stopover to be removed.
     * @param now The current time.
     * @return True if the stopover is successfully removed, otherwise false.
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
     * Add a booking for a flight.
     * @param flight The flight to be booked.
     * @param now The current time.
     * @param listOfPassengerNames The list of passenger names.
     * @return True if the booking is successfully added, otherwise false.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime()) || hasDuplicatePassengers(listOfPassengerNames)) {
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
     * @param now The current time.
     * @return True if the reservation is successfully confirmed, otherwise false.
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
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to be canceled.
     * @param now The current time.
     * @return True if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings)) {
            if (booking.cancelReservation(reservationID, now)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if there are duplicate passengers in the list.
     * @param listOfPassengerNames The list of passenger names.
     * @return True if there are duplicates, otherwise false.
     */
    private boolean hasDuplicatePassengers(List<String> listOfPassengerNames) {
        Set<String> uniqueNames = new HashSet<>(listOfPassengerNames);
        return uniqueNames.size() != listOfPassengerNames.size();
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
     * @param flight The flight for the reservation.
     * @param passengerName The name of the passenger.
     * @param now The current time.
     * @return True if the reservation is successfully created, otherwise false.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime()) || hasDuplicatePassenger(flight, passengerName)) {
            return false;
        }
        Reservation reservation = new Reservation(generateUniqueID(), ReservationStatus.PENDING, new Passenger(passengerName), flight);
        reservations.add(reservation);
        flight.getReservations().add(reservation);
        return true;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to be confirmed.
     * @param now The current time.
     * @return True if the reservation is successfully confirmed, otherwise false.
     */
    public boolean confirmReservation(String reservationID, Date now) {
        Optional<Reservation> optionalReservation = reservations.stream().filter(r -> r.getId().equals(reservationID)).findFirst();
        if (optionalReservation.isPresent()) {
            Reservation reservation = optionalReservation.get();
            if (reservation.getStatus() == ReservationStatus.PENDING && now.before(reservation.getFlight().getDepartureTime())) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to be canceled.
     * @param now The current time.
     * @return True if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancelReservation(String reservationID, Date now) {
        Optional<Reservation> optionalReservation = reservations.stream().filter(r -> r.getId().equals(reservationID)).findFirst();
        if (optionalReservation.isPresent()) {
            Reservation reservation = optionalReservation.get();
            if (reservation.getStatus() == ReservationStatus.PENDING && now.before(reservation.getFlight().getDepartureTime())) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }

    /**
     * Generate a unique reservation ID.
     * @return A unique reservation ID.
     */
    private String generateUniqueID() {
        return UUID.randomUUID().toString();
    }

    /**
     * Check if the passenger is already reserved on the flight.
     * @param flight The flight to check.
     * @param passengerName The name of the passenger.
     * @return True if the passenger is already reserved, otherwise false.
     */
    private boolean hasDuplicatePassenger(Flight flight, String passengerName) {
        return flight.getReservations().stream().anyMatch(r -> r.getPassenger().getName().equals(passengerName));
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