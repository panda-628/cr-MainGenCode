package airline management;

import java.util.ArrayList;
import java.util.List;
import java.util.DateTime;
import java.util.NullPointerException;

 class Flight {
    private String id;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private DateTime departureTime;
    private DateTime arrivalTime;
    private List<Stopover> stopovers;

public Flight() {
    }
    public Flight(String id, Airport departureAirport, Airport arrivalAirport, DateTime departureTime, DateTime arrivalTime, List<Stopover> stopovers) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = stopovers;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public Airport getDepartureAirport() {
        return departureAirport;
    }

    @Override
    public void setDepartureAirport(Airport airport) {
        this.departureAirport = airport;
    }

    @Override
    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    @Override
    public void setArrivalAirport(Airport airport) {
        this.arrivalAirport = airport;
    }

    @Override
    public DateTime getDepartureTime() {
        return departureTime;
    }

    @Override
    public void setDepartureTime(DateTime time) {
        this.departureTime = time;
    }

    @Override
    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public void setArrivalTime(DateTime time) {
        this.arrivalTime = time;
    }

    @Override
    public List<Stopover> getStopovers() {
        return stopovers;
    }

    @Override
    public void setStopovers(List<Stopover> stopovers) {
        this.stopovers = stopovers;
    }

    public boolean isAvailable() {
        return !isBooked() && isNotExpired();
    }

    public boolean isBooked() {
        return null != departureTime && null != arrivalTime;
    }

    public boolean isExpired() {
        return departureTime == null || arrivalTime == null;
    }

    public boolean temporalConsistency() {
        if (departureTime == null || arrivalTime == null) {
            return false;
        }
        if (!isNowBeforeDeparture()) {
            return false;
        }
        if (!isDepartureBeforeArrival()) {
            return false;
        }
        return true;
    }

    private boolean isNowBeforeDeparture() {
        return now() < departureTime;
    }

    private boolean isDepartureBeforeArrival() {
        return departureTime < arrivalTime;
    }

    private static DateTime now() {
        return new DateTime(System.currentTimeMillis());
    }
}

 class Stopover {
    private String id;
    private DateTime departureTime;
    private DateTime arrivalTime;
    private Airport airport;

public Stopover() {
    }
    public Stopover(String id, DateTime departureTime, DateTime arrivalTime, Airport airport) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.airport = airport;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public DateTime getDepartureTime() {
        return departureTime;
    }

    @Override
    public void setDepartureTime(DateTime time) {
        this.departureTime = time;
    }

    @Override
    public DateTime getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public void setArrivalTime(DateTime time) {
        this.arrivalTime = time;
    }

    @Override
    public Airport getAirport() {
        return airport;
    }

    @Override
    public void setAirport(Airport airport) {
        this.airport = airport;
    }
}

 class Reservation {
    private Flight flight;
    private String passenger;
    private String status;

public Reservation() {
    }
    public Reservation(Flight flight, String passenger, String status) {
        this.flight = flight;
        this.passenger = passenger;
        this.status = status;
    }

    @Override
    public Flight getFlight() {
        return flight;
    }

    @Override
    public String getPassenger() {
        return passenger;
    }

    @Override
    public String getStatus() {
        return status;
    }

    public void confirm() {
        // Implementation for confirming a reservation
    }

    public void cancel() {
        // Implementation for canceling a reservation
    }
}

 class Customer {
    private String name;
    private String id;

public Customer() {
    }
    public Customer(String name, String id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getId() {
        return id;
    }
}

 class FlightStatus {
    private Flight flightId;
    private String status;

public FlightStatus() {
    }
    public FlightStatus(Flight flightId, String status) {
        this.flightId = flightId;
        this.status = status;
    }

    @Override
    public String getStatus() {
        return status;
    }
}

 class ComputationalRequirements {
public ComputationalRequirements() {
    }
    public boolean publishFlight(Flight flight) {
        if (flight temporalConsistency() && flight.isAvailable()) {
            return true;
        }
        return false;
    }

    public boolean createBooking(Flight flight, List<String> passengers) {
        if (!flight.isAvailable() || passengers contains duplicates) {
            return false;
        }
        // Create reservations for each passenger
        for (String passenger : passengers) {
            // Create a new reservation
            // Add to flight's reservations
        }
        return true;
    }

    public boolean confirmReservation(Flight flightId, String rid) {
        // Check flight is open and not departed
        // Update reservation status
        return true;
    }

    public boolean cancelReservation(Flight flightId, String rid) {
        // Similar to confirm but set status to canceled
        return true;
    }

    public boolean closeFlight(Flight flightId) {
        Flight flight = getFlightById(flightId);
        if (flight is open) {
            // Change status to closed
            // Cancel all confirmed reservations
            return true;
        }
        return false;
    }

    public List<String> getConfirmedReservations(Flight flightId) {
        Flight flight = getFlightById(flightId);
        if (!flight.isAvailable()) {
            return null;
        }
        // Collect all reservations
        return null;
    }

    public boolean addStopover(Flight flight, Stopover stopover) {
        // Add stopover to flight
        return true;
    }

    public boolean deleteStopover(Flight flight, Stopover stopover) {
        // Remove stopover from flight
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:1: 错误: 需要';'
package airline management;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:249: 错误: 需要')'
        if (flight temporalConsistency() && flight.isAvailable()) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:249: 错误: 不是语句
        if (flight temporalConsistency() && flight.isAvailable()) {
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:249: 错误: 需要';'
        if (flight temporalConsistency() && flight.isAvailable()) {
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:256: 错误: 需要')'
        if (!flight.isAvailable() || passengers contains duplicates) {
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:256: 错误: 需要';'
        if (!flight.isAvailable() || passengers contains duplicates) {
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:256: 错误: 此处不允许使用变量声明
        if (!flight.isAvailable() || passengers contains duplicates) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:280: 错误: 需要')'
        if (flight is open) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:280: 错误: 需要';'
        if (flight is open) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample8\src\FJC.java:280: 错误: 此处不允许使用变量声明
        if (flight is open) {
                      ^
10 个错误
=== END COMPILE LOG ===*/
