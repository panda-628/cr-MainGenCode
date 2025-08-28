import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Abstract base class for User.
 */
abstract class User {
    private String id;
    private String email;
    private String phone;

    // Constructor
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
 * Driver class extends User.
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

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }

    /**
     * Validate Trip Posting Feasibility.
     * @param newTrip The new trip to validate.
     * @return True if no time conflict, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) &&
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false; // Time conflict
            }
        }
        return true;
    }

    /**
     * Check Stop Overlap for Indirect Trips.
     * @param trip1 First indirect trip.
     * @param trip2 Second indirect trip.
     * @return True if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        Set<String> stops1 = new HashSet<>(trip1.getStops());
        Set<String> stops2 = new HashSet<>(trip2.getStops());
        stops1.retainAll(stops2); // Find common stops
        return !stops1.isEmpty();
    }
}

/**
 * Customer class extends User.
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

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Compute Monthly Reward Points.
     * @param targetMonth The target month (e.g., "2023-10").
     * @return Total reward points earned in the target month.
     */
    public int computeMonthlyRewardPoints(String targetMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : bookings) {
            if (booking.getBookingDate().format(formatter).equals(targetMonth) &&
                membership.getRewardType().equals("points")) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }
        return totalPoints;
    }
}

/**
 * Trip class represents a trip.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seatsAvailable;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<String> stops;

    public Trip(String departureStation, String arrivalStation, int seatsAvailable,
                LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seatsAvailable = seatsAvailable;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

    // Getters and Setters
public Trip() {
        this.stops = new ArrayList<>();
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public void setSeatsAvailable(int seatsAvailable) { this.seatsAvailable = seatsAvailable; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<String> getStops() { return stops; }
    public void setStops(List<String> stops) { this.stops = stops; }

    /**
     * Validate Booking Eligibility.
     * @param customer The customer making the booking.
     * @param seatsRequested Number of seats requested.
     * @param bookingTime The booking time.
     * @return True if booking is valid, false otherwise.
     */
    public boolean validateBookingEligibility(Customer customer, int seatsRequested, LocalDateTime bookingTime) {
        if (seatsAvailable < seatsRequested || bookingTime.plusHours(2).isAfter(departureTime)) {
            return false; // Insufficient seats or too late
        }
        for (Booking booking : customer.getBookings()) {
            if (booking.getTrip().getDepartureTime().toLocalDate().equals(departureTime.toLocalDate()) &&
                !(booking.getTrip().getArrivalTime().isBefore(departureTime) ||
                  booking.getTrip().getDepartureTime().isAfter(arrivalTime))) {
                return false; // Overlapping time periods
            }
        }
        seatsAvailable -= seatsRequested; // Update seats
        return true;
    }
}

/**
 * Booking class represents a booking.
 */
class Booking {
    private Customer customer;
    private Trip trip;
    private int seatsBooked;
    private LocalDateTime bookingDate;

public Booking() {
    }
    public Booking(Customer customer, Trip trip, int seatsBooked, LocalDateTime bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.seatsBooked = seatsBooked;
        this.bookingDate = bookingDate;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    /**
     * Calculate Discounted Trip Price.
     * @return Final price after applying discount, if applicable.
     */
    public double calculateDiscountedTripPrice() {
        if (customer.getMembership() != null && customer.getMembership().getRewardType().equals("discount") &&
            bookingDate.plusHours(24).isBefore(trip.getDepartureTime())) {
            return Math.round(trip.getPrice() * seatsBooked * 0.8 * 10.0) / 10.0; // 20% off
        }
        return trip.getPrice() * seatsBooked; // Original price
    }
}

/**
 * Membership class represents a membership package.
 */
class Membership {
    private String rewardType;

public Membership() {
    }
    public Membership(String rewardType) {
        this.rewardType = rewardType;
    }

    public String getRewardType() { return rewardType; }
    public void setRewardType(String rewardType) { this.rewardType = rewardType; }
}
/*=== COMPILE LOG ===
2025-06-29 08:51:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
