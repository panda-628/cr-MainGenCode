import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

 class AirlineSystem {

    public static class Airport {
        private String id;
        private Set<String> servedCities;

public AirlineSystem() {
        }
        public Airport(String id) {
            this.id = id;
            this.servedCities = new HashSet<>();
        }

        public void addCity(String city) {
            servedCities.add(city);
        }

        public boolean servesCity(String city) {
            return servedCities.contains(city);
        }

        // Getters and Setters
        public String getId() {
            return id;
        }

        public Set<String> getServedCities() {
            return Collections.unmodifiableSet(servedCities);
        }
    }

    public static class Stopover {
        private String airportId;
        private LocalDateTime arrivalTime;
        private LocalDateTime departureTime;

        public Stopover(String airportId, LocalDateTime arrivalTime, LocalDateTime departureTime) {
            this.airportId = airportId;
            this.arrivalTime = arrivalTime;
            this.departureTime = departureTime;
        }

        // Getters and Setters
        public String getAirportId() {
            return airportId;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }
    }

    public static class Flight {
        private String id;
        private LocalDateTime departureTime;
        private LocalDateTime arrivalTime;
        private String departureAirportId;
        private String arrivalAirportId;
        private String status; // "open" or "closed"
        private List<Stopover> stopovers;

        public Flight(String id, LocalDateTime departureTime, LocalDateTime arrivalTime, 
                      String departureAirportId, String arrivalAirportId) {
            this.id = id;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.departureAirportId = departureAirportId;
            this.arrivalAirportId = arrivalAirportId;
            this.status = "open";
            this.stopovers = new ArrayList<>();
        }

        /**
         * Publishes a flight for booking.
         * @return true if the flight is successfully published, false otherwise.
         */
        public boolean publishFlight() {
            if (!"open".equals(status)) return false;

            LocalDateTime now = LocalDateTime.now();
            if (departureTime.isBefore(now) || arrivalTime.isBefore(departureTime) || 
                departureAirportId.equals(arrivalAirportId)) {
                return false;
            }

            this.status = "open"; // Mark as published
            return true;
        }

        /**
         * Adds a stopover to the flight.
         * @param stopover The stopover to add.
         * @return true if the stopover is successfully added, false otherwise.
         */
        public boolean addStopover(Stopover stopover) {
            if (!"open".equals(status) || LocalDateTime.now().isAfter(departureTime)) return false;

            for (Stopover existing : stopovers) {
                if (existing.getAirportId().equals(stopover.getAirportId())) return false;
            }

            if (stopover.getArrivalTime().isBefore(departureTime) || 
                stopover.getDepartureTime().isAfter(arrivalTime)) {
                return false;
            }

            stopovers.add(stopover);
            return true;
        }

        /**
         * Deletes a stopover from the flight.
         * @param airportId The ID of the airport to remove as a stopover.
         * @return true if the stopover is successfully deleted, false otherwise.
         */
        public boolean deleteStopover(String airportId) {
            if (!"open".equals(status) || LocalDateTime.now().isAfter(departureTime)) return false;

            return stopovers.removeIf(stopover -> stopover.getAirportId().equals(airportId));
        }

        /**
         * Closes an open flight.
         * @return true if the flight is successfully closed, false otherwise.
         */
        public boolean closeFlight() {
            if (!"open".equals(status) || LocalDateTime.now().isAfter(departureTime)) return false;

            this.status = "closed";
            return true;
        }

        // Getters and Setters
        public String getId() {
            return id;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        public String getStatus() {
            return status;
        }

        public List<Stopover> getStopovers() {
            return Collections.unmodifiableList(stopovers);
        }
    }

    public static class Reservation {
        private String id;
        private String flightId;
        private String passengerName;
        private String status; // "pending", "confirmed", "canceled"

        public Reservation(String id, String flightId, String passengerName) {
            this.id = id;
            this.flightId = flightId;
            this.passengerName = passengerName;
            this.status = "pending";
        }

        // Getters and Setters
        public String getId() {
            return id;
        }

        public String getFlightId() {
            return flightId;
        }

        public String getPassengerName() {
            return passengerName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    public static class Booking {
        private String customerId;
        private List<Reservation> reservations;

        public Booking(String customerId) {
            this.customerId = customerId;
            this.reservations = new ArrayList<>();
        }

        /**
         * Creates a booking for passengers on a flight.
         * @param flight The flight to book.
         * @param passengerNames The list of passenger names.
         * @return true if the booking is successfully created, false otherwise.
         */
        public boolean createBooking(Flight flight, List<String> passengerNames) {
            if (!"open".equals(flight.getStatus()) || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
                return false;
            }

            Set<String> uniquePassengers = new HashSet<>(passengerNames);
            if (uniquePassengers.size() != passengerNames.size()) return false;

            for (String passenger : passengerNames) {
                Reservation reservation = new Reservation(UUID.randomUUID().toString(), flight.getId(), passenger);
                reservations.add(reservation);
            }

            return true;
        }

        /**
         * Confirms a reservation by its ID.
         * @param reservationId The ID of the reservation to confirm.
         * @return true if the reservation is successfully confirmed, false otherwise.
         */
        public boolean confirmReservation(String reservationId, Flight flight) {
            if (!"open".equals(flight.getStatus()) || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
                return false;
            }

            for (Reservation reservation : reservations) {
                if (reservation.getId().equals(reservationId) && "pending".equals(reservation.getStatus())) {
                    reservation.setStatus("confirmed");
                    return true;
                }
            }

            return false;
        }

        /**
         * Cancels a reservation by its ID.
         * @param reservationId The ID of the reservation to cancel.
         * @return true if the reservation is successfully canceled, false otherwise.
         */
        public boolean cancelReservation(String reservationId, Flight flight) {
            if (!"open".equals(flight.getStatus()) || LocalDateTime.now().isAfter(flight.getDepartureTime())) {
                return false;
            }

            for (Reservation reservation : reservations) {
                if (reservation.getId().equals(reservationId) && !"canceled".equals(reservation.getStatus())) {
                    reservation.setStatus("canceled");
                    return true;
                }
            }

            return false;
        }

        // Getters and Setters
        public List<Reservation> getReservations() {
            return Collections.unmodifiableList(reservations);
        }
    }

    /**
     * Retrieves all confirmed reservations for a specific flight.
     * @param flightId The ID of the flight.
     * @param bookings The list of all bookings in the system.
     * @return An array of reservation IDs, or null if none exist.
     */
    public static String[] retrieveConfirmedReservations(String flightId, List<Booking> bookings) {
        List<String> confirmedReservations = new ArrayList<>();

        for (Booking booking : bookings) {
            for (Reservation reservation : booking.getReservations()) {
                if (reservation.getFlightId().equals(flightId) && "confirmed".equals(reservation.getStatus())) {
                    confirmedReservations.add(reservation.getId());
                }
            }
        }

        return confirmedReservations.isEmpty() ? null : confirmedReservations.toArray(new String[0]);
    }
}d".equals(reservation.getStatus())) {
                    confirmedReservations.add(reservation.getId());
                }
            }
        }

        return confirmedReservations.isEmpty() ? null : confirmedReservations.toArray(new String[0]);
    }
}
/*=== COMPILE LOG ===
2025-06-29 10:09:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
