import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

 class AirlineSystem {

    // Enum for reservation status
 enum ReservationStatus {
        PENDING,
        CONFIRMED,
        CANCELED
    }

    // Passenger class
    public static class Passenger {
        private String name;

        public Passenger(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    // Airport class
    public static class Airport {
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

    // City class
    public static class City {
        private String name;

        public City(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    // Stopover class
    public static class Stopover {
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

    // Flight class
    public static class Flight {
        private String id;
        private boolean openForBooking;
        private Date departureTime;
        private Date arrivalTime;
        private Airport departureAirport;
        private Airport arrivalAirport;
        private List<Stopover> stopovers;
        private List<Reservation> reservations;

        public Flight(String id, Date departureTime, Date arrivalTime,
                      Airport departureAirport, Airport arrivalAirport) {
            this.id = id;
            this.openForBooking = false;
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

        /**
         * Adds a stopover to the flight if it fits within the schedule.
         * @param stop The stopover to add
         * @param now Current date
         * @return true if added successfully, false otherwise
         */
        public boolean addStopover(Stopover stop, Date now) {
            if (now.after(departureTime)) {
                return false;
            }
            if (stop.getDepartureTime().before(departureTime) ||
                stop.getArrivalTime().after(arrivalTime)) {
                return false;
            }
            if (stop.getAirport().getCities().isEmpty()) {
                return false;
            }
            stopovers.add(stop);
            return true;
        }

        /**
         * Removes a stopover from the flight.
         * @param stop The stopover to remove
         * @param now Current date
         * @return true if removed successfully, false otherwise
         */
        public boolean removeStopover(Stopover stop, Date now) {
            if (now.after(departureTime)) {
                return false;
            }
            return stopovers.remove(stop);
        }

        /**
         * Retrieves all confirmed reservations for this flight.
         * @return List of confirmed Reservation objects
         */
        public List<Reservation> getConfirmedReservations() {
            return reservations.stream()
                    .filter(reservation -> reservation.getStatus() == ReservationStatus.CONFIRMED)
                    .collect(Collectors.toList());
        }
    }

    // Reservation class
    public static class Reservation {
        private String id;
        private ReservationStatus status;
        private Passenger passenger;
        private Flight flight;

        public Reservation(String id, Passenger passenger, Flight flight) {
            this.id = id;
            this.status = ReservationStatus.PENDING;
            this.passenger = passenger;
            this.flight = flight;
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

    // Booking class
    public static class Booking {
        private Customer customer;
        private List<Reservation> reservations;

        public Booking(Customer customer) {
            this.customer = customer;
            this.reservations = new ArrayList<>();
        }

        public List<Reservation> getReservations() {
            return reservations;
        }

        /**
         * Creates a reservation for a passenger on a specific flight.
         * @param flight The flight to book
         * @param passengerName Name of the passenger
         * @param now Current date
         * @return true if reservation is created successfully, false otherwise
         */
        public boolean createReservation(Flight flight, String passengerName, Date now) {
            Passenger passenger = new Passenger(passengerName);
            String reservationId = UUID.randomUUID().toString();
            Reservation reservation = new Reservation(reservationId, passenger, flight);
            if (flight.getReservations().stream()
                    .anyMatch(r -> r.getPassenger().getName().equals(passengerName)) {
                return false;
            }
            if (now.after(flight.getDepartureTime())) {
                return false;
            }
            flight.getReservations().add(reservation);
            reservations.add(reservation);
            return true;
        }
    }

    // Customer class
    public static class Customer {
        private List<Booking> bookings;

        public Customer() {
            this.bookings = new ArrayList<>();
        }

        public List<Booking> getBookings() {
            return bookings;
        }

        /**
         * Adds a booking for the customer on a specific flight.
         * @param flight The flight to book
         * @param now Current date
         * @param passengerNames List of passenger names
         * @return true if booking is successful, false otherwise
         */
        public boolean addBooking(Flight flight, Date now, List<String> passengerNames) {
            if (!flight.isOpenForBooking() || now.after(flight.getDepartureTime())) {
                return false;
            }
            Booking booking = new Booking(this);
            for (String name : passengerNames) {
                if (!booking.createReservation(flight, name, now)) {
                    return false;
                }
            }
            bookings.add(booking);
            return true;
        }

        /**
         * Confirms a reservation by its ID.
         * @param reservationId ID of the reservation
         * @param now Current date
         * @return true if confirmed successfully, false otherwise
         */
        public boolean confirm(String reservationId, Date now) {
            for (Booking booking : bookings) {
                for (Reservation reservation : booking.getReservations()) {
                    if (reservation.getId().equals(reservationId)) {
                        if (now.after(reservation.getFlight().getDepartureTime())) {
                            return false;
                        }
                        if (reservation.getStatus() == ReservationStatus.PENDING) {
                            reservation.setStatus(ReservationStatus.CONFIRMED);
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /**
         * Cancels a reservation by its ID.
         * @param reservationId ID of the reservation
         * @param now Current date
         * @return true if canceled successfully, false otherwise
         */
        public boolean cancel(String reservationId, Date now) {
            for (Booking booking : bookings) {
                for (Reservation reservation : booking.getReservations()) {
                    if (reservation.getId().equals(reservationId)) {
                        if (now.after(reservation.getFlight().getDepartureTime())) {
                            return false;
                        }
                        if (reservation.getStatus() != ReservationStatus.CANCELED) {
                            reservation.setStatus(ReservationStatus.CANCELED);
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    // Airline class
    public static class Airline {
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

        /**
         * Publishes a flight for booking if it meets all criteria.
         * @param flight The flight to publish
         * @param now Current date
         * @return true if published successfully, false otherwise
         */
        public boolean publishFlight(Flight flight, Date now) {
            if (flight.isOpenForBooking()) {
                return false;
            }
            if (now.after(flight.getDepartureTime()) ||
                flight.getDepartureTime().after(flight.getArrivalTime())) {
                return false;
            }
            if (flight.getDepartureAirport().getId().equals(flight.getArrivalAirport().getId())) {
                return false;
            }
            flight.setOpenForBooking(true);
            return true;
        }

        /**
         * Closes a flight and cancels its confirmed reservations.
         * @param flightId ID of the flight to close
         * @param now Current date
         * @return true if closed successfully, false otherwise
         */
        public boolean closeFlight(String flightId, Date now) {
            Flight flight = getFlights().stream()
                    .filter(f -> f.getId().equals(flightId))
                    .findFirst()
                    .orElse(null);
            if (flight == null || !flight.isOpenForBooking()) {
                return false;
            }
            flight.setOpenForBooking(false);
            for (Reservation reservation : flight.getReservations()) {
                if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                    reservation.setStatus(ReservationStatus.CANCELED);
                }
            }
            return true;
        }

        /**
         * Searches for flights based on origin, destination, and date.
         * @param origin Departure city
         * @param dest Destination city
         * @param date Travel date
         * @return List of matching flights
         */
        public List<Flight> searchFlights(String origin, String dest, Date date) {
            return getFlights().stream()
                    .filter(flight -> {
                        Airport departure = flight.getDepartureAirport();
                        Airport arrival = flight.getArrivalAirport();
                        return departure.getCities().stream()
                                .anyMatch(city -> city.getName().equals(origin)) &&
                               arrival.getCities().stream()
                                       .anyMatch(city -> city.getName().equals(dest)) &&
                               new Date(flight.getDepartureTime().getTime()).toLocalDate()
                                       .equals(new Date(date.getTime()).toLocalDate());
                    })
                    .collect(Collectors.toList());
        }
    }
}