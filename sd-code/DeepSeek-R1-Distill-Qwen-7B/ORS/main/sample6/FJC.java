import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Stop {
    private final String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    public String getStation() {
        return station;
    }
}

 class Booklet {
    private final Trip trip;
    private final User customer;
    private int seats;
    private LocalDate time;

public Booklet() {
    }
    public Booklet(Trip trip, User customer, int seats, LocalDate time) {
        this.trip = trip;
        this.customer = customer;
        this.seats = seats;
        this.time = time;
    }

    public Trip getTrip() {
        return trip;
    }

    public User getCustomer() {
        return customer;
    }

    public int getSeats() {
        return seats;
    }

    public LocalDate getTime() {
        return time;
    }
}

 class Trip {
    private final String departureStation;
    private final String arrivalStation;
    private int seats;
    private LocalDate departureTime;
    private LocalDate arrivalTime;
    private double price;
    private User driver;
    private List<Booklet> bookings;

public Trip() {
        this.bookings = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, int seats, LocalDate departureTime, LocalDate arrivalTime, double price, User driver) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.driver = driver;
        this.bookings = new ArrayList<>();
    }

    public boolean validateBooking(User customer, Trip trip) {
        if (!trip.isAvailable()) {
            return false;
        }

        int availableSeats = trip.getAvailableSeats();
        int bookingSeats = customer.getSeats();
        if (availableSeats < bookingSeats) {
            return false;
        }

        if (!isEligibleBookingTime(customer.getTime(), trip.departureTime)) {
            return false;
        }

        for (Booklet booking : trip.bookings) {
            if (booking.getStart() < trip.getEnd() && booking.getEnd() > trip.getStart()) {
                return false;
            }
        }

        trip.updateSeats(bookingSeats);
        return true;
    }

    public double discountedPrice() {
        if (!customer.hasPointsRewards || (trip.getBookingTime() + 24 * 60 * 60 * 1000) > trip.departureTime.getTime()) {
            return trip.price;
        }
        return trip.price * 0.8;
    }

    public boolean checkStopOverlap(Trip other) {
        for (Stop stop : this.stops) {
            if (other.hasStop(stop.station)) {
                return true;
            }
        }
        return false;
    }

    public int computeMonthlyPoints() {
        int total = 0;
        for (Booklet booking : getBooklets()) {
            LocalDate departure = booking.getTime();
            int month = departure.getMonth();
            int currentMonth = new Date().getMonth();
            if (month == currentMonth) {
                total += booking.getSeats() * 5;
            }
        }
        return total;
    }

    public boolean validatePosting() {
        if (driver == null) {
            return false;
        }

        if (!isEarlierThan(departureTime, arrivalTime)) {
            return false;
        }

        for (Trip existingTrip : getExistingTrips()) {
            if (timeConflicts(existingTrip)) {
                return false;
            }
        }

        return true;
    }

    private boolean isEligibleBookingTime(LocalDate bookingTime, LocalDate departureTime) {
        long twoHours = 2 * 60 * 60 * 1000;
        return departureTime.getTime() - twoHours > bookingTime.getTime();
    }

    private boolean isEarlierThan(LocalDate bookingTime, LocalDate departureTime) {
        return bookingTime.getTime() < departureTime.getTime();
    }

    private boolean timeConflicts(Trip existingTrip) {
        LocalDate newStart = Math.min(departureTime, arrivalTime);
        LocalDate newEnd = Math.max(departureTime, arrivalTime);
        LocalDate existingStart = existingTrip.getDeparture();
        LocalDate existingEnd = existingTrip.getArrival();

        return (newStart < existingEnd) && (newEnd > existingStart);
    }

    private void updateSeats(int seats) {
        this.seats = seats;
    }
}

 class User {
    private final String id;
    private final String email;
    private final String phone;
    private boolean isMember;
    private boolean hasPointsRewards;

public User() {
        this.isMember = false;
        this.hasPointsRewards = false;
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isMember = false;
        this.hasPointsRewards = false;
    }

    public boolean isEligibleForPoints() {
        return hasPointsRewards;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:30:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:69: 错误: 找不到符号
        if (!trip.isAvailable()) {
                 ^
  符号:   方法 isAvailable()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:73: 错误: 找不到符号
        int availableSeats = trip.getAvailableSeats();
                                 ^
  符号:   方法 getAvailableSeats()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:74: 错误: 找不到符号
        int bookingSeats = customer.getSeats();
                                   ^
  符号:   方法 getSeats()
  位置: 类型为User的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:79: 错误: 找不到符号
        if (!isEligibleBookingTime(customer.getTime(), trip.departureTime)) {
                                           ^
  符号:   方法 getTime()
  位置: 类型为User的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:84: 错误: 找不到符号
            if (booking.getStart() < trip.getEnd() && booking.getEnd() > trip.getStart()) {
                       ^
  符号:   方法 getStart()
  位置: 类型为Booklet的变量 booking
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:84: 错误: 找不到符号
            if (booking.getStart() < trip.getEnd() && booking.getEnd() > trip.getStart()) {
                                         ^
  符号:   方法 getEnd()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:84: 错误: 找不到符号
            if (booking.getStart() < trip.getEnd() && booking.getEnd() > trip.getStart()) {
                                                             ^
  符号:   方法 getEnd()
  位置: 类型为Booklet的变量 booking
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:84: 错误: 找不到符号
            if (booking.getStart() < trip.getEnd() && booking.getEnd() > trip.getStart()) {
                                                                             ^
  符号:   方法 getStart()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:94: 错误: 找不到符号
        if (!customer.hasPointsRewards || (trip.getBookingTime() + 24 * 60 * 60 * 1000) > trip.departureTime.getTime()) {
             ^
  符号:   变量 customer
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:94: 错误: 找不到符号
        if (!customer.hasPointsRewards || (trip.getBookingTime() + 24 * 60 * 60 * 1000) > trip.departureTime.getTime()) {
                                           ^
  符号:   变量 trip
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:94: 错误: 程序包trip不存在
        if (!customer.hasPointsRewards || (trip.getBookingTime() + 24 * 60 * 60 * 1000) > trip.departureTime.getTime()) {
                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:95: 错误: 找不到符号
            return trip.price;
                   ^
  符号:   变量 trip
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:97: 错误: 找不到符号
        return trip.price * 0.8;
               ^
  符号:   变量 trip
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:101: 错误: 找不到符号
        for (Stop stop : this.stops) {
                             ^
  符号: 变量 stops
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:102: 错误: station 在 Stop 中是 private 访问控制
            if (other.hasStop(stop.station)) {
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:102: 错误: 找不到符号
            if (other.hasStop(stop.station)) {
                     ^
  符号:   方法 hasStop(String)
  位置: 类型为Trip的变量 other
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:111: 错误: 找不到符号
        for (Booklet booking : getBooklets()) {
                               ^
  符号:   方法 getBooklets()
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:113: 错误: 不兼容的类型: Month无法转换为int
            int month = departure.getMonth();
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:114: 错误: 找不到符号
            int currentMonth = new Date().getMonth();
                                   ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:131: 错误: 找不到符号
        for (Trip existingTrip : getExistingTrips()) {
                                 ^
  符号:   方法 getExistingTrips()
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:142: 错误: 找不到符号
        return departureTime.getTime() - twoHours > bookingTime.getTime();
                            ^
  符号:   方法 getTime()
  位置: 类型为LocalDate的变量 departureTime
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:142: 错误: 找不到符号
        return departureTime.getTime() - twoHours > bookingTime.getTime();
                                                               ^
  符号:   方法 getTime()
  位置: 类型为LocalDate的变量 bookingTime
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:146: 错误: 找不到符号
        return bookingTime.getTime() < departureTime.getTime();
                          ^
  符号:   方法 getTime()
  位置: 类型为LocalDate的变量 bookingTime
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:146: 错误: 找不到符号
        return bookingTime.getTime() < departureTime.getTime();
                                                    ^
  符号:   方法 getTime()
  位置: 类型为LocalDate的变量 departureTime
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:150: 错误: 对于min(LocalDate,LocalDate), 找不到合适的方法
        LocalDate newStart = Math.min(departureTime, arrivalTime);
                                 ^
    方法 Math.min(int,int)不适用
      (参数不匹配; LocalDate无法转换为int)
    方法 Math.min(long,long)不适用
      (参数不匹配; LocalDate无法转换为long)
    方法 Math.min(float,float)不适用
      (参数不匹配; LocalDate无法转换为float)
    方法 Math.min(double,double)不适用
      (参数不匹配; LocalDate无法转换为double)
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:151: 错误: 对于max(LocalDate,LocalDate), 找不到合适的方法
        LocalDate newEnd = Math.max(departureTime, arrivalTime);
                               ^
    方法 Math.max(int,int)不适用
      (参数不匹配; LocalDate无法转换为int)
    方法 Math.max(long,long)不适用
      (参数不匹配; LocalDate无法转换为long)
    方法 Math.max(float,float)不适用
      (参数不匹配; LocalDate无法转换为float)
    方法 Math.max(double,double)不适用
      (参数不匹配; LocalDate无法转换为double)
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:152: 错误: 找不到符号
        LocalDate existingStart = existingTrip.getDeparture();
                                              ^
  符号:   方法 getDeparture()
  位置: 类型为Trip的变量 existingTrip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:153: 错误: 找不到符号
        LocalDate existingEnd = existingTrip.getArrival();
                                            ^
  符号:   方法 getArrival()
  位置: 类型为Trip的变量 existingTrip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:155: 错误: 二元运算符 '<' 的操作数类型错误
        return (newStart < existingEnd) && (newEnd > existingStart);
                         ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\ORS_sample6\src\FJC.java:155: 错误: 二元运算符 '>' 的操作数类型错误
        return (newStart < existingEnd) && (newEnd > existingStart);
                                                   ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
30 个错误
=== END COMPILE LOG ===*/
