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

    /**
     * Publish a flight for booking if it meets all conditions.
     * @param flight The flight to publish.
     * @param now The current date/time.
     * @return true if successful, false otherwise.
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.getDepartureTime() == null || flight.getArrivalTime() == null) {
            return false;
        }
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
        Flight flight = getFlightById(flightId);
        if (flight == null) {
            return false;
        }
        if (!flight.isOpenForBooking()) {
            return false;
        }
        if (now.after(flight.getDepartureTime())) {
            return false;
        }
        flight.setOpenForBooking(false);
        for (Reservation res : flight.getConfirmedReservations()) {
            res.setStatus(ReservationStatus.CANCELED);
        }
        return true;
    }

    private Flight getFlightById(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId)) {
                return flight;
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
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id) {
        this.id = id;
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
        if (stopover.getArrivalTime().after(arrivalTime)) {
            return false;
        }
        if (stopover.getDepartureTime().before(departureTime)) {
            return false;
        }
        this.stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(departureTime)) {
            return false;
        }
        return this.stopovers.remove(stopover);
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
        for (String name : passengerNames) {
            if (flight.getReservations().stream()
                    .anyMatch(res -> res.getPassenger().getName().equals(name))) {
                return false;
            }
            booking.createReservation(flight, name, now);
        }
        this.bookings.add(booking);
        return true;
    }

    public boolean confirm(String reservationId, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    if (now.after(res.getFlight().getDepartureTime())) {
                        return false;
                    }
                    if (!res.getFlight().isOpenForBooking()) {
                        return false;
                    }
                    res.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancel(String reservationId, Date now) {
        for (Booking booking : bookings) {
            for (Reservation res : booking.getReservations()) {
                if (res.getId().equals(reservationId)) {
                    if (now.after(res.getFlight().getDepartureTime())) {
                        return false;
                    }
                    if (!res.getFlight().isOpenForBooking()) {
                        return false;
                    }
                    res.setStatus(ReservationStatus.CANCELED);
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
    private List<Reservation> reservations;

    public Booking(Customer customer) {
        this.customer = customer;
        this.reservations = new ArrayList<>();
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public boolean createReservation(Flight flight, String passengerName, Date now) {
        Passenger passenger = new Passenger(passengerName);
        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID().toString());
        reservation.setPassenger(passenger);
        reservation.setFlight(flight);
        reservation.setStatus(ReservationStatus.PENDING);
        this.reservations.add(reservation);
        flight.getReservations().add(reservation);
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