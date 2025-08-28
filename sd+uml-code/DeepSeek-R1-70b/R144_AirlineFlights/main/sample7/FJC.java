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

    public void addFlight(Flight flight) {
        this.flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        this.flights.remove(flight);
    }

    /**
     * Publish a flight for booking.
     * @param flight The flight to publish.
     * @param now The current date.
     * @return True if successful, false otherwise.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) {
            return false;
        }
        if (!isValidTimeFormat(flight.getDepartureTime()) || 
            !isValidTimeFormat(flight.getArrivalTime())) {
            return false;
        }
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        if (flight.getDepartureTime().after(flight.getArrivalTime())) {
            return false;
        }
        if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    private boolean isValidTimeFormat(Date date) {
        // Implement date format validation logic
        return true;
    }

    public boolean closeFlight(String flightId, Date now) {
        Flight flight = getFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking()) {
            return false;
        }
        flight.setOpenForBooking(false);
        for (Reservation res : flight.getReservations()) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    private Flight getFlightById(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId)) {
                return flight;
            }
        }
        return null;
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.openForBooking = false;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isOpenForBooking() { return openForBooking; }
    public void setOpenForBooking(boolean openForBooking) { this.openForBooking = openForBooking; }
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public List<Stopover> getStopovers() { return stopovers; }
    public List<Reservation> getReservations() { return reservations; }

    public boolean addStopover(Stopover stopover, Date now) {
        if (now.after(this.getDepartureTime())) {
            return false;
        }
        if (stopover.getDepartureTime().before(this.getDepartureTime()) || 
            stopover.getArrivalTime().after(this.getArrivalTime())) {
            return false;
        }
        this.stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(this.getDepartureTime())) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(res);
            }
        }
        return confirmed;
    }

    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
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

    // Getters and setters
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}

class Airport {
    private String id;
    private List<City> servesForCities;

    public Airport(String id) {
        this.id = id;
        this.servesForCities = new ArrayList<>();
    }

    public String getId() { return id; }
    public List<City> getCities() { return servesForCities; }
    public void addCity(City city) { this.servesForCities.add(city); }
}

class City {
    private String name;

    public City(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() { return bookings; }

    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        Booking booking = new Booking(this);
        for (String name : passengerNames) {
            if (flight.getReservations().stream().anyMatch(res -> res.getPassenger().getName().equals(name))) {
                return false;
            }
            Reservation res = new Reservation();
            res.setPassenger(new Passenger(name));
            res.setFlight(flight);
            res.setStatus(ReservationStatus.PENDING);
            booking.createReservation(flight, name, now);
            flight.addReservation(res);
        }
        this.bookings.add(booking);
        return true;
    }

    public boolean confirmReservation(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    return confirm(res, now);
                }
            }
        }
        return false;
    }

    private boolean confirm(Reservation res, Date now) {
        if (res.getFlight().isOpenForBooking() && now.before(res.getFlight().getDepartureTime())) {
            res.setStatus(ReservationStatus.CONFIRMED);
            return true;
        }
        return false;
    }

    public boolean cancelReservation(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    return cancel(res, now);
                }
            }
        }
        return false;
    }

    private boolean cancel(Reservation res, Date now) {
        if (res.getFlight().isOpenForBooking() && now.before(res.getFlight().getDepartureTime())) {
            res.setStatus(ReservationStatus.CANCELED);
            return true;
        }
        return false;
    }
}

class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public Customer getCustomer() { return customer; }
    public List<Reservation> getReservations() { return reservations; }

    public boolean createReservation(Flight flight, String passengerName, Date now) {
        Reservation res = new Reservation();
        res.setPassenger(new Passenger(passengerName));
        res.setFlight(flight);
        res.setStatus(ReservationStatus.PENDING);
        this.reservations.add(res);
        flight.addReservation(res);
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

    public Reservation() {
        this.id = java.util.UUID.randomUUID().toString();
    }

    public String getId() { return id; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
}

class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}