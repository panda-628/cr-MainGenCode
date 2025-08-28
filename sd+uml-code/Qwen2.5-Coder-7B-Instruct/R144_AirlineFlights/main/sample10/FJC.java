import java.util.*;

class ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to publish
     * @param now The current date and time
     * @return true if the flight is successfully published, false otherwise
     */
    public boolean publishFlight(Flight f, Date now) {
        if (f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().equals(f.getArrialAirport())) {
            return false;
        }
        if (f.isOpenForBooking()) {
            f.setOpenForBooking(false);
            return true;
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close
     * @param now The current date and time
     * @return true if the flight is successfully closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight f = findFlightById(flightId);
        if (f != null && f.isOpenForBooking() && f.getDepartureTime().after(now)) {
            f.setOpenForBooking(false);
            for (Reservation r : f.getReservations()) {
                r.setStatus(ReservationStatus.CANCELED);
            }
            return true;
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin airport ID
     * @param dest The destination airport ID
     * @param date The departure date and time
     * @return a list of flights matching the search criteria
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDepartureAirport().getId().equals(origin) && f.getArrialAirport().getId().equals(dest) && f.getDepartureTime().equals(date)) {
                result.add(f);
            }
        }
        return result;
    }

    private Flight findFlightById(String id) {
        for (Flight f : flights) {
            if (f.getId().equals(id)) {
                return f;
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
    private Airport ArrialAirport;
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
        return ArrialAirport;
    }

    public void setArrialAirport(Airport ArrialAirport) {
        this.ArrialAirport = ArrialAirport;
    }

    public List<Stopover> getStopovers() {
        return new ArrayList<>(stopovers);
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.openForBooking = openForBooking;
    }

    /**
     * Adds a stopover to the flight.
     * @param stop The stopover to add
     * @param now The current date and time
     * @return true if the stopover is successfully added, false otherwise
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (!stop.getDepartureTime().after(now) && !stop.getArrivalTime().after(stop.getDepartureTime()) && !stop.getArrivalTime().before(now)) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    /**
     * Removes a stopover from the flight.
     * @param stop The stopover to remove
     * @param now The current date and time
     * @return true if the stopover is successfully removed, false otherwise
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.contains(stop) && stop.getArrivalTime().before(now)) {
            stopovers.remove(stop);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of confirmed reservations.
     * @return a list of confirmed reservations
     */
    public List<Reservation> getConfirmedReservations() {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                result.add(r);
            }
        }
        return result;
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

    public List<City> getCities() {
        return new ArrayList<>(servesForCities);
    }

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    private String name;

    public String getName() {
        return name;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    /**
     * Adds a booking for a customer.
     * @param f The flight to book
     * @param now The current date and time
     * @param listOfPassengerNames The list of passenger names
     * @return true if the booking is successfully added, false otherwise
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (f.getDepartureTime().before(now) || f.isOpenForBooking()) {
            return false;
        }
        for (String name : listOfPassengerNames) {
            Passenger p = new Passenger(name);
            Booking b = new Booking();
            b.createReservation(f, p, now);
            bookings.add(b);
        }
        return true;
    }

    /**
     * Confirms an existing reservation.
     * @param reservationID The ID of the reservation to confirm
     * @param now The current date and time
     * @return true if the reservation is successfully confirmed, false otherwise
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() == ReservationStatus.PENDING && r.getFlight().getDepartureTime().after(now)) {
                    r.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancels an existing reservation.
     * @param reservationID The ID of the reservation to cancel
     * @param now The current date and time
     * @return true if the reservation is successfully canceled, false otherwise
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking b : bookings) {
            for (Reservation r : b.getReservations()) {
                if (r.getId().equals(reservationID) && r.getStatus() != ReservationStatus.CANCELED && r.getFlight().getDepartureTime().after(now)) {
                    r.setStatus(ReservationStatus.CANCELED);
                    return true;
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
    private List<Reservation> reservations = new ArrayList<>();

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Creates a reservation for a passenger.
     * @param f The flight to reserve
     * @param passenger The passenger name
     * @param now The current date and time
     * @return true if the reservation is successfully created, false otherwise
     */
    public boolean createReservation(Flight f, Passenger passenger, Date now) {
        if (!reservations.stream().anyMatch(r -> r.getPassenger().getName().equals(passenger.getName()))) {
            Reservation r = new Reservation();
            r.setId(UUID.randomUUID().toString());
            r.setStatus(ReservationStatus.PENDING);
            r.setPassenger(passenger);
            r.setFlight(f);
            reservations.add(r);
            return true;
        }
        return false;
    }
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