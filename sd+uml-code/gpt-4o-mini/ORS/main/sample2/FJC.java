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
 * Represents a driver in the rideshare system.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if two trips overlap in time.
     * 
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if the trips share any common time; false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        return trip1.getStopStations().stream().anyMatch(trip2.getStopStations()::contains);
    }

    /**
     * Validates if a driver can post a new trip without time conflicts.
     * 
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict exists; false otherwise.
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
 * Represents a customer in the rideshare system.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes the total reward points for a customer in the current month.
     * 
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        if (membershipPackage != null && membershipPackage.getAwards().length > 0) {
            for (Booking booking : getBookings()) {
                if (booking.getBookingDate().toString().startsWith(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5; // 5 points per seat
                }
            }
        }
        return totalPoints;
    }

    /**
     * Books a trip for a specified number of seats.
     * 
     * @param trip The trip to be booked.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the success or failure of the booking.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats, new Date());
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking successful!";
        }
        return "Booking failed: Eligibility criteria not met.";
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

/**
 * Represents a trip in the rideshare system.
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
     * Calculates the final price for a booking after applying any discounts.
     * 
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking in "yyyy-MM-dd HH:mm" format.
     * @return The discounted price if applicable; otherwise, the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        Date bookingDate = new Date(); // Assume current date for simplicity
        if (customer.getMembershipPackage() != null && bookingDate.before(departureDate)) {
            long diff = departureDate.getTime() - bookingDate.getTime();
            long hours = diff / (1000 * 60 * 60);
            if (hours >= 24) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
            }
        }
        return price;
    }

    /**
     * Books the specified number of seats for the trip.
     * 
     * @param num The number of seats to book.
     * @return true if the booking is successful; false if not enough seats are available.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Checks for time conflicts with existing bookings.
     * 
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there is a time conflict; false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check for conflicts
        return false; // Placeholder for actual conflict-checking logic
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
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
}

/**
 * Represents a stop in a trip.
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
 * Represents a booking made by a customer.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    /**
     * Constructs a new booking.
     * 
     * @param customer The customer making the booking.
     * @param trip The trip being booked.
     * @param numberOfSeats The number of seats to be booked.
     * @param bookingDate The date of the booking.
     */
    public Booking(Customer customer, Trip trip, int numberOfSeats, Date bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = bookingDate;
    }

    /**
     * Checks if the booking is eligible based on the trip and time criteria.
     * 
     * @return true if eligible; false otherwise.
     */
    public boolean isBookingEligible() {
        // Implement eligibility checks
        return true; // Placeholder for actual eligibility checking logic
    }

    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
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
 * Represents a membership package associated with a customer.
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
 * Enum representing possible awards in membership packages.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}