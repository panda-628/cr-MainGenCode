import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// User class representing a user with basic attributes
class User {
    private String id;
    private String email;
    private String phoneNumber;

public User() {
    }
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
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

// Driver class representing a driver with trips
class Driver extends User {
    private List<Trip> tripList;

public Driver() {
        this.tripList = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.tripList = new ArrayList<>();
    }

    // Getters and Setters
    public List<Trip> getTripList() {
        return tripList;
    }

    public void setTripList(List<Trip> tripList) {
        this.tripList = tripList;
    }

    public void addTrip(Trip trip) {
        this.tripList.add(trip);
    }

    public void removeTrip(Trip trip) {
        this.tripList.remove(trip);
    }
}

// Customer class representing a customer with membership and bookings
class Customer extends User {
    private Membership membership;
    private List<Trip> bookingList;

public Customer() {
        this.bookingList = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber, Membership membership) {
        super(id, email, phoneNumber);
        this.membership = membership;
        this.bookingList = new ArrayList<>();
    }

    // Getters and Setters
    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Trip> getBookingList() {
        return bookingList;
    }

    public void setBookingList(List<Trip> bookingList) {
        this.bookingList = bookingList;
    }

    public void addBooking(Trip trip) {
        this.bookingList.add(trip);
    }

    public void removeBooking(Trip trip) {
        this.bookingList.remove(trip);
    }
}

// Membership class representing a membership package
class Membership {
    private String type;

public Membership() {
    }
    public Membership(String type) {
        this.type = type;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

// Trip class representing a trip with departure and arrival stations, number of seats, departure and arrival times, price, and a list of stops
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private BigDecimal price;
    private List<Stop> stopList;

public Trip() {
        this.stopList = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, int numberOfSeats, LocalDateTime departureTime, LocalDateTime arrivalTime, BigDecimal price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stopList = new ArrayList<>();
    }

    // Getters and Setters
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

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<Stop> getStopList() {
        return stopList;
    }

    public void setStopList(List<Stop> stopList) {
        this.stopList = stopList;
    }

    public void addStop(Stop stop) {
        this.stopList.add(stop);
    }

    public void removeStop(Stop stop) {
        this.stopList.remove(stop);
    }
}

// Stop class representing a stop with an attribute like stop station
class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    // Getters and Setters
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

// OnlineRideshareSystem class representing the ORS system
class OnlineRideshareSystem {
    private List<Driver> driverList;
    private List<Customer> customerList;

    public OnlineRideshareSystem() {
        this.driverList = new ArrayList<>();
        this.customerList = new ArrayList<>();
    }

    // Getters and Setters
    public List<Driver> getDriverList() {
        return driverList;
    }

    public void setDriverList(List<Driver> driverList) {
        this.driverList = driverList;
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    public void setCustomerList(List<Customer> customerList) {
        this.customerList = customerList;
    }

    public void addDriver(Driver driver) {
        this.driverList.add(driver);
    }

    public void removeDriver(Driver driver) {
        this.driverList.remove(driver);
    }

    public void addCustomer(Customer customer) {
        this.customerList.add(customer);
    }

    public void removeCustomer(Customer customer) {
        this.customerList.remove(customer);
    }

    /**
     * Validate Booking Eligibility: Check if a customer can book seats on a trip.
     * @param customer The customer trying to book the trip
     * @param trip The trip being booked
     * @param bookingSeats The number of seats the customer wants to book
     * @param bookingTime The time the customer is making the booking
     * @return True if the booking is eligible, false otherwise
     */
    public boolean validateBookingEligibility(Customer customer, Trip trip, int bookingSeats, LocalDateTime bookingTime) {
        if (trip == null || trip.getNumberOfSeats() < bookingSeats) {
            return false;
        }

        if (bookingTime.isAfter(trip.getDepartureTime()) || bookingTime.isAfter(trip.getDepartureTime().minusHours(2))) {
            return false;
        }

        for (Trip existingTrip : customer.getBookingList()) {
            if (existingTrip.getDepartureTime() == trip.getDepartureTime() && existingTrip.getArrivalTime() == trip.getArrivalTime()) {
                return false;
            }
        }

        trip.setNumberOfSeats(trip.getNumberOfSeats() - bookingSeats);
        customer.addBooking(trip);
        return true;
    }

    /**
     * Calculate Discounted Trip Price: Compute the final price for a booking after applying reward discounts if applicable.
     * @param booking The booking made by the customer
     * @return The final price after discount
     */
    public BigDecimal calculateDiscountedTripPrice(Booking booking) {
        Trip trip = booking.getTrip();
        if (booking.getCustomer().getMembership().getType().equals("points") && booking.getBookingTime().isBefore(trip.getDepartureTime().minusHours(24))) {
            BigDecimal discount = trip.getPrice().multiply(new BigDecimal("0.2")).setScale(1, RoundingMode.HALF_UP);
            return trip.getPrice().subtract(discount).setScale(1, RoundingMode.HALF_UP);
        }
        return trip.getPrice();
    }

    /**
     * Check Stop Overlap for Indirect Trips: Determine if two indirect trips share any common stops.
     * @param trip1 The first trip
     * @param trip2 The second trip
     * @return True if any stop station is shared, false otherwise
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        if (trip1.getStopList().isEmpty() || trip2.getStopList().isEmpty()) {
            return false;
        }

        for (Stop stop1 : trip1.getStopList()) {
            for (Stop stop2 : trip2.getStopList()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Compute Monthly Reward Points: Calculate total reward points earned by a customer in the given current month.
     * @param customer The customer whose reward points are to be calculated
     * @param targetMonth The target month
     * @return The total reward points
     */
    public int computeMonthlyRewardPoints(Customer customer, int targetMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : customer.getBookingList()) {
            if (booking.getBookingTime().format(formatter).equals(targetMonth)) {
                totalPoints += booking.getTrip().getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Validate Trip Posting Feasibility: Check if a new trip can be posted by a driver without time conflicts.
     * @param driver The driver posting the trip
     * @param newTrip The new trip being posted
     * @return True if no time conflict, false otherwise
     */
    public boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        for (Trip existingTrip : driver.getTripList()) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) && newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

// Booking class representing a booking made by a customer on a trip
class Booking {
    private Trip trip;
    private Customer customer;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Trip trip, Customer customer, LocalDateTime bookingTime) {
        this.trip = trip;
        this.customer = customer;
        this.bookingTime = bookingTime;
    }

    // Getters and Setters
    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample10\src\FJC.java:347: 错误: 不兼容的类型: Trip无法转换为Booking
        for (Booking booking : customer.getBookingList()) {
                                                      ^
1 个错误
=== END COMPILE LOG ===*/
