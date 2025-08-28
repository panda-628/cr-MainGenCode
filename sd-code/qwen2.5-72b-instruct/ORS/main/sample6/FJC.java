import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a user in the Online Rideshare System.
 */
class User {
    private String id;
    private String email;
    private String phoneNumber;
    private boolean isDriver;
    private boolean hasMembership;

    // Getters and Setters
public User() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { isDriver = driver; }

    public boolean hasMembership() { return hasMembership; }
    public void setHasMembership(boolean hasMembership) { this.hasMembership = hasMembership; }
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String stopStation;

    // Getters and Setters
public Stop() {
    }
    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

/**
 * Represents a trip in the Online Rideshare System.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private int seatsAvailable;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private User driver;

    // Getters and Setters
public Trip() {
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }

    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalTime(String arrivalStation) { this.arrivalStation = arrivalStation; }

    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }

    public int getSeatsAvailable() { return seatsAvailable; }
    public void setSeatsAvailable(int seatsAvailable) { this.seatsAvailable = seatsAvailable; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }

    /**
     * Check if the trip is indirect (has stops).
     * @return True if the trip has stops, false otherwise.
     */
    public boolean isIndirect() {
        return stops != null && !stops.isEmpty();
    }
}

/**
 * Represents a booking made by a customer for a trip.
 */
class Booking {
    private Trip trip;
    private User customer;
    private int seatsBooked;
    private LocalDateTime bookingTime;

    // Getters and Setters
public Booking() {
    }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }

    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}

/**
 * Utility class to implement computational requirements.
 */
 class ORSUtility {

    /**
     * Validate Booking Eligibility.
     * @param trip The trip to book.
     * @param customer The customer making the booking.
     * @param seatsToBook The number of seats to book.
     * @param bookingTime The time of booking.
     * @return True if the booking is eligible, false otherwise.
     */
public ORSUtility() {
    }
    public static boolean validateBookingEligibility(Trip trip, User customer, int seatsToBook, LocalDateTime bookingTime) {
        if (trip == null || trip.getSeatsAvailable() < seatsToBook) {
            return false; // Trip does not exist or insufficient seats.
        }

        LocalDateTime currentTime = LocalDateTime.now();
        if (bookingTime.isBefore(currentTime) || bookingTime.isAfter(trip.getDepartureTime().minusHours(2))) {
            return false; // Booking time is invalid.
        }

        // Check for overlapping bookings.
        for (Booking booking : getCustomerBookings(customer)) {
            if (isOverlapping(booking.getTrip(), trip)) {
                return false;
            }
        }

        // Update seats available.
        trip.setSeatsAvailable(trip.getSeatsAvailable() - seatsToBook);
        return true;
    }

    /**
     * Calculate Discounted Trip Price.
     * @param trip The trip being booked.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking.
     * @return The discounted price or original price.
     */
    public static double calculateDiscountedTripPrice(Trip trip, User customer, LocalDateTime bookingTime) {
        if (!customer.hasMembership() || bookingTime.isAfter(trip.getDepartureTime().minusHours(24))) {
            return trip.getPrice(); // No discount applies.
        }

        double discountedPrice = trip.getPrice() * 0.8; // 20% off.
        return Math.round(discountedPrice * 10.0) / 10.0; // Round to 1 decimal place.
    }

    /**
     * Check Stop Overlap for Indirect Trips.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return True if any stop station is shared, false otherwise.
     */
    public static boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        if (!trip1.isIndirect() || !trip2.isIndirect()) {
            return false; // Both trips must be indirect.
        }

        Set<String> stops1 = new HashSet<>();
        for (Stop stop : trip1.getStops()) {
            stops1.add(stop.getStopStation());
        }

        for (Stop stop : trip2.getStops()) {
            if (stops1.contains(stop.getStopStation())) {
                return true; // Shared stop found.
            }
        }

        return false;
    }

    /**
     * Compute Monthly Reward Points.
     * @param customer The customer whose points are calculated.
     * @param targetMonth The target month (e.g., "2023-10").
     * @return Total reward points earned in the target month.
     */
    public static int computeMonthlyRewardPoints(User customer, String targetMonth) {
        if (!customer.hasMembership()) {
            return 0; // Customer must have a membership.
        }

        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : getCustomerBookings(customer)) {
            if (booking.getBookingTime().format(formatter).equals(targetMonth)) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }

        return totalPoints;
    }

    /**
     * Validate Trip Posting Feasibility.
     * @param driver The driver posting the trip.
     * @param newTrip The new trip to post.
     * @return True if no time conflict, false otherwise.
     */
    public static boolean validateTripPostingFeasibility(User driver, Trip newTrip) {
        if (driver == null || !driver.isDriver() || newTrip.getDepartureTime().isAfter(newTrip.getArrivalTime())) {
            return false; // Invalid driver or trip time.
        }

        for (Trip existingTrip : getDriverTrips(driver)) {
            if (isOverlapping(existingTrip, newTrip)) {
                return false; // Time conflict found.
            }
        }

        return true;
    }

    // Helper methods
    private static List<Booking> getCustomerBookings(User customer) {
        // Simulate fetching bookings for a customer.
        return new ArrayList<>();
    }

    private static List<Trip> getDriverTrips(User driver) {
        // Simulate fetching trips for a driver.
        return new ArrayList<>();
    }

    private static boolean isOverlapping(Trip trip1, Trip trip2) {
        return !(trip1.getDepartureTime().isAfter(trip2.getArrivalTime()) ||
                 trip1.getArrivalTime().isBefore(trip2.getDepartureTime()));
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:07:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
