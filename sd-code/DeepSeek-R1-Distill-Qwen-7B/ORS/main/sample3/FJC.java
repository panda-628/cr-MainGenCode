import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;

class DateTime {
    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;

public DateTime() {
    }
    public DateTime(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date date = sdf.parse(dateStr);
        year = date.getYear();
        month = date.getMonth();
        day = date.getDate();
        hour = date.getHour();
        minute = date.getMinutes();
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        return sdf.format(new Date(year, month, day, hour, minute));
    }
}

class Stop {
    public String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    public String getStation() {
        return station;
    }
}

class Trip {
    public String departureTime;
    public String departureDate;
    public String arrivalTime;
    public String arrivalDate;
    public int seats;
    public List<Stop> stops;
    public String price;

    public Trip(String departureTime, String departureDate, String arrivalTime, String arrivalDate, int seats,
            List<Stop> stops, String price) {
        this.departureTime = departureTime;
        this.departureDate = departureDate;
        this.arrivalTime = arrivalTime;
        this.arrivalDate = arrivalDate;
        this.seats = seats;
        this.stops = stops;
        this.price = price;
    }

public Trip() {
    }
    public void setDeparts(String departureTime) {
        this.departureTime = departureTime;
    }

    public void setDeparts(String departureDate) {
        this.departureDate = departureDate;
    }

    public void setArrives(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setArrives(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public int getSeats() {
        return seats;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public boolean isEligibleForBooking(User user) {
        if (getSeats() <= 0) {
            return false;
        }

        if (!isCustomer) {
            return false;
        }

        DateTime tripDep = parseTime(getDepartureTime());
        DateTime bookingDep = parseTime(user.getBookingDep());
        tripDep = tripDep.add(new java.util.Date(), 2 * 60 * 60 * 1000); // Subtract 2 hours

        if (bookingDep >= tripDep) {
            return false;
        }

        User user = user;
        for (Trip existingTrip : getExistingTrips()) {
            if (areIntervalsOverlapping(this, existingTrip)) {
                return false;
            }
        }

        return true;
    }

    public double calculateDiscountedPrice(User user) {
        if (!user.isCustomer || !isEligibleForBooking(user)) {
            return Double.parseDouble(this.price);
        }

        double discountedPrice = this.price * 0.8;
        return Math.round(discountedPrice * 10) / 10.0;
    }

    public boolean checkStopOverlap(Trip otherTrip) {
        for (Stop stop : getStops()) {
            for (Stop otherStop : otherTrip.getStops()) {
                if (stop.getStation().equals(otherStop.getStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void computeMonthlyRewardPoints(int month) {
        if (getSeats() <= 0) {
            return;
        }

        DateTime departure = parseDateTime(getDepartureDate());
        int currentMonth = departure.getMonth() + 1;

        User customer = user;
        if (isEligibleForBooking(customer)) {
            int points = 5 * getSeats();
            customer.addPoints(points);
        }
    }

    public boolean validateTripPostingFeasibility() {
        if (!isValidDriver()) {
            return false;
        }

        if (getSeats() <= 0) {
            return false;
        }

        DateTime departure = parseTime(getDepartureTime());
        DateTime arrival = parseTime(getArrivalTime());
        if (departure >= arrival) {
            return false;
        }

        for (Trip existingTrip : getExistingTrips()) {
            if (areIntervalsOverlapping(this, existingTrip)) {
                return false;
            }
        }

        return true;
    }

    private static DateTime parseTime(String timeStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        return sdf.parse(timeStr);
    }

    private static Date parseDateTime(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.parse(dateStr);
    }

    private static boolean areIntervalsOverlapping(Trip trip1, Trip trip2) {
        DateTime trip1Dep = parseTime(trip1.getDepartureTime());
        DateTime trip1Arr = parseTime(trip1.getArrivalTime());
        DateTime trip2Dep = parseTime(trip2.getDepartureTime());
        DateTime trip2Arr = parseTime(trip2.getArrivalTime());

        if (trip1Dep >= trip2Dep && trip1Dep <= trip2Arr) {
            return true;
        }
        if (trip2Dep >= trip1Dep && trip2Dep <= trip1Arr) {
            return true;
        }
        return false;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:30:11
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:68: 错误: 已在类 Trip中定义了方法
 * setDeparts(String)
 * public void setDeparts(String departureDate) { this.departureDate =
 * departureDate; }
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:70: 错误: 已在类 Trip中定义了方法
 * setArrives(String)
 * public void setArrives(String arrivalDate) { this.arrivalDate = arrivalDate;
 * }
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:99: 错误: 找不到符号
 * public boolean isEligibleForBooking(User user) {
 * ^
 * 符号: 类 User
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:126: 错误: 找不到符号
 * public double calculateDiscountedPrice(User user) {
 * ^
 * 符号: 类 User
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:20: 错误: 找不到符号
 * hour = date.getHour();
 * ^
 * 符号: 方法 getHour()
 * 位置: 类型为Date的变量 date
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:104: 错误: 找不到符号
 * if (!isCustomer) {
 * ^
 * 符号: 变量 isCustomer
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:110: 错误: 找不到符号
 * tripDep = tripDep.add(new java.util.Date(), 2 * 60 * 60 * 1000); // Subtract
 * 2 hours
 * ^
 * 符号: 方法 add(Date,int)
 * 位置: 类型为DateTime的变量 tripDep
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:112: 错误: 二元运算符 '>=' 的操作数类型错误
 * if (bookingDep >= tripDep) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:116: 错误: 找不到符号
 * User user = user;
 * ^
 * 符号: 类 User
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:117: 错误: 找不到符号
 * for (Trip existingTrip : getExistingTrips()) {
 * ^
 * 符号: 方法 getExistingTrips()
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:131: 错误: 二元运算符 '*' 的操作数类型错误
 * double discountedPrice = this.price * 0.8;
 * ^
 * 第一个类型: String
 * 第二个类型: double
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:151: 错误: 不兼容的类型: Date无法转换为DateTime
 * DateTime departure = parseDateTime(getDepartureDate());
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:154: 错误: 找不到符号
 * User customer = user;
 * ^
 * 符号: 类 User
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:154: 错误: 找不到符号
 * User customer = user;
 * ^
 * 符号: 变量 user
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:162: 错误: 找不到符号
 * if (!isValidDriver()) {
 * ^
 * 符号: 方法 isValidDriver()
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:172: 错误: 二元运算符 '>=' 的操作数类型错误
 * if (departure >= arrival) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:176: 错误: 找不到符号
 * for (Trip existingTrip : getExistingTrips()) {
 * ^
 * 符号: 方法 getExistingTrips()
 * 位置: 类 Trip
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:187: 错误: 不兼容的类型: Date无法转换为DateTime
 * return sdf.parse(timeStr);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:201: 错误: 二元运算符 '>=' 的操作数类型错误
 * if (trip1Dep >= trip2Dep && trip1Dep <= trip2Arr) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:201: 错误: 二元运算符 '<=' 的操作数类型错误
 * if (trip1Dep >= trip2Dep && trip1Dep <= trip2Arr) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:204: 错误: 二元运算符 '>=' 的操作数类型错误
 * if (trip2Dep >= trip1Dep && trip2Dep <= trip1Arr) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java:204: 错误: 二元运算符 '<=' 的操作数类型错误
 * if (trip2Dep >= trip1Dep && trip2Dep <= trip1Arr) {
 * ^
 * 第一个类型: DateTime
 * 第二个类型: DateTime
 * 注:
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample3\src\FJC.java使用或覆盖了已过时的 API。
 * 注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
 * 22 个错误
 * === END COMPILE LOG ===
 */
