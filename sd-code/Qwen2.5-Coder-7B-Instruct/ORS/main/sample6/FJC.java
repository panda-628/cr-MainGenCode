import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

 class User {
    private String id;
    private String email;
    private String phoneNumber;
    private Membership membership;

    // Getters and Setters
public User() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

 class Driver {
    private String id;
    private String email;
    private String phoneNumber;
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.trips = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }

    // Method to add a trip
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    // Method to remove a trip
    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }
}

 class Customer {
    private String id;
    private String email;
    private String phoneNumber;
    private List<Trip> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bookings = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public List<Trip> getBookings() { return bookings; }
    public void setBookings(List<Trip> bookings) { this.bookings = bookings; }

    // Method to book a trip
    public boolean bookTrip(Trip trip, int seats) {
        if (!trip.isAvailable(seats)) {
            return false;
        }

        if (!canBook(trip.getDepartureTime())) {
            return false;
        }

        bookings.add(trip);
        trip.reserveSeats(seats);
        return true;
    }

    // Method to check booking eligibility
    public boolean canBook(LocalDateTime departureTime) {
        LocalDateTime now = LocalDateTime.now();
        return now.minusHours(2).isBefore(departureTime);
    }

    // Method to calculate discounted trip price
    public double calculateDiscountedPrice(Trip trip) {
        if (this.membership != null && this.membership instanceof RewardsMembership) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime bookingTime = trip.getDepartureTime().minusHours(24);
            if (now.isAfter(bookingTime)) {
                return trip.getPrice() * 0.8;
            }
        }
        return trip.getPrice();
    }
}

 class Trip {
    private String id;
    private Driver driver;
    private List<Stop> stops;
    private int seats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;

public Trip() {
    }
    public Trip(String id, List<Stop> stops, int seats, LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.id = id;
        this.stops = stops;
        this.seats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Method to check availability
    public boolean isAvailable(int seats) {
        return this.seats >= seats;
    }

    // Method to reserve seats
    public void reserveSeats(int seats) {
        this.seats -= seats;
    }

    // Method to validate trip posting feasibility
    public static boolean validateTripFeasibility(List<Trip> existingTrips, Trip newTrip) {
        for (Trip existingTrip : existingTrips) {
            if (existingTrip.getDepartureTime().isBefore(newTrip.getArrivalTime()) &&
                existingTrip.getArrivalTime().isAfter(newTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

 class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    // Getter and Setter
    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }
}

public abstract class Membership {
    public abstract double calculateDiscount(double price);
public Membership() {
    }
}

 class RewardsMembership extends Membership {
    @Override
public RewardsMembership() {
    }
    public double calculateDiscount(double price) {
        return price * 0.8;
    }
}

 class ORS {
public ORS() {
    }
    public static void main(String[] args) {
        // Example usage
        Driver driver = new Driver("D1", "driver@example.com", "1234567890");
        Customer customer = new Customer("C1", "customer@example.com", "0987654321");
        Membership membership = new RewardsMembership();

        customer.setMembership(membership);

        List<Stop> stops = new ArrayList<>();
        stops.add(new Stop("Station A"));
        stops.add(new Stop("Station B"));

        Trip trip = new Trip("T1", stops, 5, LocalDateTime.now().plusHours(4), LocalDateTime.now().plusHours(6), 100.0);

        if (trip.validateTripFeasibility(driver.getTrips())) {
            driver.addTrip(trip);
            if (customer.bookTrip(trip, 3)) {
                System.out.println("Booking successful. Discounted price: " + customer.calculateDiscountedPrice(trip));
            } else {
                System.out.println("Booking failed.");
            }
        } else {
            System.out.println("Trip posting failed.");
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample6\src\FJC.java:183: 错误: 类 Membership 是公共的, 应在名为 Membership.java 的文件中声明
public abstract class Membership {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample6\src\FJC.java:104: 错误: 找不到符号
public Membership() {
        }
        if (this.membership != null && this.membership instanceof RewardsMembership) {
                ^
  符号: 变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample6\src\FJC.java:104: 错误: 找不到符号
        if (this.membership != null && this.membership instanceof RewardsMembership) {
                                           ^
  符号: 变量 membership
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample6\src\FJC.java:201: 错误: 找不到符号
        customer.setMembership(membership);
                ^
  符号:   方法 setMembership(Membership)
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample6\src\FJC.java:209: 错误: 无法将类 Trip中的方法 validateTripFeasibility应用到给定类型;
        if (trip.validateTripFeasibility(driver.getTrips())) {
                ^
  需要: List<Trip>,Trip
  找到:    List<Trip>
  原因: 实际参数列表和形式参数列表长度不同
5 个错误
=== END COMPILE LOG ===*/
