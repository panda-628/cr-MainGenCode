import java.util.*;
import java.text.SimpleDateFormat;

/**
 * Abstract class representing a user in the rideshare system.
 */
abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getId() {
        return ID;
    }

    public void setId(String ID) {
        this.ID = ID;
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

/**
 * Class representing a driver in the rideshare system.
 */
class Driver extends User {

    /**
     * Check if two trips have overlapping stops.
     * @param trip1 The first trip to compare.
     * @param trip2 The second trip to compare.
     * @return true if any stop station is shared between the two trips, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stopStations1 = trip1.getStopStations();
        Set<String> stopStations2 = trip2.getStopStations();
        for (String stop : stopStations1) {
            if (stopStations2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate if the driver can post a new trip.
     * @param newTrip The trip that the driver wants to post.
     * @return true if the trip can be posted without conflicts, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        // Check existing trips for time conflicts (needs access to driver's trips)
        return true; // Placeholder logic for actual trip validation
    }
}

/**
 * Class representing a customer in the rideshare system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Compute total reward points earned by a customer in the current month.
     * @param currentMonth The month to calculate points for in "yyyy-MM" format.
     * @return Total reward points for the customer in the specified month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        // Implementation will depend on the customer's bookings
        return 0; // Placeholder for actual calculation logic
    }

    /**
     * Book a trip for the customer.
     * @param trip The trip to be booked.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats, new Date());
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            return "Booking confirmed for " + numberOfSeats + " seats.";
        } else {
            return "Booking failed due to eligibility criteria.";
        }
    }
}

/**
 * Class representing a trip in the rideshare system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Calculate the discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking in "yyyy-MM-dd HH:mm" format.
     * @return The final price after discount if applicable, else the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Implement discount logic based on membership and time of booking
        return price; // Placeholder for actual price calculation
    }

    /**
     * Book a specified number of seats on the trip.
     * @param num The number of seats to book.
     * @return true if booking was successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    // Additional getters and setters omitted for brevity
}

/**
 * Class representing a stop in a trip.
 */
class Stop {
    private String stopStation;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

/**
 * Class representing a booking in the rideshare system.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(Customer customer, Trip trip, int numberOfSeats, Date bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = bookingDate;
    }

    /**
     * Check if the booking is eligible based on the trip conditions.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Implement eligibility checks (availability, timing, etc.)
        return true; // Placeholder for actual eligibility check
    }

    /**
     * Update the number of seats on the trip after booking.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    // Additional getters and setters omitted for brevity
}

/**
 * Class representing a membership package in the rideshare system.
 */
class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

/**
 * Enumeration representing different types of awards in the membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}