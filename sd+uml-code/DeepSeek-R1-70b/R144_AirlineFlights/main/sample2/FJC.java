import java.util.*;
import java.util.stream.Collectors;

// Enum for reservation status
enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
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

class City {
    // Implementation if needed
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

    public void addCity(City city) {
        servesForCities.add(city);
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

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, Passenger passenger, Flight flight) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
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

    public boolean createReservation(Flight flight, Passenger passenger, Date now) {
        Reservation reservation = new Reservation(UUID.randomUUID().toString(), passenger, flight);
        if (!flight.getReservations().contains(reservation)) {
            flight.getReservations().add(reservation);
            reservations.add(reservation);
            return true;
        }
        return false;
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

    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking()) {
            return false;
        }

        if (now.after(flight.getDepartureTime())) {
            return false;
        }

        Booking booking = new Booking(this);
        List<Passenger> passengers = passengerNames.stream()
                .map(Passenger::new)
                .collect(Collectors.toList());

        for (Passenger p : passengers) {
            if (!booking.createReservation(flight, p, now)) {
                return false;
            }
        }

        bookings.add(booking);
        return true;
    }

    public boolean confirm(String reservationId, Date now) {
        for (Booking booking : bookings) {
            for (Reservation r : booking.getReservations()) {
                if (r.getId().equals(reservationId)) {
                    if (now.after(r.getFlight().getDepartureTime())) {
                        return false;
                    }
                    r.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancel(String reservationId, Date now) {
        for (Booking booking : bookings) {
            for (Reservation r : booking.getReservations()) {
                if (r.getId().equals(reservationId)) {
                    if (now.after(r.getFlight().getDepartureTime())) {
                        return false;
                    }
                    r.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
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

    public Flight(String id, Date departureTime, Date arrivalTime,
                  Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.openForBooking = true;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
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

    public boolean addStopover(Stopover stopover, Date now) {
        if (now.after(departureTime)) {
            return false;
        }

        if (stopover.getDepartureTime().before(departureTime) ||
                stopover.getArrivalTime().after(arrivalTime)) {
            return false;
        }

        if (stopover.getAirport().getCities().isEmpty()) {
            return false;
        }

        stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(departureTime)) {
            return false;
        }

        return stopovers.remove(stopover);
    }

    public List<Reservation> getConfirmedReservations() {
        return reservations.stream()
                .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
                .collect(Collectors.toList());
    }
}

class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    public boolean publishFlight(Flight flight, Date now) {
        if (!flight.isOpenForBooking()) {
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

    public boolean closeFlight(String flightId, Date now) {
        Flight flight = flights.stream()
                .filter(f -> f.getId().equals(flightId))
                .findFirst()
                .orElse(null);

        if (flight == null || !flight.isOpenForBooking()) {
            return false;
        }

        if (now.after(flight.getDepartureTime())) {
            return false;
        }

        flight.setOpenForBooking(false);

        List<Reservation> confirmed = flight.getConfirmedReservations();
        for (Reservation r : confirmed) {
            r.setStatus(ReservationStatus.CANCELED);
        }

        return true;
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
                .filter(flight -> {
                    Airport dep = flight.getDepartureAirport();
                    Airport arr = flight.getArrivalAirport();
                    return dep.getCities().stream().anyMatch(c -> c.toString().contains(origin)) &&
                           arr.getCities().stream().anyMatch(c -> c.toString().contains(dest)) &&
                           new java.sql.Date(flight.getDepartureTime().getTime()).toLocalDate()
                                   .equals(new java.sql.Date(date.getTime()).toLocalDate());
                })
                .collect(Collectors.toList());
    }

    public List<String> retrieveConfirmedReservations(String flightId) {
        Flight flight = flights.stream()
                .filter(f -> f.getId().equals(flightId))
                .findFirst()
                .orElse(null);

        if (flight == null || !flight.isOpenForBooking()) {
            return null;
        }

        List<String> reservationIds = new ArrayList<>();
        for (Reservation r : flight.getReservations()) {
            if (r.getStatus() == ReservationStatus.CONFIRMED) {
                reservationIds.add(r.getId());
            }
        }

        return reservationIds.isEmpty() ? null : reservationIds;
    }
}