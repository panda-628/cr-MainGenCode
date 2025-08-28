import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a user in the system.
 */
abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

public User() {
    }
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
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() { return trips; }
    public void addTrip(Trip trip) { trips.add(trip); }
}

/**
 * Represents a customer who can book trips.
 */
class Customer extends User {
    private List<Booking> bookings;
    private Membership membership;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { bookings.add(booking); }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

/**
 * Represents a trip posted by a driver.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<String> stops;
    private int seatsAvailable;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;

    public Trip(String departureStation, String arrivalStation, List<String> stops, int seatsAvailable,
                LocalDateTime departureDateTime, LocalDateTime arrivalDateTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops != null ? stops : new ArrayList<>();
        this.seatsAvailable = seatsAvailable;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
    }

    // Getters and Setters
public Trip() {
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public List<String> getStops() { return stops; }
    public void setStops(List<String> stops) { this.stops = stops; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public void setSeatsAvailable(int seatsAvailable) { this.seatsAvailable = seatsAvailable; }
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(LocalDateTime departureDateTime) { this.departureDateTime = departureDateTime; }
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) { this.arrivalDateTime = arrivalDateTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    /**
     * Validates booking eligibility for a customer.
     * @param customer The customer attempting to book.
     * @param seatsRequested The number of seats requested.
     * @param bookingDateTime The booking date and time.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Customer customer, int seatsRequested, LocalDateTime bookingDateTime) {
        if (seatsAvailable < seatsRequested) return false;
        if (bookingDateTime.isAfter(departureDateTime.minusHours(2))) return false;

        for (Booking booking : customer.getBookings()) {
            if (booking.getTrip().getDepartureDateTime().toLocalDate().equals(departureDateTime.toLocalDate())) {
                if (!(booking.getTrip().getArrivalDateTime().isBefore(departureDateTime) ||
                      booking.getTrip().getDepartureDateTime().isAfter(arrivalDateTime))) {
                    return false;
                }
            }
        }
        seatsAvailable -= seatsRequested;
        return true;
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param otherTrip The other trip to compare.
     * @return True if there is a stop overlap, false otherwise.
     */
    public boolean checkStopOverlap(Trip otherTrip) {
        return !Collections.disjoint(this.stops, otherTrip.getStops());
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private Trip trip;
    private Customer customer;
    private int seatsBooked;
    private LocalDateTime bookingDateTime;

public Booking() {
    }
    public Booking(Trip trip, Customer customer, int seatsBooked, LocalDateTime bookingDateTime) {
        this.trip = trip;
        this.customer = customer;
        this.seatsBooked = seatsBooked;
        this.bookingDateTime = bookingDateTime;
    }

    // Getters and Setters
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
    public LocalDateTime getBookingDateTime() { return bookingDateTime; }
    public void setBookingDateTime(LocalDateTime bookingDateTime) { this.bookingDateTime = bookingDateTime; }
}

/**
 * Represents a membership package.
 */
class Membership {
    private String rewardType;
    private boolean isActive;

public Membership() {
    }
    public Membership(String rewardType, boolean isActive) {
        this.rewardType = rewardType;
        this.isActive = isActive;
    }

    // Getters and Setters
    public String getRewardType() { return rewardType; }
    public void setRewardType(String rewardType) { this.rewardType = rewardType; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
}

/**
 * Utility class for reward calculations.
 */
class RewardCalculator {
    /**
     * Calculates the discounted price for a booking.
     * @param booking The booking to calculate the price for.
     * @return The final price after applying discounts.
     */
public RewardCalculator() {
    }
    public static double calculateDiscountedTripPrice(Booking booking) {
        Customer customer = booking.getCustomer();
        if (customer.getMembership() != null && customer.getMembership().isActive() &&
            customer.getMembership().getRewardType().equals("discount") &&
            booking.getBookingDateTime().isBefore(booking.getTrip().getDepartureDateTime().minusHours(24))) {
            return Math.round(booking.getTrip().getPrice() * booking.getSeatsBooked() * 0.8 * 10.0) / 10.0;
        }
        return booking.getTrip().getPrice() * booking.getSeatsBooked();
    }

    /**
     * Computes the total reward points earned by a customer in the current month.
     * @param customer The customer to calculate points for.
     * @param currentMonth The current month as a string (yyyy-MM).
     * @return Total reward points earned.
     */
    public static int computeMonthlyRewardPoints(Customer customer, String currentMonth) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        int totalPoints = 0;
        for (Booking booking : customer.getBookings()) {
            if (booking.getBookingDateTime().format(formatter).equals(currentMonth) &&
                customer.getMembership() != null && customer.getMembership().isActive() &&
                customer.getMembership().getRewardType().equals("points")) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }
        return totalPoints;
    }
}

/**
 * Utility class for trip posting validation.
 */
class TripValidator {
    /**
     * Validates if a new trip can be posted without conflicts.
     * @param driver The driver posting the trip.
     * @param newTrip The new trip to validate.
     * @return True if the trip can be posted, false otherwise.
     */
public TripValidator() {
    }
    public static boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        for (Trip trip : driver.getTrips()) {
            if (!(newTrip.getArrivalDateTime().isBefore(trip.getDepartureDateTime()) ||
                  newTrip.getDepartureDateTime().isAfter(trip.getArrivalDateTime()))) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:59:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
