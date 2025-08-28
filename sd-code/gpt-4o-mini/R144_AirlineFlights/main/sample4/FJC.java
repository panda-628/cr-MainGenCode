import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.HashSet;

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

    public boolean servesCity(String city) {
        return cities.contains(city);
    }
}

class Stopover {
    private Airport airport;
    private Date departureTime;
    private Date arrivalTime;

public Stopover() {
    }
    public Stopover(Airport airport, String departureTime, String arrivalTime) throws ParseException {
        this.airport = airport;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.departureTime = sdf.parse(departureTime);
        this.arrivalTime = sdf.parse(arrivalTime);
    }

    public Airport getAirport() {
        return airport;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }
}

class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Date departureTime;
    private Date arrivalTime;
    private boolean openForBooking;
    private List<Stopover> stopovers;

    public Flight(String id, Airport departureAirport, Airport arrivalAirport, 
                  String departureTime, String arrivalTime) throws ParseException {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.departureTime = sdf.parse(departureTime);
        this.arrivalTime = sdf.parse(arrivalTime);
        this.openForBooking = true;
        this.stopovers = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean publishFlight() {
        // Validate that current time < departure time < arrival time
        Date currentTime = new Date();
        if (currentTime.before(departureTime) && departureTime.before(arrivalTime) 
            && !departureAirport.getId().equals(arrivalAirport.getId()) 
            && openForBooking) {
            openForBooking = true;
            return true;
        }
        return false;
    }

    public boolean addStopover(Airport airport, String departureTime, String arrivalTime) throws ParseException {
        Stopover stopover = new Stopover(airport, departureTime, arrivalTime);
        // Check if the stopover times are valid within the flight schedule
        if (stopover.getDepartureTime().after(departureTime) && stopover.getArrivalTime().before(arrivalTime)) {
            stopovers.add(stopover);
            return true;
        }
        return false;
    }

    public boolean deleteStopover(Stopover stopover) {
        return stopovers.remove(stopover);
    }

    public boolean closeFlight() {
        if (openForBooking) {
            openForBooking = false;
            // Logic to cancel all confirmed reservations can be added here
            return true;
        }
        return false;
    }

    public boolean isOpenForBooking() {
        return openForBooking;
    }
}

class Reservation {
    private String id;
    private String passengerName;
    private String status; // "pending" or "confirmed"

public Reservation() {
        this.status = "pending";
    }
    public Reservation(String id, String passengerName) {
        this.id = id;
        this.passengerName = passengerName;
        this.status = "pending";
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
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

class Booking {
    private Flight flight;
    private List<Reservation> reservations;

public Booking() {
        this.reservations = new ArrayList<>();
    }
    public Booking(Flight flight) {
        this.flight = flight;
        this.reservations = new ArrayList<>();
    }

    public boolean createBooking(List<String> passengerNames) {
        HashSet<String> uniquePassengers = new HashSet<>(passengerNames);
        if (passengerNames.size() != uniquePassengers.size() || !flight.isOpenForBooking()) {
            return false; // Duplicate passengers or flight not open
        }

        Date currentTime = new Date();
        if (currentTime.before(flight.getDepartureTime())) {
            for (String name : uniquePassengers) {
                String reservationId = "RES" + (reservations.size() + 1); // Simple sequential ID for example
                reservations.add(new Reservation(reservationId, name));
            }
            return true; // Booking created successfully
        }
        return false; // Booking failed
    }

    public boolean confirmOrCancelReservation(String reservationId, boolean confirm) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                if (confirm) {
                    reservation.confirm();
                } else {
                    reservation.cancel();
                }
                return true; // Successfully confirmed or canceled
            }
        }
        return false; // Reservation not found
    }

    public List<String> retrieveConfirmedReservations() {
        List<String> confirmedIds = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if ("confirmed".equals(reservation.getStatus())) {
                confirmedIds.add(reservation.getId());
            }
        }
        return confirmedIds.isEmpty() ? null : confirmedIds;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:58:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample4\src\FJC.java:107: 错误: 不兼容的类型: String无法转换为Date
        if (stopover.getDepartureTime().after(departureTime) && stopover.getArrivalTime().before(arrivalTime)) {
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample4\src\FJC.java:107: 错误: 不兼容的类型: String无法转换为Date
        if (stopover.getDepartureTime().after(departureTime) && stopover.getArrivalTime().before(arrivalTime)) {
                                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R144_AirlineFlights_sample4\src\FJC.java:180: 错误: 找不到符号
        if (currentTime.before(flight.getDepartureTime())) {
                                     ^
  符号:   方法 getDepartureTime()
  位置: 类型为Flight的变量 flight
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
