package airline

management system;

import java.util.ArrayList;
import java.util.List;

class Flight {
    private String flightId;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private String arrivalTime;
    private List<FlightStopover> stopovers;
    private boolean isOpen;
    private boolean isPublished;
    private List<Reservation> confirmedReservations;

    public Flight(String flightId, Airport departure, Airport arrival, String depTime, String arrTime) {
        this.flightId = flightId;
        this.departureAirport = departure;
        this.arrivalAirport = arrival;
        this.departureTime = depTime;
        this.arrivalTime = arrTime;
        this.stopovers = new ArrayList<>();
        this.isOpen = true;
        this.isPublished = false;
        this.confirmedReservations = new ArrayList<>();
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(Airport departure) {
        this.departureAirport = departure;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(Airport arrival) {
        this.arrivalAirport = arrival;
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

    public List<FlightStopover> getStopovers() {
        return stopovers;
    }

    public void setStopovers(List<FlightStopover> stopovers) {
        this.stopovers = stopovers;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setIsOpen(boolean open) {
        this.isOpen = open;
    }

    public boolean isPublished() {
        return isPublished;
    }

    public void setPublished(boolean published) {
        this.isPublished = published;
    }

    public List<Reservation> getConfirmedReservations() {
        return confirmedReservations;
    }

    public void setConfirmedReservations(List<Reservation> reservations) {
        this.confirmedReservations = reservations;
    }

    public boolean publishFlight() {
        if (!isOpen) {
            return false;
        }
        if (!isValidFlight()) {
            return false;
        }
        this.isPublished = true;
        return true;
    }

    private boolean isValidFlight() {
        if (!departureTime.startsWith("yyyy-MM-dd HH:mm:ss")) {
            return false;
        }
        if (!arrivalTime.startsWith("yyyy-MM-dd HH:mm:ss")) {
            return false;
        }
        if (departureTime.equals(arrivalTime)) {
            return false;
        }
        if (departureAirport.getCity() != arrivalAirport.getCity()) {
            return false;
        }
        return true;
    }
}

class FlightStopover {
    private String stopoverId;
    private String departureTime;
    private String arrivalTime;
    private Airport airport;

public FlightStopover() {
    }
    public FlightStopover(String stopoverId, String departure, String arrival, Airport airport) {
        this.stopoverId = stopoverId;
        this.departureTime = departure;
        this.arrivalTime = arrival;
        this.airport = airport;
    }

    public String getStopoverId() {
        return stopoverId;
    }

    public void setStopoverId(String stopoverId) {
        this.stopoverId = stopoverId;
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

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    public boolean isValidStopover(Flight flight) {
        if (!isValidTimeRange(flight.departureTime, flight.arrivalTime)) {
            return false;
        }
        if (!airportHasCity(flight.departureAirport, flight.arrivalAirport)) {
            return false;
        }
        return true;
    }

    private boolean isValidTimeRange(String departure, String arrival) {
        String[] departureParts = departure.split("T");
        String[] arrivalParts = arrival.split("T");
        int departureYear = Integer.parseInt(departureParts[0]);
        int arrivalYear = Integer.parseInt(arrivalParts[0]);
        if (departureYear > arrivalYear) {
            return false;
        }
        if (departureYear == arrivalYear) {
            if (arrivalParts.length < 2) {
                return false;
            }
            String[] timeParts = arrivalParts[1].split(":");
            int arrivalHour = Integer.parseInt(timeParts[0]);
            int arrivalMinute = Integer.parseInt(timeParts[1]);
            if (arrivalHour < 0 || arrivalHour >= 24) {
                return false;
            }
            if (arrivalMinute < 0 || arrivalMinute >= 60) {
                return false;
            }
        }
        return true;
    }

    public static String[] getCityList() {
        // Implement city list
    }

    public static boolean isValidCity(String city) {
        // Implement city validation
    }
}

class FlightBooking {
    private String flightId;
    private List<Reservation> reservations;

public FlightBooking() {
    }
    public FlightBooking(String flightId, List<Reservation> reservations) {
        this.flightId = flightId;
        this.reservations = reservations;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public boolean createBooking(String[] passengerNames) {
        if (passengerNames == null || passengerNames.length == 0) {
            return false;
        }
        for (String name : passengerNames) {
            if (passengerExists(name)) {
                return false;
            }
        }
        if (!isCurrentTimeBeforeDeparture()) {
            return false;
        }
        List<Reservation> newReservations = new ArrayList<>();
        for (String name : passengerNames) {
            newReservations.add(new Reservation(name, this_flight));
        }
        this.reservations.addAll(newReservations);
        return true;
    }

    private boolean passengerExists(String passengerName) {
        // Check if any reservation has this passenger
        return false;
    }

    public boolean reserveFlight(String[] passengerNames) {
        if (!createBooking(passengerNames)) {
            return false;
        }
        for (Reservation res : newReservations) {
            res.setConfirmed(true);
        }
        return true;
    }

    public boolean confirmReservation(String reservationId) {
        if (!isReservationExists(reservationId)) {
            return false;
        }
        if (getReservation(reservationId).getFlight().isOpen()) {
            return true;
        }
        return false;
    }

    public boolean cancelReservation(String reservationId) {
        if (!isReservationExists(reservationId)) {
            return false;
        }
        if (!getReservation(reservationId).getFlight().isOpen()) {
            return false;
        }
        // Remove from flight's reservations
        return true;
    }

    public Flight getFlightByRes

    ReservationId(String reservationId) {
        // Find the flight by reservationId
        return null;
    }

    public boolean isReservationExists(String reservationId) {
        // Check if any reservation has this ID
        return false;
    }
}

class Passenger {
    private String passengerId;
    private String name;

public Passenger() {
    }
    public Passenger(String passengerId, String name) {
        this.passengerId = passengerId;
        this.name = name;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return name;
    }

    public void setPassengerName(String name) {
        this.name = name;
    }

    public boolean hasReservation(Reservation reservation) {
        // Check if passenger has a reservation
        return false;
    }
}

class Customer {
    private String customerId;
    private String name;

public Customer() {
    }
    public Customer(String customerId, String name) {
        this/customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean hasBookings(FlightBooking flightBooking) {
        // Check if customer has any bookings
        return false;
    }
}

class FlightReservation {
    private String reservationId;
    private String passengerName;
    private Flight flightId;

public FlightReservation() {
    }
    public FlightReservation(String reservationId, String passengerName, Flight flightId) {
        this.reservationId = reservationId;
        this.passengerName = passengerName;
        this.flightId = flightId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public Flight getFlightId() {
        return flightId;
    }

    public void setFlightId(Flight flightId) {
        this.flightId = flightId;
    }

    public boolean isConfirmed() {
        // Check if the reservation is confirmed
        return false;
    }

}

    // Helper methods
    private static boolean isTimeValid(String time) {
        if (!time.startsWith("yyyy-MM-dd HH:mm:ss")) {
            return false;
        }
        return true;
    }

private static boolean isStopoverValid(Flight flight, FlightStopover stopover) {
    if (!isValidTimeRange(flight.getDepartureTime(), stopover.getDepartureTime())) {
        return false;
    }
    if (!isValidTimeRange(stopover.getArrivalTime(), flight.getArrivalTime())) {
        return false;
    }
    return true;
}

// Implement more helper methods as needed
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:41:35
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R144_AirlineFlights_sample9\src\FJC.java:1: 错误: 需要';'
 * package airline management system;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R144_AirlineFlights_sample9\src\FJC.java:299: 错误: 需要';'
 * public Flight getFlightByRes ReservationId(String reservationId) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R144_AirlineFlights_sample9\src\FJC.java:299: 错误: 方法声明无效;
 * 需要返回类型
 * public Flight getFlightByRes ReservationId(String reservationId) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R144_AirlineFlights_sample9\src\FJC.java:414: 错误: 隐式声明的类
 * 是预览功能，默认情况下禁用。
 * private static boolean isTimeValid(String time) {
 * ^
 * （请使用 --enable-preview 以启用 隐式声明的类）
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R144_AirlineFlights_sample9\src\FJC.java:1: 错误:
 * 隐式声明的类不应有程序包声明
 * package airline management system;
 * ^
 * 5 个错误
 * === END COMPILE LOG ===
 */
