import java.util.*;

 class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        flights.remove(f);
    }

    /**
     * Publish a flight for booking.
     * @param f The flight to be published.
     * @param now The current date and time.
     * @return true if the flight is successfully published; otherwise, false.
     */
    public boolean publishFlight(Flight f, Date now) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || f.getArrivalTime().before(f.getDepartureTime()) || f.getDepartureAirport().getId().equals(f.getArrialAirport().getId())) {
            return false;
        }
        f.setOpenForBooking(true);
        return true;
    }

    /**
     * Close an open flight.
     * @param flightId The ID of the flight to be closed.
     * @param now The current date and time.
     * @return true if the flight is successfully closed; otherwise, false.
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight f = flights.stream().filter(flight -> flightId.equals(flight.getId())).findFirst().orElse(null);
        if (f != null && f.isOpenForBooking() && f.getDepartureTime().after(now)) {
            f.setOpenForBooking(false);
            for (Reservation r : f.getReservations()) {
                if (r.getStatus().equals(ReservationStatus.CONFIRMED)) {
                    r.setStatus(ReservationStatus.CANCELED);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Search for flights based on origin, destination, and date.
     * @param origin The origin city.
     * @param dest The destination city.
     * @param date The departure date.
     * @return A list of flights matching the criteria.
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
                .filter(f -> f.getDepartureAirport().getServesForCities().contains(origin) && f.getArrialAirport().getServesForCities().contains(dest) && f.getDepartureTime().equals(date))
                .collect(Collectors.toList());
    }
}

 class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrialAirport;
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

    public Airport getArrialAirport() {
        return arrialAirport;
    }

    public void setArrialAirport(Airport arrialAirport) {
        this.arrialAirport = arrialAirport;
    }

    public List<Stopover> getStopovers() {
        return new ArrayList<>(stopovers);
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Add a stopover to a flight.
     * @param stop The stopover to be added.
     * @param now The current date and time.
     * @return true if the stopover is successfully added; otherwise, false.
     */
    public boolean addStopover(Stopover stop, Date now) {
        if (stop.getDepartureTime().after(stop.getArrivalTime()) || stop.getArrivalTime().after(getArrivalTime())) {
            return false;
        }
        stopovers.add(stop);
        return true;
    }

    /**
     * Remove a stopover from a flight.
     * @param stop The stopover to be removed.
     * @param now The current date and time.
     * @return true if the stopover is successfully removed; otherwise, false.
     */
    public boolean removeStopover(Stopover stop, Date now) {
        if (stopovers.remove(stop)) {
            return true;
        }
        return false;
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @return A list of confirmed reservation IDs.
     */
    public List<String> getConfirmedReservations() {
        return reservations.stream()
                .filter(r -> r.getStatus().equals(ReservationStatus.CONFIRMED))
                .map(Reservation::getId)
                .collect(Collectors.toList());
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

    public List<City> getServesForCities() {
        return new ArrayList<>(servesForCities);
    }

    public void addCity(City c) {
        servesForCities.add(c);
    }
}

 class City {
}

 class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    /**
     * Create a booking for passengers on a flight.
     * @param f The flight to be booked.
     * @param now The current date and time.
     * @param listOfPassengerNames The list of passenger names.
     * @return true if the booking is successfully created; otherwise, false.
     */
    public boolean addBooking(Flight f, Date now, List<String> listOfPassengerNames) {
        if (!f.isOpenForBooking() || f.getDepartureTime().before(now) || listOfPassengerNames.stream().distinct().count() != listOfPassengerNames.size()) {
            return false;
        }
        Booking booking = new Booking();
        for (String passengerName : listOfPassengerNames) {
            Passenger passenger = new Passenger();
            passenger.setName(passengerName);
            if (!booking.createReservation(f, passenger, now)) {
                return false;
            }
        }
        bookings.add(booking);
        return true;
    }

    /**
     * Confirm a reservation.
     * @param reservationID The reservation ID to be confirmed.
     * @param now The current date and time.
     * @return true if the reservation is successfully confirmed; otherwise, false.
     */
    public boolean confirm(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation r : booking.getReservations()) {
                if (r.getId().equals(reservationID)) {
                    if (!r.getFlight().isOpenForBooking() || r.getFlight().getDepartureTime().before(now)) {
                        return false;
                    }
                    r.setStatus(ReservationStatus.CONFIRMED);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancel a reservation.
     * @param reservationID The reservation ID to be canceled.
     * @param now The current date and time.
     * @return true if the reservation is successfully canceled; otherwise, false.
     */
    public boolean cancel(String reservationID, Date now) {
        for (Booking booking : bookings) {
            for (Reservation r : booking.getReservations()) {
                if (r.getId().equals(reservationID)) {
                    if (!r.getFlight().isOpenForBooking() || r.getFlight().getDepartureTime().before(now)) {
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

 class Passenger {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Booking {
    private String id = UUID.randomUUID().toString();
    private ReservationStatus status = ReservationStatus.PENDING;
    private Customer customer;
    private List<Reservation> reservations = new ArrayList<>();

    public String getId() {
        return id;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Create a reservation for a passenger on a flight.
     * @param f The flight to be booked.
     * @param passenger The passenger for the reservation.
     * @param now The current date and time.
     * @return true if the reservation is successfully created; otherwise, false.
     */
    public boolean createReservation(Flight f, Passenger passenger, Date now) {
        Reservation r = new Reservation();
        r.setStatus(ReservationStatus.PENDING);
        r.setPassenger(passenger);
        r.setFlight(f);
        r.setId(UUID.randomUUID().toString());
        reservations.add(r);
        return true;
    }
}

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

 class Reservation {
    private String id = UUID.randomUUID().toString();
    private ReservationStatus status;
    private Passenger passenger;
    private Flight flight;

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