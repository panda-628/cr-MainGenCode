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
 * Class representing a driver who can post trips.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if two trips have overlapping stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is an overlap; false otherwise.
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
     * Validates if a driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflicts exist; false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        trips.add(newTrip);
        return true;
    }
}

/**
 * Class representing a customer who can book trips.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes the total reward points earned by the customer for the current month.
     * @param currentMonth The target month in yyyy-MM format.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (booking.getBookingDate().toString().startsWith(currentMonth) && membershipPackage != null && membershipPackage.getAwards().contains(Award.POINTS)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books seats on a specified trip.
     * @param trip The trip to be booked.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking attempt.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats, new Date());
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            return "Booking successful!";
        } else {
            return "Booking failed: Eligibility criteria not met.";
        }
    }

    // Additional methods to manage customer bookings would go here.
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

    /**
     * Calculates the final price for a booking after applying discounts.
     * @param customer The customer booking the trip.
     * @param bookingTime The time of booking in yyyy-MM-dd HH:mm format.
     * @return The discounted price if applicable; otherwise, the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Logic to check booking eligibility for discount
        // Assume bookingTime is formatted correctly and can be parsed
        // Assuming a simple date comparison for the sake of this example
        Date bookingDate = new Date();  // Placeholder for actual date parsing
        boolean isEligibleForDiscount = customer.getMembershipPackage() != null && bookingDate.before(departureDate);
        if (isEligibleForDiscount) {
            return price * 0.8; // 20% discount
        }
        return price;
    }

    /**
     * Books seats on the trip.
     * @param num The number of seats to book.
     * @return true if the booking was successful; false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks if the new trip times conflict with existing trip times.
     * @param newDepartureTime The new trip's departure time.
     * @param newArrivalTime The new trip's arrival time.
     * @return true if there is a conflict; false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check time conflicts
        // Placeholder for actual comparison logic
        return false; // Change as needed
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    // Getters and Setters for all properties...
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
 * Class representing a booking made by a customer.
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
     * Checks if the booking is eligible based on trip and customer conditions.
     * @return true if eligible; false otherwise.
     */
    public boolean isBookingEligible() {
        // Logic to check eligibility based on the requirements
        return true; // Change as needed
    }

    /**
     * Updates the number of seats on the associated trip.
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

    public Date getBookingDate() {
        return bookingDate;
    }
}

/**
 * Class representing a membership package for a customer.
 */
class MembershipPackage {
    private List<Award> awards;

    public List<Award> getAwards() {
        return awards;
    }

    public void setAwards(List<Award> awards) {
        this.awards = awards;
    }
}

/**
 * Enum representing types of rewards available in a membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}