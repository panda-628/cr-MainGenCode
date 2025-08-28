import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Abstract class representing a user in the Online Rideshare System.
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
    
    /**
     * Check if two trips overlap in their stop stations.
     * @param trip1 The first trip to check.
     * @param trip2 The second trip to check.
     * @return True if there is a stop overlap, otherwise false.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true; // Overlap found
            }
        }
        return false; // No overlap
    }

    /**
     * Check if the new trip can be posted without conflicts.
     * @param newTrip The new trip to be posted.
     * @return True if the trip can be posted without conflicts, otherwise false.
     */
    public boolean canPostTrip(Trip newTrip) {
        // This would involve checking the existing trips of the driver
        // Assume we have a method to get existing trips
        List<Trip> existingTrips = getExistingTrips();
        for (Trip existingTrip : existingTrips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false; // Conflict found
            }
        }
        return true; // No conflict
    }

    // Placeholder for getting existing trips
    private List<Trip> getExistingTrips() {
        return new ArrayList<>(); // This should return actual trips of the driver
    }
}

/**
 * Class representing a customer who can book trips.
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
     * Compute monthly reward points based on bookings in the current month.
     * @param currentMonth The month to calculate points for in the format "yyyy-MM".
     * @return Total reward points earned during the month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        // This would involve checking the bookings of the customer
        List<Booking> bookings = getBookings();
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().toString().startsWith(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5; // 5 points per seat per booking
            }
        }
        return totalPoints;
    }

    /**
     * Book a trip with the specified number of seats.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking attempt.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(numberOfSeats, this, trip);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking successful!";
        }
        return "Booking failed: Eligibility criteria not met.";
    }

    // Placeholder for getting bookings
    private List<Booking> getBookings() {
        return new ArrayList<>(); // This should return actual bookings of the customer
    }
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
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip() {
        bookings = new ArrayList<>();
        stops = new ArrayList<>();
    }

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
     * Calculate the discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time at which the booking is made in "yyyy-MM-dd HH:mm" format.
     * @return The final price after discount if applicable, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && 
            isBookingTimeEligible(bookingTime)) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
        }
        return price; // No discount
    }

    private boolean isBookingTimeEligible(String bookingTime) {
        // Implement logic to check if the booking time is at least 24 hours before departure
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date bookingDate = sdf.parse(bookingTime);
            Date tripDeparture = sdf.parse(departureDate.toString() + " " + departureTime);
            long diff = tripDeparture.getTime() - bookingDate.getTime();
            return diff >= 86400000; // 24 hours in milliseconds
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Book seats for the trip.
     * @param num The number of seats to book.
     * @return True if booking is successful, otherwise false.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            Booking booking = new Booking(num, null, this); // Customer would be set later
            bookings.add(booking);
            return true;
        }
        return false; // Not enough seats
    }

    /**
     * Check if the new trip time conflicts with existing trip times.
     * @param newDepartureTime The new trip's departure time.
     * @param newArrivalTime The new trip's arrival time.
     * @return True if there is a conflict, otherwise false.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Compare with existing bookings
        for (Booking booking : bookings) {
            // Assuming bookings have a trip with departure and arrival times
            if (booking.trip.getDepartureTime().equals(newDepartureTime) || 
                booking.trip.getArrivalTime().equals(newArrivalTime)) {
                return true; // Conflict found
            }
        }
        return false; // No conflict
    }

    /**
     * Get a set of stop stations for the trip.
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
 * Class representing a booking made by a customer for a trip.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = new Date(); // Current date
    }

    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats) && !overlapsWith(trip);
    }

    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        // Check if this booking conflicts with existing ones
        for (Booking booking : trip.getBookings()) {
            if (booking.trip.equals(this.trip)) {
                // Check for time overlap logic here
            }
        }
        return false; // No overlap
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}

/**
 * Class representing a membership package for a customer.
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
 * Enum representing different types of awards in a membership.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}