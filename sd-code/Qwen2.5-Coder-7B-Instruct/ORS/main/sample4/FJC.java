import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

 class User {
    private String id;
    private String email;
    private String phoneNumber;
    private Membership membership;

    // Getters and Setters
public User() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Check if a user can book seats on a trip.
     * @param trip The trip to book on.
     * @param seatsToBook The number of seats to book.
     * @return True if the user can book seats, false otherwise.
     */
    public boolean canBookSeats(Trip trip, int seatsToBook) {
        if (trip == null || trip.getAvailableSeats() < seatsToBook) {
            return false;
        }
        List<Booking> existingBookings = trip.getBookings().stream()
                .filter(b -> b.getUser().getId().equals(this.getId()))
                .filter(b -> !b.getBookingTime().isAfter(trip.getDepartureTime()))
                .filter(b -> !b.getBookingTime().isBefore(trip.getDepartureTime().minusHours(2)))
                .collect(Collectors.toList());
        if (!existingBookings.isEmpty()) {
            return false;
        }
        return true;
    }

    /**
     * Calculate the discounted trip price if the user is a member and the booking is made at least 24 hours before departure.
     * @param trip The trip to book on.
     * @param seatsToBook The number of seats to book.
     * @return The discounted price if applicable, otherwise the original price.
     */
    public double calculateDiscountedTripPrice(Trip trip, int seatsToBook) {
        if (membership != null && membership.isEligibleForDiscount() && trip.getDepartureTime().minusHours(24).isAfter(LocalDateTime.now())) {
            return Math.round((trip.getPrice() * 0.8) * 10.0) / 10.0;
        }
        return trip.getPrice();
    }

    /**
     * Calculate the total reward points earned by the user in the given month.
     * @param year The year of the month.
     * @param month The month.
     * @return The total reward points.
     */
    public int getMonthlyRewardPoints(int year, int month) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime startOfMonth = LocalDateTime.of(year, month, 1, 0, 0);
        LocalDateTime endOfMonth = startOfMonth.plusMonths(1).minusSeconds(1);
        List<Booking> bookings = getBookings().stream()
                .filter(b -> b.getBookingDate().isAfter(startOfMonth) && b.getBookingDate().isBefore(endOfMonth))
                .collect(Collectors.toList());
        for (Booking booking : bookings) {
            totalPoints += booking.getSeats() * 5;
        }
        return totalPoints;
    }

    private List<Booking> getBookings() {
        // Implement logic to fetch bookings for this user
        return new ArrayList<>();
    }
}

 class Driver {
    private String id;
    private String email;
    private String phoneNumber;

    // Getters and Setters
public Driver() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }

    /**
     * Check if a driver can post a new trip without time conflicts.
     * @param newTrip The new trip to be posted.
     * @return True if the driver can post the trip, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : getPostedTrips()) {
            if (existingTrip.hasOverlapWith(newTrip)) {
                return false;
            }
        }
        return true;
    }

    private List<Trip> getPostedTrips() {
        // Implement logic to fetch posted trips by this driver
        return new ArrayList<>();
    }
}

 class Trip {
    private String id;
    private User driver;
    private List<Stop> stops;
    private int seats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Booking> bookings;

    // Getters and Setters
public Trip() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Check if the trip has available seats.
     * @param seatsToBook The number of seats to book.
     * @return True if there are available seats, false otherwise.
     */
    public boolean isAvailable(int seatsToBook) {
        return getAvailableSeats() >= seatsToBook;
    }

    /**
     * Check if the trip overlaps with another trip.
     * @param otherTrip The other trip to check for overlap.
     * @return True if there is an overlap, false otherwise.
     */
    public boolean hasOverlapWith(Trip otherTrip) {
        return !this.getDepartureTime().isAfter(otherTrip.getArrivalTime()) && !this.getArrivalTime().isBefore(otherTrip.getDepartureTime());
    }

    /**
     * Check if the trip has any stop overlap with another stop.
     * @param otherStop The other stop to check for overlap.
     * @return True if there is an overlap, false otherwise.
     */
    public boolean hasStopOverlapWith(Stop otherStop) {
        return this.getStops().stream()
                .anyMatch(stop -> stop.hasOverlapWith(otherStop));
    }

    private int getAvailableSeats() {
        return getSeats() - getBookings().stream().mapToInt(Booking::getSeats).sum();
    }
}

 class Stop {
    private String station;

    // Getters and Setters
public Stop() {
    }
    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }

    /**
     * Check if the stop overlaps with another stop.
     * @param otherStop The other stop to check for overlap.
     * @return True if there is an overlap, false otherwise.
     */
    public boolean hasOverlapWith(Stop otherStop) {
        return this.getStation().equals(otherStop.getStation());
    }
}

 class Membership {
    private String type;
    private boolean isPointsReward;

    // Getters and Setters
public Membership() {
    }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public boolean isPointsReward() { return isPointsReward; }
    public void setPointsReward(boolean pointsReward) { isPointsReward = pointsReward; }

    /**
     * Check if the membership is eligible for a discount.
     * @return True if the membership is eligible for a discount, false otherwise.
     */
    public boolean isEligibleForDiscount() {
        return "Premium".equals(type);
    }
}

 class Reward {
    private double discountRate;

    // Getters and Setters
public Reward() {
    }
    public double getDiscountRate() { return discountRate; }
    public void setDiscountRate(double discountRate) { this.discountRate = discountRate; }

    /**
     * Apply a 20% discount to the price.
     * @param price The original price.
     * @return The discounted price.
     */
    public double applyDiscount(double price) {
        return price * (1 - discountRate);
    }
}

 class Booking {
    private User user;
    private Trip trip;
    private LocalDateTime bookingTime;
    private LocalDateTime bookingDate;
    private int seats;

    // Getters and Setters
public Booking() {
    }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample4\src\FJC.java:29: 错误: getAvailableSeats() 在 Trip 中是 private 访问控制
        if (trip == null || trip.getAvailableSeats() < seatsToBook) {
                                ^
1 个错误
=== END COMPILE LOG ===*/
