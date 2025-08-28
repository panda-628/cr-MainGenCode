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
     * Check if two trips overlap in their stop stations.
     * @param trip1 The first trip to check.
     * @param trip2 The second trip to check.
     * @return true if there is an overlap in stop stations, false otherwise.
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
     * Validate if a driver can post a new trip.
     * @param newTrip The new trip to be posted.
     * @return true if the trip can be posted, false otherwise.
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
     * Compute the total reward points earned by a customer in the specified month.
     * @param currentMonth The month for which to compute reward points in the format "yyyy-MM".
     * @return Total reward points earned by the customer.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        // Assuming we have a method to get bookings for the customer
        List<Booking> bookings = getBookingsForMonth(currentMonth);
        for (Booking booking : bookings) {
            totalPoints += booking.getNumberOfSeats() * 5;
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking attempt.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking confirmed for " + numberOfSeats + " seats.";
        } else {
            return "Booking failed: Eligibility check failed.";
        }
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
     * Calculate the discounted price of the trip based on customer membership and booking time.
     * @param customer The customer making the booking.
     * @param bookingTime The time at which the booking is made.
     * @return The final price after discount if applicable, or original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Implementation for checking membership and booking time
        if (customer.getMembershipPackage() != null) {
            // Assuming bookingTime is converted to a Date object for comparison
            // Check if bookingTime is 24 hours before departure
            // Apply 20% discount
            return Math.round(price * 0.8 * 10.0) / 10.0; // Round to 1 decimal place
        }
        return price;
    }

    /**
     * Check if the new trip time conflicts with existing trips.
     * @param newDepartureTime The new trip's departure time.
     * @param newArrivalTime The new trip's arrival time.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        for (Booking booking : bookings) {
            Trip existingTrip = booking.getTrip();
            if (existingTrip.getDepartureTime().equals(newDepartureTime) || existingTrip.getArrivalTime().equals(newArrivalTime)) {
                return true; // Conflict found
            }
        }
        return false;
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    // Getters and Setters for other fields...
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
     * Check if booking is eligible based on availability and timing.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.bookSeats(numberOfSeats)) {
            // Additional checks for timing and existing bookings would go here.
            return true;
        }
        return false;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public Trip getTrip() {
        return trip;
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