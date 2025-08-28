import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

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

    public boolean publishFlight(Flight flight, Date now) {
        if (!flight.isOpenForBooking()) {
            return false; // Flight not open for booking
        }
        if (!flight.validateFlightTimes(now)) {
            return false; // Invalid times or temporal inconsistency
        }
        flight.setOpenForBooking(true);
        return true;
    }

    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && flight.getDepartureTime().after(now)) {
                flight.setOpenForBooking(false);
                flight.cancelConfirmedReservations();
                return true;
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

    public Flight(String id, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.openForBooking = false;
    }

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

    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(now) && stop.getArrivalTime().before(arrivalTime) &&
                stop.getArrivalTime().after(departureTime) &&
                !departureAirport.equals(stop.getAirport()) && !arrivalAirport.equals(stop.getAirport())) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    public boolean removeStopover(Stopover stop) {
        return stopovers.remove(stop);
    }

    public boolean validateFlightTimes(Date now) {
        // Validate that currentTime < departureTime < arrivalTime
        if (departureTime.before(now) || arrivalTime.before(departureTime) || 
            departureAirport.equals(arrivalAirport)) {
            return false;
        }
        return true;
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

    public void cancelConfirmedReservations() {
        for (Reservation res : reservations) {
            if (res.getStatus() == ReservationStatus.CONFIRMED) {
                res.setStatus(ReservationStatus.CANCELED);
            }
        }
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

class City {
    // City implementation can be defined here
}

class Customer {
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String passengerName : listOfPassengerNames) {
            if (!booking.createReservation(flight, passengerName, now)) {
                return false; // Duplicate passenger or other issue
            }
        }
        bookings.add(booking);
        return true;
    }

    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            if (booking.confirmReservation(reservationID, now)) {
                return true;
            }
        }
        return false;
    }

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
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public boolean createReservation(Flight flight, String passengerName, Date now) {
        Passenger passenger = new Passenger(passengerName);
        Reservation reservation = new Reservation(passenger, flight);
        if (reservations.stream().noneMatch(res -> res.getPassenger().getName().equals(passengerName))) {
            reservations.add(reservation);
            return true;
        }
        return false; // Duplicate passenger
    }

    public boolean confirmReservation(String reservationID, Date now) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationID) && res.getFlight().isOpenForBooking() && 
                res.getFlight().getDepartureTime().after(now)) {
                res.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }

    public boolean cancelReservation(String reservationID, Date now) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationID) && res.getFlight().isOpenForBooking() &&
                res.getFlight().getDepartureTime().after(now)) {
                res.setStatus(ReservationStatus.CANCELED);
                return true;
            }
        }
        return false;
    }
}

class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(Passenger passenger, Flight flight) {
        this.passenger = passenger;
        this.flight = flight;
        this.id = generateId(); // Assume a method to generate unique ID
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

    private String generateId() {
        // Implementation to generate a unique ID for the reservation
        return String.valueOf(System.currentTimeMillis()); // Example ID generation
    }
}