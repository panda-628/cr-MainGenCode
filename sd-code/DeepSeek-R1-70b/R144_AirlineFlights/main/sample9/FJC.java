import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Iterator;

/**
 * Represents an airport serving a city.
 */
class Airport {
    private String id;
    private City city;
    private String name;

public Airport() {
    }
    public Airport(String id, City city, String name) {
        this.id = id;
        this.city = city;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a city.
 */
class City {
    private String id;
    private String name;

public City() {
    }
    public City(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a stopover in a flight.
 */
class Stopover {
    private String arrivalTime;
    private String departureTime;
    private Airport airport;

public Stopover() {
    }
    public Stopover(String arrivalTime, String departureTime, Airport airport) {
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.airport = airport;
    }

    // Getters and Setters
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}

/**
 * Represents a passenger.
 */
class Passenger {
    private String id;
    private String name;

public Passenger() {
    }
    public Passenger(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a reservation for a passenger on a flight.
 */
class Reservation {
    private String id;
    private Passenger passenger;
    private String status; // "pending", "confirmed", "canceled"
    private Booking booking;

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, Passenger passenger, Booking booking) {
        this.id = id;
        this.passenger = passenger;
        this.status = "pending";
        this.booking = booking;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    /**
     * Confirms the reservation if the flight is still open and not departed.
     * @return true if confirmed successfully, false otherwise
     */
    public boolean confirm() {
        // Check if flight is open and not departed
        Flight flight = booking.getFlight();
        if (flight.getStatus().equals("open")) {
            this.status = "confirmed";
            return true;
        }
        return false;
    }

    /**
     * Cancels the reservation if the flight is still open and not departed.
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancel() {
        Flight flight = booking.getFlight();
        if (flight.getStatus().equals("open")) {
            this.status = "canceled";
            return true;
        }
        return false;
    }
}

/**
 * Represents a booking for a customer on a flight.
 */
class Booking {
    private String id;
    private Customer customer;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id, Customer customer, Flight flight) {
        this.id = id;
        this.customer = customer;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    /**
     * Adds a reservation to this booking.
     * @param reservation The reservation to add
     */
    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
    }
}

/**
 * Represents a customer who can make bookings.
 */
class Customer {
    private String id;
    private String name;

public Customer() {
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Represents a flight with its details and status.
 */
class Flight {
    private String id;
    private String status; // "open" or "closed"
    private String departureTime;
    private String arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;

    public Flight(String id, String departureTime, String arrivalTime,
                  Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.status = "open";
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
    }

    // Getters and Setters
public Flight() {
        this.status = "open";
        this.stopovers = new ArrayList<>();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }
    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }

    /**
     * Publishes the flight for booking if all conditions are met.
     * @return true if published successfully, false otherwise
     */
    public boolean publish() {
        try {
            // Validate timestamps
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date currentDate = new Date();
            Date departureDate = sdf.parse(this.departureTime);
            Date arrivalDate = sdf.parse(this.arrivalTime);

            if (departureDate.before(currentDate) || arrivalDate.before(currentDate)) {
                return false;
            }
            if (arrivalDate.before(departureDate)) {
                return false;
            }
            if (this.departureAirport.getId().equals(this.arrivalAirport.getId())) {
                return false;
            }
            this.status = "open";
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Adds a stopover to the flight.
     * @param stopover The stopover to add
     * @return true if added successfully, false otherwise
     */
    public boolean addStopover(Stopover stopover) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date flightDeparture = sdf.parse(this.departureTime);
            Date flightArrival = sdf.parse(this.arrivalTime);
            Date stopoverArrival = sdf.parse(stopover.getArrivalTime());
            Date stopoverDeparture = sdf.parse(stopover.getDepartureTime());

            if (stopoverArrival.before(flightDeparture) || stopoverDeparture.after(flightArrival)) {
                return false;
            }
            this.stopovers.add(stopover);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Removes a stopover from the flight.
     * @param stopover The stopover to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeStopover(Stopover stopover) {
        return this.stopovers.remove(stopover);
    }

    /**
     * Closes the flight and cancels all confirmed reservations.
     * @return true if closed successfully, false otherwise
     */
    public boolean close() {
        if (this.status.equals("open")) {
            this.status = "closed";
            // Cancel all confirmed reservations
            for (Reservation r : getReservations()) {
                if (r.getStatus().equals("confirmed")) {
                    r.cancel();
                }
            }
            return true;
        }
        return false;
    }

    private List<Reservation> getReservations() {
        List<Reservation> allReservations = new ArrayList<>();
        for (Booking booking : Bookings.getInstance().getAllBookings()) {
            if (booking.getFlight().getId().equals(this.id)) {
                allReservations.addAll(booking.getReservations());
            }
        }
        return allReservations;
    }

    /**
     * Retrieves all confirmed reservations for this flight.
     * @return List of reservation IDs, or null if none
     */
    public List<String> getConfirmedReservations() {
        if (!this.status.equals("open")) {
            return null;
        }
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation r : getReservations()) {
            if (r.getStatus().equals("confirmed")) {
                confirmedIds.add(r.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

/**
 * Represents an airline that manages flights and bookings.
 */
class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    // Getters and Setters
    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }

    /**
     * Publishes a flight for booking.
     * @param flight The flight to publish
     * @return true if published successfully, false otherwise
     */
    public boolean publishFlight(Flight flight) {
        return flight.publish();
    }
}

/**
 * Singleton class to manage all bookings.
 */
class Bookings {
    private static Bookings instance = new Bookings();
    private List<Booking> allBookings;

    private Bookings() {
        this.allBookings = new ArrayList<>();
    }

    public static Bookings getInstance() {
        return instance;
    }

    public List<Booking> getAllBookings() {
        return allBookings;
    }

    /**
     * Creates a new booking for a customer on a flight.
     * @param customer The customer making the booking
     * @param flight The flight to book
     * @param passengers List of passenger names
     * @return true if booking is created successfully, false otherwise
     */
    public boolean createBooking(Customer customer, Flight flight, List<Passenger> passengers) {
        try {
            // Check if flight is open and current time is before departure
            if (!flight.getStatus().equals("open")) {
                return false;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date currentDate = new Date();
            Date departureDate = sdf.parse(flight.getDepartureTime());
            if (currentDate.after(departureDate)) {
                return false;
            }

            // Check for duplicate passengers
            if (passengers.stream().map(Passenger::getName).distinct().count() != passengers.size()) {
                return false;
            }

            // Create a new booking
            Booking booking = new Booking(String.valueOf(allBookings.size() + 1), customer, flight);
            allBookings.add(booking);

            // Create reservations for each passenger
            for (Passenger p : passengers) {
                Reservation r = new Reservation(
                        String.valueOf(booking.getId()) + "_" + String.valueOf(passengers.indexOf(p)),
                        p,
                        booking
                );
                booking.addReservation(r);
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Example usage:
        City city1 = new City("C1", "New York");
        Airport airport1 = new Airport("A1", city1, "JFK");

        City city2 = new City("C2", "Los Angeles");
        Airport airport2 = new Airport("A2", city2, "LAX");

        Flight flight = new Flight(
                "F1",
                "2024-12-10 10:00:00",
                "2024-12-10 13:00:00",
                airport1,
                airport2
        );

        Airline airline = new Airline();
        airline.getFlights().add(flight);

        // Publish flight
        System.out.println("Flight published: " + airline.publishFlight(flight));

        Customer customer = new Customer("C1", "John Doe");
        Passenger p1 = new Passenger("P1", "Alice");
        Passenger p2 = new Passenger("P2", "Bob");

        Bookings bookings = Bookings.getInstance();
        boolean bookingCreated = bookings.createBooking(customer, flight, List.of(p1, p2));
        System.out.println("Booking created: " + bookingCreated);

        // Confirm a reservation
        Booking booking = bookings.getAllBookings().get(0);
        Reservation reservation = booking.getReservations().get(0);
        System.out.println("Reservation confirmed: " + reservation.confirm());
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:19:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
