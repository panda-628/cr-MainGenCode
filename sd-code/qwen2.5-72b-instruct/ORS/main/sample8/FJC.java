import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a user in the ORS system.
 */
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

/**
 * Represents a trip in the ORS system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<String> stops; // For indirect trips
    private int seats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private Driver driver;

    public Trip(String departureStation, String arrivalStation, List<String> stops, int seats,
                LocalDateTime departureTime, LocalDateTime arrivalTime, double price, Driver driver) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops;
        this.seats = seats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.driver = driver;
        this.driver.addTrip(this); // Maintain bidirectional relationship
    }

    // Getters and Setters
public Trip() {
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public List<String> getStops() { return stops; }
    public void setStops(List<String> stops) { this.stops = stops; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }

    /**
     * Check if two indirect trips share any common stops.
     * @param otherTrip The other trip to compare with.
     * @return True if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip otherTrip) {
        if (this.stops == null || otherTrip.getStops() == null) return false;
        return this.stops.stream().anyMatch(otherTrip.getStops()::contains);
    }
}

/**
 * Represents a driver in the ORS system.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    // Getters and Setters
    public List<Trip> getTrips() { return trips; }
    public void addTrip(Trip trip) { this.trips.add(trip); }

    /**
     * Validate trip posting feasibility.
     * @param newTrip The new trip to be posted.
     * @return True if no time conflict, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) &&
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false; // Time conflict detected
            }
        }
        return true; // No conflict
    }
}

/**
 * Represents a customer in the ORS system.
 */
class Customer extends User {
    private Membership membership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone, Membership membership) {
        super(id, email, phone);
        this.membership = membership;
        this.bookings = new ArrayList<>();
    }

    // Getters and Setters
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }

    /**
     * Compute total reward points earned by a customer in the given current month.
     * @param currentMonth The current month (yyyy-MM format).
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingTime().format(formatter).equals(currentMonth) && membership.getType().equals("points")) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }
        return totalPoints;
    }
}

/**
 * Represents a booking in the ORS system.
 */
class Booking {
    private Trip trip;
    private Customer customer;
    private LocalDateTime bookingTime;
    private int seatsBooked;

public Booking() {
    }
    public Booking(Trip trip, Customer customer, LocalDateTime bookingTime, int seatsBooked) {
        this.trip = trip;
        this.customer = customer;
        this.bookingTime = bookingTime;
        this.seatsBooked = seatsBooked;
        this.customer.addBooking(this); // Maintain bidirectional relationship
    }

    // Getters and Setters
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }

    /**
     * Validate booking eligibility.
     * @return True if the booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility() {
        if (trip == null || trip.getSeats() < seatsBooked) return false;
        if (bookingTime.isAfter(trip.getDepartureTime().minusHours(2))) return false;

        // Check for time overlap with existing bookings
        for (Booking existingBooking : customer.getBookings()) {
            if (!existingBooking.equals(this) &&
                !existingBooking.getTrip().getDepartureTime().isAfter(trip.getArrivalTime()) &&
                !existingBooking.getTrip().getArrivalTime().isBefore(trip.getDepartureTime())) {
                return false;
            }
        }

        // Update available seats
        trip.setSeats(trip.getSeats() - seatsBooked);
        return true;
    }

    /**
     * Calculate the final price after applying reward discounts.
     * @return The final price (with one decimal place).
     */
    public double calculateDiscountedTripPrice() {
        if (customer.getMembership() != null && customer.getMembership().getType().equals("discount") &&
            bookingTime.isBefore(trip.getDepartureTime().minusHours(24))) {
            return Math.round(trip.getPrice() * seatsBooked * 0.8 * 10.0) / 10.0;
        }
        return trip.getPrice() * seatsBooked;
    }
}

/**
 * Represents a membership package in the ORS system.
 */
class Membership {
    private String type; // "cashback", "discount", "points"
    private double rewardValue;

public Membership() {
    }
    public Membership(String type, double rewardValue) {
        this.type = type;
        this.rewardValue = rewardValue;
    }

    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getRewardValue() { return rewardValue; }
    public void setRewardValue(double rewardValue) { this.rewardValue = rewardValue; }
}
/*=== COMPILE LOG ===
2025-06-29 09:02:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
