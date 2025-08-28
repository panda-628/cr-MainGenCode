import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
        this.cities.add(city);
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

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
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
}

class Reservation {
    private String id;
    private String passengerName;
    private String status; // "pending", "confirmed", "canceled"

public Reservation() {
        this.id = UUID.randomUUID().toString();
        this.status = "pending";
    }
    public Reservation(String passengerName) {
        this.id = UUID.randomUUID().toString();
        this.passengerName = passengerName;
        this.status = "pending";
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getStatus() {
        return status;
    }

    public void confirm() {
        this.status = "confirmed";
    }

    public void cancel() {
        this.status = "canceled";
    }
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private boolean isOpen;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.isOpen = true;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean publishFlight() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Check the validity of flight times
        if (arrivalTime.isBefore(departureTime) || !isOpen || departureAirport.equals(arrivalAirport)) {
            return false;
        }
        return true; // Flight published successfully
    }

    public boolean addStopover(Airport airport, LocalDateTime depTime, LocalDateTime arrTime) {
        if (depTime.isBefore(departureTime) || arrTime.isAfter(arrivalTime)) {
            return false; // Stopover times do not fit
        }
        Stopover stopover = new Stopover(airport, depTime, arrTime);
        stopovers.add(stopover);
        return true;
    }

    public boolean bookFlight(List<String> passengerNames) {
        // Check for duplicates and time constraints
        for (String name : passengerNames) {
            for (Reservation res : reservations) {
                if (res.getPassengerName().equals(name)) {
                    return false; // Duplicate passenger
                }
            }
        }
        
        LocalDateTime currentTime = LocalDateTime.now();
        if (currentTime.isAfter(departureTime)) {
            return false; // Flight has already departed
        }

        for (String name : passengerNames) {
            reservations.add(new Reservation(name));
        }
        return true; // Booking successful
    }

    public boolean confirmReservation(String reservationId) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationId)) {
                if (isOpen) {
                    res.confirm();
                    return true; // Reservation confirmed successfully
                }
            }
        }
        return false; // Reservation not found or flight not open
    }

    public boolean cancelReservation(String reservationId) {
        for (Reservation res : reservations) {
            if (res.getId().equals(reservationId)) {
                if (isOpen) {
                    res.cancel();
                    return true; // Reservation canceled successfully
                }
            }
        }
        return false; // Reservation not found or flight not open
    }

    public boolean closeFlight() {
        if (!isOpen || LocalDateTime.now().isAfter(departureTime)) {
            return false; // Flight already closed or departed
        }
        isOpen = false;
        for (Reservation res : reservations) {
            if ("confirmed".equals(res.getStatus())) {
                res.cancel(); // Cancel confirmed reservations
            }
        }
        return true; // Flight closed successfully
    }

    public List<String> getConfirmedReservations() {
        List<String> confirmedIds = new ArrayList<>();
        if (isOpen) {
            for (Reservation res : reservations) {
                if ("confirmed".equals(res.getStatus())) {
                    confirmedIds.add(res.getId());
                }
            }
            return confirmedIds.isEmpty() ? null : confirmedIds; // Return list of confirmed IDs
        }
        return null; // Flight not open
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:37:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
