import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
    // Implementation as needed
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
        this.servesForCities.add(city);
    }
}

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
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
        Reservation reservation = new Reservation(java.util.UUID.randomUUID().toString(), passenger, flight);
        if (flight.getReservations().contains(reservation)) {
            return false;
        }
        this.reservations.add(reservation);
        flight.getReservations().add(reservation);
        return true;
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
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        Booking booking = new Booking(this);
        for (String name : passengerNames) {
            Passenger passenger = new Passenger(name);
            if (!booking.createReservation(flight, passenger, now)) {
                return false;
            }
        }
        this.bookings.add(booking);
        return true;
    }

    public boolean confirm(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationId)) {
                    if (now.after(reservation.getFlight().getDepartureTime())) {
                        return false;
                    }
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancel(String reservationId, Date now) {
        for (Booking booking : this.bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationId)) {
                    if (now.after(reservation.getFlight().getDepartureTime())) {
                        return false;
                    }
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false;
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
        if (now.after(this.departureTime)) {
            return false;
        }
        if (stopover.getArrivalTime().before(stopover.getDepartureTime()) ||
            stopover.getDepartureTime().before(this.departureTime) ||
            stopover.getArrivalTime().after(this.arrivalTime)) {
            return false;
        }
        this.stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(this.departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
    }

    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation reservation : this.reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmed.add(reservation);
            }
        }
        return confirmed;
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
        this.flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        this.flights.remove(flight);
    }

    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) {
            return false;
        }
        if (now.after(flight.getDepartureTime()) || flight.getDepartureTime().after(flight.getArrivalTime())) {
            return false;
        }
        if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
            return false;
        }
        flight.setOpenForBooking(true);
        return true;
    }

    public boolean closeFlight(String flightId, Date now) {
        Flight flight = getFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking()) {
            return false;
        }
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        flight.setOpenForBooking(false);
        for (Reservation reservation : flight.getConfirmedReservations()) {
            reservation.setStatus(ReservationStatus.CANCELED);
        }
        return true;
    }

    public List<Reservation> getConfirmedReservationsForFlight(String flightId) {
        Flight flight = getFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking()) {
            return null;
        }
        return flight.getConfirmedReservations();
    }

    private Flight getFlightById(String id) {
        for (Flight flight : this.flights) {
            if (flight.getId().equals(id)) {
                return flight;
            }
        }
        return null;
    }
}