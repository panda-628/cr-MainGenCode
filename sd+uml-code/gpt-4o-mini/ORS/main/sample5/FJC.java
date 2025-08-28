import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Abstract class representing a user of the rideshare system.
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
 * Class representing a driver in the rideshare system.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if two trips share any stop stations.
     * @param trip1 First trip
     * @param trip2 Second trip
     * @return true if they share a stop, false otherwise.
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
     * Validates if a new trip can be posted without conflicts.
     * @param newTrip The new trip to post
     * @return true if no time conflicts exist, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }
}

/**
 * Class representing a customer in the rideshare system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes total reward points for the customer for the current month.
     * @param currentMonth The month to calculate points for in the format yyyy-MM
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards().length == 0) {
            return 0;
        }
        
        int totalPoints = 0;
        for (Booking booking : Booking.getAllBookings()) {
            if (booking.getCustomer() == this && booking.getBookingDate().toString().startsWith(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books a trip with the specified number of seats.
     * @param trip The trip to book
     * @param numberOfSeats Number of seats to book
     * @return Confirmation message about booking status.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            Booking.addBooking(booking);
            return "Booking confirmed for " + numberOfSeats + " seats.";
        }
        return "Booking not eligible.";
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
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
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    /**
     * Calculates the discounted price for a booking.
     * @param customer The customer making the booking
     * @param bookingTime The time of booking
     * @return The final price after discounts.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(departureTime) <= -1) {
            return price * 0.8; // 20% discount
        }
        return price;
    }

    /**
     * Books seats for the trip.
     * @param num The number of seats to book
     * @return true if seats are successfully booked, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks if the new trip time conflicts with existing trips.
     * @param newDepartureTime The new trip's departure time
     * @param newArrivalTime The new trip's arrival time
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        for (Booking booking : bookings) {
            if (booking.overlapsWith(this)) {
                return true;
            }
        }
        return false;
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    // Getters and Setters for trip properties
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

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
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
 * Class representing a booking in the rideshare system.
 */
class Booking {
    private static List<Booking> allBookings = new ArrayList<>();
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = new Date(); // Assume current date for simplicity
    }

    /**
     * Checks if the booking is eligible based on the trip and customer conditions.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        // Additional checks can be implemented here
        return true;
    }

    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    public boolean overlapsWith(Trip otherTrip) {
        // Logic to check for overlapping trip times
        return false; // Placeholder for actual implementation
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public static void addBooking(Booking booking) {
        allBookings.add(booking);
    }

    public static List<Booking> getAllBookings() {
        return allBookings;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getBookingDate() {
        return bookingDate;
    }
}

/**
 * Class representing a membership package for customers.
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
 * Enum representing different types of awards in the membership package.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}