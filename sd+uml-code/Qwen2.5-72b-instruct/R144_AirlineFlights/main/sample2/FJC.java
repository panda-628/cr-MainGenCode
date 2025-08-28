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
        if (flight.isOpenForBooking() && flight.validateTimestamps(now) && flight.validateRoute()) {
            flight.setOpenForBooking(false); // Mark the flight as published
            return true;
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
        Optional<Flight> flightOptional = flights.stream().filter(f -> f.getId().equals(flightId)).findFirst();
        if (flightOptional.isPresent()) {
            Flight flight = flightOptional.get();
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
     * @return A list of flights that match the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
                .filter(f -> f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().after(date))
                .collect(Collectors.toList());
    }
}

class Flight {
    private String id;
    private boolean openForBooking = true;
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

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Validate the flight's timestamps.
     * @param now The current time.
     * @return true if the timestamps are valid, otherwise false.
     */
    public boolean validateTimestamps(Date now) {
        return now.before(departureTime) && departureTime.before(arrivalTime);
    }

    /**
     * Validate the flight's route.
     * @return true if the route is valid, otherwise false.
     */
    public boolean validateRoute() {
        return !departureAirport.getId().equals(arrialAirport.getId());
    }

    /**
     * Add a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current time.
     * @return true if the stopover is successfully added, otherwise false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.before(departureTime) && stop.getDepartureTime().before(stop.getArrivalTime()) && stop.getArrivalTime().before(arrivalTime)) {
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
        if (now.before(departureTime) && stop.getDepartureTime().before(stop.getArrivalTime()) && stop.getArrivalTime().before(arrivalTime)) {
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
        return reservations.stream()
                .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
                .map(Reservation::getId)
                .collect(Collectors.toList());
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
     * Add a booking for a flight.
     * @param flight The flight to book.
     * @param now The current time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is successfully created, otherwise false.
     */
    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime()) && !hasDuplicatePassengers(flight, listOfPassengerNames)) {
            Booking booking = new Booking(this);
            for (String passengerName : listOfPassengerNames) {
                if (!booking.createReservation(flight, passengerName, now)) {
                    return false;
                }
            }
            bookings.add(booking);
            return true;
        }
        return false;
    }

    /**
     * Confirm a reservation.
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
     * Cancel a reservation.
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

    /**
     * Check for duplicate passengers in a flight.
     * @param flight The flight to check.
     * @param passengerNames The list of passenger names.
     * @return true if there are duplicate passengers, otherwise false.
     */
    private boolean hasDuplicatePassengers(Flight flight, List<String> passengerNames) {
        Set<String> uniquePassengers = new HashSet<>();
        for (Reservation reservation : flight.getReservations()) {
            uniquePassengers.add(reservation.getPassenger().getName());
        }
        for (String name : passengerNames) {
            if (uniquePassengers.contains(name)) {
                return true;
            }
        }
        return false;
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
     * Create a reservation for a passenger on a specific flight.
     * @param flight The flight to create the reservation for.
     * @param passengerName The name of the passenger.
     * @param now The current time.
     * @return true if the reservation is successfully created, otherwise false.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
            Reservation reservation = new Reservation(flight, passengerName);
            reservations.add(reservation);
            flight.getReservations().add(reservation);
            return true;
        }
        return false;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The ID of the reservation to confirm.
     * @param now The current time.
     * @return true if the reservation is successfully confirmed, otherwise false.
     */
    public boolean confirmReservation(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = reservations.stream().filter(r -> r.getId().equals(reservationID)).findFirst();
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The ID of the reservation to cancel.
     * @param now The current time.
     * @return true if the reservation is successfully canceled, otherwise false.
     */
    public boolean cancelReservation(String reservationID, Date now) {
        Optional<Reservation> reservationOptional = reservations.stream().filter(r -> r.getId().equals(reservationID)).findFirst();
        if (reservationOptional.isPresent()) {
            Reservation reservation = reservationOptional.get();
            if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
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

    public Reservation(Flight flight, String passengerName) {
        this.id = generateUniqueID();
        this.flight = flight;
        this.passenger = new Passenger();
        this.passenger.setName(passengerName);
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
     * Generate a unique reservation ID.
     * @return A unique reservation ID.
     */
    private String generateUniqueID() {
        return UUID.randomUUID().toString();
    }
}