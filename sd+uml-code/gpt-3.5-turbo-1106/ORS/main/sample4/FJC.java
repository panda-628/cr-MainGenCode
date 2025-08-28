import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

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
     * Check if two trips have overlapping stop stations.
     * @param trip1 First trip to compare.
     * @param trip2 Second trip to compare.
     * @return True if there is any shared stop station, false otherwise.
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
     * Validate if a new trip can be posted.
     * @param newTrip The new trip to be posted.
     * @return True if the trip can be posted, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        trips.add(newTrip);
        newTrip.setDriver(this);
        return true;
    }
}

/**
 * Class representing a Customer in the system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Compute total reward points earned by the customer in the current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points earned in the current month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards().length == 0) {
            return 0;
        }
        int totalPoints = 0;
        // Assume bookings are being tracked for the customer
        for (Booking booking : getBookings()) { // Placeholder for actual bookings retrieval
            if (isSameMonth(booking.getBookingDate(), currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking successful for " + numberOfSeats + " seats.";
        } else {
            return "Booking failed. Please check eligibility.";
        }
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
    private String departureTime; // expected format "yyyy-MM-dd HH:mm"
    private String arrivalTime; // expected format "yyyy-MM-dd HH:mm"
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    // Getters and Setters
    // ...

    /**
     * Calculate the discounted price for a booking based on customer membership.
     * @param customer The customer making the booking.
     * @param bookingTime The time of booking in "yyyy-MM-dd HH:mm" format.
     * @return The final price after discount if applicable, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date bookingDate = sdf.parse(bookingTime);
            long diff = departureDate.getTime() - bookingDate.getTime();
            long hoursUntilDeparture = diff / (1000 * 60 * 60);
            if (customer.getMembershipPackage() != null && hoursUntilDeparture >= 24) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return price; // Original price if discount not applicable
    }

    /**
     * Check if the new trip's time conflicts with existing trips.
     * @param newDepartureTime New trip's departure time.
     * @param newArrivalTime New trip's arrival time.
     * @return True if there is a conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check time conflicts
        // ...
        return false; // Placeholder, implement logic
    }

    /**
     * Book seats for the trip.
     * @param num Number of seats to book.
     * @return True if seats booked, false if not enough available.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false; // Not enough seats
    }

    /**
     * Add a stop to the trip.
     * @param stop The stop to be added.
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Get all unique stop stations for this trip.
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
        this.bookingDate = new Date(); // Set to current date/time
    }

    /**
     * Check if the booking is eligible.
     * @return True if eligible for booking, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false; // Not enough seats
        }
        // Check for overlapping bookings
        for (Booking existingBooking : customer.getBookings()) { // Placeholder for actual bookings retrieval
            if (existingBooking.overlapsWith(trip)) {
                return false; // Overlaps with existing booking
            }
        }
        return true; // Eligible
    }

    /**
     * Check if this booking overlaps with another trip.
     * @param trip The other trip to check against.
     * @return True if there is overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        // Implement overlap logic based on booking date and trip times
        return false; // Placeholder
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}

/**
 * Class representing a Membership Package for a customer.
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
 * Enum representing the types of awards in a membership.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}