import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the Online Rideshare System.
 */
 class User {
    private String id;
    private String email;
    private String phoneNumber;
    private Membership membership;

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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

/**
 * Represents a membership package in the Online Rideshare System.
 */
 class Membership {
    private String type;
    private boolean hasPointsReward;

    // Getters and Setters
public Membership() {
    }
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isHasPointsReward() {
        return hasPointsReward;
    }

    public void setHasPointsReward(boolean hasPointsReward) {
        this.hasPointsReward = hasPointsReward;
    }
}

/**
 * Represents a station in the Online Rideshare System.
 */
 class Station {
    private String name;

    // Getters and Setters
public Station() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a stop in an indirect trip.
 */
 class Stop {
    private Station station;

    // Getters and Setters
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
 * Represents a trip in the Online Rideshare System.
 */
 class Trip {
    private User driver;
    private List<Station> stops;
    private int numberOfSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private BigDecimal price;
    private int availableSeats;

    // Getters and Setters
public Trip() {
    }
    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
        driver.getTrips().add(this);
    }

    public List<Station> getStops() {
        return stops;
    }

    public void setStops(List<Station> stops) {
        this.stops = stops;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
        booking.setTrip(this);
    }

    public void removeBooking(Booking booking) {
        this.bookings.remove(booking);
        booking.setTrip(null);
    }
}

/**
 * Represents a booking in the Online Rideshare System.
 */
 class Booking {
    private User customer;
    private Trip trip;
    private int numberOfSeats;
    private LocalDateTime bookingTime;

    // Getters and Setters
public Booking() {
    }
    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
        customer.getBookings().add(this);
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
        trip.getBookings().add(this);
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
}

/**
 * Online Rideshare System (ORS) that manages road trips organized on a sharing basis.
 */
 class OnlineRideshareSystem {
    private List<User> users;
    private List<Trip> trips;

    // Constructor
    public OnlineRideshareSystem() {
        users = new ArrayList<>();
        trips = new ArrayList<>();
    }

    // Getters and Setters
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Validate booking eligibility for a customer.
     * @param customer The customer attempting to book.
     * @param trip The trip to book on.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(User customer, Trip trip, int numberOfSeats) {
        if (trip == null || trip.getAvailableSeats() < numberOfSeats) {
            return false;
        }

        for (Booking booking : trip.getBookings()) {
            if (booking.getCustomer().getId().equals(customer.getId()) &&
                    booking.getBookingTime().toLocalDate().equals(trip.getDepartureTime().toLocalDate())) {
                return false;
            }
        }

        if (LocalDateTime.now().plusHours(2).isAfter(trip.getDepartureTime())) {
            return false;
        }

        trip.setAvailableSeats(trip.getAvailableSeats() - numberOfSeats);
        return true;
    }

    /**
     * Calculate the discounted trip price for a booking.
     * @param booking The booking to calculate the price for.
     * @return The discounted price if eligible, otherwise the original price.
     */
    public BigDecimal calculateDiscountedTripPrice(Booking booking) {
        if (booking.getCustomer().getMembership().isHasPointsReward() &&
                booking.getBookingTime().isBefore(booking.getTrip().getDepartureTime().minusHours(24))) {
            BigDecimal discount = booking.getTrip().getPrice().multiply(new BigDecimal("0.20"));
            return booking.getTrip().getPrice().subtract(discount).setScale(1, BigDecimal.ROUND_HALF_UP);
        }
        return booking.getTrip().getPrice();
    }

    /**
     * Check for stop overlap between two indirect trips.
     * @param trip1 The first indirect trip.
     * @param trip2 The second indirect trip.
     * @return true if there is overlap, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        if (trip1.getStops().size() < 1 || trip2.getStops().size() < 1) {
            return false;
        }

        for (Station stop1 : trip1.getStops()) {
            for (Station stop2 : trip2.getStops()) {
                if (stop1.getName().equals(stop2.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Compute monthly reward points for a customer.
     * @param customer The customer to compute points for.
     * @param targetMonth The target month to calculate points for.
     * @return The total reward points earned in the target month.
     */
    public int computeMonthlyRewardPoints(User customer, LocalDateTime targetMonth) {
        int totalPoints = 0;
        for (Booking booking : customer.getBookings()) {
            if (booking.getBookingTime().getYear() == targetMonth.getYear() &&
                    booking.getBookingTime().getMonthValue() == targetMonth.getMonthValue()) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Validate the feasibility of posting a new trip by a driver.
     * @param driver The driver posting the trip.
     * @param trip The new trip to post.
     * @return true if posting is feasible, false otherwise.
     */
    public boolean validateTripPostingFeasibility(User driver, Trip trip) {
        if (driver == null || trip.getDepartureTime().isAfter(trip.getArrivalTime())) {
            return false;
        }

        for (Trip existingTrip : trips) {
            if (existingTrip.getDriver().getId().equals(driver.getId()) &&
                    trip.getDepartureTime().isAfter(existingTrip.getDepartureTime().minusHours(1)) &&
                    trip.getDepartureTime().isBefore(existingTrip.getArrivalTime().plusHours(1))) {
                return false;
            }
        }

        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample9\src\FJC.java:125: 错误: 找不到符号
        driver.getTrips().add(this);
              ^
  符号:   方法 getTrips()
  位置: 类型为User的变量 driver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample9\src\FJC.java:213: 错误: 找不到符号
        customer.getBookings().add(this);
                ^
  符号:   方法 getBookings()
  位置: 类型为User的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample9\src\FJC.java:342: 错误: 找不到符号
        for (Booking booking : customer.getBookings()) {
                                       ^
  符号:   方法 getBookings()
  位置: 类型为User的变量 customer
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample9\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
3 个错误
=== END COMPILE LOG ===*/
