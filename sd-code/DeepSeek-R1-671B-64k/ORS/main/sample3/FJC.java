import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a physical station/location in the rideshare system.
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

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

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
 * Represents a stop in an indirect trip route.
 */
class Stop {
    private String id;
    private Station station;
    private Trip trip;  // Back-reference to parent trip

public Stop() {
    }
    public Stop(String id, Station station) {
        this.id = id;
        this.station = station;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Station getStation() { return station; }
    public void setStation(Station station) { this.station = station; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
}

/**
 * Represents reward types available in membership packages.
 */
enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

/**
 * Represents a membership package for a user.
 */
class Membership {
    private String id;
    private User user;
    private Set<RewardType> rewardTypes = new HashSet<>();

public Membership() {
    }
    public Membership(String id, User user, Set<RewardType> rewardTypes) {
        this.id = id;
        this.user = user;
        this.rewardTypes.addAll(rewardTypes);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Set<RewardType> getRewardTypes() { return rewardTypes; }
    public void setRewardTypes(Set<RewardType> rewardTypes) { this.rewardTypes = rewardTypes; }

    public void addRewardType(RewardType type) {
        rewardTypes.add(type);
    }

    public void removeRewardType(RewardType type) {
        rewardTypes.remove(type);
    }
}

/**
 * Represents a user of the rideshare system (can be driver or customer).
 */
class User {
    private String id;
    private String email;
    private String phone;
    private Membership membership;
    private List<Trip> trips = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Add a trip posted by this user (driver)
     * @param trip The trip to add
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    /**
     * Remove a trip posted by this user
     * @param trip The trip to remove
     */
    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Add a booking made by this user (customer)
     * @param booking The booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Remove a booking made by this user
     * @param booking The booking to remove
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Check if posting a new trip is feasible for this driver
     * @param newTrip The trip to be posted
     * @return true if no time conflicts and trip times are valid
     */
    public boolean canPostTrip(Trip newTrip) {
        // Validate driver exists
        if (this.id == null || this.id.isEmpty()) {
            return false;
        }
        
        // Validate new trip times
        if (!newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) {
            return false;
        }
        
        // Check for time conflicts with existing trips
        for (Trip existingTrip : trips) {
            if (Trip.overlaps(newTrip, existingTrip)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculate total reward points earned in a given month
     * @param year Target year
     * @param month Target month
     * @return Total points earned (5 points per seat per eligible booking)
     */
    public int computeMonthlyRewardPoints(int year, Month month) {
        // Check membership eligibility
        if (membership == null || !membership.getRewardTypes().contains(RewardType.POINTS)) {
            return 0;
        }
        
        return bookings.stream()
            .filter(booking -> {
                LocalDateTime bookingTime = booking.getBookingTime();
                return bookingTime.getYear() == year && bookingTime.getMonth() == month;
            })
            .mapToInt(booking -> booking.getSeatsBooked() * 5)
            .sum();
    }
}

/**
 * Represents a rideshare trip posted by a driver.
 */
class Trip {
    private String id;
    private User driver;
    private Station departureStation;
    private Station arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public Trip(String id, Station departureStation, Station arrivalStation, int totalSeats, 
                LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.id = id;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    // Getters and Setters
public Trip() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }
    public Station getDepartureStation() { return departureStation; }
    public void setDepartureStation(Station departureStation) { this.departureStation = departureStation; }
    public Station getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(Station arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Add a stop to this trip
     * @param stop The stop to add
     */
    public void addStop(Stop stop) {
        stops.add(stop);
        stop.setTrip(this);
    }

    /**
     * Remove a stop from this trip
     * @param stop The stop to remove
     */
    public void removeStop(Stop stop) {
        stops.remove(stop);
        stop.setTrip(null);
    }

    /**
     * Add a booking to this trip
     * @param booking The booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
    }

    /**
     * Remove a booking from this trip
     * @param booking The booking to remove
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setTrip(null);
    }

    /**
     * Validate booking eligibility and update available seats
     * @param customer The customer making the booking
     * @param seatsToBook Number of seats requested
     * @param bookingTime Time of booking attempt
     * @return true if booking is eligible and seats updated, false otherwise
     */
    public boolean validateAndUpdateSeats(User customer, int seatsToBook, LocalDateTime bookingTime) {
        // Basic validation
        if (availableSeats < seatsToBook || seatsToBook <= 0) {
            return false;
        }
        
        // Time validation: >2 hours before departure
        long minutesBefore = Duration.between(bookingTime, departureTime).toMinutes();
        if (minutesBefore <= 120) {
            return false;
        }
        
        // Check for overlapping trips on same day
        LocalDate tripDate = departureTime.toLocalDate();
        for (Booking existingBooking : customer.getBookings()) {
            Trip existingTrip = existingBooking.getTrip();
            if (existingTrip.getDepartureTime().toLocalDate().equals(tripDate)) {
                if (overlaps(this, existingTrip)) {
                    return false;
                }
            }
        }
        
        // Update available seats
        availableSeats -= seatsToBook;
        return true;
    }

    /**
     * Check if this trip shares common stops with another trip
     * @param otherTrip Trip to compare against
     * @return true if both trips are indirect and share any common stops
     */
    public boolean hasCommonStopWith(Trip otherTrip) {
        // Must be indirect trips and same driver
        if (stops.isEmpty() || otherTrip.stops.isEmpty() || 
            !driver.equals(otherTrip.driver)) {
            return false;
        }
        
        Set<Station> thisStops = stops.stream()
            .map(stop -> stop.getStation())
            .collect(Collectors.toSet());
        
        return otherTrip.stops.stream()
            .anyMatch(stop -> thisStops.contains(stop.getStation()));
    }

    /**
     * Check if two trips have overlapping time periods
     * @param trip1 First trip
     * @param trip2 Second trip
     * @return true if time periods overlap (excluding adjacent boundaries)
     */
    public static boolean overlaps(Trip trip1, Trip trip2) {
        return trip1.getDepartureTime().isBefore(trip2.getArrivalTime()) &&
               trip1.getArrivalTime().isAfter(trip2.getDepartureTime());
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private String id;
    private User customer;
    private Trip trip;
    private int seatsBooked;
    private LocalDateTime bookingTime;
    private double totalPrice;

public Booking() {
    }
    public Booking(String id, User customer, Trip trip, int seatsBooked, LocalDateTime bookingTime) {
        this.id = id;
        this.customer = customer;
        this.trip = trip;
        this.seatsBooked = seatsBooked;
        this.bookingTime = bookingTime;
        this.totalPrice = trip.getPrice() * seatsBooked;
        
        // Maintain bidirectional relationships
        customer.addBooking(this);
        trip.addBooking(this);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    /**
     * Calculate discounted price for this booking
     * @return Discounted price (20% off) if eligible, otherwise original price
     */
    public double getDiscountedPrice() {
        // Check membership eligibility
        if (customer.getMembership() == null || 
            !customer.getMembership().getRewardTypes().contains(RewardType.DISCOUNT)) {
            return totalPrice;
        }
        
        // Check booking time eligibility (≥24 hours before departure)
        long hoursBefore = Duration.between(bookingTime, trip.getDepartureTime()).toHours();
        if (hoursBefore < 24) {
            return totalPrice;
        }
        
        // Apply 20% discount and round to 1 decimal
        double discounted = totalPrice * 0.8;
        return BigDecimal.valueOf(discounted)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:14:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
