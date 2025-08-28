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

    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards()[0] != Award.POINTS) {
            return 0;
        }
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (isBookingInMonth(booking, currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public boolean bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return true;
        }
        return false;
    }

    private List<Booking> getBookings() {
        // This should return the list of bookings for the customer
        return new ArrayList<>();
    }

    private boolean isBookingInMonth(Booking booking, String currentMonth) {
        // Logic to check if booking date is in the current month
        return true; // Placeholder return
    }
}

/** 
 * Class representing a trip with various properties.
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

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && 
            customer.getMembershipPackage().getAwards()[0] == Award.DISCOUNTS) {
            // Assuming bookingTime is a valid Date string and logic to compare is implemented
            if (isBookingEarlyEnough(bookingTime)) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
            }
        }
        return price;
    }

    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            bookings.add(new Booking()); // Add booking with actual details
            return true;
        }
        return false;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check if trip times conflict
        return false; // Placeholder return
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    // Getters and setters for trip properties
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

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = new Date(); // current date
    }

    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        // Additional logic for overlapping bookings and timing checks
        return true;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}

/** 
 * Class representing a membership package with rewards.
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
 * Enum representing different types of awards for membership.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}