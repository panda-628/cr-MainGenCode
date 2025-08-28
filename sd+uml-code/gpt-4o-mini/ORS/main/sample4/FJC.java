import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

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
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is an overlapping stop, false otherwise.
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
     * @return true if the trip can be posted, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        // Logic to validate if the driver can post the trip (to be implemented)
        return true; // Placeholder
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
     * Compute total reward points earned by the customer in the given month.
     * @param currentMonth The month to compute points for (format: yyyy-MM).
     * @return total reward points for the month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        // Logic to calculate points for bookings in the current month (to be implemented)
        return totalPoints;
    }

    /**
     * Book seats for a trip if eligible.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking successful.";
        }
        return "Booking failed due to eligibility constraints.";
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

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Calculate the final price for a booking after applying discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking (format: yyyy-MM-dd HH:mm).
     * @return The final price after discount if eligible, otherwise original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Logic to calculate discounted price (to be implemented)
        return price; // Placeholder
    }

    /**
     * Check if the new trip time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check for time conflicts (to be implemented)
        return false; // Placeholder
    }

    /**
     * Book seats for the trip.
     * @param num The number of seats to book.
     * @return true if seats were successfully booked, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true; // Seats booked successfully
        }
        return false; // Not enough seats
    }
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
 * Class representing a booking for a trip.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = new Date(); // Set booking date to now
    }

    /**
     * Check if the booking is eligible based on defined rules.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Logic to check eligibility (to be implemented)
        return true; // Placeholder
    }

    /**
     * Update the number of seats booked.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}

/**
 * Class representing a membership package for a customer.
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
 * Enum representing different types of awards in a membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}