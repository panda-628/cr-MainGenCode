import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Abstract class representing a User in the rideshare system.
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
 * Represents a Driver in the rideshare system.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if two trips have overlapping stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if overlaps exist, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validates if a driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if posting is feasible, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        trips.add(newTrip);
        newTrip.setDriver(this);
        return true;
    }
}

/**
 * Represents a Customer in the rideshare system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes total reward points earned by a customer in the given current month.
     * @param currentMonth The month for which to compute points.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (booking.isBookingEligible() && booking.getBookingDate().toString().contains(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books seats on a given trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats, new Date());
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking confirmed for " + numberOfSeats + " seats.";
        }
        return "Booking failed: Eligibility check failed.";
    }

    // Getter and Setter for membershipPackage
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

/**
 * Represents a Trip in the rideshare system.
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
    private Driver driver;

    /**
     * Calculates the final price for a booking after applying discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time at which the booking is made.
     * @return The final price after discount if applicable.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && 
            bookingTime.compareTo(departureTime) < 0 && 
            bookingTime.compareTo(departureTime) >= 24) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
        }
        return price;
    }

    /**
     * Books the specified number of seats.
     * @param num The number of seats to book.
     * @return true if seats are booked successfully, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks for time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Implement logic to check for time conflicts
        return false; // Placeholder
    }

    // Getters and Setters for all fields
    // ...

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Other getters and setters...
}

/**
 * Represents a Stop in a trip.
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
 * Represents a Booking in the rideshare system.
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
     * Checks if the booking can be made.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Implement logic to check eligibility
        return true; // Placeholder
    }

    /**
     * Updates the number of available seats on the trip.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    // Getters and Setters...
}

/**
 * Represents a Membership Package in the rideshare system.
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
 * Enumeration for Award types.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}