import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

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

    public Set<String> getCities() {
        return cities;
    }

    public void addCity(String city) {
        cities.add(city);
    }
}

class Reservation {
    private String id;
    private String passengerName;
    private boolean confirmed;

public Reservation() {
        this.confirmed = false;
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
        this.confirmed = false;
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
    private Date departureTime;
    private Date arrivalTime;
    private boolean openForBooking;
    private List<Reservation> reservations;
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, Date departureTime, Date arrivalTime) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.openForBooking = true;
        this.reservations = new ArrayList<>();
        this.stopovers = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }

    public void closeFlight() {
        this.openForBooking = false;
        // Cancel all confirmed reservations
        for (Reservation res : reservations) {
            if (res.isConfirmed()) {
                res.cancel();
            }
        }
    }

    public boolean addStopover(Airport airport, Date depTime, Date arrTime) {
        // Validate stopover times
        if (depTime.after(arrivalTime) || arrTime.after(arrivalTime) || depTime.before(departureTime)) {
            return false;
        }
        Stopover stopover = new Stopover(airport, depTime, arrTime);
        stopovers.add(stopover);
        return true;
    }

    public List<Reservation> getConfirmedReservations() {
        List<Reservation> confirmed = new ArrayList<>();
        for (Reservation res : reservations) {
            if (res.isConfirmed()) {
                confirmed.add(res);
            }
        }
        return confirmed;
    }

    public boolean bookFlight(String passengerName) {
        if (!openForBooking) {
            return false; // Flight is not open for booking
        }
        for (Reservation res : reservations) {
            if (res.getPassengerName().equals(passengerName)) {
                return false; // Duplicate passenger
            }
        }
        String reservationId = UUID.randomUUID().toString();
        Reservation newReservation = new Reservation(reservationId, passengerName);
        reservations.add(newReservation);
        return true;
    }

    // Additional methods for Date validation can be added here
}

class Stopover {
    private Airport airport;
    private Date departureTime;
    private Date arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, Date departureTime, Date arrivalTime) {
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }
}

class Airline {
    private List<Flight> flights;

    public Airline() {
        flights = new ArrayList<>();
    }

    public boolean publishFlight(Flight flight) {
        // Check flight time validity and integrity
        Date now = new Date();
        if (flight.isOpenForBooking() &&
            flight.departureTime.after(now) &&
            flight.departureTime.before(flight.arrivalTime) &&
            !flight.departureAirport.getId().equals(flight.arrivalAirport.getId())) {
            flights.add(flight);
            return true;
        }
        return false;
    }

    public boolean closeFlight(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                flight.closeFlight();
                return true;
            }
        }
        return false;
    }

    public List<Reservation> retrieveConfirmedReservations(String flightId) {
        for (Flight flight : flights) {
            if (flight.getId().equals(flightId) && flight.isOpenForBooking()) {
                return flight.getConfirmedReservations();
            }
        }
        return null; // No confirmed reservations or flight not found
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:57:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample5\src\FJC.java:159: 错误: departureTime 在 Flight 中是 private 访问控制
            flight.departureTime.after(now) &&
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample5\src\FJC.java:160: 错误: arrivalTime 在 Flight 中是 private 访问控制
            flight.departureTime.before(flight.arrivalTime) &&
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample5\src\FJC.java:160: 错误: departureTime 在 Flight 中是 private 访问控制
            flight.departureTime.before(flight.arrivalTime) &&
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample5\src\FJC.java:161: 错误: departureAirport 在 Flight 中是 private 访问控制
            !flight.departureAirport.getId().equals(flight.arrivalAirport.getId())) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample5\src\FJC.java:161: 错误: arrivalAirport 在 Flight 中是 private 访问控制
            !flight.departureAirport.getId().equals(flight.arrivalAirport.getId())) {
                                                          ^
5 个错误
=== END COMPILE LOG ===*/
