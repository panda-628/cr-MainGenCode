import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents a user in the Online Rideshare System.
 */
class User {
    private String id;
    private String email;
    private String phoneNumber;

    // Getters and Setters
public User() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
 * Represents a driver who can post trips.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Validates if a new trip can be posted without time conflicts.
     * @param newTrip The new trip to be validated.
     * @return true if no time conflict exists, false otherwise.
     */
public Driver() {
    }
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) &&
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false; // Time conflict detected
            }
        }
        return true; // No time conflict
    }

    // Add a trip to the driver's list of trips
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this); // Maintain back-reference
    }

    // Getters and Setters
    public List<Trip> getTrips() {
        return trips;
    }
}

/**
 * Represents a customer who can book trips.
 */
class Customer extends User {
    private Membership membership;
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Calculates total reward points earned by the customer in the given month.
     * @param targetMonth The month for which reward points are calculated (e.g., "2023-10").
     * @return Total reward points earned in the target month.
     */
public Customer() {
    }
    public int computeMonthlyRewardPoints(String targetMonth) {
        if (membership == null || !membership.isPointsReward()) {
            return 0; // No membership or no points reward
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        int totalPoints = 0;

        for (Booking booking : bookings) {
            LocalDateTime bookingDate = booking.getBookingTime();
            String bookingMonth = bookingDate.format(formatter);

            if (bookingMonth.equals(targetMonth)) {
                totalPoints += booking.getSeatsBooked() * 5; // 5 points per seat
            }
        }

        return totalPoints;
    }

    // Add a booking to the customer's list of bookings
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this); // Maintain back-reference
    }

    // Getters and Setters
    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}

/**
 * Represents a membership package with rewards.
 */
class Membership {
    private boolean isPointsReward;
    private boolean isDiscountReward;

    // Getters and Setters
public Membership() {
    }
    public boolean isPointsReward() {
        return isPointsReward;
    }

    public void setPointsReward(boolean pointsReward) {
        isPointsReward = pointsReward;
    }

    public boolean isDiscountReward() {
        return isDiscountReward;
    }

    public void setDiscountReward(boolean discountReward) {
        isDiscountReward = discountReward;
    }
}

/**
 * Represents a trip posted by a driver.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seatsAvailable;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;

    /**
     * Validates if a customer can book seats on this trip.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking.
     * @param seatsToBook The number of seats to book.
     * @return true if booking is eligible, false otherwise.
     */
public Trip() {
    }
    public boolean validateBookingEligibility(Customer customer, LocalDateTime bookingTime, int seatsToBook) {
        if (seatsAvailable < seatsToBook) {
            return false; // Not enough seats available
        }

        if (bookingTime.plusHours(2).isAfter(departureTime)) {
            return false; // Booking must be at least 2 hours before departure
        }

        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking.getTrip().getDepartureTime().toLocalDate().equals(departureTime.toLocalDate()) &&
                !(existingBooking.getTrip().getArrivalTime().isBefore(departureTime) ||
                  existingBooking.getTrip().getDepartureTime().isAfter(arrivalTime))) {
                return false; // Overlapping time periods
            }
        }

        // Update available seats
        seatsAvailable -= seatsToBook;
        return true;
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param otherTrip The other trip to compare with.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip otherTrip) {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }

        for (Stop stop : otherTrip.getStops()) {
            if (stopStations.contains(stop.getStopStation())) {
                return true; // Common stop found
            }
        }

        return false; // No common stops
    }

    // Add a stop to the trip's list of stops
    public void addStop(Stop stop) {
        stops.add(stop);
        stop.setTrip(this); // Maintain back-reference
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

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String stopStation;
    private Trip trip;

    // Getters and Setters
public Stop() {
    }
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }
}

/**
 * Represents a booking made by a customer for a trip.
 */
class Booking {
    private Customer customer;
    private Trip trip;
    private LocalDateTime bookingTime;
    private int seatsBooked;

    /**
     * Calculates the final price after applying reward discounts.
     * @return The final price after discount, or the original price if no discount applies.
     */
public Booking() {
    }
    public double calculateDiscountedTripPrice() {
        Membership membership = customer.getMembership();
        if (membership != null && membership.isDiscountReward() &&
            bookingTime.plusHours(24).isBefore(trip.getDepartureTime())) {
            return Math.round(trip.getPrice() * seatsBooked * 0.8 * 10.0) / 10.0; // 20% discount
        }
        return trip.getPrice() * seatsBooked; // Original price
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:52:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
