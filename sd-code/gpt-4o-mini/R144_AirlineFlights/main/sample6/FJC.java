import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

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

    public void setId(String id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

class Reservation {
    private String id;
    private String passengerName;
    private boolean confirmed;

public Reservation() {
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
        this.confirmed = false; // initially pending
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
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

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean openForBooking;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.openForBooking = true;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }

    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public boolean publishFlight() {
        LocalDateTime now = LocalDateTime.now();
        if (openForBooking &&
                departureTime.isAfter(now) &&
                arrivalTime.isAfter(departureTime) &&
                !departureAirport.equals(arrivalAirport)) {
            return true; // Flight published successfully
        }
        return false; // Failed to publish flight
    }

    public boolean closeFlight() {
        if (openForBooking && LocalDateTime.now().isBefore(departureTime)) {
            openForBooking = false;
            reservations.forEach(Reservation::cancel); // Cancel all confirmed reservations
            return true; // Flight closed successfully
        }
        return false; // Failed to close flight
    }

    public boolean addStopover(Airport airport, LocalDateTime stopoverDeparture, LocalDateTime stopoverArrival) {
        if (stopoverDeparture.isBefore(stopoverArrival) &&
                stopoverDeparture.isAfter(departureTime) &&
                stopoverArrival.isBefore(arrivalTime) &&
                !stopoverDeparture.isAfter(stopoverArrival)) {
            stopovers.add(new Stopover(airport, stopoverDeparture, stopoverArrival));
            return true; // Stopover added successfully
        }
        return false; // Failed to add stopover
    }

    public boolean createBooking(List<String> passengerNames) {
        Set<String> uniquePassengers = new HashSet<>(passengerNames);
        if (uniquePassengers.size() != passengerNames.size() || LocalDateTime.now().isAfter(departureTime)) {
            return false; // Duplicate passengers or flight has already departed
        }
        for (String name : uniquePassengers) {
            reservations.add(new Reservation(UUID.randomUUID().toString(), name)); // Create a new reservation
        }
        return true; // Booking created successfully
    }

    public List<String> retrieveConfirmedReservations() {
        if (!openForBooking) return null; // Flight is not open for booking
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.isConfirmed()) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}

class Stopover {
    private Airport airport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }
    
    // Getters and setters omitted for brevity
}

class Customer {
    private String name;

public Customer() {
    }
    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:39:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
