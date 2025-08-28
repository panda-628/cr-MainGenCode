import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents an airport with a unique ID and a list of cities it serves.
 */
class Airport {
    private String id;
    private List<String> cities;

public Airport() {
        this.cities = new ArrayList<>();
    }
    public Airport(String id) {
        this.id = id;
        this.cities = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getCities() {
        return cities;
    }

    public void addCity(String city) {
        if (!cities.contains(city)) {
            cities.add(city);
        }
    }
}

/**
 * Represents a flight with departure and arrival airports, timestamps, and
 * stopovers.
 */
class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime; // Format: yyyy-MM-dd HH:mm:ss
    private String arrivalTime; // Format: yyyy-MM-dd HH:mm:ss
    private boolean openForBooking;
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
            String departureTime, String arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.openForBooking = true;
        this.stopovers = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    /**
     * Publishes a flight for booking after validating the departure and arrival
     * times.
     * 
     * @return true if the flight is successfully published; false otherwise.
     */
    public boolean publishFlight() {
        // Check if flight can be published
        if (!openForBooking)
            return false;

        // Validate timestamps and route integrity
        if (departureAirport.equals(arrivalAirport) ||
                !isValidTimestamp(departureTime) ||
                !isValidTimestamp(arrivalTime) ||
                !isTemporalConsistency(departureTime, arrivalTime)) {
            return false;
        }
        // Flight published successfully
        return true;
    }

    // Additional logic methods like isValidTimestamp and isTemporalConsistency
    private boolean isValidTimestamp(String timestamp) {
        // Logic to validate the timestamp format
        return true; // Placeholder
    }

    private boolean isTemporalConsistency(String departureTime, String arrivalTime) {
        // Logic to check if currentTime < departureTime < arrivalTime
        return true; // Placeholder
    }

    // Other methods for adding, removing stopovers, and closing flight
}

/**
 * Represents a reservation for a flight and passenger.
 */
class Reservation {
    private String id;
    private Flight flight;
    private String passengerName;
    private boolean confirmed;

public Reservation() {
        this.id = UUID.randomUUID().toString();
        this.confirmed = false;
    }
    public Reservation(Flight flight, String passengerName) {
        this.id = UUID.randomUUID().toString();
        this.flight = flight;
        this.passengerName = passengerName;
        this.confirmed = false;
    }

    public String getId() {
        return id;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void confirm() {
        this.confirmed = true;
    }

    public void cancel() {
        this.confirmed = false;
    }
}

/**
 * Represents a customer who can book flights.
 */
class Customer {
    private String name;
    private List<Reservation> reservations;

public Customer() {
        this.reservations = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.reservations = new ArrayList<>();
    }

    /**
     * Creates a booking for passengers on a flight.
     * 
     * @param flight         The flight to book.
     * @param passengerNames The list of passenger names.
     * @return true if booking is successful; false otherwise.
     */
    public boolean createBooking(Flight flight, List<String> passengerNames) {
        if (!flight.isOpenForBooking())
            return false;

        // Check for duplicate passengers and current time
        for (String name : passengerNames) {
            if (reservations.stream().anyMatch(res -> res.passengerName.equals(name))) {
                return false; // Duplicate passenger found
            }
        }
        // Create reservations
        for (String name : passengerNames) {
            reservations.add(new Reservation(flight, name));
        }
        return true; // Booking successful
    }

    /**
     * Confirms or cancels an existing reservation by ID.
     * 
     * @param reservationId The ID of the reservation to confirm or cancel.
     * @param confirm       true to confirm, false to cancel.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                if (confirm) {
                    reservation.confirm();
                } else {
                    reservation.cancel();
                }
                return true; // Operation successful
            }
        }
        return false; // Reservation not found
    }
}

/**
 * Represents a stopover in a flight.
 */
class Stopover {
    private Airport airport;
    private String departureTime; // Format: yyyy-MM-dd HH:mm:ss
    private String arrivalTime; // Format: yyyy-MM-dd HH:mm:ss

public Stopover() {
    }
    public Stopover(Airport airport, String departureTime, String arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public Airport getAirport() {
        return airport;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 09:58:02
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\
 * R144_AirlineFlights_sample7\src\FJC.java:156: 错误: passengerName 在 Reservation
 * 中是 private 访问控制
 * if (reservations.stream().anyMatch(res -> res.passengerName.equals(name))) {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
