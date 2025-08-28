import java.util.*;
import java.util.stream.Collectors;

class City {}

class Airport {
    private String id;
    private List<City> servesForCities = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<City> getCities() {
        return servesForCities;
    }

    public void addCity(City city) {
        servesForCities.add(city);
    }
}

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
    private List<Reservation> reservations = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Creates a reservation for a passenger on a flight and adds it to the booking.
     * 
     * @param flight The flight for the reservation
     * @param passengerName Name of the passenger
     * @return true if reservation was successfully created, false otherwise
     */
    public boolean createReservation(Flight flight, String passengerName) {
        Passenger passenger = new Passenger(passengerName);
        String reservationId = UUID.randomUUID().toString();
        Reservation reservation = new Reservation(reservationId, passenger, flight);
        reservations.add(reservation);
        flight.addReservation(reservation);
        return true;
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

class Flight {
    private String id;
    private boolean openForBooking;
    private Date departureTime;
    private Date arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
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

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    /**
     * Checks if a passenger is already booked on this flight (excluding canceled reservations).
     * 
     * @param passengerName Name of passenger to check
     * @return true if passenger is booked, false otherwise
     */
    public boolean hasPassenger(String passengerName) {
        return reservations.stream()
            .filter(r -> r.getStatus() != ReservationStatus.CANCELED)
            .anyMatch(r -> r.getPassenger().getName().equals(passengerName));
    }

    /**
     * Validates the sequence of stopovers including flight departure and arrival times.
     * 
     * @param stops List of stopovers to validate
     * @return true if sequence is valid, false otherwise
     */
    private boolean validateStopoverSequence(List<Stopover> stops) {
        Date current = this.departureTime;
        for (Stopover s : stops) {
            if (s.getArrivalTime().before(current) || s.getDepartureTime().before(s.getArrivalTime())) {
                return false;
            }
            current = s.getDepartureTime();
        }
        return !current.after(this.arrivalTime);
    }

    /**
     * Adds a stopover to the flight after validating constraints.
     * 
     * @param stopover Stopover to add
     * @param now Current timestamp
     * @return true if stopover was added, false otherwise
     * @throws IllegalArgumentException if airport has no associated cities
     */
    public boolean addStopover(Stopover stopover, Date now) {
        if (now.after(departureTime)) return false;
        if (stopover.getAirport().getCities().isEmpty()) {
            throw new IllegalArgumentException("Stopover airport must serve at least one city");
        }
        if (stopover.getArrivalTime().after(stopover.getDepartureTime())) {
            return false;
        }

        List<Stopover> newStops = new ArrayList<>(stopovers);
        newStops.add(stopover);
        newStops.sort(Comparator.comparing(Stopover::getArrivalTime));

        if (!validateStopoverSequence(newStops)) return false;

        stopovers.add(stopover);
        return true;
    }

    /**
     * Removes a stopover from the flight after validating constraints.
     * 
     * @param stopover Stopover to remove
     * @param now Current timestamp
     * @return true if stopover was removed, false otherwise
     */
    public boolean removeStopover(Stopover stopover, Date now) {
        if (now.after(departureTime)) return false;

        List<Stopover> newStops = new ArrayList<>(stopovers);
        if (!newStops.remove(stopover)) return false;

        newStops.sort(Comparator.comparing(Stopover::getArrivalTime));
        if (!validateStopoverSequence(newStops)) return false;

        stopovers.remove(stopover);
        return true;
    }

    /**
     * Retrieves confirmed reservation IDs for this flight.
     * 
     * @return List of reservation IDs if flight is open and reservations exist, null otherwise
     */
    public List<String> getConfirmedReservations() {
        if (!openForBooking) return null;
        
        List<String> ids = reservations.stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .map(Reservation::getId)
            .collect(Collectors.toList());
            
        return ids.isEmpty() ? null : ids;
    }
}

class Customer {
    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Creates a booking for passengers on a flight.
     * 
     * @param flight Flight to book
     * @param now Current timestamp
     * @param passengerNames List of passenger names
     * @return true if booking was created, false otherwise
     * @throws IllegalArgumentException if duplicate passengers in request
     */
    public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
        if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        if (new HashSet<>(passengerNames).size() != passengerNames.size()) {
            throw new IllegalArgumentException("Duplicate passengers in booking request");
        }
        if (passengerNames.stream().anyMatch(flight::hasPassenger)) {
            return false;
        }

        Booking booking = new Booking(this);
        bookings.add(booking);
        
        for (String name : passengerNames) {
            booking.createReservation(flight, name);
        }
        return true;
    }

    /**
     * Confirms a reservation.
     * 
     * @param reservationId ID of reservation to confirm
     * @param now Current timestamp
     * @return true if confirmed, false otherwise
     */
    public boolean confirm(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CONFIRMED, now);
    }

    /**
     * Cancels a reservation.
     * 
     * @param reservationId ID of reservation to cancel
     * @param now Current timestamp
     * @return true if canceled, false otherwise
     */
    public boolean cancel(String reservationId, Date now) {
        return updateReservationStatus(reservationId, ReservationStatus.CANCELED, now);
    }

    private boolean updateReservationStatus(String reservationId, ReservationStatus status, Date now) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null) return false;
        
        Flight flight = reservation.getFlight();
        if (now.after(flight.getDepartureTime()) || !flight.isOpenForBooking()) {
            return false;
        }
        
        reservation.setStatus(status);
        return true;
    }

    private Reservation findReservation(String reservationId) {
        return bookings.stream()
            .flatMap(b -> b.getReservations().stream())
            .filter(r -> r.getId().equals(reservationId))
            .findFirst()
            .orElse(null);
    }
}

class Airline {
    private List<Flight> flights = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    /**
     * Publishes a flight for booking after validation.
     * 
     * @param flight Flight to publish
     * @param now Current timestamp
     * @return true if published, false otherwise
     */
    public boolean publishFlight(Flight flight, Date now) {
        if (flight.isOpenForBooking()) return false;
        if (flight.getDepartureTime().after(flight.getArrivalTime())) return false;
        if (now.after(flight.getDepartureTime())) return false;
        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) return false;
        
        flight.setOpenForBooking(true);
        return true;
    }

    /**
     * Closes an open flight and cancels confirmed reservations.
     * 
     * @param flightId ID of flight to close
     * @param now Current timestamp
     * @return true if closed, false otherwise
     */
    public boolean closeFlight(String flightId, Date now) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
            return false;
        }
        
        flight.getReservations().stream()
            .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
            .forEach(r -> r.setStatus(ReservationStatus.CANCELED));
            
        flight.setOpenForBooking(false);
        return true;
    }

    private Flight findFlightById(String flightId) {
        return flights.stream()
            .filter(f -> f.getId().equals(flightId))
            .findFirst()
            .orElse(null);
    }

    /**
     * Searches flights by origin, destination, and date.
     * 
     * @param origin Origin airport ID
     * @param dest Destination airport ID
     * @param date Departure date
     * @return List of matching flights
     */
    public List<Flight> searchFlights(String origin, String dest, Date date) {
        return flights.stream()
            .filter(f -> f.isOpenForBooking())
            .filter(f -> f.getDepartureAirport().getId().equals(origin))
            .filter(f -> f.getArrivalAirport().getId().equals(dest))
            .filter(f -> isSameDay(f.getDepartureTime(), date))
            .collect(Collectors.toList());
    }

    private boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(date1);
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }
}