import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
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

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

class City {
    // Additional properties can be added as needed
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

    public void setStatus(ReservationStatus s) {
        this.status = s;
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

    public boolean createReservation(Flight flight, String passengerName, Date now) {
        if (flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
            Reservation reservation = new Reservation(generateUniqueId(), new Passenger(passengerName), flight);
            reservations.add(reservation);
            flight.addReservation(reservation);
            return true;
        }
        return false;
    }

    private String generateUniqueId() {
        return "RES" + System.currentTimeMillis(); // Simplified unique ID generation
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

    public boolean addBooking(Flight flight, Date now, List<String> listOfPassengerNames) {
        Booking booking = new Booking(this);
        for (String name : listOfPassengerNames) {
            if (!booking.createReservation(flight, name, now)) {
                return false; // If any reservation fails, return false.
            }
        }
        bookings.add(booking);
        return true;
    }

    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking()) {
                    reservation.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false; // Reservation not found or flight is not open
    }

    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationID) && reservation.getFlight().isOpenForBooking()) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                    return true;
                }
            }
        }
        return false; // Reservation not found or flight is not open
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

    public void close() {
        this.openForBooking = false;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public boolean addStopover(Stopover stop, Date now) {
        // Check if time constraints are satisfied
        // Simplified logic
        if (stop.getDepartureTime().after(now) && stop.getDepartureTime().before(arrivalTime) && 
            stop.getAirport() != departureAirport && stop.getAirport() != arrivalAirport) {
            stopovers.add(stop);
            return true;
        }
        return false;
    }

    public boolean removeStopover(Stopover stop) {
        return stopovers.remove(stop);
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation reservation : reservations) {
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

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    public boolean publishFlight(Flight f, Date now) {
        // Check if the flight has valid timestamps and route integrity
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (f.getDepartureTime().after(now) && f.getArrivalTime().after(f.getDepartureTime()) &&
            !f.getDepartureAirport().equals(f.getArrivalAirport()) && f.isOpenForBooking()) {
            f.close(); // Mark the flight as published
            return true;
        }
        return false;
    }

    public boolean closeFlight(String flightId, Date now) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking() && now.before(flight.getDepartureTime())) {
                flight.close();
                // Cancel all confirmed reservations
                for (Reservation reservation : flight.getReservations()) {
                    if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                        reservation.setStatus(ReservationStatus.CANCELED);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        List<Flight> availableFlights = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.isOpenForBooking() && flight.getDepartureAirport().getId().equals(origin) && 
                flight.getArrivalAirport().getId().equals(dest) && date.equals(flight.getDepartureTime())) {
                availableFlights.add(flight);
            }
        }
        return availableFlights;
    }
}