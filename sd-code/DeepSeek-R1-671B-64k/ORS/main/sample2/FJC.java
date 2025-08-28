import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Represents the types of rewards available for membership packages.
 */
enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

/**
 * Represents a membership package with associated rewards.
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

    /**
     * Adds a reward type to the membership.
     * @param rewardType The reward type to add.
     */
    public void addRewardType(RewardType rewardType) {
        rewardTypes.add(rewardType);
    }

    /**
     * Removes a reward type from the membership.
     * @param rewardType The reward type to remove.
     */
    public void removeRewardType(RewardType rewardType) {
        rewardTypes.remove(rewardType);
    }
}

/**
 * Represents a physical station location.
 */
class Station {
    private String id;
    private String name;

public Station() {
    }
    public Station(String id, String name) {
        this.id = id;
        this.name = name;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Station station = (Station) o;
        return Objects.equals(id, station.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String id;
    private Station station;
    private int sequence;
    private Trip trip;

public Stop() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Station getStation() {
        return station;
    }

    public void setStation(Station station) {
        this.station = station;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public Trip getTrip() {
        return trip;
    }

    /**
     * Sets the trip for this stop and updates bidirectional relationship.
     * @param trip The trip to associate with this stop.
     */
    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.getStops().remove(this);
        }
        this.trip = trip;
        if (trip != null && !trip.getStops().contains(this)) {
            trip.getStops().add(this);
        }
    }
}

/**
 * Represents a trip posted by a driver.
 */
class Trip {
    private String id;
    private Station departureStation;
    private Station arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double pricePerSeat;
    private User driver;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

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

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(LocalDateTime departureDateTime) {
        this.departureDateTime = departureDateTime;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public double getPricePerSeat() {
        return pricePerSeat;
    }

    public void setPricePerSeat(double pricePerSeat) {
        this.pricePerSeat = pricePerSeat;
    }

    public User getDriver() {
        return driver;
    }

    /**
     * Sets the driver for this trip and updates bidirectional relationship.
     * @param driver The driver to associate with this trip.
     */
    public void setDriver(User driver) {
        if (this.driver != null) {
            this.driver.getTrips().remove(this);
        }
        this.driver = driver;
        if (driver != null && !driver.getTrips().contains(this)) {
            driver.getTrips().add(this);
        }
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Adds a stop to the trip and updates bidirectional relationship.
     * @param stop The stop to add.
     */
    public void addStop(Stop stop) {
        if (stop != null) {
            stops.add(stop);
            stop.setTrip(this);
        }
    }

    /**
     * Removes a stop from the trip and updates bidirectional relationship.
     * @param stop The stop to remove.
     */
    public void removeStop(Stop stop) {
        if (stop != null && stops.remove(stop)) {
            stop.setTrip(null);
        }
    }

    /**
     * Adds a booking to the trip and updates bidirectional relationship.
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        if (booking != null) {
            bookings.add(booking);
            booking.setTrip(this);
        }
    }

    /**
     * Removes a booking from the trip and updates bidirectional relationship.
     * @param booking The booking to remove.
     */
    public void removeBooking(Booking booking) {
        if (booking != null && bookings.remove(booking)) {
            booking.setTrip(null);
        }
    }

    /**
     * Checks if this trip overlaps in time with another trip.
     * @param other The other trip to check for overlap.
     * @return True if time periods overlap (excluding adjacent boundaries), false otherwise.
     */
    public boolean overlapsWith(Trip other) {
        return this.departureDateTime.isBefore(other.arrivalDateTime) && 
               this.arrivalDateTime.isAfter(other.departureDateTime);
    }

    /**
     * Checks if this trip shares any common stops with another trip.
     * @param other The trip to compare against.
     * @return True if any stop station is shared, false otherwise.
     */
    public boolean hasCommonStopWith(Trip other) {
        Set<Station> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStation());
        }
        for (Stop stop : other.getStops()) {
            if (stations.contains(stop.getStation())) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private String id;
    private User customer;
    private Trip trip;
    private int numberOfSeats;
    private LocalDateTime bookingDateTime;

public Booking() {
    }
    public Booking(User customer, Trip trip, int numberOfSeats, LocalDateTime bookingDateTime) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDateTime = bookingDateTime;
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

    /**
     * Sets the customer for this booking and updates bidirectional relationship.
     * @param customer The customer to associate with this booking.
     */
    public void setCustomer(User customer) {
        if (this.customer != null) {
            this.customer.getBookings().remove(this);
        }
        this.customer = customer;
        if (customer != null && !customer.getBookings().contains(this)) {
            customer.getBookings().add(this);
        }
    }

    public Trip getTrip() {
        return trip;
    }

    /**
     * Sets the trip for this booking and updates bidirectional relationship.
     * @param trip The trip to associate with this booking.
     */
    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.getBookings().remove(this);
        }
        this.trip = trip;
        if (trip != null && !trip.getBookings().contains(this)) {
            trip.getBookings().add(this);
        }
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public LocalDateTime getBookingDateTime() {
        return bookingDateTime;
    }

    public void setBookingDateTime(LocalDateTime bookingDateTime) {
        this.bookingDateTime = bookingDateTime;
    }

    /**
     * Validates booking eligibility and reserves seats if eligible.
     * Eligibility: 
     *   - Trip must exist and have sufficient available seats
     *   - Booking must be made at least 2 hours before departure (exclusive)
     *   - No overlapping trips on the same departure date
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateEligibility() {
        // Check trip existence and available seats
        if (trip == null || numberOfSeats > trip.getAvailableSeats()) {
            return false;
        }

        // Check booking time is at least 2 hours before departure
        if (!bookingDateTime.isBefore(trip.getDepartureDateTime().minusHours(2))) {
            return false;
        }

        // Check for overlapping trips on same day
        LocalDate tripDate = trip.getDepartureDateTime().toLocalDate();
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking == this) continue;
            
            Trip existingTrip = existingBooking.getTrip();
            if (existingTrip == null) continue;
            
            LocalDate existingDate = existingTrip.getDepartureDateTime().toLocalDate();
            if (!tripDate.equals(existingDate)) continue;
            
            if (trip.overlapsWith(existingTrip)) {
                return false;
            }
        }

        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - numberOfSeats);
        return true;
    }

    /**
     * Calculates discounted price for this booking.
     * Conditions:
     *   - Customer must have DISCOUNT membership reward
     *   - Booking made ≥24 hours before departure
     * @return Final price (20% discount applied) rounded to 1 decimal, or original price.
     */
    public double getDiscountedPrice() {
        double originalPrice = numberOfSeats * trip.getPricePerSeat();
        
        // Check membership and discount eligibility
        if (customer.getMembership() == null || 
            !customer.getMembership().getRewardTypes().contains(RewardType.DISCOUNT)) {
            return originalPrice;
        }
        
        if (!bookingDateTime.isBefore(trip.getDepartureDateTime().minusHours(24))) {
            return originalPrice;
        }
        
        double discounted = originalPrice * 0.8;
        BigDecimal bd = new BigDecimal(discounted).setScale(1, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}

/**
 * Represents a system user (driver and/or customer).
 */
class User {
    private String id;
    private String email;
    private String phoneNumber;
    private boolean isDriver;
    private boolean isCustomer;
    private Membership membership;
    private List<Trip> trips = new ArrayList<>();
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Adds a trip to the user's driver profile and updates bidirectional relationship.
     * @param trip The trip to add.
     */
    public void addTrip(Trip trip) {
        if (trip != null) {
            trips.add(trip);
            trip.setDriver(this);
        }
    }

    /**
     * Removes a trip from the user's driver profile and updates bidirectional relationship.
     * @param trip The trip to remove.
     */
    public void removeTrip(Trip trip) {
        if (trip != null && trips.remove(trip)) {
            trip.setDriver(null);
        }
    }

    /**
     * Adds a booking to the user's customer profile and updates bidirectional relationship.
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        if (booking != null) {
            bookings.add(booking);
            booking.setCustomer(this);
        }
    }

    /**
     * Removes a booking from the user's customer profile and updates bidirectional relationship.
     * @param booking The booking to remove.
     */
    public void removeBooking(Booking booking) {
        if (booking != null && bookings.remove(booking)) {
            booking.setCustomer(null);
        }
    }

    /**
     * Calculates monthly reward points for the customer.
     * Precondition: Customer must have POINTS membership reward.
     * @param year Target year for calculation.
     * @param month Target month for calculation.
     * @return Total points earned (5 points per seat per booking in target month).
     */
    public int computeMonthlyRewardPoints(int year, Month month) {
        if (!isCustomer || membership == null || 
            !membership.getRewardTypes().contains(RewardType.POINTS)) {
            return 0;
        }

        int totalPoints = 0;
        for (Booking booking : bookings) {
            LocalDateTime bookingTime = booking.getBookingDateTime();
            if (bookingTime.getYear() == year && bookingTime.getMonth() == month) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Validates feasibility of posting a new trip.
     * Preconditions: User must be a valid driver; Trip times must be valid (departure < arrival).
     * @param newTrip The trip to validate.
     * @return True if no time conflicts with existing trips, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (!isDriver || newTrip == null) return false;
        
        // Validate trip times
        if (!newTrip.getDepartureDateTime().isBefore(newTrip.getArrivalDateTime())) {
            return false;
        }
        
        // Check for time conflicts with existing trips
        for (Trip existingTrip : trips) {
            if (newTrip.overlapsWith(existingTrip)) {
                return false;
            }
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:16:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
