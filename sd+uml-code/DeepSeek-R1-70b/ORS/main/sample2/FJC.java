import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents an abstract user in the system.
 */
abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

/**
 * Represents a driver who can post trips.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
    }

    /**
     * Checks if the new trip can be posted without time conflicts.
     * @param newTrip The trip to be posted.
     * @return True if no time conflict exists.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if two trips share any common stops.
     * @param trip1 First trip to compare.
     * @param trip2 Second trip to compare.
     * @return True if they share any stop.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    // Getters and Setters
    public List<Trip> getTrips() { return trips; }
    public void addTrip(Trip trip) { this.trips.add(trip); }
}

/**
 * Represents a customer who can book trips.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public Customer(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
    }

    /**
     * Computes the total reward points for the current month.
     * @param currentMonth The target month in "yyyy-MM" format.
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            try {
                Date bookingDate = booking.getBookingDate();
                String bookingMonth = sdf.format(bookingDate);
                if (bookingMonth.equals(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            } catch (Exception e) {
                // Handle date formatting exception
            }
        }
        return totalPoints;
    }

    // Getters and Setters
    public MembershipPackage getMembershipPackage() { return membershipPackage; }
    public void setMembershipPackage(MembershipPackage membershipPackage) { this.membershipPackage = membershipPackage; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
}

/**
 * Represents a trip with stops and bookings.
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

    public Trip(String departureStation, String arrivalStation, int numberOfSeats, 
                Date departureDate, String departureTime, String arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    /**
     * Calculates the discounted price if applicable.
     * @param customer The customer booking the trip.
     * @param bookingTime The time of booking.
     * @return The final price after discount.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && 
            isBookingTimeEligibleForDiscount(bookingTime)) {
            return price * 0.8;
        }
        return price;
    }

    private boolean isBookingTimeEligibleForDiscount(String bookingTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDate = sdf.parse(bookingTime);
            Date departureDate = sdf.parse(this.departureTime);
            long diff = departureDate.getTime() - bookingDate.getTime();
            return diff >= (24 * 60 * 60 * 1000);
        } catch (ParseException e) {
            return false;
        }
    }

    // Getters and Setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    public List<Stop> getStops() { return stops; }
    public void addStop(Stop stop) { this.stops.add(stop); }

    /**
     * Gets all stop stations in this trip.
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
     * Checks if the new time period conflicts with existing bookings.
     * @param newDepartureTime New departure time.
     * @param newArrivalTime New arrival time.
     * @return True if there's a conflict.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDep = sdf.parse(newDepartureTime);
            Date newArr = sdf.parse(newArrivalTime);

            Date currentDep = sdf.parse(this.departureTime);
            Date currentArr = sdf.parse(this.arrivalTime);

            if ((newDep.before(currentArr) && newDep.after(currentDep)) ||
                (newArr.after(currentDep) && newArr.before(currentArr)) ||
                newDep.equals(currentDep) || newArr.equals(currentArr)) {
                return true;
            }
        } catch (ParseException e) {
            return false;
        }
        return false;
    }
}

/**
 * Represents a stop in a trip.
 */
class Stop {
    private String stopStation;

    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    // Getters and Setters
    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    /**
     * Checks if the booking is eligible.
     * @return True if eligible.
     */
    public boolean isBookingEligible() {
        // Check if booking time is at least 2 hours before departure
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingTime = sdf.parse(sdf.format(bookingDate));
            Date departureTime = sdf.parse(trip.getDepartureTime());

            long diff = departureTime.getTime() - bookingTime.getTime();
            if (diff < (2 * 60 * 60 * 1000)) {
                return false;
            }

            // Check for time overlaps with existing bookings
            for (Booking existing : customer.getBookings()) {
                if (existing.overlapsWith(trip)) {
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Updates the trip's available seats.
     */
    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    /**
     * Checks if this booking overlaps with another trip.
     * @param otherTrip The trip to check against.
     * @return True if time periods overlap.
     */
    public boolean overlapsWith(Trip otherTrip) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date thisDep = sdf.parse(trip.getDepartureTime());
            Date thisArr = sdf.parse(trip.getArrivalTime());
            Date otherDep = sdf.parse(otherTrip.getDepartureTime());
            Date otherArr = sdf.parse(otherTrip.getArrivalTime());

            if ((thisDep.before(otherArr) && thisDep.after(otherDep)) ||
                (thisArr.after(otherDep) && thisArr.before(otherArr))) {
                return true;
            }
        } catch (ParseException e) {
            return false;
        }
        return false;
    }

    // Getters and Setters
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
}

/**
 * Represents a membership package with awards.
 */
class MembershipPackage {
    private Award[] awards;

    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }

    // Getters and Setters
    public Award[] getAwards() { return awards; }
    public void setAwards(Award[] awards) { this.awards = awards; }
}

/**
 * Enum for award types.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}