package rideshare;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;
    private boolean hasMembership;
    private String membershipPoints;

    public User(String id, String email, String phone, boolean isDriver, boolean hasMembership,
            String membershipPoints) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
        this.hasMembership = hasMembership;
        this.membershipPoints = membershipPoints;
    }

public User() {
    }
    public void setIsDriver(boolean isDriver) {
        this.isDriver = isDriver;
    }

    public void setHasMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }

    public void setMembershipPoints(String membershipPoints) {
        this.membershipPoints = membershipPoints;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

class Customer extends User {
public Customer() {
    }
    public Customer(String id, String email, String phone, boolean hasMembership, String membershipPoints) {
        super(id, email, phone, false, hasMembership, membershipPoints);
    }
}

class Driver extends User {
    public Driver(String id, String email, String phone, boolean isDriver, boolean hasMembership,
            String membershipPoints) {
        super(id, email, phone, isDriver, hasMembership, membershipPoints);
public Driver() {
        }
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private String departureTime;
    private String arrivalTime;
    private String price;
    private boolean isIndirect;

    public Trip(String departureStation, String arrivalStation, int seats, String departureTime, String arrivalTime,
            String price, boolean isIndirect) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.isIndirect = isIndirect;
    }

public Trip() {
    }
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setIsIndirect(boolean isIndirect) {
        this.isIndirect = isIndirect;
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public String getArrivalStation() {
        return arrivalStation;
    }

    public int getSeats() {
        return seats;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getPrice() {
        return price;
    }

    public boolean isIndirect() {
        return isIndirect;
    }
}

class TripsLog {
    private List<Trip> trips;

    public TripsLog() {
        this.trips = new ArrayList<>();
    }

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }

    public TripsLog getTrips() {
        return this.trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public List<Trip> getTrips() {
        return this.trips;
    }
}

class ComputationalRequirements {

public ComputationalRequirements() {
    }
    public static boolean validateBookingEligibility(Customer customer, Trip trip) {
        // Check if trip exists
        for (Trip existingTrip : trips) {
            if (existingTrip.getDepartureTime().equals(trip.getDepartureTime()) &&
                    existingTrip.getArrivalTime().equals(trip.getArrivalTime())) {
                return false;
            }
        }

        // Check if seats are available
        if (trip.getSeats() < 1) {
            return false;
        }

        // Check if customer can book
        if (!customer.isDriver) {
            return false;
        }

        // Check if booking time is at least 2 hours before departure
        Date departure = parseTime(trip.getDepartureTime());
        Date arrival = parseTime(trip.getArrivalTime());
        Date now = new Date();
        Date bookingTime = parseTime(customer.getBookingTime());

        if ((departure.getTime() - bookingTime.getTime()).getHours() < 2) {
            return false;
        }

        // Update seats
        trip.setSeats(trip.getSeats() - 1);

        return true;
    }

    public static double calculateDiscountedTripPrice(Customer customer, Trip trip) {
        // Check if customer has membership
        if (!customer.hasMembership) {
            return Double.parseDouble(trip.getPrice());
        }

        // Check if booking is at least 24 hours before departure
        Date departure = parseTime(trip.getDepartureTime());
        Date bookingTime = parseTime(customer.getBookingTime());

        int hours = ((departure.getTime() - bookingTime.getTime()).getHours());
        if (hours >= 24) {
            double discount = 0.2 * Double.parseDouble(trip.getPrice());
            return Double.parseDouble(trip.getPrice()) - discount;
        }

        return Double.parseDouble(trip.getPrice());
    }

    public static boolean checkStopOverlapForIndirectTrips(Driver driver, Trip trip1, Trip trip2) {
        if (!trip1.isIndirect || !trip2.isIndirect) {
            return false;
        }

        // Get all stops for both trips
        List<String> stops1 = getStops(trip1);
        List<String> stops2 = getStops(trip2);

        // Check for common stops
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }

        return false;
    }

    public static int computeMonthlyRewardPoints(Customer customer, Date currentDate) {
        int points = 0;

        // Filter trips within the current month
        for (Trip trip : trips) {
            String departure = trip.getDepartureTime();
            String arrival = trip.getArrivalTime();

            // Check if departure is within the current month
            if (parseTime(departure).getTime() >= parseTime(minuteOfDay(currentDate)) &&
                    parseTime(departure).getTime() < parseTime(endOfMonth(currentDate))) {
                points += 5 * trip.getSeats();
            }
        }

        return points;
    }

    public static boolean validateTripPostingFeasibility(Driver driver, Trip trip) {
        // Check if driver exists
        if (!driver.isDriver) {
            return false;
        }

        // Check if trip time is valid
        if (!isValidTime(trip.getDepartureTime(), trip.getArrivalTime())) {
            return false;
        }

        // Check for time conflicts with existing trips
        for (Trip existingTrip : trips) {
            if (checkTimeConflict(trip, existingTrip)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isValidTime(String departure, String arrival) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date d = sdf.parse(departure);
        Date a = sdf.parse(arrival);

        if (d >= a) {
            return false;
        }

        return true;
    }

    private static boolean checkTimeConflict(Trip trip1, Trip trip2) {
        // Get departure and arrival times
        String[] trip1Times = trip1.getDepartureTime().split(" ");
        String[] trip2Times = trip2.getDepartureTime().split(" ");
        String[] trip1Arrival = trip1.getArrivalTime().split(" ");
        String[] trip2Arrival = trip2.getArrivalTime().split(" ");

        // Get departure and arrival times
        Date trip1Departure = parseTime(trip1Times[0] + " " + trip1Times[1]);
        Date trip1Arrival = parseTime(trip1Arrival[0] + " " + trip1Arrival[1]);
        Date trip2Departure = parseTime(trip2Times[0] + " " + trip2Times[1]);
        Date trip2Arrival = parseTime(trip2Arrival[0] + " " + trip2Arrival[1]);

        // Check for overlap
        if ((trip1Departure <= trip2Departure && trip2Departure <= trip1Arrival) ||
                (trip2Departure <= trip1Departure && trip1Departure <= trip2Arrival)) {
            return true;
        }

        return false;
    }

    private static Date parseTime(String time) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        return sdf.parse(time);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:29:17
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:170: 错误: 已在类 TripsLog中定义了方法
 * getTrips()
 * public List<Trip> getTrips() {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:163: 错误: 不兼容的类型:
 * List<Trip>无法转换为TripsLog
 * return this.trips;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:179: 错误: 找不到符号
 * for (Trip existingTrip : trips) {
 * ^
 * 符号: 变量 trips
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:192: 错误: isDriver 在 User 中是 private
 * 访问控制
 * if (!customer.isDriver) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:200: 错误: 找不到符号
 * Date bookingTime = parseTime(customer.getBookingTime());
 * ^
 * 符号: 方法 getBookingTime()
 * 位置: 类型为Customer的变量 customer
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:202: 错误: 无法取消引用long
 * if ((departure.getTime() - bookingTime.getTime()).getHours() < 2) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:214: 错误: hasMembership 在 User 中是
 * private 访问控制
 * if (!customer.hasMembership) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:220: 错误: 找不到符号
 * Date bookingTime = parseTime(customer.getBookingTime());
 * ^
 * 符号: 方法 getBookingTime()
 * 位置: 类型为Customer的变量 customer
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:222: 错误: 无法取消引用long
 * int hours = ((departure.getTime() - bookingTime.getTime()).getHours());
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:232: 错误: isIndirect 在 Trip 中是
 * private 访问控制
 * if (!trip1.isIndirect || !trip2.isIndirect) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:232: 错误: isIndirect 在 Trip 中是
 * private 访问控制
 * if (!trip1.isIndirect || !trip2.isIndirect) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:237: 错误: 找不到符号
 * List<String> stops1 = getStops(trip1);
 * ^
 * 符号: 方法 getStops(Trip)
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:238: 错误: 找不到符号
 * List<String> stops2 = getStops(trip2);
 * ^
 * 符号: 方法 getStops(Trip)
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:254: 错误: 找不到符号
 * for (Trip trip : trips) {
 * ^
 * 符号: 变量 trips
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:259: 错误: 找不到符号
 * if (parseTime(departure).getTime() >= parseTime(minuteOfDay(currentDate)) &&
 * ^
 * 符号: 方法 minuteOfDay(Date)
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:260: 错误: 找不到符号
 * parseTime(departure).getTime() < parseTime(endOfMonth(currentDate))) {
 * ^
 * 符号: 方法 endOfMonth(Date)
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:270: 错误: isDriver 在 User 中是 private
 * 访问控制
 * if (!driver.isDriver) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:280: 错误: 找不到符号
 * for (Trip existingTrip : trips) {
 * ^
 * 符号: 变量 trips
 * 位置: 类 ComputationalRequirements
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:294: 错误: 二元运算符 '>=' 的操作数类型错误
 * if (d >= a) {
 * ^
 * 第一个类型: Date
 * 第二个类型: Date
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:310: 错误: 已在方法
 * checkTimeConflict(Trip,Trip)中定义了变量 trip1Arrival
 * Date trip1Arrival = parseTime(trip1Arrival[0] + " " + trip1Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:310: 错误: 需要数组, 但找到Date
 * Date trip1Arrival = parseTime(trip1Arrival[0] + " " + trip1Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:310: 错误: 需要数组, 但找到Date
 * Date trip1Arrival = parseTime(trip1Arrival[0] + " " + trip1Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:312: 错误: 已在方法
 * checkTimeConflict(Trip,Trip)中定义了变量 trip2Arrival
 * Date trip2Arrival = parseTime(trip2Arrival[0] + " " + trip2Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:312: 错误: 需要数组, 但找到Date
 * Date trip2Arrival = parseTime(trip2Arrival[0] + " " + trip2Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:312: 错误: 需要数组, 但找到Date
 * Date trip2Arrival = parseTime(trip2Arrival[0] + " " + trip2Arrival[1]);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:315: 错误: 二元运算符 '<=' 的操作数类型错误
 * if ((trip1Departure <= trip2Departure && trip2Departure <= trip1Arrival) ||
 * ^
 * 第一个类型: Date
 * 第二个类型: Date
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:315: 错误: 二元运算符 '<=' 的操作数类型错误
 * if ((trip1Departure <= trip2Departure && trip2Departure <= trip1Arrival) ||
 * ^
 * 第一个类型: Date
 * 第二个类型: Date
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:316: 错误: 二元运算符 '<=' 的操作数类型错误
 * (trip2Departure <= trip1Departure && trip1Departure <= trip2Arrival)) {
 * ^
 * 第一个类型: Date
 * 第二个类型: Date
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\ORS_sample1\src\FJC.java:316: 错误: 二元运算符 '<=' 的操作数类型错误
 * (trip2Departure <= trip1Departure && trip1Departure <= trip2Arrival)) {
 * ^
 * 第一个类型: Date
 * 第二个类型: Date
 * 29 个错误
 * === END COMPILE LOG ===
 */
