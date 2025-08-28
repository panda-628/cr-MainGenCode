import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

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
     * Check if two trips share any common stops.
     * @param trip1 First trip to compare.
     * @param trip2 Second trip to compare.
     * @return True if any stop station is shared, otherwise false.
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
     * Validate if the driver can post a new trip.
     * @param newTrip The new trip to post.
     * @return True if no time conflicts with existing trips, otherwise false.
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

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Calculate total reward points earned by the customer in the given month.
     * @param currentMonth The month to calculate points for in "yyyy-MM" format.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        if (membershipPackage != null && Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            for (Booking booking : getBookingsForMonth(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5; // 5 points per seat
            }
        }
        return totalPoints;
    }

    /**
     * Book a trip for the specified number of seats.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return Message indicating booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            return "Booking confirmed for " + numberOfSeats + " seats.";
        } else {
            return "Booking failed: Eligibility criteria not met.";
        }
    }

    private List<Booking> getBookingsForMonth(String month) {
        // This function should return the bookings for a customer in a specific month.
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

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Calculate the final price after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking in "yyyy-MM-dd HH:mm" format.
     * @return The discounted price, or original price if conditions are not met.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDate = sdf.parse(bookingTime);
            long diffInMillis = departureDate.getTime() - bookingDate.getTime();
            long hoursDiff = diffInMillis / (1000 * 60 * 60);

            if (customer.getMembershipPackage() != null &&
                hoursDiff >= 24 && hoursDiff > 2) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return price; // No discount
    }

    /**
     * Book seats on the trip.
     * @param num The number of seats to book.
     * @return True if booking was successful, otherwise false.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Check for time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return True if there is a conflict, otherwise false.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Placeholder for actual time conflict logic.
        return false;
    }

    // Getters and Setters for Trip properties
    // ...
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

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = new Date(); // Current date
    }

    /**
     * Check if the booking is eligible.
     * @return True if eligible, otherwise false.
     */
    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats);
    }

    /**
     * Update the number of seats in the trip.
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
    CASHBACK,
    DISCOUNTS,
    POINTS
}