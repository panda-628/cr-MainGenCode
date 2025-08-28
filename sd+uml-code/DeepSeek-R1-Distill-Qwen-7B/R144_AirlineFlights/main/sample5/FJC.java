import java.util.ArrayList;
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
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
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

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addStopover(Stopover stopover, Date now) {
        stopovers.add(stopover);
    }

    public void removeStopover(Stopover stopover, Date now) {
        stopovers.remove(stopover);
    }

    public List<Reservation> getConfirmedReservations() {
        return reservations;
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

    public List<City> getCities() {
        return cities;
    }

    public void addCity(City city) {
        cities.add(city);
    }
}

 class Customer {
    private List<Booking> bookings;

    public Customer() {
        this bookins = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Flight flight, Date now, List<String> passengerNames) {
        Flight flightCopy = new Flight(flight.getId(), flight.openForBooking, flight.departureTime, flight.arrivalTime,
                flight.departureAirport, flight.arrivalAirport, flight.stopovers, flight.reservations);
        Flight flightToAdd = flightCopy;
        Flight flightToAdd.addStopover(new Stopover(flightCopy.departureTime, flightCopy.arrivalTime, flightCopy.departureAirport));
        for (City city : passengerNames) {
            City cityToCreate = new City(city.toString());
            flightToAdd.addCity(cityToCreate);
        }
        flightToAdd.setReservations(new ArrayList<Reservation>());
        flightToAdd.setReservations(flightToAdd.getReservations());
        flightToAdd.setReservations(flightToAdd.getReservations());
        Flight flightToAddCopy = new Flight(flight.getId(), flight.openForBooking, flight.departureTime, flight.arrivalTime,
                flight.departureAirport, flight.arrivalAirport, flight.stopovers, flight.reservations);
        flightToAdd.addStopover(new Stopover(flightToAddCopy.departureTime, flightToAddCopy.arrivalTime,
                flightToAddCopy.departureAirport));
        Flight flightToAddCopy.addStopover(new Stopover(flightToAddCopy.departureTime, flightToAddCopy.arrivalTime,
                flightToAddCopy.departureAirport));
        for (City city : passengerNames) {
            City cityToCreate = new City(city.toString());
            flightToAddCopy.addCity(cityToCreate);
        }
        Flight flightToAddCopy.setReservations(new ArrayList<Reservation>());
        flightToAddCopy.setReservations(flightToAddCopy.getReservations());
        flightToAddCopy.setReservations(flightToAddCopy.getReservations());
        Flight flightToAddCopy.addStopover(new Stopover(flightToAddCopy.departureTime, flightToAddCopy.arrivalTime,
                flightToAddCopy.departureAirport));
        flightToAddCopy.addStopover(new Stopover(flightToAddCopy.departureTime, flightToAddCopy.arrivalTime,
                flightToAddCopy.departureAirport));
        for (City city : passengerNames) {
            City cityToCreate = new City(city.toString());
            flightToAddCopy.addCity(cityToCreate);
        }
        Flight flightToAddCopy.setReservations(new ArrayList<Reservation>());
        flightToAddCopy.setReservations(flightToAddCopy.getReservations());
        flightToAddCopy.setReservations(flightToAddCopy.getReservations());
        return flightToAddCopy;
    }

    public void confirm(ReservationID String, Date now) {
        // Implementation to confirm the reservation
    }

    public void cancel(ReservationID String, Date now) {
        // Implementation to cancel the reservation
    }
}

 class Booking {
    private Customer customer;
    private List<Reservation> reservations;

    public Booking(Customer customer, List<Reservation> reservations) {
        this.customer = customer;
        this.reservations = reservations;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void createReservation(Flight flight, Passenger passenger, Date now) {
        // Implementation to create a reservation
    }
}

 class Reservation {
    private String id;
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

    public Reservation(String id, int status, Passenger passenger, Flight flight) {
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