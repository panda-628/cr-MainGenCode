import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class ORS {
    private List<User> users;
    private List<Driver> drivers;

    public ORS() {
        this.users = new ArrayList<>();
        this.drivers = new ArrayList<>();
    }

    // User methods
    public User registerUser(String id, String email, String phoneNumber) {
        User user = new User(id, email, phoneNumber);
        users.add(user);
        return user;
    }

    public boolean registerDriver(User user, String id, String email, String phoneNumber) {
        Driver driver = new Driver(id, email, phoneNumber);
        if (drivers.contains(user)) {
            drivers.add(driver);
            return true;
        }
        return false;
    }

    // Driver methods
    public boolean postTrip(User user, Trip trip) {
        if (user instanceof Driver) {
            Driver driver = (Driver) user;
            if (!drivers.contains(driver)) {
                return false;
            }
            if (trip.getDepartureTime().isAfter(trip.getArrivalTime())) {
                return false;
            }
            for (Trip existingTrip : driver.getTrips()) {
                if (trip.isOverlapping(existingTrip)) {
                    return false;
                }
            }
            driver.addTrip(trip);
            return true;
        }
        return false;
    }

    // Trip methods
    public boolean isOverlapping(Trip trip1, Trip trip2) {
        return trip1.getDepartureTime().isBefore(trip2.getArrivalTime())
                && trip2.getDepartureTime().isBefore(trip1.getArrivalTime());
    }

    // Stop methods
    public boolean hasCommonStop(Trip trip1, Trip trip2) {
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStation().equals(stop2.getStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Booking methods
    public boolean bookSeat(User user, Trip trip, int seats) {
        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            if (!customer.isEligible(trip, seats)) {
                return false;
            }
            Booking booking = new Booking(customer, trip, seats);
            customer.addBooking(booking);
            trip.setSeats(trip.getSeats() - seats);
            return true;
        }
        return false;
    }

    // Membership methods
    public boolean addMembership(User user, Membership membership) {
        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            customer.addMembership(membership);
            return true;
        }
        return false;
    }

    // Customer methods
    public int computeMonthlyRewardPoints(Customer customer, int year, int month) {
        return customer.computeMonthlyRewardPoints(year, month);
    }
}

public abstract class User {
    private String id;
    private String email;
    private String phoneNumber;
    private List<Booking> bookings;
    private Membership membership;

public User() {
        this.bookings = new ArrayList<>();
    }
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bookings = new ArrayList<>();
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public abstract void register();
}

 class Customer extends User {
public Customer() {
    }
    public Customer(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
    }

    public boolean bookSeat(Trip trip, int seats) {
        return ORS.getInstance().bookSeat(this, trip, seats);
    }

    public boolean addMembership(Membership membership) {
        return ORS.getInstance().addMembership(this, membership);
    }

    public int computeMonthlyRewardPoints(int year, int month) {
        return ORS.getInstance().computeMonthlyRewardPoints(this, year, month);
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

    public boolean postTrip(Trip trip) {
        return ORS.getInstance().postTrip(this, trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private double price;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<Stop> stops;

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, int seats, double price, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.price = price;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stops = new ArrayList<>();
    }

    public boolean isOverlapping(Trip otherTrip) {
        return ORS.getInstance().isOverlapping(this, otherTrip);
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    public String getArrivalStation() {
        return arrivalStation;
    }

    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }
}

 class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }
}

 class Booking {
    private User customer;
    private Trip trip;
    private int seats;
    private double price;

public Booking() {
    }
    public Booking(User customer, Trip trip, int seats) {
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.price = trip.getPrice();
    }

    public boolean isEligible() {
        return ORS.getInstance().isEligible(this, trip, seats);
    }

    public double getDiscountedPrice() {
        return ORS.getInstance().getDiscountedPrice(this, trip, seats);
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

 class Membership {
    private String type;
    private boolean hasPointsReward;

public Membership() {
    }
    public Membership(String type, boolean hasPointsReward) {
        this.type = type;
        this.hasPointsReward = hasPointsReward;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isHasPointsReward() {
        return hasPointsReward;
    }

    public void setHasPointsReward(boolean hasPointsReward) {
        this.hasPointsReward = hasPointsReward;
    }
}

 class ORS {
    private static ORS instance;
    private List<User> users;
    private List<Driver> drivers;

    private ORS() {
        this.users = new ArrayList<>();
        this.drivers = new ArrayList<>();
    }

    public static ORS getInstance() {
        if (instance == null) {
            instance = new ORS();
        }
        return instance;
    }

    // User methods
    public User registerUser(String id, String email, String phoneNumber) {
        User user = new User(id, email, phoneNumber);
        users.add(user);
        return user;
    }

    public boolean registerDriver(User user, String id, String email, String phoneNumber) {
        Driver driver = new Driver(id, email, phoneNumber);
        if (drivers.contains(user)) {
            drivers.add(driver);
            return true;
        }
        return false;
    }

    // Driver methods
    public boolean postTrip(User user, Trip trip) {
        if (user instanceof Driver) {
            Driver driver = (Driver) user;
            if (!drivers.contains(driver)) {
                return false;
            }
            if (trip.getDepartureTime().isAfter(trip.getArrivalTime())) {
                return false;
            }
            for (Trip existingTrip : driver.getTrips()) {
                if (trip.isOverlapping(existingTrip)) {
                    return false;
                }
            }
            driver.addTrip(trip);
            return true;
        }
        return false;
    }

    // Trip methods
    public boolean isOverlapping(Trip trip1, Trip trip2) {
        return trip1.getDepartureTime().isBefore(trip2.getArrivalTime())
                && trip2.getDepartureTime().isBefore(trip1.getArrivalTime());
    }

    // Stop methods
    public boolean hasCommonStop(Trip trip1, Trip trip2) {
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStation().equals(stop2.getStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Booking methods
    public boolean bookSeat(User user, Trip trip, int seats) {
        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            if (!customer.isEligible(trip, seats)) {
                return false;
            }
            Booking booking = new Booking(customer, trip, seats);
            customer.addBooking(booking);
            trip.setSeats(trip.getSeats() - seats);
            return true;
        }
        return false;
    }

    // Membership methods
    public boolean addMembership(User user, Membership membership) {
        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            customer.addMembership(membership);
            return true;
        }
        return false;
    }

    // Customer methods
    public int computeMonthlyRewardPoints(Customer customer, int year, int month) {
        return customer.computeMonthlyRewardPoints(year, month);
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:01:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:102: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:378: 错误: 类重复: ORS
 class ORS {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:18: 错误: User是抽象的; 无法实例化
        User user = new User(id, email, phoneNumber);
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:47: 错误: 找不到符号
            driver.addTrip(trip);
                  ^
  符号:   方法 addTrip(Trip)
  位置: 类型为Driver的变量 driver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:75: 错误: 找不到符号
public User() {
            }
            if (!customer.isEligible(trip, seats)) {
                         ^
  符号:   方法 isEligible(Trip,int)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:79: 错误: 找不到符号
            customer.addBooking(booking);
                    ^
  符号:   方法 addBooking(Booking)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:177: 错误: Driver不是抽象的, 并且未覆盖User中的抽象方法register()
 class Driver extends User {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:186: 错误: 找不到符号
        return ORS.getInstance().postTrip(this, trip);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:218: 错误: 找不到符号
        return ORS.getInstance().isOverlapping(this, otherTrip);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:159: 错误: Customer不是抽象的, 并且未覆盖User中的抽象方法register()
 class Customer extends User {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:165: 错误: 找不到符号
        return ORS.getInstance().bookSeat(this, trip, seats);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:169: 错误: 找不到符号
        return ORS.getInstance().addMembership(this, membership);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:173: 错误: 找不到符号
        return ORS.getInstance().computeMonthlyRewardPoints(this, year, month);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:312: 错误: 找不到符号
        return ORS.getInstance().isEligible(this, trip, seats);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample3\src\FJC.java:316: 错误: 找不到符号
        return ORS.getInstance().getDiscountedPrice(this, trip, seats);
                  ^
  符号:   方法 getInstance()
  位置: 类 ORS
15 个错误
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
public Driver() {
}
public Customer() {
}
