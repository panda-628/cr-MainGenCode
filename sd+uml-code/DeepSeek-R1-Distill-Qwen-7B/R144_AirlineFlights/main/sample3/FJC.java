import java.util.ArrayList;
import java.util.List;
import java.util.Date;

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

    public boolean removeFlight(Flight flight) {
        flights.remove(flight);
        return true;
    }

    public boolean publishFlight(Flight flight, Date now) {
        // Check flight validity and add to list
        return true;
    }

    public boolean closeFlight(String flightId, Date now) {
        // Remove flight by ID and mark as closed
        return true;
    }

    public List<Flight> searchFlights(String origin, String dest, Date date) {
        // Filter flights based on criteria
        return new ArrayList<>();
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

    public Flight(String id, boolean openForBooking, Date departureTime, Date arrivalTime, Airport departureAirport, Airport arrivalAirport, List<Stopover> stopovers, List<Reservation> reservations) {
        this.id = id;
        this.openForBooking = openForBooking;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = stopovers;
        this.reservations = reservations;
    }

    public boolean addStopover(Stopover stopover, Date now) {
        // Add stopover if valid
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        // Remove stopover if valid
        return true;
    }

    public List<Reservation> getConfirmedReservations() {
        // Return confirmed reservations
        return new ArrayList<>();
    }
}

 class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private Airport airport;

    public Stopover(Date d, Date a, Airport airport) {
        this.departureTime = d;
        this.arrivalTime = a;
        this.airport = airport;
    }

    public boolean addStopover(Stopover stopover, Date now) {
        // Add stopover if valid
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        // Remove stopover if valid
        return true;
    }
}

 class Airport {
    private String id;
    private List<City> cities;

    public Airport(String id, List<City> cities) {
        this.id = id;
        this.cities = cities;
    }
}

 class City {
    private String name;

    public City(String name) {
        this.name = name;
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

    public void addBooking(Flight flight, Date now, List<String> passengers) {
        // Add booking if valid
        return true;
    }

    public boolean confirmReservation(Reservation res, Date now) {
        // Confirm reservation
        return true;
    }

    public boolean cancelReservation(Reservation res, Date now) {
        // Cancel reservation
        return true;
    }
}

 class Passenger {
    private String name;

    public Passenger(String name) {
        this.name = name;
    }
}

 class Booking {
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public boolean createReservation(Flight flight, Passenger passenger, Date now) {
        // Create reservation if valid
        return true;
    }

    public List<Reservation> getReservations() {
        return reservations;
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

    public Reservation(String id, ReservationStatus status, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
    }

    public void getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}