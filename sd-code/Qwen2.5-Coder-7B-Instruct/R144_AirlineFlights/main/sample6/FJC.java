import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents an airport with a unique ID and a city.
 */
 class Airport {
    private String id;
    private String city;

public Airport() {
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

/**
 * Represents a passenger with a name.
 */
 class Passenger {
    private String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a stopover on a flight with departure and arrival times.
 */
 class Stopover {
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport airport;

public Stopover() {
    }
    public Stopover(LocalDateTime departureTime, LocalDateTime arrivalTime, Airport airport) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.airport = airport;
    }

    // Getters and Setters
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

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

/**
 * Represents a reservation with a unique ID, a flight, a passenger, and a status.
 */
 class Reservation {
    private String id;
    private Flight flight;
    private Passenger passenger;
    private String status;

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, Flight flight, Passenger passenger) {
        this.id = id;
        this.flight = flight;
        this.passenger = passenger;
        this.status = "pending";
    }

    // Getters and Setters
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

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a flight with a unique ID, departure and arrival times, departure and arrival airports, and stopovers.
 */
 class Flight {
    private String id;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private List<Stopover> stopovers;
    private boolean isOpenForBooking;

    public Flight(String id, LocalDateTime departureTime, LocalDateTime arrivalTime, Airport departureAirport, Airport arrivalAirport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.stopovers = new ArrayList<>();
        this.isOpenForBooking = true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void addStopover(Stopover stopover) {
        this.stopovers.add(stopover);
    }

    public void removeStopover(Stopover stopover) {
        this.stopovers.remove(stopover);
    }

    public boolean isOpenForBooking() {
        return isOpenForBooking;
    }

    public void setOpenForBooking(boolean openForBooking) {
        this.isOpenForBooking = openForBooking;
    }

    /**
     * Publish a flight for booking.
     * @param currentTime The current time.
     * @return true if the flight is successfully published, false otherwise.
     */
    public boolean publishFlight(LocalDateTime currentTime) {
        if (!isOpenForBooking && currentTime.isBefore(departureTime) && departureTime.isBefore(arrivalTime) && !departureAirport.getId().equals(arrivalAirport.getId())) {
            isOpenForBooking = true;
            return true;
        }
        return false;
    }

    /**
     * Create a booking for passengers on a flight.
     * @param currentTime The current time.
     * @param passengers A list of passengers.
     * @return true if the booking is successfully created, false otherwise.
     */
    public boolean createBooking(LocalDateTime currentTime, List<Passenger> passengers) {
        if (isOpenForBooking && currentTime.isBefore(departureTime)) {
            for (Passenger passenger : passengers) {
                for (Reservation reservation : getReservations()) {
                    if (reservation.getPassenger().equals(passenger)) {
                        return false;
                    }
                }
            }
            for (Passenger passenger : passengers) {
                String reservationId = UUID.randomUUID().toString();
                Reservation reservation = new Reservation(reservationId, this, passenger);
                reservations.add(reservation);
            }
            return true;
        }
        return false;
    }

    /**
     * Confirm or cancel an existing reservation in a booking.
     * @param reservationId The ID of the reservation.
     * @param confirm Whether to confirm or cancel the reservation.
     * @return true if the reservation is successfully confirmed or canceled, false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        for (Reservation reservation : getReservations()) {
            if (reservation.getId().equals(reservationId)) {
                if (isOpenForBooking && LocalDateTime.now().isBefore(departureTime)) {
                    if (confirm) {
                        reservation.setStatus("confirmed");
                    } else {
                        reservation.setStatus("canceled");
                        cancelAllConfirmedReservations();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Close an open flight.
     * @return true if the flight is successfully closed, false otherwise.
     */
    public boolean closeFlight() {
        if (isOpenForBooking) {
            isOpenForBooking = false;
            cancelAllConfirmedReservations();
            return true;
        }
        return false;
    }

    /**
     * Retrieve all confirmed reservations for a specific flight.
     * @return An array of reservation IDs, or null if none exist.
     */
    public List<String> retrieveConfirmedReservations() {
        if (isOpenForBooking) {
            List<String> confirmedReservations = new ArrayList<>();
            for (Reservation reservation : getReservations()) {
                if ("confirmed".equals(reservation.getStatus())) {
                    confirmedReservations.add(reservation.getId());
                }
            }
            return confirmedReservations;
        }
        return null;
    }

    /**
     * Add or delete a stopover on a flight.
     * @param stopover The stopover to add or delete.
     * @param add Whether to add or delete the stopover.
     * @return true if the stopover is successfully added or deleted, false otherwise.
     */
    public boolean addOrDeleteStopover(Stopover stopover, boolean add) {
        if (isOpenForBooking && LocalDateTime.now().isBefore(departureTime)) {
            if (add) {
                for (Stopover s : stopovers) {
                    if (s.getAirport().equals(stopover.getAirport()) && s.getDepartureTime().equals(stopover.getDepartureTime()) && s.getArrivalTime().equals(stopover.getArrivalTime())) {
                        return false;
                    }
                }
                stopovers.add(stopover);
            } else {
                stopovers.remove(stopover);
            }
            return true;
        }
        return false;
    }

    private List<Reservation> getReservations() {
        // Assuming there is a way to get all reservations for this flight
        return new ArrayList<>();
    }

    private void cancelAllConfirmedReservations() {
        for (Reservation reservation : getReservations()) {
            if ("confirmed".equals(reservation.getStatus())) {
                reservation.setStatus("canceled");
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:58:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample6\src\FJC.java:258: 错误: 找不到符号
                reservations.add(reservation);
                ^
  符号:   变量 reservations
  位置: 类 Flight
1 个错误
=== END COMPILE LOG ===*/
