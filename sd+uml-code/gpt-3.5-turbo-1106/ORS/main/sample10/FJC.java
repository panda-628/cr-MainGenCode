import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Abstract class representing a User in the system.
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
 * Class representing a Driver in the system.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Check if two trips overlap at any stop.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is an overlap in stops; false otherwise.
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
     * Check if the driver can post a new trip without conflicts.
     * @param newTrip The new trip to be posted.
     * @return true if the trip can be posted; false otherwise.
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
 * Class representing a Customer in the system.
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
     * Compute the total reward points earned by the customer in the current month.
     * @param currentMonth The month for which points are calculated in "yyyy-MM" format.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        if (membershipPackage != null && membershipPackage.getAwards().length > 0) {
            for (Booking booking : getBookings()) {
                if (booking.getBookingDate().toString().startsWith(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip.
     * @param trip The trip to book seats on.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is successful; false otherwise.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return true;
        }
        return false;
    }
}

/**
 * Class representing a Trip in the system.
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
     * Calculate the discounted price for the booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time the booking is made.
     * @return Final price after applying discount if eligible.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Assuming bookingTime is in the same format as departureTime.
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(departureTime) <= -24) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% off
        }
        return price;
    }

    /**
     * Book seats for the trip.
     * @param num The number of seats to book.
     * @return true if seats are booked successfully; false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Check if the new trip time conflicts with existing trips.
     * @param newDepartureTime The new trip departure time.
     * @param newArrivalTime The new trip arrival time.
     * @return true if there is a time conflict; false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check if times overlap
        // Placeholder for actual time comparison implementation
        return false; // Assume no conflict for placeholder
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }
}

/**
 * Class representing a Stop in the trip.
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
 * Class representing a Booking for a trip.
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
        this.bookingDate = new Date(); // Current date
    }

    /**
     * Check if the booking is eligible based on the criteria.
     * @return true if booking is eligible; false otherwise.
     */
    public boolean isBookingEligible() {
        // Check if the trip exists and has available seats
        if (trip == null || trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        
        // Check if there's a time conflict with existing bookings
        // Placeholder for actual implementation
        return true; // Assume eligible for placeholder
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
 * Class representing a Membership Package for Customers.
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
 * Enum representing different awards in the membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}