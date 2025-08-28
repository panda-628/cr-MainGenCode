import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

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
 * Represents a trip posted by a driver, either direct or with intermediate stops.
 */
 class Trip {
    private String id;
    private Station departureStation;
    private Station arrivalStation;
    private List<Station> intermediateStops = new ArrayList<>();
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double pricePerSeat;
    private User driver;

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

    public List<Station> getIntermediateStops() {
        return intermediateStops;
    }

    public void setIntermediateStops(List<Station> intermediateStops) {
        this.intermediateStops = intermediateStops;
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

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    /**
     * Gets all stations associated with the trip including departure, intermediate, and arrival.
     * @return List of all stations in the trip's route
     */
    public List<Station> getAllStations() {
        List<Station> allStations = new ArrayList<>();
        allStations.add(departureStation);
        allStations.addAll(intermediateStops);
        allStations.add(arrivalStation);
        return allStations;
    }

    /**
     * Books specified number of seats on this trip.
     * @param seats Number of seats to book
     * @throws IllegalArgumentException if seats exceed available capacity
     */
    public void bookSeats(int seats) {
        if (seats > availableSeats || seats <= 0) {
            throw new IllegalArgumentException("Invalid seat count");
        }
        availableSeats -= seats;
    }
}

/**
 * Represents a booking made by a customer for a trip.
 */
 class Booking {
    private String id;
    private Trip trip;
    private User customer;
    private int seats;
    private LocalDateTime bookingTime;
    private double totalPrice;

public Booking() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}

/**
 * Represents a membership package with associated rewards.
 */
 class Membership {
    private String id;
    private User user;
    private List<Reward> rewards = new ArrayList<>();

public Membership() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Reward> getRewards() {
        return rewards;
    }

    public void setRewards(List<Reward> rewards) {
        this.rewards = rewards;
    }

    /**
     * Checks if membership includes a points-based reward.
     * @return true if points reward exists, false otherwise
     */
    public boolean hasPointsReward() {
        return rewards.stream().anyMatch(r -> r.getType() == RewardType.POINTS);
    }
}

/**
 * Defines types of rewards available in membership packages.
 */
 enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

/**
 * Represents a specific reward associated with a membership.
 */
 class Reward {
    private String id;
    private RewardType type;

public Reward() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public RewardType getType() {
        return type;
    }

    public void setType(RewardType type) {
        this.type = type;
    }
}

/**
 * Represents a user (driver or customer) in the system.
 */
 class User {
    private String id;
    private String email;
    private String phone;
    private List<Trip> tripsPosted = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Membership membership;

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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Adds a trip posted by this user and establishes bidirectional relationship.
     * @param trip Trip to be added
     */
    public void addTrip(Trip trip) {
        tripsPosted.add(trip);
        trip.setDriver(this);
    }

    /**
     * Removes a trip posted by this user and clears relationship.
     * @param trip Trip to be removed
     */
    public void removeTrip(Trip trip) {
        tripsPosted.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Adds a booking for this user and establishes bidirectional relationship.
     * @param booking Booking to be added
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Removes a booking for this user and clears relationship.
     * @param booking Booking to be removed
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Checks if two indirect trips share common stops.
     * @param trip1 First indirect trip
     * @param trip2 Second indirect trip
     * @return true if any common stop exists, false otherwise
     * @throws IllegalArgumentException if trips are not posted by this user
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        if (!tripsPosted.contains(trip1) || !tripsPosted.contains(trip2)) {
            throw new IllegalArgumentException("Trips must be posted by this user");
        }
        
        if (trip1.getIntermediateStops().isEmpty() || trip2.getIntermediateStops().isEmpty()) {
            return false;
        }

        Set<Station> stations1 = new HashSet<>(trip1.getAllStations());
        return trip2.getAllStations().stream().anyMatch(stations1::contains);
    }

    /**
     * Calculates monthly reward points from eligible bookings.
     * @param year Target year for calculation
     * @param month Target month for calculation (1-12)
     * @return Total points earned (5 points per seat for eligible bookings)
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (membership == null || !membership.hasPointsReward()) {
            return 0;
        }

        return bookings.stream()
            .filter(b -> isInTargetMonth(b.getBookingTime(), year, month))
            .mapToInt(Booking::getSeats)
            .map(seats -> seats * 5)
            .sum();
    }

    private boolean isInTargetMonth(LocalDateTime dateTime, int year, int month) {
        return dateTime.getYear() == year && dateTime.getMonthValue() == month;
    }

    /**
     * Validates if a new trip can be posted without time conflicts.
     * @param newTrip Trip to validate
     * @return true if no time conflicts exist, false otherwise
     * @throws IllegalArgumentException for invalid time parameters
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (newTrip.getDepartureTime().isAfter(newTrip.getArrivalTime()) || 
            newTrip.getDepartureTime().equals(newTrip.getArrivalTime())) {
            throw new IllegalArgumentException("Invalid trip times");
        }

        for (Trip existingTrip : tripsPosted) {
            if (hasTimeConflict(existingTrip, newTrip)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasTimeConflict(Trip trip1, Trip trip2) {
        LocalDateTime start1 = trip1.getDepartureTime();
        LocalDateTime end1 = trip1.getArrivalTime();
        LocalDateTime start2 = trip2.getDepartureTime();
        LocalDateTime end2 = trip2.getArrivalTime();

        return start1.isBefore(end2) && 
               start2.isBefore(end1) && 
               !end1.equals(start2) && 
               !end2.equals(start1);
    }
}

/**
 * Main system class handling core business logic.
 */
 class OnlineRideshareSystem {
    /**
     * Validates booking eligibility and updates trip seats if valid.
     * 
     * @param customer Customer making booking
     * @param trip Trip to book
     * @param seats Number of seats requested
     * @param bookingTime Time of booking attempt
     * @return true if booking is valid, false otherwise
     * @throws IllegalArgumentException for invalid parameters
     */
public OnlineRideshareSystem() {
    }
    public boolean validateBookingEligibility(User customer, Trip trip, int seats, LocalDateTime bookingTime) {
        if (customer == null || trip == null || seats <= 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        
        // Check seat availability
        if (trip.getAvailableSeats() < seats) {
            return false;
        }
        
        // Check booking time cutoff (strictly more than 2 hours before)
        LocalDateTime minBookingTime = trip.getDepartureTime().minusHours(2);
        if (!bookingTime.isBefore(minBookingTime)) {
            return false;
        }
        
        // Check for overlapping trips on same day
        if (hasOverlappingTrip(customer, trip)) {
            return false;
        }
        
        // All checks passed - update available seats
        trip.bookSeats(seats);
        return true;
    }

    private boolean hasOverlappingTrip(User customer, Trip newTrip) {
        LocalDate targetDay = newTrip.getDepartureTime().toLocalDate();
        
        return customer.getBookings().stream()
            .map(Booking::getTrip)
            .filter(t -> t.getDepartureTime().toLocalDate().equals(targetDay))
            .anyMatch(existingTrip -> hasTimeConflict(existingTrip, newTrip));
    }

    private boolean hasTimeConflict(Trip trip1, Trip trip2) {
        LocalDateTime start1 = trip1.getDepartureTime();
        LocalDateTime end1 = trip1.getArrivalTime();
        LocalDateTime start2 = trip2.getDepartureTime();
        LocalDateTime end2 = trip2.getArrivalTime();

        return start1.isBefore(end2) && 
               start2.isBefore(end1) && 
               !end1.equals(start2) && 
               !end2.equals(start1);
    }

    /**
     * Calculates final price after applying membership discount if eligible.
     * 
     * @param customer Customer making booking
     * @param trip Trip being booked
     * @param seats Number of seats
     * @param bookingTime Time of booking
     * @return Final price (rounded to 1 decimal place)
     */
    public double calculateDiscountedTripPrice(User customer, Trip trip, int seats, LocalDateTime bookingTime) {
        double basePrice = trip.getPricePerSeat() * seats;
        
        if (customer.getMembership() != null) {
            LocalDateTime discountCutoff = trip.getDepartureTime().minusHours(24);
            if (!bookingTime.isAfter(discountCutoff)) {
                double discounted = basePrice * 0.8;
                return Math.round(discounted * 10) / 10.0;
            }
        }
        
        return Math.round(basePrice * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:20:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
