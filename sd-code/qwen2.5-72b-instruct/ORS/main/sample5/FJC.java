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

    public List<Trip> getTrips() { return trips; }
    public void addTrip(Trip trip) { trips.add(trip); }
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

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { bookings.add(booking); }
}

/**
 * Represents a membership package with rewards.
 */
class Membership {
    private boolean hasCashback;
    private boolean hasDiscount;
    private boolean hasPoints;

public Membership() {
    }
    public Membership(boolean hasCashback, boolean hasDiscount, boolean hasPoints) {
        this.hasCashback = hasCashback;
        this.hasDiscount = hasDiscount;
        this.hasPoints = hasPoints;
    }

    // Getters and Setters
    public boolean isHasCashback() { return hasCashback; }
    public void setHasCashback(boolean hasCashback) { this.hasCashback = hasCashback; }
    public boolean isHasDiscount() { return hasDiscount; }
    public void setHasDiscount(boolean hasDiscount) { this.hasDiscount = hasDiscount; }
    public boolean isHasPoints() { return hasPoints; }
    public void setHasPoints(boolean hasPoints) { this.hasPoints = hasPoints; }
}

/**
 * Represents a trip in the ORS system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<String> stops;
    private int seats;
    private double price;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Driver driver;

    public Trip(String departureStation, String arrivalStation, List<String> stops, int seats, double price,
                LocalDateTime departureTime, LocalDateTime arrivalTime, Driver driver) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops;
        this.seats = seats;
        this.price = price;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.driver = driver;
        this.driver.addTrip(this);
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
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public Driver getDriver() { return driver; }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private Trip trip;
    private int bookedSeats;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Trip trip, int bookedSeats, LocalDateTime bookingTime) {
        this.trip = trip;
        this.bookedSeats = bookedSeats;
        this.bookingTime = bookingTime;
    }

    // Getters and Setters
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}

/**
 * Utility class for computational requirements.
 */
 class ORSSystem {

    /**
     * Validate Booking Eligibility: Check if a customer can book seats on a trip.
     * @param customer The customer making the booking.
     * @param trip The trip being booked.
     * @param bookingSeats The number of seats to book.
     * @param bookingTime The time of booking.
     * @return true if the booking is eligible, false otherwise.
     */
public ORSSystem() {
    }
    public static boolean validateBookingEligibility(Customer customer, Trip trip, int bookingSeats, LocalDateTime bookingTime) {
        // Check if trip exists and has available seats
        if (trip.getSeats() < bookingSeats) {
            return false;
        }

        // Check if booking is at least 2 hours before departure
        if (bookingTime.isAfter(trip.getDepartureTime().minusHours(2))) {
            return false;
        }

        // Check for overlapping bookings
        for (Booking booking : customer.getBookings()) {
            if (booking.getTrip().getDepartureTime().toLocalDate().equals(trip.getDepartureTime().toLocalDate())) {
                if (!(booking.getTrip().getDepartureTime().isAfter(trip.getArrivalTime()) ||
                      trip.getDepartureTime().isAfter(booking.getTrip().getArrivalTime()))) {
                    return false;
                }
            }
        }

        // Update seats and return true
        trip.setSeats(trip.getSeats() - bookingSeats);
        return true;
    }

    /**
     * Calculate Discounted Trip Price: Compute the final price after applying discounts.
     * @param customer The customer making the booking.
     * @param trip The trip being booked.
     * @param bookingTime The time of booking.
     * @return The final price after applying discounts.
     */
    public static double calculateDiscountedTripPrice(Customer customer, Trip trip, LocalDateTime bookingTime) {
        double originalPrice = trip.getPrice();
        Membership membership = customer.getMembership();

        // Check if discount applies
        if (membership.isHasDiscount() && bookingTime.isBefore(trip.getDepartureTime().minusHours(24))) {
            return Math.round(originalPrice * 0.8 * 10.0) / 10.0; // 20% discount
        }

        return originalPrice;
    }

    /**
     * Check Stop Overlap for Indirect Trips: Determine if two indirect trips share common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if any stop station is shared, false otherwise.
     */
    public static boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        return trip1.getStops().stream().anyMatch(trip2.getStops()::contains);
    }

    /**
     * Compute Monthly Reward Points: Calculate total reward points earned by a customer in the given month.
     * @param customer The customer.
     * @param targetMonth The target month (e.g., "2023-10").
     * @return Total reward points earned in the target month.
     */
    public static int computeMonthlyRewardPoints(Customer customer, String targetMonth) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        int totalPoints = 0;

        for (Booking booking : customer.getBookings()) {
            String bookingMonth = booking.getBookingTime().format(formatter);
            if (bookingMonth.equals(targetMonth) && customer.getMembership().isHasPoints()) {
                totalPoints += booking.getBookedSeats() * 5;
            }
        }

        return totalPoints;
    }

    /**
     * Validate Trip Posting Feasibility: Check if a new trip can be posted without conflicts.
     * @param driver The driver posting the trip.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict, false otherwise.
     */
    public static boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        for (Trip existingTrip : driver.getTrips()) {
            if (!(newTrip.getDepartureTime().isAfter(existingTrip.getArrivalTime()) ||
                  newTrip.getArrivalTime().isBefore(existingTrip.getDepartureTime()))) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:53:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
