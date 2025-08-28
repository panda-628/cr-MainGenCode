import java.util.ArrayList;
import java.util.List;

 class Flight {
    private final String flightId;
    private final Airport dep;
    private final Airport arr;
    private final Date departureTime;
    private final Date arrivalTime;
    private final String status;
    private List<Stopover> stopovers;

    public Flight(String flightId, Airport dep, Airport arr, Date departureTime, Date arrivalTime, String status) {
        this.flightId = flightId;
        this.dep = dep;
        this.arr = arr;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
        this.stopovers = new ArrayList<>();
    }

    public String getFlightId() {
        return flightId;
    }

    public Airport getDepartureAirport() {
        return dep;
    }

    public Airport getArrivalAirport() {
        return arr;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public List<Stopover> getStopovers() {
        return stopovers;
    }

    public void addStopover(Stopover stopover) {
        stopovers.add(stopover);
    }

    public void deleteStopover(int index) {
        stopovers.remove(index);
    }

    public boolean isOpen() {
        return status.equals(Flight.OPEN);
    }

    public void publish() {
        if (!isOpen()) {
            return false;
        }
        if (getDepartureTime() <= getCurrentTime() || getArrivalTime() <= getDepartureTime()) {
            return false;
        }
        if (getDepartureAirport() != getArrivalAirport()) {
            return false;
        }
        return true;
    }

    public boolean createBooking(Flight flight, List<Passenger> passengers) {
        if (!isOpen()) {
            return false;
        }
        if (getDepartureTime() <= getCurrentTime()) {
            return false;
        }
        for (Passenger p : passengers) {
            if (flight.getPassengerReservations(p) != null) {
                return false;
            }
        }
        int rid = 1;
        for (Passenger p : passengers) {
            Flight_reservation flightRes = new FlightReservation(flight, p, rid);
            flight.addReservation(flightRes);
            rid++;
        }
        return true;
    }

    public void confirmReservation(Reservation res) {
        res.setConfirmed(true);
    }

    public void cancelReservation(Reservation res) {
        res.setConfirmed(false);
        res.setStatus(Flight.CANCELED);
    }

    public void closeFlight() {
        if (!isOpen()) {
            return;
        }
        for (Reservation res : getReservations()) {
            res.setConfirmed(false);
            res.setStatus(Flight.CANCELED);
        }
        getStatus().equals(Flight.CLOSED);
    }

    public List<Reservation> retrieveConfirmedReservations() {
        List<Reservation> resList = new ArrayList<>();
        for (Reservation res : getReservations()) {
            if (res.getStatus() == Flight.CONFIRMED) {
                resList.add(res);
            }
        }
        return resList;
    }
}

 enum Status {
    UNCONFIRMED,
    CONFIRMED,
    CANCELED,
    OPEN,
    CLOSE
}

 class Stopover {
    private final int index;
    private final Airport airport;
    private final Date departureTime;
    private final Date arrivalTime;

public Stopover() {
    }
    public Stopover(int index, Airport airport, Date departureTime, Date arrivalTime) {
        this.index = index;
        this.airport = airport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public int getIndex() {
        return index;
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

 class Airports {
    private final List<String> cities;

public Airports() {
    }
    public Airports(List<String> cities) {
        this.cities = cities;
    }

    public void addCity(String city) {
        cities.add(city);
    }

    public List<String> getCities() {
        return cities;
    }
}

 class Passenger {
    private final String name;

public Passenger() {
    }
    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

 class Reservation {
    private final Flight flight;
    private final Passenger passenger;
    private final int rid;

public Reservation() {
    }
    public Reservation(Flight flight, Passenger passenger, int rid) {
        this.flight = flight;
        this.passenger = passenger;
        this.rid = rid;
    }

    public Flight getFlight() {
        return flight;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public int getRid() {
        return rid;
    }

    @Override
    public String toString() {
        return "Reservation(" + rid + ") for " + passenger.getName() + " on " + flight + ")";
    }

    @Override
    public boolean equals(Reservation other) {
        return rid == other.rid && flight == other.flight && passenger == other.passenger;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public void setRid(int rid) {
        this.rid = rid;
    }

    public int hashCode() {
        return rid * 31 + flight.hashCode() + passenger.hashCode();
    }
}

 class Customer {
    private final String name;
    private List<Passenger> passengers;

public Customer() {
    }
    public Customer(String name, List<Passenger> passengers) {
        this.name = name;
        this.passengers = passengers;
    }

    public String getName() {
        return name;
    }

    public void addPassenger(Passenger passenger) {
        if (passengers == null || passengers.isEmpty()) {
            passengers.add(passenger);
        } else {
            passengers.add(passenger);
        }
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:42:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:6: 错误: 找不到符号
    private final Airport dep;
                  ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:7: 错误: 找不到符号
    private final Airport arr;
                  ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:8: 错误: 找不到符号
    private final Date departureTime;
                  ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:9: 错误: 找不到符号
    private final Date arrivalTime;
                  ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:13: 错误: 找不到符号
    public Flight(String flightId, Airport dep, Airport arr, Date departureTime, Date arrivalTime, String status) {
                                   ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:13: 错误: 找不到符号
    public Flight(String flightId, Airport dep, Airport arr, Date departureTime, Date arrivalTime, String status) {
                                                ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:13: 错误: 找不到符号
    public Flight(String flightId, Airport dep, Airport arr, Date departureTime, Date arrivalTime, String status) {
                                                             ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:13: 错误: 找不到符号
    public Flight(String flightId, Airport dep, Airport arr, Date departureTime, Date arrivalTime, String status) {
                                                                                 ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:27: 错误: 找不到符号
    public Airport getDepartureAirport() {
           ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:31: 错误: 找不到符号
    public Airport getArrivalAirport() {
           ^
  符号:   类 Airport
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:35: 错误: 找不到符号
    public Date getDepartureTime() {
           ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:39: 错误: 找不到符号
    public Date getArrivalTime() {
           ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:138: 错误: 找不到符号
    private final Airport airport;
                  ^
  符号:   类 Airport
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:139: 错误: 找不到符号
    private final Date departureTime;
                  ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:140: 错误: 找不到符号
    private final Date arrivalTime;
                  ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:142: 错误: 找不到符号
    public Stopover(int index, Airport airport, Date departureTime, Date arrivalTime) {
                               ^
  符号:   类 Airport
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:142: 错误: 找不到符号
    public Stopover(int index, Airport airport, Date departureTime, Date arrivalTime) {
                                                ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:142: 错误: 找不到符号
    public Stopover(int index, Airport airport, Date departureTime, Date arrivalTime) {
                                                                    ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:153: 错误: 找不到符号
    public Airport getAirport() {
           ^
  符号:   类 Airport
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:157: 错误: 找不到符号
    public Date getDepartureTime() {
           ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:161: 错误: 找不到符号
    public Date getArrivalTime() {
           ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:60: 错误: 找不到符号
        return status.equals(Flight.OPEN);
                                   ^
  符号:   变量 OPEN
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:65: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:67: 错误: 找不到符号
        if (getDepartureTime() <= getCurrentTime() || getArrivalTime() <= getDepartureTime()) {
                                  ^
  符号:   方法 getCurrentTime()
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:68: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:71: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:73: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:80: 错误: 找不到符号
        if (getDepartureTime() <= getCurrentTime()) {
                                  ^
  符号:   方法 getCurrentTime()
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:84: 错误: 找不到符号
            if (flight.getPassengerReservations(p) != null) {
                      ^
  符号:   方法 getPassengerReservations(Passenger)
  位置: 类型为Flight的变量 flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:90: 错误: 找不到符号
            Flight_reservation flightRes = new FlightReservation(flight, p, rid);
            ^
  符号:   类 Flight_reservation
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:90: 错误: 找不到符号
            Flight_reservation flightRes = new FlightReservation(flight, p, rid);
                                               ^
  符号:   类 FlightReservation
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:98: 错误: 找不到符号
        res.setConfirmed(true);
           ^
  符号:   方法 setConfirmed(boolean)
  位置: 类型为Reservation的变量 res
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:102: 错误: 找不到符号
        res.setConfirmed(false);
           ^
  符号:   方法 setConfirmed(boolean)
  位置: 类型为Reservation的变量 res
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:103: 错误: 找不到符号
        res.setStatus(Flight.CANCELED);
                            ^
  符号:   变量 CANCELED
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:110: 错误: 找不到符号
        for (Reservation res : getReservations()) {
                               ^
  符号:   方法 getReservations()
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:111: 错误: 找不到符号
            res.setConfirmed(false);
               ^
  符号:   方法 setConfirmed(boolean)
  位置: 类型为Reservation的变量 res
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:112: 错误: 找不到符号
            res.setStatus(Flight.CANCELED);
                                ^
  符号:   变量 CANCELED
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:114: 错误: 找不到符号
        getStatus().equals(Flight.CLOSED);
                                 ^
  符号:   变量 CLOSED
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:119: 错误: 找不到符号
        for (Reservation res : getReservations()) {
                               ^
  符号:   方法 getReservations()
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:120: 错误: 找不到符号
            if (res.getStatus() == Flight.CONFIRMED) {
                   ^
  符号:   方法 getStatus()
  位置: 类型为Reservation的变量 res
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:120: 错误: 找不到符号
            if (res.getStatus() == Flight.CONFIRMED) {
                                         ^
  符号:   变量 CONFIRMED
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:222: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:228: 错误: 无法为 final 变量 flight 分配值
        this.flight = flight;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:232: 错误: 无法为 final 变量 passenger 分配值
        this.passenger = passenger;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample3\src\FJC.java:236: 错误: 无法为 final 变量 rid 分配值
        this.rid = rid;
            ^
45 个错误
=== END COMPILE LOG ===*/
