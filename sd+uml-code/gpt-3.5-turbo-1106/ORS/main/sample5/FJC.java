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
     * Check if two indirect trips share any common stops.
     * @param trip1 The first trip to compare.
     * @param trip2 The second trip to compare.
     * @return true if there is a shared stop, otherwise false.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stopsTrip1 = trip1.getStopStations();
        Set<String> stopsTrip2 = trip2.getStopStations();
        for (String stop : stopsTrip1) {
            if (stopsTrip2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate if the driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict exists, otherwise false.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        trips.add(newTrip);
        newTrip.setDriver(this); // Maintain bidirectional relationship
        return true;
    }
}

/**
 * Class representing a customer who can book trips.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Compute total reward points earned by the customer in the current month.
     * @param currentMonth The month to calculate the points for in YYYY-MM format.
     * @return Total reward points earned for eligible bookings.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : getBookingsForMonth(currentMonth)) {
            totalPoints += (booking.getNumberOfSeats() * 5); // 5 points per seat per booking
        }
        return totalPoints;
    }

    /**
     * Book a trip for a specified number of seats.
     * @param trip The trip to be booked.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking attempt.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            return booking.updateTripSeats() ? "Booking successful!" : "Booking failed: Not enough seats.";
        } else {
            return "Booking failed: Eligibility criteria not met.";
        }
    }

    private List<Booking> getBookingsForMonth(String month) {
        // This method should return bookings made by this customer in the specified month
        // For simplicity, returning an empty list here
        return new ArrayList<>();
    }
}

/**
 * Class representing a trip that can be booked.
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
    private Driver driver;

    /**
     * Calculate the discounted price based on customer's membership status and booking time.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking in yyyy-MM-dd HH:mm format.
     * @return The final price after applying discounts.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Check if customer has membership and if booking time is >= 24 hours before departure
        // For simplicity, assuming some logic to convert bookingTime to Date and check
        boolean eligibleForDiscount = (customer.getMembershipPackage() != null)
                && (/* condition to check booking time */);
        return eligibleForDiscount ? Math.round(price * 0.8 * 10.0) / 10.0 : price;
    }

    /**
     * Book seats for the trip.
     * @param num The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm the booking for a specific number of seats.
     * @param seats The number of seats to confirm.
     * @return true if the booking can be confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        return bookSeats(seats);
    }

    /**
     * Get the set of stop stations for the trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Check if the new trip time conflicts with existing trip times.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check time overlapping
        return false; // Placeholder
    }

    // Getters and Setters for fields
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

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}

/**
 * Class representing a stop within a trip.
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
 * Class representing a booking made by a customer for a trip.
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
        this.bookingDate = new Date(); // Current date as booking date
        trip.getBookings().add(this); // Maintain bidirectional relationship
    }

    /**
     * Check if the booking is eligible based on various conditions.
     * @return true if eligible, otherwise false.
     */
    public boolean isBookingEligible() {
        // Check if trip exists and has enough seats
        if (trip != null && trip.getNumberOfSeats() >= numberOfSeats) {
            // Check for overlapping bookings on the same day
            // Placeholder for actual implementation
            return true; // Assuming eligibility for now
        }
        return false;
    }

    /**
     * Update the trip's seat count based on this booking.
     * @return true if the trip's seat count was successfully updated, otherwise false.
     */
    public boolean updateTripSeats() {
        return trip.bookSeats(numberOfSeats);
    }

    /**
     * Get the number of seats booked.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}

/**
 * Class representing a membership package that a customer can register for.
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
 * Enumeration for different types of awards in the membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}