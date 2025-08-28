import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Abstract class representing a user in the Rideshare system.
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
 * Represents a driver in the Rideshare system.
 */
class Driver extends User {

    /**
     * Checks if two trips have overlapping stops.
     * @param trip1 First trip to compare.
     * @param trip2 Second trip to compare.
     * @return true if there are overlapping stops, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true; // Overlap found
            }
        }
        return false; // No overlap
    }

    /**
     * Validates if a driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if the trip can be posted, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        // Implement logic to check if no time conflicts with existing trips
        return true; // Placeholder for actual implementation
    }
}

/**
 * Represents a customer in the Rideshare system.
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
     * Computes total reward points earned by the customer in a given month.
     * @param currentMonth The month for which points are to be computed (format: YYYY-MM).
     * @return Total reward points earned in the month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        // Implement logic to calculate points based on bookings in the current month
        return 0; // Placeholder for actual implementation
    }

    /**
     * Books a trip for the customer.
     * @param trip The trip to be booked.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating success or failure.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        // Implement booking logic, including eligibility checks and updating trip seats
        return "Booking successful"; // Placeholder for actual implementation
    }
}

/**
 * Represents a trip in the Rideshare system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime; // Format: yyyy-MM-dd HH:mm
    private String arrivalTime; // Format: yyyy-MM-dd HH:mm
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    // Getters and Setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    /**
     * Calculates the final price for a booking after applying discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking (format: yyyy-MM-dd HH:mm).
     * @return The final price after discount.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Implement discount logic
        return price; // Placeholder for actual implementation
    }

    /**
     * Books the specified number of seats for the trip.
     * @param num The number of seats to book.
     * @return true if booking was successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true; // Seats booked successfully
        }
        return false; // Not enough seats available
    }
    
    /**
     * Checks for time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there's a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Implement time conflict logic
        return false; // Placeholder for actual implementation
    }

    /**
     * Retrieves the set of stop stations for this trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }
}

/**
 * Represents a stop in a trip.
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
 * Represents a booking for a trip.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Checks if the booking is eligible based on criteria.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Implement eligibility checks
        return true; // Placeholder for actual implementation
    }

    /**
     * Updates the trip seats based on the booking.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Checks if this booking overlaps with another trip.
     * @param trip The trip to check against.
     * @return true if there's an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        // Implement overlap logic
        return false; // Placeholder for actual implementation
    }
}

/**
 * Represents a membership package for a customer.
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
 * Enum representing the types of awards in a membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}