import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

enum ReservationStatus {
    PENDING, CONFIRMED, CANCELED
}

class Airport {
    private String id;
    private Set<String> cities;

public Airport() {
        this.cities = new HashSet<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getCities() {
        return cities;
    }

    public void addCity(String city) {
        cities.add(city);
    }

    public void removeCity(String city) {
        cities.remove(city);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Airport airport = (Airport) obj;
        return id.equals(airport.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

class Stopover {
    private Airport airport;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime arrivalTime, LocalDateTime departureTime) {
        this.airport = airport;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Stopover stopover = (Stopover) obj;
        return airport.equals(stopover.airport) &&
               arrivalTime.equals(stopover.arrivalTime) &&
               departureTime.equals(stopover.departureTime);
    }

    @Override
    public int hashCode() {
        int result = airport.hashCode();
        result = 31 * result + arrivalTime.hashCode();
        result = 31 * result + departureTime.hashCode();
        return result;
    }
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean isOpen;
    private List<Reservation> reservations;
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.isOpen = false; // Initially closed
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
    }

public Flight() {
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public boolean addStopover(Stopover stopover) {
        return stopovers.add(stopover);
    }

    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    public boolean hasPassenger(String passengerName) {
        for (Reservation r : reservations) {
            ReservationStatus status = r.getStatus();
            if (r.getPassengerName().equals(passengerName) && 
                (status == ReservationStatus.PENDING || status == ReservationStatus.CONFIRMED)) {
                return true;
            }
        }
        return false;
    }

    public boolean isStopoverValid(Stopover stopover) {
        return departureTime.isBefore(stopover.getArrivalTime()) &&
               stopover.getArrivalTime().isBefore(stopover.getDepartureTime()) &&
               stopover.getDepartureTime().isBefore(arrivalTime);
    }
}

class Reservation {
    private String id;
    private Flight flight;
    private Booking booking;
    private String passengerName;
    private ReservationStatus status;

public Reservation() {
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String id, Flight flight, Booking booking, String passengerName) {
        this.id = id;
        this.flight = flight;
        this.booking = booking;
        this.passengerName = passengerName;
        this.status = ReservationStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

class Booking {
    private String id;
    private String customerName;
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(String id, String customerName, Flight flight) {
        this.id = id;
        this.customerName = customerName;
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }
}

 class Airline {
    private List<Flight> flights;
    private List<Airport> airports;
    private List<Booking> bookings;
    private int nextBookingId = 1;
    private int nextReservationId = 1;

    public Airline() {
        this.flights = new ArrayList<>();
        this.airports = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public List<Airport> getAirports() {
        return airports;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addAirport(Airport airport) {
        airports.add(airport);
    }

    public Flight findFlightById(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId)) {
                return flight;
            }
        }
        return null;
    }

    public Reservation findReservationById(String reservationId) {
        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getId().equals(reservationId)) {
                    return reservation;
                }
            }
        }
        return null;
    }

    /**
     * Publishes a flight for booking after validating timestamps, temporal consistency, and route integrity.
     * 
     * @param flightId The unique ID of the flight to publish.
     * @return true if the flight is successfully published; false otherwise.
     */
    public boolean publishFlight(String flightId) {
        Flight flight = findFlightById(flightId);
        if (flight == null || flight.isOpen()) {
            return false; // Flight not found or already open
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime departureTime = flight.getDepartureTime();
        LocalDateTime arrivalTime = flight.getArrivalTime();

        if (!now.isBefore(departureTime) || !departureTime.isBefore(arrivalTime)) {
            return false; // Temporal consistency check failed
        }

        if (flight.getDepartureAirport().equals(flight.getArrivalAirport())) {
            return false; // Route integrity check failed
        }

        flight.setOpen(true);
        return true;
    }

    /**
     * Creates a booking for passengers on a flight after validating flight status and passenger duplicates.
     * 
     * @param flightId The unique ID of the flight to book.
     * @param customerName The name of the customer making the booking.
     * @param passengerNames List of passenger names for the booking.
     * @return true if the booking is successfully created; false otherwise.
     */
    public boolean createBooking(String flightId, String customerName, List<String> passengerNames) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpen()) {
            return false; // Flight not found or closed
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false; // Flight has departed
        }

        Set<String> uniqueNames = new HashSet<>(passengerNames);
        if (uniqueNames.size() != passengerNames.size()) {
            return false; // Duplicate passenger names in the list
        }

        for (String passenger : passengerNames) {
            if (flight.hasPassenger(passenger)) {
                return false; // Passenger already booked on this flight
            }
        }

        String bookingId = "B" + nextBookingId++;
        Booking booking = new Booking(bookingId, customerName, flight);
        bookings.add(booking);

        for (String passenger : passengerNames) {
            String reservationId = "R" + nextReservationId++;
            Reservation reservation = new Reservation(reservationId, flight, booking, passenger);
            booking.addReservation(reservation);
            flight.addReservation(reservation);
        }

        return true;
    }

    /**
     * Confirms or cancels an existing reservation after validating flight status.
     * 
     * @param reservationId The unique ID of the reservation to update.
     * @param confirm true to confirm the reservation; false to cancel it.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        Reservation reservation = findReservationById(reservationId);
        if (reservation == null) {
            return false;
        }

        Flight flight = reservation.getFlight();
        LocalDateTime now = LocalDateTime.now();

        if (!flight.isOpen() || !now.isBefore(flight.getDepartureTime())) {
            return false; // Flight closed or departed
        }

        if (confirm) {
            if (reservation.getStatus() == ReservationStatus.PENDING) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                return true;
            }
            return false; // Only pending reservations can be confirmed
        } else {
            if (reservation.getStatus() == ReservationStatus.PENDING || 
                reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
                return true;
            }
            return false; // Only pending/confirmed reservations can be canceled
        }
    }

    /**
     * Closes an open flight and cancels all confirmed reservations.
     * 
     * @param flightId The unique ID of the flight to close.
     * @return true if the flight is successfully closed; false otherwise.
     */
    public boolean closeFlight(String flightId) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpen()) {
            return false; // Flight not found or already closed
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false; // Flight has departed
        }

        flight.setOpen(false);
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }

        return true;
    }

    /**
     * Retrieves all confirmed reservation IDs for a specific flight.
     * 
     * @param flightId The unique ID of the flight.
     * @return List of confirmed reservation IDs; null if the flight is invalid or closed.
     */
    public List<String> retrieveConfirmedReservations(String flightId) {
        Flight flight = findFlightById(flightId);
        if (flight == null || !flight.isOpen()) {
            return null;
        }

        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : flight.getReservations()) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                confirmedIds.add(reservation.getId());
            }
        }

        return confirmedIds.isEmpty() ? null : confirmedIds;
    }

    /**
     * Adds or deletes a stopover on a flight after validating times and airport integrity.
     * 
     * @param flightId The unique ID of the flight.
     * @param stopover The stopover to add or delete.
     * @param isAdd true to add the stopover; false to delete it.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addOrDeleteStopover(String flightId, Stopover stopover, boolean isAdd) {
        Flight flight = findFlightById(flightId);
        if (flight == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(flight.getDepartureTime())) {
            return false; // Flight has departed
        }

        Airport airport = stopover.getAirport();
        if (!airports.contains(airport) || airport.getCities().isEmpty()) {
            return false; // Airport not valid or serves no cities
        }

        if (isAdd) {
            if (!flight.isStopoverValid(stopover)) {
                return false; // Stopover times invalid
            }
            return flight.addStopover(stopover);
        } else {
            return flight.removeStopover(stopover);
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:50:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
