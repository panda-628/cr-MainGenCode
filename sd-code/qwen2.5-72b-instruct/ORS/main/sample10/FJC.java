import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Base class for all users in the system.
 */
class User {
    private String id;
    private String email;
    private String phone;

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
}

/**
 * Represents a driver in the system.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    /**
     * Check if two indirect trips by the same driver share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return True if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        Set<String> stops1 = new HashSet<>(trip1.getStops());
        Set<String> stops2 = new HashSet<>(trip2.getStops());
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
    }

    /**
     * Validate if a new trip can be posted without time conflicts.
     * @param newTrip The new trip to validate.
     * @return True if no time conflict exists, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) &&
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a customer in the system.
 */
class Customer extends User {
    private Membership membership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone, Membership membership) {
        super(id, email, phone);
        this.membership = membership;
        this.bookings = new ArrayList<>();
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Validate if a customer can book seats on a trip.
     * @param trip The trip to book.
     * @param bookingSeats The number of seats to book.
     * @param bookingTime The current booking time.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int bookingSeats, LocalDateTime bookingTime) {
        if (trip == null || trip.getAvailableSeats() < bookingSeats) {
            return false;
        }

        LocalDateTime departureTime = trip.getDepartureTime();
        if (bookingTime.plusHours(2).isAfter(departureTime)) {
            return false;
        }

        for (Booking booking : bookings) {
            if (booking.getTrip().getDepartureTime().toLocalDate().equals(departureTime.toLocalDate()) &&
                booking.getTrip().getDepartureTime().isBefore(trip.getArrivalTime()) &&
                booking.getTrip().getArrivalTime().isAfter(trip.getDepartureTime())) {
                return false;
            }
        }

        trip.setAvailableSeats(trip.getAvailableSeats() - bookingSeats);
        return true;
    }

    /**
     * Compute total reward points earned by the customer in the current month.
     * @param currentMonth The current month (e.g., "yyyy-MM").
     * @return Total reward points for eligible bookings.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        int totalPoints = 0;

        for (Booking booking : bookings) {
            if (booking.getBookingDate().format(formatter).equals(currentMonth) &&
                membership != null && membership.isPointsReward()) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }

        return totalPoints;
    }
}

/**
 * Represents a trip in the system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<String> stops;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;

    public Trip(String departureStation, String arrivalStation, List<String> stops, int availableSeats,
                LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops;
        this.availableSeats = availableSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

public Trip() {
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

    public List<String> getStops() {
        return stops;
    }

    public void setStops(List<String> stops) {
        this.stops = stops;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private Trip trip;
    private int seatsBooked;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Trip trip, int seatsBooked, LocalDateTime bookingTime) {
        this.trip = trip;
        this.seatsBooked = seatsBooked;
        this.bookingTime = bookingTime;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    /**
     * Calculate the final price after applying discounts.
     * @param customer The customer making the booking.
     * @return The final price after discount or original price.
     */
    public double calculateDiscountedTripPrice(Customer customer) {
        if (customer.getMembership() != null &&
            customer.getMembership().isDiscountReward() &&
            bookingTime.plusHours(24).isBefore(trip.getDepartureTime())) {
            return Math.round(trip.getPrice() * 0.8 * 10.0) / 10.0;
        }
        return trip.getPrice();
    }
}

/**
 * Represents a membership package with rewards.
 */
class Membership {
    private boolean discountReward;
    private boolean pointsReward;

public Membership() {
    }
    public Membership(boolean discountReward, boolean pointsReward) {
        this.discountReward = discountReward;
        this.pointsReward = pointsReward;
    }

    public boolean isDiscountReward() {
        return discountReward;
    }

    public void setDiscountReward(boolean discountReward) {
        this.discountReward = discountReward;
    }

    public boolean isPointsReward() {
        return pointsReward;
    }

    public void setPointsReward(boolean pointsReward) {
        this.pointsReward = pointsReward;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:38:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\ORS_sample10\src\FJC.java:163: 错误: 找不到符号
            if (booking.getBookingDate().format(formatter).equals(currentMonth) &&
                       ^
  符号:   方法 getBookingDate()
  位置: 类型为Booking的变量 booking
1 个错误
=== END COMPILE LOG ===*/
