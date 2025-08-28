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

    // Getters and Setters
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
 * Class representing a Driver who can post trips.
 */
class Driver extends User {
    /**
     * Checks if two trips share any common stops.
     * @param trip1 The first trip
     * @param trip2 The second trip
     * @return true if there are overlapping stops, false otherwise.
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
     * Validates if the driver can post a new trip.
     * @param newTrip The new trip to post
     * @return true if no time conflict exists, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        // Implementation will go here
        return true; // Placeholder for logic
    }
}

/**
 * Class representing a Customer who can book trips.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    // Getters and Setters
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Computes total reward points earned by the customer in the given month.
     * @param currentMonth The month to calculate points for (format: yyyy-MM)
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        // Implementation will go here
        return 0; // Placeholder for logic
    }

    /**
     * Books seats on a trip.
     * @param trip The trip to book seats on
     * @param numberOfSeats The number of seats to book
     * @return A message indicating success or failure of booking.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        // Implementation will go here
        return "Booking successful."; // Placeholder for logic
    }
}

/**
 * Class representing a Trip.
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

    /**
     * Calculates the discounted price for a booking.
     * @param customer The customer making the booking
     * @param bookingTime The time of the booking (format: yyyy-MM-dd HH:mm)
     * @return The final price after discount, or the original price if no discount applies.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Implementation will go here
        return price; // Placeholder for logic
    }

    /**
     * Books seats for the trip.
     * @param num The number of seats to book
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks if the new trip times conflict with existing trips.
     * @param newDepartureTime The departure time of the new trip
     * @param newArrivalTime The arrival time of the new trip
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Implementation will go here
        return false; // Placeholder for logic
    }

    /**
     * Gets the set of stop stations for this trip.
     * @return A set of stop station names.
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
 * Class representing a Stop in a Trip.
 */
class Stop {
    private String stopStation;

    // Getters and Setters
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

/**
 * Class representing a Booking for a Trip.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    // Getters and Setters
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Checks if the booking is eligible based on trip and customer criteria.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Implementation will go here
        return true; // Placeholder for logic
    }

    /**
     * Updates the number of seats in the associated trip.
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.bookSeats(numberOfSeats);
        }
    }

    /**
     * Checks if this booking overlaps with another trip on the same day.
     * @param trip The trip to check against
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        // Implementation will go here
        return false; // Placeholder for logic
    }
}

/**
 * Class representing a Membership Package for a Customer.
 */
class MembershipPackage {
    private Award[] awards;

    // Getters and Setters
    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

/**
 * Enum representing different types of awards in the membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}