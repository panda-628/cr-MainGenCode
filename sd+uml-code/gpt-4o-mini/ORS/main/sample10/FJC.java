import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Abstract User class representing a user of the rideshare system.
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
 * Driver class representing a driver user in the rideshare system.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if there is an overlap between two trips.
     * @param trip1 the first trip to compare.
     * @param trip2 the second trip to compare.
     * @return true if there is an overlap; false otherwise.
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
     * @param newTrip the new trip to be posted.
     * @return true if the trip can be posted without conflict; false otherwise.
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
 * Customer class representing a customer user in the rideshare system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes the total reward points earned by the customer in the given month.
     * @param currentMonth the month to calculate points for (format: yyyy-MM).
     * @return total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().toString().startsWith(currentMonth) && membershipPackage.getAwards().length > 0) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books seats for a trip.
     * @param trip the trip to book seats for.
     * @param numberOfSeats the number of seats to book.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            return "Booking successful for " + numberOfSeats + " seats.";
        } else {
            return "Booking failed: Eligibility criteria not met.";
        }
    }
}

/**
 * Trip class representing a trip in the rideshare system.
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
     * Calculates the discounted price for a booking.
     * @param customer the customer making the booking.
     * @param bookingTime the time of booking.
     * @return the final price after discount if applicable.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Assume bookingTime is parsed and checked against the current time
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(departureTime) < 0) {
            long bookingTimeMillis = // Convert bookingTime to milliseconds;
            long departureTimeMillis = // Convert departureTime to milliseconds;
            if (departureTimeMillis - bookingTimeMillis >= 24 * 60 * 60 * 1000) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // Applying 20% discount
            }
        }
        return price;
    }

    /**
     * Books a specified number of seats on the trip.
     * @param num the number of seats to book.
     * @return true if seats are successfully booked; false if not.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks if the time of the new trip conflicts with existing trips.
     * @param newDepartureTime the departure time of the new trip.
     * @param newArrivalTime the arrival time of the new trip.
     * @return true if there is a conflict; false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check for time conflicts
        return false; // Placeholder, actual logic needed
    }

    // Getters and setters for all fields
}

/**
 * Stop class representing a stop in a trip.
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
 * Booking class representing a booking made by a customer.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    /**
     * Checks if the booking is eligible based on criteria.
     * @return true if eligible; false otherwise.
     */
    public boolean isBookingEligible() {
        // Check for availability and overlapping bookings
        return true; // Placeholder, actual logic needed
    }

    /**
     * Updates the seats of the trip based on the number of booked seats.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    // Getters and setters for all fields
}

/**
 * MembershipPackage class representing a package with rewards.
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
 * Awards enumeration representing types of rewards.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}