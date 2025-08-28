import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a reward type for memberships.
 */
 enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

/**
 * Represents a membership package for users.
 */
 class Membership {
    private String id;
    private User user;
    private Set<RewardType> rewardTypes;

public Membership() {
    }
    public Membership(String id, User user, Set<RewardType> rewardTypes) {
        this.id = id;
        this.user = user;
        this.rewardTypes = new HashSet<>(rewardTypes);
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

    public Set<RewardType> getRewardTypes() {
        return new HashSet<>(rewardTypes);
    }

    public void setRewardTypes(Set<RewardType> rewardTypes) {
        this.rewardTypes = new HashSet<>(rewardTypes);
    }
}

/**
 * Represents a stop in an indirect trip.
 */
 class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }
}

/**
 * Represents a trip posted by a driver.
 */
 class Trip {
    private String id;
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private int numberOfSeats;
    private int availableSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private User driver;

    public Trip(String id, String departureStation, String arrivalStation, List<Stop> stops, 
                int numberOfSeats, LocalDateTime departureDateTime, LocalDateTime arrivalDateTime, 
                double price, User driver) {
        this.id = id;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = new ArrayList<>(stops);
        this.numberOfSeats = numberOfSeats;
        this.availableSeats = numberOfSeats;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
        this.driver = driver;
    }

public Trip() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public List<Stop> getStops() {
        return new ArrayList<>(stops);
    }

    public void setStops(List<Stop> stops) {
        this.stops = new ArrayList<>(stops);
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    /**
     * Checks if this trip shares common stops with another trip.
     * 
     * @param other The trip to compare against
     * @return true if both trips share at least one common stop station, false otherwise
     */
    public boolean hasCommonStopsWith(Trip other) {
        if (this.driver == null || other.driver == null || !this.driver.equals(other.driver)) {
            return false;
        }
        if (this.stops.isEmpty() || other.stops.isEmpty()) {
            return false;
        }
        
        Set<String> thisStations = this.stops.stream()
                .map(Stop::getStation)
                .collect(Collectors.toSet());
        
        return other.stops.stream()
                .map(Stop::getStation)
                .anyMatch(thisStations::contains);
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
    private LocalDateTime bookingTime;
    private double finalPrice;

public Booking() {
        this.finalPrice = calculateFinalPrice();
    }
    public Booking(String id, User customer, Trip trip, int numberOfSeats, LocalDateTime bookingTime) {
        this.id = id;
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingTime = bookingTime;
        this.finalPrice = calculateFinalPrice();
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

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    /**
     * Calculates the final price with 20% discount if applicable.
     * Discount applies only if the customer has membership including discount
     * and booking was made >=24 hours before departure.
     * 
     * @return Final price after discount (rounded to 1 decimal) or original price
     */
    private double calculateFinalPrice() {
        double basePrice = trip.getPrice() * numberOfSeats;
        
        if (customer == null || customer.getMembership() == null) {
            return Math.round(basePrice * 10) / 10.0;
        }
        
        Membership membership = customer.getMembership();
        if (membership.getRewardTypes().contains(RewardType.DISCOUNT)) {
            Duration duration = Duration.between(bookingTime, trip.getDepartureDateTime());
            if (duration.toHours() >= 24) {
                basePrice *= 0.8;
            }
        }
        
        return Math.round(basePrice * 10) / 10.0;
    }
}

/**
 * Represents a user (driver or customer) in the system.
 */
 class User {
    private String id;
    private String email;
    private String phone;
    private List<Trip> trips = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Membership membership;

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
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

    public List<Trip> getTrips() {
        return new ArrayList<>(trips);
    }

    public void setTrips(List<Trip> trips) {
        this.trips = new ArrayList<>(trips);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = new ArrayList<>(bookings);
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Validates if a booking is eligible and updates available seats.
     * 
     * @param trip The trip to book
     * @param seats Number of seats to book
     * @param currentBookingTime Current booking time
     * @return true if booking is eligible, false otherwise
     * @throws IllegalArgumentException if trip is null or seats invalid
     */
    public boolean validateBookingEligibility(Trip trip, int seats, LocalDateTime currentBookingTime) {
        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }
        if (seats <= 0) {
            throw new IllegalArgumentException("Seats must be positive");
        }
        if (currentBookingTime == null) {
            throw new IllegalArgumentException("Booking time cannot be null");
        }
        
        // Check seat availability
        if (trip.getAvailableSeats() < seats) {
            return false;
        }
        
        // Check booking time constraint
        LocalDateTime minBookingTime = trip.getDepartureDateTime().minusHours(2);
        if (!currentBookingTime.isBefore(minBookingTime)) {
            return false;
        }
        
        // Check time conflicts with existing bookings
        LocalDate tripDay = trip.getDepartureDateTime().toLocalDate();
        for (Booking booking : bookings) {
            Trip existingTrip = booking.getTrip();
            if (existingTrip.getDepartureDateTime().toLocalDate().equals(tripDay)) {
                if (timeOverlaps(existingTrip, trip)) {
                    return false;
                }
            }
        }
        
        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - seats);
        return true;
    }

    /**
     * Computes monthly reward points for the customer.
     * 
     * @param year Target year
     * @param month Target month (1-12)
     * @return Total reward points earned in the month
     * @throws IllegalArgumentException for invalid month
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }
        
        if (membership == null || !membership.getRewardTypes().contains(RewardType.POINTS)) {
            return 0;
        }
        
        return bookings.stream()
                .filter(b -> b.getBookingTime().getYear() == year)
                .filter(b -> b.getBookingTime().getMonthValue() == month)
                .mapToInt(b -> b.getNumberOfSeats() * 5)
                .sum();
    }

    /**
     * Validates if a new trip can be posted without time conflicts.
     * 
     * @param newTrip Trip to validate
     * @return true if trip can be posted, false otherwise
     * @throws IllegalArgumentException for invalid trip times
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (newTrip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }
        if (newTrip.getDepartureDateTime() == null || newTrip.getArrivalDateTime() == null) {
            throw new IllegalArgumentException("Trip times cannot be null");
        }
        
        // Validate trip times
        if (!newTrip.getDepartureDateTime().isBefore(newTrip.getArrivalDateTime())) {
            return false;
        }
        
        // Check for time conflicts
        for (Trip existingTrip : trips) {
            if (timeOverlaps(existingTrip, newTrip)) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Checks if two trips have overlapping time periods.
     */
    private boolean timeOverlaps(Trip trip1, Trip trip2) {
        return trip1.getDepartureDateTime().isBefore(trip2.getArrivalDateTime()) &&
               trip2.getDepartureDateTime().isBefore(trip1.getArrivalDateTime());
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:15:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
