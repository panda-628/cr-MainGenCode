import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

class Stopover {
    private Airport airport;
    private String departureTime;
    private String arrivalTime;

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

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
}

class Reservation {
    private String id;
    private String passengerName;
    private String status;
    private Flight flight;

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, String passengerName, Flight flight) {
        this.id = id;
        this.passengerName = passengerName;
        this.status = "pending";
        this.flight = flight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setStatus(String status) {
        this.status = status;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}

 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;
    private String status;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, String departureTime, String arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.status = "draft";
    }

    public boolean publishFlight() {
        if (!this.status.equals("draft")) {
            return false;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime departure = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime arrival = LocalDateTime.parse(this.arrivalTime, formatter);
            LocalDateTime currentTime = LocalDateTime.now();
            if (currentTime.isAfter(departure) || departure.isAfter(arrival)) {
                return false;
            }
            if (this.departureAirport.getId().equals(this.arrivalAirport.getId())) {
                return false;
            }
            this.status = "open";
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean createBooking(List<String> passengers) {
        if (!this.status.equals("open")) {
            return false;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime departure = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime currentTime = LocalDateTime.now();
            if (currentTime.isAfter(departure)) {
                return false;
            }
            for (String passenger : passengers) {
                if (this.reservations.stream().anyMatch(res -> res.getPassengerName().equals(passenger))) {
                    return false;
                }
            }
            for (String passenger : passengers) {
                String reservationId = UUID.randomUUID().toString();
                Reservation res = new Reservation(reservationId, passenger, this);
                this.reservations.add(res);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean confirmReservation(String reservationId, String status) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime departure = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime currentTime = LocalDateTime.now();
            if (currentTime.isAfter(departure) || !this.status.equals("open")) {
                return false;
            }
            for (Reservation res : this.reservations) {
                if (res.getId().equals(reservationId)) {
                    if (status.equals("confirmed") || status.equals("canceled")) {
                        res.setStatus(status);
                        return true;
                    } else {
                        return false;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean closeFlight() {
        if (!this.status.equals("open")) {
            return false;
        }
        this.status = "closed";
        for (Reservation res : this.reservations) {
            if (res.getStatus().equals("confirmed")) {
                res.setStatus("canceled");
            }
        }
        return true;
    }

    public List<String> retrieveReservations() {
        if (!this.status.equals("open")) {
            return null;
        }
        List<String> reservationIds = new ArrayList<>();
        for (Reservation res : this.reservations) {
            if (res.getStatus().equals("confirmed")) {
                reservationIds.add(res.getId());
            }
        }
        return reservationIds.isEmpty() ? null : reservationIds;
    }

    public boolean addStopover(Airport airport, String departureTime, String arrivalTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime flightDeparture = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime currentTime = LocalDateTime.now();
            if (currentTime.isAfter(flightDeparture)) {
                return false;
            }
            LocalDateTime stopDeparture = LocalDateTime.parse(departureTime, formatter);
            LocalDateTime stopArrival = LocalDateTime.parse(arrivalTime, formatter);
            if (stopDeparture.isBefore(flightDeparture) || stopArrival.isAfter(LocalDateTime.parse(this.arrivalTime, formatter))) {
                return false;
            }
            if (airport.getCity() == null || airport.getCity().isEmpty()) {
                return false;
            }
            this.stopovers.add(new Stopover(airport, departureTime, arrivalTime));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteStopover(Airport airport) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        try {
            LocalDateTime flightDeparture = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime currentTime = LocalDateTime.now();
            if (currentTime.isAfter(flightDeparture)) {
                return false;
            }
            this.stopovers.removeIf(stop -> stop.getAirport().getId().equals(airport.getId()));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Getters and Setters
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

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:05:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
