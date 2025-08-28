import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phone;
    private boolean isMember;

public User() {
        this.isMember = false;
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isMember = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isMember() { return isMember; }
    public void setMember(boolean member) { isMember = member; }
}

class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    public void addTrip(Trip trip) { this.trips.add(trip); }
}

class Customer extends User {
    private Membership membership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private double price;
    private int availableSeats;
    private Driver driver;
    private List<Stop> stops;
    private List<Booking> bookings;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    public Trip(Driver driver, String departureStation, String arrivalStation,
                int seats, double price, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.availableSeats = seats;
        this.price = price;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.stops = new ArrayList<>();
        this.bookings = new ArrayList<>();
        driver.addTrip(this);
    }

    // Getters and Setters
public Trip() {
        this.stops = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public void addStop(Stop stop) { this.stops.add(stop); }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public boolean validateBookingEligibility(Customer customer, int seats, LocalDateTime bookingTime) {
        if (seats <= 0 || seats > this.availableSeats) return false;
        if (bookingTime.isAfter(this.departureTime.minusHours(2))) return false;

        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking.getBookingTime().toLocalDate().equals(bookingTime.toLocalDate())) {
                long start1 = existingBooking.getTrip().getDepartureTime().toEpochSecond(ChronoUnit.SECONDS);
                long end1 = existingBooking.getTrip().getArrivalTime().toEpochSecond(ChronoUnit.SECONDS);
                long start2 = this.departureTime.toEpochSecond(ChronoUnit.SECONDS);
                long end2 = this.arrivalTime.toEpochSecond(ChronoUnit.SECONDS);

                if (!(end1 <= start2 || end2 <= start1)) return false;
            }
        }

        this.availableSeats -= seats;
        return true;
    }

    public boolean checkStopOverlap(Trip otherTrip) {
        if (this.stops.isEmpty() || otherTrip.getStops().isEmpty()) return false;
        for (Stop stop1 : this.stops) {
            for (Stop stop2 : otherTrip.getStops()) {
                if (stop1.getStation().equals(stop2.getStation())) return true;
            }
        }
        return false;
    }

    public boolean validateTripFeasibility(Driver driver) {
        if (!driver.equals(this.driver)) return false;
        if (this.departureTime.isAfter(this.arrivalTime)) return false;
        for (Trip existingTrip : driver.getTrips()) {
            if (existingTrip == this) continue;

            long start1 = this.departureTime.toEpochSecond(ChronoUnit.SECONDS);
            long end1 = this.arrivalTime.toEpochSecond(ChronoUnit.SECONDS);
            long start2 = existingTrip.getDepartureTime().toEpochSecond(ChronoUnit.SECONDS);
            long end2 = existingTrip.getArrivalTime().toEpochSecond(ChronoUnit.SECONDS);

            if (!(end1 <= start2 || end2 <= start1)) return false;
        }
        return true;
    }
}

class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) { this.station = station; }

    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }
}

class Booking {
    private Trip trip;
    private Customer customer;
    private int seats;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Trip trip, Customer customer, int seats, LocalDateTime bookingTime) {
        this.trip = trip;
        this.customer = customer;
        this.seats = seats;
        this.bookingTime = bookingTime;
        trip.addBooking(this);
        customer.addBooking(this);
    }

    // Getters and Setters
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public double calculateDiscountedPrice() {
        if (customer.isMember() && customer.getMembership().getReward().getRewardType().equals("POINTS")) {
            long hours = ChronoUnit.HOURS.between(bookingTime, trip.getDepartureTime());
            if (hours >= 24) {
                return Math.round((trip.getPrice() * 0.8) * 10) / 10.0;
            }
        }
        return trip.getPrice();
    }
}

class Membership {
    private Reward reward;

public Membership() {
    }
    public Membership(Reward reward) { this.reward = reward; }

    public Reward getReward() { return reward; }
    public void setReward(Reward reward) { this.reward = reward; }
}

class Reward {
    private String rewardType;
    private double points;

public Reward() {
    }
    public Reward(String rewardType, double points) {
        this.rewardType = rewardType;
        this.points = points;
    }

    public String getRewardType() { return rewardType; }
    public void setRewardType(String rewardType) { this.rewardType = rewardType; }
    public double getPoints() { return points; }
    public void setPoints(double points) { this.points = points; }
}

class Customer extends User {
    // Already defined above
public Customer() {
    }
}

// Added methods in Customer class
public int computeMonthlyRewardPoints() {
    int totalPoints = 0;
    LocalDate currentMonth = LocalDate.now();
    for (Booking booking : this.bookings) {
        if (booking.getBookingTime().getMonth() == currentMonth.getMonth() &&
            booking.getBookingTime().getYear() == currentMonth.getYear()) {
            totalPoints += booking.getSeats() * 5;
        }
    }
    return totalPoints;
}
/*=== COMPILE LOG ===
2025-06-29 19:25:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\ORS_sample7\src\FJC.java:231: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public int computeMonthlyRewardPoints() {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
