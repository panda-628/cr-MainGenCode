import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class Airport {
    private String id;
    private String city;

public Airport() {
    }
    public Airport(String id, String city) {
        this.id = id;
        this.city = city;
    }

    public String getId() {
        return id;
    }

    public String getCity() {
        return city;
    }
}

class Stopover {
    private String airportId;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(String airportId, String departureTime, String arrivalTime) {
        this.airportId = airportId;
        this.departureTime = parseTime(departureTime);
        this.arrivalTime = parseTime(arrivalTime);
    }

    public String getAirportId() {
        return airportId;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    private LocalDateTime parseTime(String timeStr) {
        try {
            return LocalDateTime.parse(timeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}

class Reservation {
    private String id;
    private String passengerName;
    private Flight flight;
    private ReservationStatus status;

public Reservation() {
        this.status = ReservationStatus.PENDING;
    }
    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.flight = flight;
        this.status = ReservationStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

enum ReservationStatus {
    PENDING,
    CONFIRMED,
    CANCELED
}

class Booking {
    private List<Reservation> reservations;

    public Booking() {
        this.reservations = new ArrayList<>();
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

class Flight {
    private String id;
    private FlightStatus status;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean isPublished;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, String departureTime, String arrivalTime) {
        this.id = id;
        this.status = FlightStatus.OPEN;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = parseTime(departureTime);
        this.arrivalTime = parseTime(arrivalTime);
        this.isPublished = false;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public boolean publishFlight() {
        if (isPublished || status != FlightStatus.OPEN) {
            return false;
        }
        if (departureTime == null || arrivalTime == null) {
            return false;
        }
        if (departureTime.isAfter(arrivalTime)) {
            return false;
        }
        if (departureAirport.getId().equals(arrivalAirport.getId())) {
            return false;
        }
        isPublished = true;
        return true;
    }

    public boolean createBooking(List<String> passengers) {
        if (passengers.isEmpty()) {
            return false;
        }
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        Set<String> uniquePassengers = new HashSet<>(passengers);
        if (uniquePassengers.size() != passengers.size()) {
            return false;
        }
        Booking booking = new Booking();
        for (String passenger : passengers) {
            Reservation reservation = new Reservation(java.util.UUID.randomUUID().toString(), passenger, this);
            booking.addReservation(reservation);
            reservations.add(reservation);
        }
        return true;
    }

    public boolean confirmReservation(String reservationId) {
        if (LocalDateTime.now().isAfter(departureTime) || status != FlightStatus.OPEN) {
            return false;
        }
        Reservation reservation = reservations.stream()
                .filter(r -> r.getId().equals(reservationId))
                .findFirst()
                .orElse(null);
        if (reservation == null) {
            return false;
        }
        reservation.setStatus(ReservationStatus.CONFIRMED);
        return true;
    }

    public boolean closeFlight() {
        if (status != FlightStatus.OPEN) {
            return false;
        }
        status = FlightStatus.CLOSED;
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                reservation.setStatus(ReservationStatus.CANCELED);
            }
        }
        return true;
    }

    public List<String> retrieveConfirmedReservations() {
        if (status != FlightStatus.OPEN) {
            return null;
        }
        return reservations.stream()
                .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
                .map(Reservation::getId)
                .collect(Collectors.toList());
    }

    public boolean addStopover(Stopover stopover) {
        if (LocalDateTime.now().isAfter(departureTime)) {
            return false;
        }
        if (stopover.getDepartureTime() == null || stopover.getArrivalTime() == null) {
            return false;
        }
        if (stopover.getDepartureTime().isAfter(arrivalTime) || stopover.getArrivalTime().isBefore(departureTime)) {
            return false;
        }
        stopovers.add(stopover);
        return true;
    }

    public boolean removeStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    private LocalDateTime parseTime(String timeStr) {
        try {
            return LocalDateTime.parse(timeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public String getId() {
        return id;
    }

    public FlightStatus getStatus() {
        return status;
    }
}

enum FlightStatus {
    OPEN,
    CLOSED
}

 class AirlineSystem {
public AirlineSystem() {
    }
    public static void main(String[] args) {
        Airport departure = new Airport("A1", "New York");
        Airport arrival = new Airport("A2", "Los Angeles");
        Flight flight = new Flight("F1", departure, arrival, "2024-12-10 10:00:00", "2024-12-10 12:00:00");
        flight.publishFlight();
        System.out.println(flight.createBooking(List.of("John Doe", "Jane Smith")));
        System.out.println(flight.confirmReservation(flight.reservations.get(0).getId()));
        System.out.println(flight.retrieveConfirmedReservations());
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:41:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R144_AirlineFlights_sample2\src\FJC.java:261: 错误: reservations 在 Flight 中是 private 访问控制
        System.out.println(flight.confirmReservation(flight.reservations.get(0).getId()));
                                                           ^
1 个错误
=== END COMPILE LOG ===*/
