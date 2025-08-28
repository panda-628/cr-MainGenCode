import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// Represents a user in the system
class User {
    private String id;
    private String email;
    private String phone;

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

// Represents a driver who can post trips
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }
}

// Represents a customer who can book trips
class Customer extends User {
    private List<Booking> bookings;
    private Membership membership;

public Customer() {
        this.bookings = new ArrayList<>();
        this.membership = null;
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
        this.membership = null;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

// Represents a trip posted by a driver
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private Driver driver;
    private List<Stop> stops;

    public Trip(Driver driver, String departureStation, String arrivalStation, 
                int seats, LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.availableSeats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
        driver.addTrip(this);
    }

    // Getters and Setters
public Trip() {
        this.stops = new ArrayList<>();
    }
    public String getDepartureStation() { return departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public int getSeats() { return seats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Driver getDriver() { return driver; }
    public List<Stop> getStops() { return stops; }

    public void addStop(Stop stop) {
        this.stops.add(stop);
    }

    public LocalDateTime getStartTime() {
        return this.departureTime;
    }

    public LocalDateTime getEndTime() {
        return this.arrivalTime;
    }

    /**
     * Validates if a trip can be posted without time conflicts
     * @param newTrip the trip to be validated
     * @return true if no time conflict exists
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (this.getDriver() == null) {
            return false;
        }
        if (newTrip.getDepartureTime().isAfter(newTrip.getArrivalTime())) {
            return false;
        }
        for (Trip existingTrip : this.driver.getTrips()) {
            if (existingTrip == newTrip) continue;
            if (isTimeOverlap(existingTrip, newTrip)) {
                return false;
            }
        }
        return true;
    }

    private boolean isTimeOverlap(Trip trip1, Trip trip2) {
        return !(trip1.getArrivalTime().isBefore(trip2.getDepartureTime()) || 
                trip1.getDepartureTime().isAfter(trip2.getArrivalTime()));
    }
}

// Represents a stop in an indirect trip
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

// Represents a booking made by a customer
class Booking {
    private LocalDateTime bookingTime;
    private int seats;
    private Trip trip;
    private boolean isEligible;
    private String status;

public Booking() {
        this.isEligible = false;
        this.status = "PENDING";
    }
    public Booking(Customer customer, Trip trip, int seats, LocalDateTime bookingTime) {
        this.seats = seats;
        this.trip = trip;
        this.bookingTime = bookingTime;
        this.isEligible = false;
        this.status = "PENDING";
        customer.addBooking(this);
    }

    // Getters and Setters
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public boolean isEligible() { return isEligible; }
    public void setEligible(boolean eligible) { isEligible = eligible; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /**
     * Validates booking eligibility and updates trip availability
     * @param customer the customer making the booking
     * @return true if booking is valid
     */
    public boolean validateBookingEligibility(Customer customer) {
        Trip trip = this.getTrip();
        if (trip.getAvailableSeats() < this.seats) {
            return false;
        }
        if (this.getBookingTime().plusHours(2).isBefore(trip.getDepartureTime())) {
            if (checkOverlap(customer)) {
                return false;
            }
            trip.setAvailableSeats(trip.getAvailableSeats() - this.seats);
            this.setEligible(true);
            return true;
        }
        return false;
    }

    private boolean checkOverlap(Customer customer) {
        for (Booking booking : customer.getBookings()) {
            if (booking != this && isTimeOverlap(booking.getTrip(), this.trip)) {
                return true;
            }
        }
        return false;
    }

    private boolean isTimeOverlap(Trip trip1, Trip trip2) {
        return !(trip1.getArrivalTime().isBefore(trip2.getDepartureTime()) || 
               trip1.getDepartureTime().isAfter(trip2.getArrivalTime()));
    }

    /**
     * Calculates the discounted trip price if applicable
     * @return the final price after discount
     */
    public double calculateDiscountedPrice() {
        if (this.getTrip() != null && this.getEligible()) {
            Membership membership = this.getTrip().getDriver().getMembership();
            if (membership != null && 
                ChronoUnit.HOURS.between(this.getBookingTime(), this.getTrip().getDepartureTime()) >= 24) {
                return this.getTrip().getPrice() * 0.8;
            }
        }
        return this.getTrip().getPrice();
    }
}

// Represents a membership with rewards
class Membership {
    private String type;
    private int points;

public Membership() {
    }
    public Membership(String type, int points) {
        this.type = type;
        this.points = points;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
}

 class OnlineRideshareSystem {
public OnlineRideshareSystem() {
    }
    public static void main(String[] args) {
        // Example usage
        Driver driver = new Driver("D1", "driver@example.com", "1234567890");
        Customer customer = new Customer("C1", "customer@example.com", "0987654321");
        Membership membership = new Membership("Points", 1000);
        customer.setMembership(membership);

        // Create a trip
        LocalDateTime departure = LocalDateTime.of(2023, 12, 20, 8, 0);
        LocalDateTime arrival = LocalDateTime.of(2023, 12, 20, 10, 0);
        Trip trip = new Trip(driver, "City A", "City B", 4, departure, arrival, 50.0);

        // Create booking
        Booking booking = new Booking(customer, trip, 2, LocalDateTime.now());
        booking.validateBookingEligibility(customer);
        System.out.println("Booking Eligible: " + booking.isEligible());
        System.out.println("Discounted Price: " + booking.calculateDiscountedPrice());
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:25:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\ORS_sample9\src\FJC.java:233: 错误: 找不到符号
        if (this.getTrip() != null && this.getEligible()) {
                                          ^
  符号: 方法 getEligible()
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\ORS_sample9\src\FJC.java:234: 错误: 找不到符号
            Membership membership = this.getTrip().getDriver().getMembership();
                                                              ^
  符号:   方法 getMembership()
  位置: 类 Driver
2 个错误
=== END COMPILE LOG ===*/
