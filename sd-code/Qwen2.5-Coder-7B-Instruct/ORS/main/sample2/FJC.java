import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

    // Getters and Setters
public User() {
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

 class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void addTrip(Trip trip) {
        if (trips.stream().noneMatch(t -> t.getDepartureDate().equals(trip.getDepartureDate()) &&
                t.getDepartureTime().equals(trip.getDepartureTime()))) {
            trips.add(trip);
        }
    }

    public boolean validateTripPostingFeasibility(LocalDate departureDate, LocalTime departureTime, LocalDate arrivalDate, LocalTime arrivalTime) {
        return departureDate.isBefore(arrivalDate) || (departureDate.isEqual(arrivalDate) && departureTime.isBefore(arrivalTime));
    }
}

 class Customer extends User {
    private List<Trip> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.bookings = new ArrayList<>();
    }

    public List<Trip> getBookings() {
        return bookings;
    }

    public void addBooking(Trip booking) {
        if (booking.getDepartureDate().isAfter(LocalDate.now().plusHours(2))) {
            bookings.add(booking);
        }
    }

    public boolean validateBookingEligibility(Trip trip, int bookingSeats, LocalDate bookingDate, LocalTime bookingTime) {
        if (trip.getSeats() >= bookingSeats && trip.getAvailableSeats() >= bookingSeats) {
            boolean isOverlapping = bookings.stream().anyMatch(b -> b.getDepartureDate().equals(bookingDate) &&
                    b.getDepartureTime().isBefore(bookingTime.plusHours(2)) &&
                    b.getArrivalTime().isAfter(bookingTime));
            return !isOverlapping;
        }
        return false;
    }

    public BigDecimal calculateDiscountedTripPrice(Trip trip, Customer customer, LocalDate bookingDate, LocalTime bookingTime) {
        if (customer instanceof CustomerWithMembership) {
            LocalDate currentDate = LocalDate.now();
            long hoursBeforeDeparture = ChronoUnit.HOURS.between(currentDate.atTime(bookingTime), trip.getDepartureDate().atTime(trip.getDepartureTime()));
            if (hoursBeforeDeparture >= 24) {
                return trip.getPrice().multiply(new BigDecimal(0.8));
            }
        }
        return trip.getPrice();
    }

    public boolean checkStopOverlapForIndirectTrips(List<Trip> trips) {
        for (int i = 0; i < trips.size(); i++) {
            for (int j = i + 1; j < trips.size(); j++) {
                if (trips.get(i).getStops().stream().anyMatch(stop -> trips.get(j).getStops().contains(stop))) {
                    return true;
                }
            }
        }
        return false;
    }

    public int computeMonthlyRewardPoints(LocalDate targetMonth) {
        return bookings.stream()
                .filter(b -> b.getBookingDate().getYear() == targetMonth.getYear() && b.getBookingDate().getMonthValue() == targetMonth.getMonthValue())
                .mapToInt(b -> b.getSeats() * 5)
                .sum();
    }
}

 class Trip {
    private Driver driver;
    private LocalDate departureDate;
    private LocalTime departureTime;
    private LocalDate arrivalDate;
    private LocalTime arrivalTime;
    private int seats;
    private int availableSeats;
    private BigDecimal price;
    private List<Stop> stops;

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Trip(Driver driver, LocalDate departureDate, LocalTime departureTime, LocalDate arrivalDate, LocalTime arrivalTime, int seats, BigDecimal price) {
        this.driver = driver;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalDate = arrivalDate;
        this.arrivalTime = arrivalTime;
        this.seats = seats;
        this.availableSeats = seats;
        this.price = price;
        this.stops = new ArrayList<>();
    }

    public Driver getDriver() {
        return driver;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    public int getSeats() {
        return seats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}

 class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }
}

 interface MembershipPackage {
    default BigDecimal calculateDiscount(Trip trip) {
        return trip.getPrice().multiply(new BigDecimal(0.8));
    }
}

 class CustomerWithMembership extends Customer implements MembershipPackage {
    // Additional methods or properties can be added here
public CustomerWithMembership() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:8: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:43: 错误: 无法将类 User中的构造器 User应用到给定类型;
        super(id, email, phoneNumber);
        ^
  需要: 没有参数
  找到:    String,String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:67: 错误: 无法将类 User中的构造器 User应用到给定类型;
        super(id, email, phoneNumber);
        ^
  需要: 没有参数
  找到:    String,String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:76: 错误: 找不到符号
public User() {
        }
        if (booking.getDepartureDate().isAfter(LocalDate.now().plusHours(2))) {
                                                              ^
  符号:   方法 plusHours(int)
  位置: 类 LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:94: 错误: 程序包ChronoUnit不存在
            long hoursBeforeDeparture = ChronoUnit.HOURS.between(currentDate.atTime(bookingTime), trip.getDepartureDate().atTime(trip.getDepartureTime()));
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:115: 错误: 找不到符号
                .filter(b -> b.getBookingDate().getYear() == targetMonth.getYear() && b.getBookingDate().getMonthValue() == targetMonth.getMonthValue())
                              ^
  符号:   方法 getBookingDate()
  位置: 类型为Trip的变量 b
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:115: 错误: 找不到符号
                .filter(b -> b.getBookingDate().getYear() == targetMonth.getYear() && b.getBookingDate().getMonthValue() == targetMonth.getMonthValue())
                                                                                       ^
  符号:   方法 getBookingDate()
  位置: 类型为Trip的变量 b
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample2\src\FJC.java:203: 错误: 无法将类 Customer中的构造器 Customer应用到给定类型;
 class CustomerWithMembership extends Customer implements MembershipPackage {
 ^
  需要: String,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
8 个错误
=== END COMPILE LOG ===*/
public CustomerWithMembership() {
}
