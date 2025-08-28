import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

class Passenger {
    private String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Stopover {
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

public Stopover() {
    }
    public Stopover(Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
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

class Airport {
    private String id;
    private City city;
    private List<Flight> flights;

public Airport() {
        this.flights = new ArrayList<>();
    }
    public Airport(String id, City city) {
        this.id = id;
        this.city = city;
        this.flights = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public boolean addStopover(Stopover stopover) {
        if (stopover.getDepartureTime().isBefore(stopover.getArrivalTime()) &&
            stopover.getDepartureTime().isAfter(getDepartureTime()) &&
            stopover.getArrivalTime().isBefore(getArrivalTime())) {
            getFlights().stream().findFirst().ifPresent(flight -> {
                if (flight.getStatus().equals("open")) {
                    flight.addStopover(stopover);
                }
            });
            return true;
        }
        return false;
    }

    public boolean deleteStopover(Stopover stopover) {
        for (Flight flight : getFlights()) {
            if (flight.getStatus().equals("open")) {
                if (flight.getStopovers().contains(stopover)) {
                    flight.getStopovers().remove(stopover);
                    return true;
                }
            }
        }
        return false;
    }
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stopover> stopovers;
    private List<Reservation> reservations;
    private String status;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.status = "open";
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

    public boolean publish() {
        if (departureTime.isAfter(LocalDateTime.now()) && departureTime.isBefore(arrivalTime) && !departureAirport.equals(arrivalAirport)) {
            if (getStatus().equals("open")) {
                setStatus("published");
                return true;
            }
        }
        return false;
    }

    public boolean createBooking(List<Passenger> passengers) {
        if (getStatus().equals("published") && LocalDateTime.now().isBefore(departureTime)) {
            Set<String> passengerNames = new HashSet<>();
            for (Passenger passenger : passengers) {
                if (!passengerNames.add(passenger.getName())) {
                    return false;
                }
            }
            for (Passenger passenger : passengers) {
                Reservation reservation = new Reservation(this, passenger);
                getReservations().add(reservation);
            }
            return true;
        }
        return false;
    }

    public boolean confirmOrCancelReservation(String reservationId, boolean isConfirm) {
        for (Reservation reservation : getReservations()) {
            if (reservation.getReservationId().equals(reservationId)) {
                if (getStatus().equals("published") && LocalDateTime.now().isBefore(departureTime)) {
                    reservation.setReservationStatus(isConfirm ? "confirmed" : "canceled");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean closeFlight() {
        if (getStatus().equals("published")) {
            setStatus("closed");
            getReservations().stream().filter(reservation -> reservation.getReservationStatus().equals("confirmed")).forEach(reservation -> reservation.setReservationStatus("canceled"));
            return true;
        }
        return false;
    }

    public List<String> getConfirmedReservations() {
        if (getStatus().equals("published")) {
            return getReservations().stream().filter(reservation -> reservation.getReservationStatus().equals("confirmed")).map(Reservation::getReservationId).collect(Collectors.toList());
        }
        return null;
    }

    public void addStopover(Stopover stopover) {
        getStopovers().add(stopover);
    }

    public void removeStopover(Stopover stopover) {
        getStopovers().remove(stopover);
    }
}

class Reservation {
    private String reservationId;
    private Flight flight;
    private Passenger passenger;
    private String reservationStatus;

public Reservation() {
        this.reservationId = UUID.randomUUID().toString();
        this.reservationStatus = "pending";
    }
    public Reservation(Flight flight, Passenger passenger) {
        this.reservationId = UUID.randomUUID().toString();
        this.flight = flight;
        this.passenger = passenger;
        this.reservationStatus = "pending";
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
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

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }
}

class City {
    private String name;

public City() {
    }
    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Airline {
    private List<Flight> flights;

    public Airline() {
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:59:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample3\src\FJC.java:104: 错误: 找不到符号
            stopover.getDepartureTime().isAfter(getDepartureTime()) &&
                                                ^
  符号:   方法 getDepartureTime()
  位置: 类 Airport
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R144_AirlineFlights_sample3\src\FJC.java:105: 错误: 找不到符号
            stopover.getArrivalTime().isBefore(getArrivalTime())) {
                                               ^
  符号:   方法 getArrivalTime()
  位置: 类 Airport
2 个错误
=== END COMPILE LOG ===*/
