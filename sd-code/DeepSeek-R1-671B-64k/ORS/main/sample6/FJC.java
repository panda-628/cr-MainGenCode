import java.time.Duration;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Enumeration representing different types of rewards available in membership packages.
 */
 enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

/**
 * Represents a membership package that a user can register for, containing various reward types.
 */
 class Membership {
    private String id;
    private Set<RewardType> rewardTypes = new HashSet<>();

public Membership() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<RewardType> getRewardTypes() {
        return rewardTypes;
    }

    public void setRewardTypes(Set<RewardType> rewardTypes) {
        this.rewardTypes = rewardTypes;
    }
}

/**
 * Represents a physical station/location in the rideshare system.
 */
 class Station {
    private String id;
    private String name;

public Station() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a stop within an indirect trip, associated with a station.
 */
 class Stop {
    private Station station;

public Stop() {
    }
    public Station getStation() {
        return station;
    }

    public void setStation(Station station) {
        this.station = station;
    }
}

/**
 * Represents a user of the system, who can be a driver, customer, or both.
 */
 class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;
    private boolean isCustomer;
    private Membership membership;
    private List<Trip> tripsPosted = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isDriver() {
        return isDriver;
    }

    public void setDriver(boolean driver) {
        isDriver = driver;
    }

    public boolean isCustomer() {
        return isCustomer;
    }

    public void setCustomer(boolean customer) {
        isCustomer = customer;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Trip> getTripsPosted() {
        return tripsPosted;
    }

    public void setTripsPosted(List<Trip> tripsPosted) {
        this.tripsPosted = tripsPosted;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Helper method to check if user has membership.
     * @return true if user has active membership, false otherwise
     */
    public boolean hasMembership() {
        return membership != null;
    }

    /**
     * Helper method to check if user has specific reward type.
     * @param type Reward type to check
     * @return true if membership exists and contains the reward type
     */
    public boolean hasRewardType(RewardType type) {
        return membership != null && membership.getRewardTypes().contains(type);
    }

    /**
     * Validates if posting a new trip is feasible for this driver.
     * 
     * @param newTrip The trip to be posted
     * @return true if posting is feasible (driver valid, trip times valid, no schedule conflicts)
     * @throws IllegalArgumentException if driver is invalid or trip times are invalid
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        // Precondition checks
        if (!this.isDriver) {
            throw new IllegalArgumentException("User is not a valid driver");
        }
        if (newTrip.getDepartureTime() == null || newTrip.getArrivalTime() == null || 
            !newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) {
            throw new IllegalArgumentException("Invalid trip times: departure must be before arrival");
        }

        // Check for time conflicts with existing trips
        for (Trip existingTrip : tripsPosted) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) && 
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false; // Time conflict found
            }
        }
        return true;
    }

    /**
     * Computes total reward points earned by this customer in a specific month.
     * 
     * @param targetMonth YearMonth representing target month
     * @return Total points earned (0 if no membership with points reward)
     * @throws IllegalStateException if user is not a customer
     */
    public int computeMonthlyRewardPoints(YearMonth targetMonth) {
        if (!this.isCustomer) {
            throw new IllegalStateException("User is not a customer");
        }
        if (!this.hasRewardType(RewardType.POINTS)) {
            return 0;
        }

        return bookings.stream()
            .filter(booking -> YearMonth.from(booking.getBookingTime()).equals(targetMonth))
            .mapToInt(booking -> booking.getNumberOfSeats() * 5)
            .sum();
    }
}

/**
 * Represents a road trip that can be booked by customers.
 */
 class Trip {
    private String id;
    private Station departureStation;
    private Station arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double pricePerSeat;
    private List<Stop> stops = new ArrayList<>();
    private User driver;
    private List<Booking> bookings = new ArrayList<>();

    // Getters and setters
public Trip() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Station getDepartureStation() {
        return departureStation;
    }

    public void setDepartureStation(Station departureStation) {
        this.departureStation = departureStation;
    }

    public Station getArrivalStation() {
        return arrivalStation;
    }

    public void setArrivalStation(Station arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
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

    public double getPricePerSeat() {
        return pricePerSeat;
    }

    public void setPricePerSeat(double pricePerSeat) {
        this.pricePerSeat = pricePerSeat;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Validates booking eligibility and reserves seats if valid.
     * 
     * @param customer Customer attempting to book
     * @param seats Number of seats requested
     * @param currentBookingTime Time when booking is being attempted
     * @return true if booking is valid and seats reserved
     * @throws IllegalArgumentException if trip is not available or booking time invalid
     */
    public boolean validateBookingEligibility(User customer, int seats, LocalDateTime currentBookingTime) {
        // Basic availability check
        if (availableSeats < seats) {
            throw new IllegalArgumentException("Not enough available seats");
        }

        // Booking time constraint
        if (!currentBookingTime.isBefore(departureTime.minusHours(2))) {
            throw new IllegalArgumentException("Booking must be made at least 2 hours before departure");
        }

        // Check for overlapping trips on same day
        LocalDate tripDay = departureTime.toLocalDate();
        List<Booking> sameDayBookings = customer.getBookings().stream()
            .filter(b -> b.getTrip().getDepartureTime().toLocalDate().equals(tripDay))
            .collect(Collectors.toList());

        for (Booking existingBooking : sameDayBookings) {
            Trip existingTrip = existingBooking.getTrip();
            if (this.departureTime.isBefore(existingTrip.getArrivalTime()) && 
                this.arrivalTime.isAfter(existingTrip.getDepartureTime())) {
                return false;
            }
        }

        // All checks passed, reserve seats
        availableSeats -= seats;
        return true;
    }

    /**
     * Checks if this trip shares any common stops with another trip by the same driver.
     * 
     * @param other Other trip to compare
     * @return true if both are indirect trips with at least one common stop
     */
    public boolean hasCommonStop(Trip other) {
        // Validate both trips have stops and same driver
        if (this.stops.isEmpty() || other.getStops().isEmpty() || 
            !this.driver.equals(other.getDriver())) {
            return false;
        }

        Set<Station> thisStops = this.stops.stream()
            .map(Stop::getStation)
            .collect(Collectors.toSet());

        return other.getStops().stream()
            .map(Stop::getStation)
            .anyMatch(thisStops::contains);
    }
}

/**
 * Represents a booking made by a customer for a specific trip.
 */
 class Booking {
    private String id;
    private User customer;
    private Trip trip;
    private int numberOfSeats;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    /**
     * Calculates final price after applying membership discount if applicable.
     * 
     * @return Final price (original or 20% discounted) rounded to one decimal
     */
    public double calculateDiscountedTripPrice() {
        double basePrice = numberOfSeats * trip.getPricePerSeat();
        
        if (customer.hasMembership() && 
            !bookingTime.isAfter(trip.getDepartureTime().minusHours(24))) {
            double discounted = basePrice * 0.8;
            return Math.round(discounted * 10) / 10.0; // Round to 1 decimal
        }
        return basePrice;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:55:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\ORS_sample6\src\FJC.java:349: 错误: 找不到符号
        LocalDate tripDay = departureTime.toLocalDate();
        ^
  符号:   类 LocalDate
  位置: 类 Trip
1 个错误
=== END COMPILE LOG ===*/
