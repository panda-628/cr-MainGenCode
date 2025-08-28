import java.util.ArrayList;
import java.util.List;
import java.time.DateTime;
import java.time.DateTimeFormat;
import java.util.Optional;

 class Flight {
    private final String id;
    private final String departureAirport;
    private final String arrivalAirport;
    private final DateTime departureTime;
    private final DateTime arrivalTime;
    private List<Stopover> stopovers;
    private boolean isBooked;
    private boolean isClosed;

public Flight() {
        this.isBooked = true;
        this.isClosed = false;
    }
    public Flight(String id, String departureAirport, String arrivalAirport, DateTime departureTime, DateTime arrivalTime, List<Stopover> stopovers) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = stopovers;
        this.isBooked = true;
        this.isClosed = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }

    public String getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public DateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(DateTime departureTime) {
        this.departureTime = departureTime;
    }

    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(DateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setIsBooked(boolean isBooked) {
        this.isBooked = isBooked;
    }

    public boolean isClosed() {
        return isClosed;
    }

    public void publish() {
        if (isBooked) {
            return false;
        }

        if (!isValidTime()) {
            return false;
        }

        if (!checkRouteIntegrity()) {
            return false;
        }

        isBooked = true;
        isClosed = false;
        return true;
    }

    private boolean isValidTime() {
        return departureTime.isBefore(arrivalTime);
    }

    private boolean checkRouteIntegrity() {
        return !departureAirport.equals(arrivalAirport);
    }
}

 class Stopover {
    private final String id;
    private final String departureAirport;
    private final String arrivalAirport;
    private DateTime departureTime;
    private DateTime arrivalTime;
    private Flight flightId;

public Stopover() {
    }
    public Stopover(String id, String departureAirport, String arrivalAirport, DateTime departureTime, DateTime arrivalTime, Flight flightId) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.flightId = flightId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }

    public String getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public DateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(DateTime departureTime) {
        this.departureTime = departureTime;
    }

    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(DateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Flight getFlightId() {
        return flightId;
    }

    public void setFlightId(Flight flightId) {
        this.flightId = flightId;
    }
}

 class Reservation {
    private final String id;
    private final String flightId;
    private final String passengerName;
    private String status;

public Reservation() {
    }
    public Reservation(String id, String flightId, String passengerName) {
        this.id = id;
        this.flightId = flightId;
        this.passengerName = passengerName;
        status = "pending";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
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

    public boolean isPending() {
        return getStatus().equals("pending");
    }

    public boolean isConfirmed() {
        return getStatus().equals("confirmed");
    }

    public boolean isClosed() {
        return getStatus().equals("closed");
    }

    public void confirm() {
        if (!isBooked() || isClosed()) {
            return false;
        }

        setStatus("confirmed");
        return true;
    }

    public void cancel() {
        if (!isBooked() || isClosed()) {
            return false;
        }

        setStatus("closed");
        return true;
    }

    public void getStatus() {
        return status;
    }
}

 class Customer {
    private final String id;
    private String name;
    private List<Flight> flights;

public Customer() {
    }
    public Customer(String id, String name, List<Flight> flights) {
        this.id = id;
        this.name = name;
        this.flights = flights;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }
}

 class Airline {
    private final String id;
    private String name;
    private List<Flight> flights;

public Airline() {
    }
    public Airline(String id, String name, List<Flight> flights) {
        this.id = id;
        this.name = name;
        this.flights = flights;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public boolean publishFlight() {
        if (flights.stream().anyMatch(f -> !f.isBooked())) {
            return false;
        }

        return true;
    }
}

// Helper methods for parsing and validation
 class DateTimeHelper {
public DateTimeHelper() {
    }
    public static DateTime parse(String dateString) {
        return DateTime.parse(dateString, DateTimeFormat.ISO_8601);
    }

    public static boolean isValidDateTime(DateTime date) {
        return date.isBefore(System.currentTimeMillis());
    }
}

// Example usage
 class Test {
public Test() {
    }
    public static void main(String[] args) {
        // Create a flight
        Flight flight = new Flight("F1", "JFK", "LAX", DateTime.parse("2024-12-08 13:00:00"), 
                                  DateTime.parse("2024-12-08 16:00:00"), 
                                  List<Stopover> stopovers = new ArrayList<>();
        stopovers.add(new Stopover("S1", "JFK", "EWR", DateTime.parse("2024-12-08 13:15:00"), 
                                      DateTime.parse("2024-12-08 13:45:00"), flight));
        stopovers.add(new Stopover("S2", "EWR", "LAX", DateTime.parse("2024-12-08 15:15:00"), 
                                      DateTime.parse("2024-12-08 15:45:00"), flight));
        flight.setStopovers(stopovers);
        flight.setIsBooked(true);
        flight.setIsClosed(false);

        // Create a booking
        Customer customer = new Customer("C1", "John Doe", List.of(flight));
        customer.setFlights(List.of(flight));
        Flight bookingFlight = flight.createBooking();
        if (bookingFlight) {
            System.out.println("Booking created successfully.");
        }

        // Add a stopover
        Stopover stopover = new Stopover("S3", "LAX", "JFK", DateTime.parse("2024-12-08 16:15:00"), 
                                         DateTime.parse("2024-12-08 16:45:00"), flight);
        flight.setStopovers(List.of(stopovers.get(0), stopover));
        System.out.println("Stopover added successfully.");
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample6\src\FJC.java:358: 错误: 需要')'或','
                                  List<Stopover> stopovers = new ArrayList<>();
                                                                              ^
1 个错误
=== END COMPILE LOG ===*/
