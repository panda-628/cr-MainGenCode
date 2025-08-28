import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Map;

 class Flight {
    private String id;
    private String departureAirport;
    private String arrivalAirport;
    private Date departureTime;
    private Date arrivalTime;
    private List<Stopover> stopovers;
    private List<String> passengers;
    private String status;

    public Flight(String id, String departureAirport, String arrivalAirport, 
                Date departureTime, Date arrivalTime, List<Stopover> stopovers, 
                List<String> passengers, String status) {
        this.id = id;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stopovers = stopovers;
        this.passengers = passengers;
        this.status = status;
    }

    @Override
public Flight() {
    }
    public String getId() { return id; }
    public String getDepartureAirport() { return departureAirport; }
    public String getArrivalAirport() { return arrivalAirport; }
    public Date getDepartureTime() { return departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public List<Stopover> getStopovers() { return stopovers; }
    public List<String> getPassengers() { return passengers; }
    public String getStatus() { return status; }

    public boolean canCreateBooking() {
        return canCreateBooking(passengers);
    }

    public void publish() {
        if (!isValidTime(departureTime) || !isValidTime(arrivalTime)) {
            return;
        }
        if (!isValidAirport(departureAirport, arrivalAirport)) {
            return;
        }
        if (!isFlightAvailable()) {
            return;
        }
        if (!isBookingPossible()) {
            return;
        }
        status = "booking";
        return true;
    }

    public boolean isFlightAvailable() {
        return getStatus() != "closed" && getStatus() != "booking" && canCreateBooking();
    }

    public boolean isBookingPossible() {
        return canCreateBooking();
    }

    public static boolean isValidTime(String timeString) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date = sdf.parse(timeString);
            return true;
        } catch (DateTimeException e) {
            return false;
        }
    }

    public static boolean isValidAirport(String departure, String arrival) {
        if (departure == null || arrival == null) {
            return false;
        }
        return true;
    }
}

 class Customer {
    private String id;
    private String name;
    private List<String> passengers;

public Customer() {
    }
    public Customer(String id, String name, List<String> passengers) {
        this.id = id;
        this.name = name;
        this.passengers = passengers;
    }

    @Override
    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getPassengers() { return passengers; }
}

 class Customer {
public Customer() {
    }
    public boolean createBooking(Flight flight, List<String> passengers) {
        if (!flight.canCreateBooking()) {
            return false;
        }
        for (String p : passengers) {
            if (p == null || p.isEmpty()) {
                return false;
            }
        }
        if (passengers == null || passengers.isEmpty()) {
            return false;
        }
        List<Reservation> reservations = new ArrayList<>();
        for (String passenger : passengers) {
            reservations.add(new Reservation(flight.getId(), passenger, generateReservationId(), true));
        }
        return reservations;
    }
}

 class Reservation {
    private final String flightId;
    private final String passengerName;
    private final String id;
    private boolean pending;
    private String createdAt;
    private String updatedAt;

public Reservation() {
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    public Reservation(String flightId, String passengerName, String id, boolean pending) {
        this.flightId = flightId;
        this.passengerName = passengerName;
        this.id = id;
        this.pending = pending;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "Reservation(" + id + ", " + flightId + ", " + passengerName + ")";
    }

    public boolean confirm() {
        if (!pending) {
            return false;
        }
        return true;
    }

    public boolean cancel() {
        if (!pending) {
            return false;
        }
        return true;
    }

    public List<Reservation> getReservations() {
        return Collections.singletonList(this);
    }
}

 class Stopover {
    private Date departureTime;
    private Date arrivalTime;
    private String departureAirport;
    private String arrivalAirport;
    private String departure;
    private String arrival;

public Stopover() {
    }
    public Stopover(String departure, String arrival, Date departureTime, Date arrivalTime) {
        this.departure = departure;
        this.arrival = arrival;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departure;
        this.arrivalAirport = arrival;
    }

    @Override
    public String getDeparture() { return departure; }
    public String getArrival() { return arrival; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public String getDepartureAirport() { return departureAirport; }
    public String getArrivalAirport() { return arrivalAirport; }

    public boolean isValidStopover(Stopover nextDep, Date nextDepTime, Date nextArrTime) {
        if (this.arrivalTime >= nextDepTime) {
            return false;
        }
        if (nextDepTime >= nextDepTime) {
            return false;
        }
        if (nextArrTime >= nextArrTime) {
            return false;
        }
        return true;
    }

    public void addStopover(Stopover stopover) {
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
            stopovers.add(stopover);
        }
    }

    public void deleteStopover(Stopover stopover) {
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
            stopovers.remove(stopover);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:43:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:103: 错误: 类重复: Customer
 class Customer {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:10: 错误: 找不到符号
    private Date departureTime;
            ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:11: 错误: 找不到符号
    private Date arrivalTime;
            ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:17: 错误: 找不到符号
                Date departureTime, Date arrivalTime, List<Stopover> stopovers, 
                ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:17: 错误: 找不到符号
                Date departureTime, Date arrivalTime, List<Stopover> stopovers, 
                                    ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:33: 错误: 找不到符号
public Customer() {
    }
    public Date getDepartureTime() { return departureTime; }
           ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:34: 错误: 找不到符号
    public Date getArrivalTime() { return arrivalTime; }
           ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:166: 错误: 找不到符号
    private Date departureTime;
            ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:167: 错误: 找不到符号
    private Date arrivalTime;
            ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:173: 错误: 找不到符号
    public Stopover(String departure, String arrival, Date departureTime, Date arrivalTime) {
                                                      ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:173: 错误: 找不到符号
    public Stopover(String departure, String arrival, Date departureTime, Date arrivalTime) {
                                                                          ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:190: 错误: 找不到符号
    public boolean isValidStopover(Stopover nextDep, Date nextDepTime, Date nextArrTime) {
                                                     ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:190: 错误: 找不到符号
    public boolean isValidStopover(Stopover nextDep, Date nextDepTime, Date nextArrTime) {
                                                                       ^
  符号:   类 Date
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:29: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:40: 错误: 无法将类 Flight中的方法 canCreateBooking应用到给定类型;
        return canCreateBooking(passengers);
               ^
  需要: 没有参数
  找到:    List<String>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:57: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:69: 错误: 找不到符号
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ^
  符号:   类 SimpleDateFormat
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:69: 错误: 找不到符号
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                   ^
  符号:   类 SimpleDateFormat
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:71: 错误: 找不到符号
            Date date = sdf.parse(timeString);
            ^
  符号:   类 Date
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:73: 错误: 找不到符号
        } catch (DateTimeException e) {
                 ^
  符号:   类 DateTimeException
  位置: 类 Flight
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:182: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:204: 错误: 找不到符号
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
                                      ^
  符号:   变量 flight
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:204: 错误: 找不到符号
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
                                                                 ^
  符号:   变量 flight
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:205: 错误: 找不到符号
            stopovers.add(stopover);
            ^
  符号:   变量 stopovers
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:210: 错误: 找不到符号
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
                                      ^
  符号:   变量 flight
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:210: 错误: 找不到符号
        if (isValidStopover(stopover, flight.getDepartureTime(), flight.getArrivalTime())) {
                                                                 ^
  符号:   变量 flight
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:211: 错误: 找不到符号
            stopovers.remove(stopover);
            ^
  符号:   变量 stopovers
  位置: 类 Stopover
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:97: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:137: 错误: 不兼容的类型: long无法转换为String
        this.createdAt = System.currentTimeMillis();
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:138: 错误: 不兼容的类型: long无法转换为String
        this.updatedAt = System.currentTimeMillis();
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R144_AirlineFlights_sample1\src\FJC.java:161: 错误: 找不到符号
        return Collections.singletonList(this);
               ^
  符号:   变量 Collections
  位置: 类 Reservation
31 个错误
=== END COMPILE LOG ===*/
