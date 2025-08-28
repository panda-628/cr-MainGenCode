import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;

 class User {
    private String id;
    private String email;
    private String phone;
    private boolean isMember;
    
public User() {
    }
    public User(String id, String email, String phone, boolean isMember) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isMember = isMember;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isMember() { return isMember; }
    public void setIsMember(boolean isMember) { this.isMember = isMember; }
    
    public boolean canBookTrip(Trip trip) {
        return trip.hasAvailableSeats() && trip.getAvailableSeats() >= 1 &&
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                !hasTimeConflict(trip);
    }

    public boolean canBookEligible(Trip trip) {
        return trip.hasAvailableSeats() && trip.getAvailableSeats() >= 1 &&
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                !hasTimeConflict(trip);
    }

    public double getDiscountedPrice(Trip trip) {
        if (!canBookEligible(trip)) {
            return trip.getPrice();
        }
        return trip.getPrice() * 0.8;
    }

    public void book(Trip trip) {
        if (canBookEligible(trip)) {
            trip.updateSeats(trip.getAvailableSeats() - 1);
            System.out.println("Booking successful for " + trip);
        } else {
            System.out.println("Booking not allowed for " + trip);
        }
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private Date departure;
    private Date arrival;
    private double price;
    
public Trip() {
    }
    public Trip(String departureStation, String arrivalStation, int seats, Date departure, Date arrival, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.departure = departure;
        this.arrival = arrival;
        this.price = price;
    }

    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean hasAvailableSeats() {
        return seats > 0;
    }

    public int getAvailableSeats() {
        return seats;
    }

    public boolean isFull() {
        return seats == 0;
    }

    public void updateSeats(int newSeats) {
        if (newSeats >= 0) {
            seats = newSeats;
        }
    }

    public boolean isEligibleForDiscount() {
        return isMember() && (departure - arrival).days >= 24;
    }

    public boolean isEligibleForEligibility() {
        return hasAvailableSeats() && isEligibleForDiscount();
    }

    public double getEligiblePrice(Trip trip) {
        if (!isEligibleForEligibility(trip)) {
            return trip.getPrice();
        }
        return trip.getPrice() * 0.8;
    }

    public void checkBooking(Trip trip) {
        if (trip.hasAvailableSeats() && (trip.getDepartureTime() - departure).days >= -2) {
            updateSeats(trip.getAvailableSeats() - 1);
            System.out.println("Booking successful for " + trip);
        } else {
            System.out.println("Booking not allowed for " + trip);
        }
    }
}

 class Trips {
    private List<Trip> trips;
    private int currentMonth;
    
    public Trips() {
        this.trips = new ArrayList<>();
        this.currentMonth = -1;
    }

    public void add(Trip trip) {
        if (trip.isFull()) {
            System.out.println("Cannot add trip with " + trip.getDepartureStation() + " as it is full.");
            return;
        }
        trips.add(trip);
        System.out.println("Added trip from " + trip.getDepartureStation() + " to " + trip.getArrivalStation());
    }

    public void remove(Trip trip) {
        trips.remove(trip);
        int seats = 0;
        for (Trip t : trips) {
            seats += t.getAvailableSeats();
        }
        System.out.println("Available seats after removal: " + seats);
    }

    public boolean hasAvailableSeats(Trip trip) {
        return trip.hasAvailableSeats();
    }

    public int getAvailableSeats(Trip trip) {
        return trip.getAvailableSeats();
    }

    public boolean hasTimeConflict(Trip trip) {
        for (Trip t : trips) {
            if (t.hasTimeConflict(trip)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasTimeConflict(Trip trip) {
        return isOverlapping(trip.getDeparture(), trip.getArrival(), getDeparture(), getArrival());
    }

    private boolean isOverlapping(Date departure1, Date arrival1, Date departure2, Date arrival2) {
        if (departure1 > arrival2) return false;
        if (arrival1 < departure2) return true;
        return false;
    }

    public boolean isTimeConflict(Trip trip) {
        return hasTimeConflict(trip);
    }

    public void checkStopOverlap(Trip trip) {
        for (Trip t : trips) {
            if (checkStopOverlap(trip, t)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkStopOverlap(Trip trip1, Trip trip2) {
        for (String stop1 : trip1.getStations()) {
            for (String stop2 : trip2.getStations()) {
                if (stop1.equals(stop2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void post(Trip trip) {
        if (!trip.checkBooking()) {
            System.out.println("Cannot post trip: " + trip);
            return;
        }

        if (!trip.validateTime()) {
            System.out.println("Invalid trip time: " + trip);
            return;
        }

        if (trip.hasTimeConflict()) {
            System.out.println("Cannot post trip due to time conflict: " + trip);
            return;
        }

        trips.add(trip);
        System.out.println("Trip added successfully: " + trip);
    }

    private void validateTime() {
        if (trip.getDeparture() >= trip.getArrival()) {
            throw new IllegalArgumentException("Departure time must be before arrival time.");
        }
    }
}

 class Station {
    private String station;

    public Station(String station) {
        this.station = station;
    }

    public String getStation() { return station; }
    
    public void add(String station) { this.station = station; }
}

 class StationsManager {
    private List<Station> stations;
    public StationsManager() {
        this.stations = new ArrayList<>();
    }

    public void addStation(String station) {
        stations.add(new Station(station));
    }

    public boolean containsStation(String station) {
        for (Station s : stations) {
            if (s.getStation().equals(station)) {
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:29:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:172: 错误: 已在类 Trips中定义了方法 hasTimeConflict(Trip)
    public boolean hasTimeConflict(Trip trip) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:32: 错误: 找不到符号
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                     ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:32: 错误: 找不到符号
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                                               ^
  符号:   方法 getArrivalTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:33: 错误: 找不到符号
                !hasTimeConflict(trip);
                 ^
  符号:   方法 hasTimeConflict(Trip)
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:38: 错误: 找不到符号
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                     ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:38: 错误: 找不到符号
                (trip.getDepartureTime() - trip.getArrivalTime()).days >= -2 &&
                                               ^
  符号:   方法 getArrivalTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:39: 错误: 找不到符号
                !hasTimeConflict(trip);
                 ^
  符号:   方法 hasTimeConflict(Trip)
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:104: 错误: 找不到符号
        return isMember() && (departure - arrival).days >= 24;
               ^
  符号:   方法 isMember()
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:104: 错误: 二元运算符 '-' 的操作数类型错误
        return isMember() && (departure - arrival).days >= 24;
                                        ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:112: 错误: 无法将类 Trip中的方法 isEligibleForEligibility应用到给定类型;
        if (!isEligibleForEligibility(trip)) {
             ^
  需要: 没有参数
  找到:    Trip
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:119: 错误: 找不到符号
        if (trip.hasAvailableSeats() && (trip.getDepartureTime() - departure).days >= -2) {
                                             ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:165: 错误: 找不到符号
            if (t.hasTimeConflict(trip)) {
                 ^
  符号:   方法 hasTimeConflict(Trip)
  位置: 类型为Trip的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:173: 错误: 找不到符号
        return isOverlapping(trip.getDeparture(), trip.getArrival(), getDeparture(), getArrival());
                                 ^
  符号:   方法 getDeparture()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:173: 错误: 找不到符号
        return isOverlapping(trip.getDeparture(), trip.getArrival(), getDeparture(), getArrival());
                                                      ^
  符号:   方法 getArrival()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:173: 错误: 找不到符号
        return isOverlapping(trip.getDeparture(), trip.getArrival(), getDeparture(), getArrival());
                                                                     ^
  符号:   方法 getDeparture()
  位置: 类 Trips
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:173: 错误: 找不到符号
        return isOverlapping(trip.getDeparture(), trip.getArrival(), getDeparture(), getArrival());
                                                                                     ^
  符号:   方法 getArrival()
  位置: 类 Trips
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:177: 错误: 二元运算符 '>' 的操作数类型错误
        if (departure1 > arrival2) return false;
                       ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:178: 错误: 二元运算符 '<' 的操作数类型错误
        if (arrival1 < departure2) return true;
                     ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:189: 错误: 不兼容的类型: 意外的返回值
                return true;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:192: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:196: 错误: 找不到符号
        for (String stop1 : trip1.getStations()) {
                                 ^
  符号:   方法 getStations()
  位置: 类型为Trip的变量 trip1
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:197: 错误: 找不到符号
            for (String stop2 : trip2.getStations()) {
                                     ^
  符号:   方法 getStations()
  位置: 类型为Trip的变量 trip2
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:207: 错误: 无法将类 Trip中的方法 checkBooking应用到给定类型;
        if (!trip.checkBooking()) {
                 ^
  需要: Trip
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:212: 错误: 找不到符号
        if (!trip.validateTime()) {
                 ^
  符号:   方法 validateTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:217: 错误: 找不到符号
        if (trip.hasTimeConflict()) {
                ^
  符号:   方法 hasTimeConflict()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:227: 错误: 找不到符号
        if (trip.getDeparture() >= trip.getArrival()) {
            ^
  符号:   变量 trip
  位置: 类 Trips
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample7\src\FJC.java:227: 错误: 找不到符号
        if (trip.getDeparture() >= trip.getArrival()) {
                                   ^
  符号:   变量 trip
  位置: 类 Trips
27 个错误
=== END COMPILE LOG ===*/
