import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.text.SimpleDateFormat;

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

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Check if two trips have overlapping stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there's overlap, false otherwise.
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
     * Validate if a driver can post a new trip without time conflicts.
     * @param newTrip The new trip to be posted.
     * @return true if there are no conflicts, false otherwise.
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

class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Calculate total reward points earned by a customer in the given current month.
     * @param currentMonth The month to calculate points for (format: yyyy-MM).
     * @return Total reward points for the month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards().length == 0) return 0;

        int totalPoints = 0;
        for (Booking booking : getBookingsForMonth(currentMonth)) {
            totalPoints += booking.getNumberOfSeats() * 5;
        }
        return totalPoints;
    }

    /**
     * Book seats on a particular trip.
     * @param trip The trip to book seats on.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats, new Date());
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking successful!";
        }
        return "Booking failed: eligibility criteria not met.";
    }

    private List<Booking> getBookingsForMonth(String currentMonth) {
        // This method should return bookings for the customer in the specified month.
        // Placeholder for actual implementation.
        return new ArrayList<>();
    }
}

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
     * Calculate discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking.
     * @return The final price after discount.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Convert bookingTime to Date for comparison
        // Placeholder for actual date parsing and comparison
        boolean isEligibleForDiscount = customer.getMembershipPackage() != null 
                                        && bookingTime.compareTo(departureTime) <= 0;
        if (isEligibleForDiscount) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% off
        }
        return price;
    }

    /**
     * Book seats on this trip.
     * @param num The number of seats to book.
     * @return true if booking was successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Check if the time periods of two trips conflict.
     * @param newDepartureTime The new trip's departure time.
     * @param newArrivalTime The new trip's arrival time.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Placeholder for actual logic to check time conflicts
        return false;
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    // Getters and setters for Trip attributes...
    // (To keep the code concise, they are omitted here, but they should be implemented as shown in the requirement)
}

class Stop {
    private String stopStation;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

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
     * Check if the booking is eligible based on criteria.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        // Check if trip exists and has available seats
        // Check booking time conditions
        // Placeholder for actual logic
        return true;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    // Additional methods for overlap check...
}

class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK, DISCOUNTS, POINTS
}