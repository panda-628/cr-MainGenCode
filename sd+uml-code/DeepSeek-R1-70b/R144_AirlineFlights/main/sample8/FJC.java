import java.util.*;
import java.util.Date;
import javax.xml.bind.annotation.XmlRootElement;
import java.text.SimpleDateFormat;

@XmlRootElement
class Airline {
    private List<Flight> flights = new ArrayList<>();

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
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) {
            Date departureTime = flight.getDepartureTime();
            Date arrivalTime = flight.getArrivalTime();
            
            if (now.before(departureTime) && departureTime.before(arrivalTime)) {
                Airport departure = flight.getDepartureAirport();
                Airport arrival = flight.getArrivalAirport();
                if (!departure.getId().equals(arrival.getId())) {
                    flight.setOpenForBooking(true);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to close.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = getFlightById(flightId);
        if (flight != null && flight.isOpenForBooking()) {
            Date departureTime = flight.getDepartureTime();
            if (now.before(departureTime)) {
                flight.setOpenForBooking(false);
                List<Reservation> reservations = flight.getReservations();
                for (Reservation res : reservations) {
                    if (res.getStatus() == ReservationStatus.CONFIRMED) {
                        res.setStatus(ReservationStatus.CANCELED);
                    }
                }
                return true;
            }
        }
        return false;
    }

    private Flight getFlightById(String id) {
        for (Flight flight : flights) {
            if (flight.getId().equals(id)) {
                return flight;
            }
        }
        return null;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The departure city.
     * @param destination The arrival city.
     * @param date The departure date.
     * @return A list of matching flights.
     */
    public List<Flight> searchFlights(String origin, String destination, Date date) {
        List<Flight> results = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        for (Flight flight : flights) {
            Airport depAirport = flight.getDepartureAirport();
            Airport arrAirport = flight.getArrivalAirport();
            if (depAirport.getCities().stream().anyMatch(city -> city.getName().equals(origin)) &&
                arrAirport.getCities().stream().anyMatch(city -> city.getName().equals(destination)) &&
                sdf.format(flight.getDepartureTime()).equals(sdf.format(date)) &&
                flight.isOpenForBooking()) {
                results.add(flight);
            }
        }
        return results;
    }
}

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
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
     * Add a stopover to the flight.
     * @param stop The stopover to add.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (now.before(getDepartureTime())) {
            if (isValidStopoverTime(stop)) {
                stop.setAirport(stop.getAirport());
                this.stopovers.add(stop);
                return true;
            }
        }
        return false;
    }

    private boolean isValidStopoverTime(Stopover stop) {
        Date lastStopoverDeparture = getDepartureTime();
        for (Stopover existing : stopovers) {
            if (existing.getDepartureTime().before(stop.getArrivalTime()) &&
                existing.getArrivalTime().before(stop.getDepartureTime())) {
                lastStopoverDeparture = existing.getDepartureTime();
            }
        }
        return stop.getArrivalTime().before(getArrivalTime()) &&
               stop.getDepartureTime().after(lastStopoverDeparture);
    }

    /**
     * Remove a stopover from the flight.
     * @param stop The stopover to remove.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (now.before(getDepartureTime())) {
            return this.stopovers.remove(stop);
        }
        return false;
    }

    /**
     * Retrieve all confirmed reservations for this flight.
     * @return A list of confirmed reservation IDs, or null if none.
     */
    public List<String> getConfirmedReservations() {
        if (!isOpenForBooking()) {
            return null;
        }
        List<String> confirmed = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(res.getId());
            }
        }
        return confirmed.isEmpty() ? null : confirmed;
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
        this.servesForCities.add(city);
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
     * Add a booking for the customer.
     * @param flight The flight to book.
     * @param now The current date and time.
     * @param passengerNames List of passenger names.
     * @return True if successful, false otherwise.
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
            Booking booking = new Booking(this);
            boolean[] duplicate = {false};
            flight.getReservations().forEach(res -> {
                if (passengerNames.contains(res.getPassenger().getName())) {
                    duplicate[0] = true;
                }
            });
            if (!duplicate[0]) {
                for (String name : passengerNames) {
                    Passenger passenger = new Passenger(name);
                    Reservation res = new Reservation(flight, passenger);
                    res.setStatus(ReservationStatus.PENDING);
                    booking.createReservation(flight, passenger.getName(), now);
                    flight.getReservations().add(res);
                    this.bookings.add(booking);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Confirm a reservation.
     * @param reservationId The ID of the reservation.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean confirm(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    Flight flight = res.getFlight();
                    if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
                        res.setStatus(ReservationStatus.CONFIRMED);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationId The ID of the reservation.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean cancel(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    Flight flight = res.getFlight();
                    if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
                        res.setStatus(ReservationStatus.CANCELED);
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
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Create a reservation for a passenger.
     * @param flight The flight.
     * @param passengerName The passenger's name.
     * @param now The current date and time.
     * @return True if successful, false otherwise.
     */
    public boolean createReservation(Flight flight, String passengerName, Date now) {
        Passenger passenger = new Passenger(passengerName);
        Reservation res = new Reservation(flight, passenger);
        res.setStatus(ReservationStatus.PENDING);
        this.reservations.add(res);
        flight.getReservations().add(res);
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

    public Reservation(Flight flight, Passenger passenger) {
        this.flight = flight;
        this.passenger = passenger;
        this.id = UUID.randomUUID().toString();
        this.status = ReservationStatus.PENDING;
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