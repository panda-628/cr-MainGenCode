package airline management system;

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

    public void addFlight(Fight flight) {
        // Implementation to check flight validity before adding
    }

    public void removeFlight(Fight flight) {
        // Implementation to check flight existence before removing
    }

    public boolean publishFlight(Fight flight, Date now) {
        // Validate flight details and add to flights list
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

    public Flight(String id, boolean openForBooking, Date departureTime, Date arrivalTime,
                 Airport departureAirport, Airport arrivalAirport, List<Stopover> stopovers,
                 List<Reservation> reservations) {
        this.id = id;
        this.openForBooking = openForBooking;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = stopovers;
        this.reservations = reservations;
    }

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

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public void addStopover(Stopover stopover, Date now) {
        // Implementation to add stopover if valid
    }

    public void removeStopover(Stopover stopover, Date now) {
        // Implementation to remove stopover if valid
    }

    public List<Reservation> getConfirmedReservations() {
        return this.reservations;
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
    private List<City> cities;

    public Airport() {
        this.id = "";
        this.cities = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<City> getServesForCities() {
        return cities;
    }

    public void addCity(City city) {
        this.cities.add(city);
    }
}

 class Customer {
    private List<Booking> bookings;

    public Customer() {
        this bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Flight flight, Date now, List<String> passengerNames) {
        // Implementation to check passengers are unique and before departure
    }

    public void confirm(Reservation reservation, Date now) {
        // Implementation to confirm reservation
    }

    public void cancel(Reservation reservation, Date now) {
        // Implementation to cancel reservation
    }
}

 class Passenger {
    private String name;

    public Passenger() {
        this.name = "";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Booking {
    private String id;
    private Reservation status;
    private Passenger passenger;
    private Flight flight;

    public Booking(String id, Reservation status, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Reservation getStatus() {
        return status;
    }

    public void setStatus(Reservation status) {
        this.status = status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void getPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void getFlight(Flight flight) {
        this.flight = flight;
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

    public Reservation(String id, ReservationStatus status, Passenger passenger, Flight flight) {
        this.id = id;
        this.status = status;
        this.passenger = passenger;
        this.flight = flight;
    }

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

    public void getPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void getFlight(Flight flight) {
        this.flight = flight;
    }
}