import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

 enum Status {
    Pending("Pending"),
    Confirmed("Confirmed"),
    Canceled("Canceled");
}

 class Flight {
    private final String id;
    private final Airport departureAirport;
    private final Airport arrivalAirport;
    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;
    private final String createdAt;
    private final LocalDateTime updatedAt;
    private final String status;
    private final Set<Passenger> passengers;
    private final List<Stopover> stopovers;
    
public Flight() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = Open.class;
        this.passengers = new HashSet<>();
        this.stopovers = new ArrayList<>();
    }
    public Flight(String id, Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
        this.id = id;
        this.departureAirport = departure;
        this.arrivalAirport = arrival;
        this.departureTime = departure;
        this.arrivalTime = arrival;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = Open.class;
        this.passengers = new HashSet<>();
        this.stopovers = new ArrayList<>();
    }

    public void setId(String id) { this.id = id; }
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setStatus(Status status) { this.status = status; }
    public void setPassengers(Set<Passenger> passengers) { this.passengers = passengers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }

    public boolean isOpen() {
        return Status.get(Status, this.status).equals(Open.class);
    }

    public boolean isPublished() {
        return Status.get(Status, this.status).equals(Published.class);
    }

    public boolean isClosed() {
        return Status.get(Status, this.status).equals(Closed.class);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDepartureAirport() { return departureAirport.getId(); }
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
    public String getArrivalAirport() { return arrivalAirport.getId(); }
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
    public String getDepartureTime() { return departureTime.toString(); }
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
    public String getArrivalTime() { return arrivalTime.toString(); }
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
    public String getCreatedAt() { return createdAt.toString(); }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public String getUpdatedAt() { return updatedAt.toString(); }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public Status getStatus() {
        String status = Status.get(Status, this.status);
        switch (status) {
            case Pending:
                return "Pending";
            case Confirmed:
                return "Confirmed";
            case Canceled:
                return "Canceled";
            default:
                return "Open";
        }
    }

    public Set<Passenger> getPassengers() { return passengers; }
    public void setPassengers(Set<Passenger> passengers) { this.passengers = passengers; }
    public List<Stopover> getStopovers() { return stopovers; }
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
}

 class Airport {
    private final String id;
    
public Airport() {
    }
    public Airport(String id) { this.id = id; }
    public void setId(String id) { this.id = id; }
    
    public String getId() { return id; }
}

 class Passenger {
    private final String id;
    
public Passenger() {
    }
    public Passenger(String id) { this.id = id; }
    public void setId(String id) { this.id = id; }
    
    public String getId() { return id; }
}

 class Stopover {
    private final Airport departureAirport;
    private final Airport arrivalAirport;
    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;
    
public Stopover() {
    }
    public Stopover(Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
        this.departureAirport = departure;
        this.arrivalAirport = arrival;
        this.departureTime = departure;
        this.arrivalTime = arrival;
    }

    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
}

 class Reservation {
    private final Flight flightId;
    private final Passenger passengerId;
    private final String status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    
public Reservation() {
    }
    public Reservation(Flight flight, Passenger passenger, String status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.flightId = flight;
        this.passengerId = passenger;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void setFlightId(Flight flight) { this.flightId = flight; }
    public void setPassengerId(Passenger passenger) { this.passengerId = passenger; }
    public void setStatus(String status) { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public String getStatus() {
        String status = Status.get(Status, this.status);
        switch (status) {
            case Pending:
                return "Pending";
            case Confirmed:
                return "Confirmed";
            case Canceled:
                return "Canceled";
            default:
                return "Open";
        }
    }
}

 class FlightManager {
    private final Set<Flight> flights = new HashSet<>();
    
public FlightManager() {
    }
    public void addFlight(Flight flight) {
        flights.add(flight);
    }
    
    public Flight getFlightById(String id) {
        for (Flight f : flights) {
            if (f.getId().equals(id)) {
                return f;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:42:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:26: 错误: 已在构造器 Flight中定义了变量 departure
    public Flight(String id, Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:26: 错误: 已在构造器 Flight中定义了变量 arrival
    public Flight(String id, Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
                                                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:63: 错误: 已在类 Flight中定义了方法 setId(String)
    public void setId(String id) { this.id = id; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:65: 错误: 已在类 Flight中定义了方法 setDepartureAirport(Airport)
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:67: 错误: 已在类 Flight中定义了方法 setArrivalAirport(Airport)
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:69: 错误: 已在类 Flight中定义了方法 setDepartureTime(LocalDateTime)
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:71: 错误: 已在类 Flight中定义了方法 setArrivalTime(LocalDateTime)
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:73: 错误: 已在类 Flight中定义了方法 setCreatedAt(LocalDateTime)
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:75: 错误: 已在类 Flight中定义了方法 setUpdatedAt(LocalDateTime)
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:91: 错误: 已在类 Flight中定义了方法 setPassengers(Set<Passenger>)
    public void setPassengers(Set<Passenger> passengers) { this.passengers = passengers; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:93: 错误: 已在类 Flight中定义了方法 setStopovers(List<Stopover>)
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:120: 错误: 已在构造器 Stopover中定义了变量 departure
    public Stopover(Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:120: 错误: 已在构造器 Stopover中定义了变量 arrival
    public Stopover(Airport departure, Airport arrival, LocalDateTime departure, LocalDateTime arrival) {
                                                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:9: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
    Pending("Pending"),
           ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:10: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
    Confirmed("Confirmed"),
             ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:11: 错误: 无法将枚举 Status中的构造器 Status应用到给定类型;
    Canceled("Canceled");
            ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:28: 错误: 不兼容的类型: LocalDateTime无法转换为Airport
        this.departureAirport = departure;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:29: 错误: 不兼容的类型: LocalDateTime无法转换为Airport
        this.arrivalAirport = arrival;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:32: 错误: 不兼容的类型: LocalDateTime无法转换为String
        this.createdAt = LocalDateTime.now();
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:34: 错误: 找不到符号
        this.status = Open.class;
                      ^
  符号:   类 Open
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:35: 错误: 找不到符号
        this.passengers = new HashSet<>();
                              ^
  符号:   类 HashSet
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:39: 错误: 无法为 final 变量 id 分配值
    public void setId(String id) { this.id = id; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:40: 错误: 无法为 final 变量 departureAirport 分配值
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:41: 错误: 无法为 final 变量 arrivalAirport 分配值
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:42: 错误: 无法为 final 变量 departureTime 分配值
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:43: 错误: 无法为 final 变量 arrivalTime 分配值
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:44: 错误: 无法为 final 变量 createdAt 分配值
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:44: 错误: 不兼容的类型: LocalDateTime无法转换为String
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:45: 错误: 无法为 final 变量 updatedAt 分配值
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:46: 错误: 无法为 final 变量 status 分配值
    public void setStatus(Status status) { this.status = status; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:46: 错误: 不兼容的类型: Status无法转换为String
    public void setStatus(Status status) { this.status = status; }
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:47: 错误: 无法为 final 变量 passengers 分配值
    public void setPassengers(Set<Passenger> passengers) { this.passengers = passengers; }
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:48: 错误: 无法为 final 变量 stopovers 分配值
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:51: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Open.class);
                                                      ^
  符号:   类 Open
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:51: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Open.class);
                          ^
  符号:   变量 Status
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:55: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Published.class);
                                                      ^
  符号:   类 Published
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:55: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Published.class);
                          ^
  符号:   变量 Status
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:59: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Closed.class);
                                                      ^
  符号:   类 Closed
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:59: 错误: 找不到符号
        return Status.get(Status, this.status).equals(Closed.class);
                          ^
  符号:   变量 Status
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:63: 错误: 无法为 final 变量 id 分配值
    public void setId(String id) { this.id = id; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:65: 错误: 无法为 final 变量 departureAirport 分配值
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:67: 错误: 无法为 final 变量 arrivalAirport 分配值
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:69: 错误: 无法为 final 变量 departureTime 分配值
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:71: 错误: 无法为 final 变量 arrivalTime 分配值
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:73: 错误: 无法为 final 变量 createdAt 分配值
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:73: 错误: 不兼容的类型: LocalDateTime无法转换为String
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:75: 错误: 无法为 final 变量 updatedAt 分配值
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:77: 错误: 找不到符号
        String status = Status.get(Status, this.status);
                                   ^
  符号:   变量 Status
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:79: 错误: 找不到符号
            case Pending:
                 ^
  符号:   变量 Pending
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:80: 错误: 不兼容的类型: String无法转换为Status
                return "Pending";
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:81: 错误: 找不到符号
            case Confirmed:
                 ^
  符号:   变量 Confirmed
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:82: 错误: 不兼容的类型: String无法转换为Status
                return "Confirmed";
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:83: 错误: 找不到符号
            case Canceled:
                 ^
  符号:   变量 Canceled
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:84: 错误: 不兼容的类型: String无法转换为Status
                return "Canceled";
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:86: 错误: 不兼容的类型: String无法转换为Status
                return "Open";
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:91: 错误: 无法为 final 变量 passengers 分配值
    public void setPassengers(Set<Passenger> passengers) { this.passengers = passengers; }
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:93: 错误: 无法为 final 变量 stopovers 分配值
    public void setStopovers(List<Stopover> stopovers) { this.stopovers = stopovers; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:100: 错误: 无法为 final 变量 id 分配值
    public void setId(String id) { this.id = id; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:109: 错误: 无法为 final 变量 id 分配值
    public void setId(String id) { this.id = id; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:121: 错误: 不兼容的类型: LocalDateTime无法转换为Airport
        this.departureAirport = departure;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:122: 错误: 不兼容的类型: LocalDateTime无法转换为Airport
        this.arrivalAirport = arrival;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:127: 错误: 无法为 final 变量 departureAirport 分配值
    public void setDepartureAirport(Airport departure) { this.departureAirport = departure; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:128: 错误: 无法为 final 变量 arrivalAirport 分配值
    public void setArrivalAirport(Airport arrival) { this.arrivalAirport = arrival; }
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:129: 错误: 无法为 final 变量 departureTime 分配值
    public void setDepartureTime(LocalDateTime departure) { this.departureTime = departure; }
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:130: 错误: 无法为 final 变量 arrivalTime 分配值
    public void setArrivalTime(LocalDateTime arrival) { this.arrivalTime = arrival; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:148: 错误: 无法为 final 变量 flightId 分配值
    public void setFlightId(Flight flight) { this.flightId = flight; }
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:149: 错误: 无法为 final 变量 passengerId 分配值
    public void setPassengerId(Passenger passenger) { this.passengerId = passenger; }
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:150: 错误: 无法为 final 变量 status 分配值
    public void setStatus(String status) { this.status = status; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:151: 错误: 无法为 final 变量 createdAt 分配值
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:152: 错误: 无法为 final 变量 updatedAt 分配值
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:155: 错误: 找不到符号
        String status = Status.get(Status, this.status);
                                   ^
  符号:   变量 Status
  位置: 类 Reservation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:157: 错误: 找不到符号
            case Pending:
                 ^
  符号:   变量 Pending
  位置: 类 Reservation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:159: 错误: 找不到符号
            case Confirmed:
                 ^
  符号:   变量 Confirmed
  位置: 类 Reservation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:161: 错误: 找不到符号
            case Canceled:
                 ^
  符号:   变量 Canceled
  位置: 类 Reservation
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample4\src\FJC.java:170: 错误: 找不到符号
    private final Set<Flight> flights = new HashSet<>();
                                            ^
  符号:   类 HashSet
  位置: 类 FlightManager
75 个错误
=== END COMPILE LOG ===*/
