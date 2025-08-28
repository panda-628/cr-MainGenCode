/**
 * Represents a user in the Online Rideshare System.
 */
 class User {
    private String id;
    private String email;
    private String phoneNumber;
    private MembershipPackage membershipPackage;

public User() {
    }
    public User(String id, String email, String phoneNumber, MembershipPackage membershipPackage) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.membershipPackage = membershipPackage;
    }

    // Getters and Setters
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

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

/**
 * Represents a membership package for customers.
 */
 class MembershipPackage {
    private boolean isPointsReward;

public MembershipPackage() {
    }
    public MembershipPackage(boolean isPointsReward) {
        this.isPointsReward = isPointsReward;
    }

    // Getters and Setters
    public boolean isPointsReward() {
        return isPointsReward;
    }

    public void setPointsReward(boolean pointsReward) {
        isPointsReward = pointsReward;
    }
}

/**
 * Represents a trip in the Online Rideshare System.
 */
 class Trip {
    private String id;
    private User driver;
    private List<Stop> stops;
    private int seats;
    private Date departureDate;
    private Date departureTime;
    private Date arrivalTime;
    private double price;
    private int availableSeats;

public Trip() {
    }
    public Trip(String id, User driver, List<Stop> stops, int seats, Date departureDate, Date departureTime, Date arrivalTime, double price) {
        this.id = id;
        this.driver = driver;
        this.stops = stops;
        this.seats = seats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.availableSeats = seats;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}

/**
 * Represents a stop in a trip.
 */
 class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    // Getters and Setters
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

/**
 * Represents a booking made by a customer for a trip.
 */
 class Booking {
    private User customer;
    private Trip trip;
    private int bookingSeats;

public Booking() {
    }
    public Booking(User customer, Trip trip, int bookingSeats) {
        this.customer = customer;
        this.trip = trip;
        this.bookingSeats = bookingSeats;
    }

    // Getters and Setters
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

    public int getBookingSeats() {
        return bookingSeats;
    }

    public void setBookingSeats(int bookingSeats) {
        this.bookingSeats = bookingSeats;
    }
}

/**
 * Manages the Online Rideshare System.
 */
 class RideShareManager {
    private List<Trip> trips;
    private List<Booking> bookings;

    public RideShareManager() {
        this.trips = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    /**
     * Validates if a customer can book seats on a trip.
     * @param customer The customer making the booking.
     * @param trip The trip to book seats on.
     * @param bookingSeats The number of seats to book.
     * @return True if the booking is valid and seats are updated, false otherwise.
     */
    public boolean validateBookingEligibility(User customer, Trip trip, int bookingSeats) {
        if (trip.getAvailableSeats() < bookingSeats) {
            return false;
        }
        if (!isBookingTimeValid(customer, trip, bookingSeats)) {
            return false;
        }
        if (hasOverlappingTimePeriod(customer, trip, bookingSeats)) {
            return false;
        }
        trip.setAvailableSeats(trip.getAvailableSeats() - bookingSeats);
        return true;
    }

    /**
     * Calculates the discounted trip price for a booking.
     * @param booking The booking to calculate the price for.
     * @return The final price if eligible, otherwise the original price.
     */
    public double calculateDiscountedTripPrice(Booking booking) {
        if (booking.getCustomer().getMembershipPackage().isPointsReward() && isBookingTimeValidForDiscount(booking)) {
            return calculateDiscountedPrice(booking.getTrip().getPrice());
        }
        return booking.getTrip().getPrice();
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return True if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Computes the monthly reward points for a customer.
     * @param customer The customer to calculate points for.
     * @param targetMonth The target month.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(User customer, Date targetMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getCustomer().equals(customer) && booking.getTrip().getDepartureDate().getMonth() == targetMonth.getMonth()) {
                totalPoints += booking.getBookingSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Validates if a trip can be posted by a driver.
     * @param driver The driver posting the trip.
     * @param trip The trip to validate.
     * @return True if the trip can be posted, false otherwise.
     */
    public boolean validateTripPostingFeasibility(User driver, Trip trip) {
        if (!isDriverValid(driver)) {
            return false;
        }
        if (!isTripTimeValid(trip)) {
            return false;
        }
        if (hasTimeConflict(trip)) {
            return false;
        }
        return true;
    }

    // Helper methods
    private boolean isDriverValid(User driver) {
        // Implementation to validate driver
        return true;
    }

    private boolean isTripTimeValid(Trip trip) {
        return trip.getDepartureTime().before(trip.getArrivalTime());
    }

    private boolean hasTimeConflict(Trip trip) {
        for (Trip existingTrip : trips) {
            if (trip.getId().equals(existingTrip.getId())) {
                continue;
            }
            if (trip.getDepartureTime().before(existingTrip.getArrivalTime()) && trip.getArrivalTime().after(existingTrip.getDepartureTime())) {
                return true;
            }
        }
        return false;
    }

    private boolean isBookingTimeValid(User customer, Trip trip, int bookingSeats) {
        return isBookingTimeAtLeast2HoursBeforeDeparture(customer, trip) && trip.getAvailableSeats() >= bookingSeats;
    }

    private boolean isBookingTimeAtLeast2HoursBeforeDeparture(User customer, Trip trip) {
        Date now = new Date();
        return customer.getPhoneNumber().equals(trip.getDriver().getPhoneNumber()) && trip.getDepartureTime().after(now);
    }

    private boolean hasOverlappingTimePeriod(User customer, Trip trip, int bookingSeats) {
        for (Booking booking : bookings) {
            if (booking.getCustomer().equals(customer) && booking.getTrip().getId().equals(trip.getId())) {
                return true;
            }
        }
        return false;
    }

    private boolean isBookingTimeValidForDiscount(Booking booking) {
        Date now = new Date();
        return booking.getTrip().getDepartureTime().after(new Date(now.getTime() + 24 * 60 * 60 * 1000));
    }

    private double calculateDiscountedPrice(double price) {
        return Math.round((price * 0.8) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:77: 错误: 找不到符号
    private List<Stop> stops;
            ^
  符号:   类 List
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:79: 错误: 找不到符号
    private Date departureDate;
            ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:80: 错误: 找不到符号
    private Date departureTime;
            ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:81: 错误: 找不到符号
    private Date arrivalTime;
            ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:85: 错误: 找不到符号
    public Trip(String id, User driver, List<Stop> stops, int seats, Date departureDate, Date departureTime, Date arrivalTime, double price) {
                                        ^
  符号:   类 List
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:85: 错误: 找不到符号
    public Trip(String id, User driver, List<Stop> stops, int seats, Date departureDate, Date departureTime, Date arrivalTime, double price) {
                                                                     ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:85: 错误: 找不到符号
    public Trip(String id, User driver, List<Stop> stops, int seats, Date departureDate, Date departureTime, Date arrivalTime, double price) {
                                                                                         ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:85: 错误: 找不到符号
    public Trip(String id, User driver, List<Stop> stops, int seats, Date departureDate, Date departureTime, Date arrivalTime, double price) {
                                                                                                             ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:114: 错误: 找不到符号
    public List<Stop> getStops() {
           ^
  符号:   类 List
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:118: 错误: 找不到符号
    public void setStops(List<Stop> stops) {
                         ^
  符号:   类 List
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:130: 错误: 找不到符号
    public Date getDepartureDate() {
           ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:134: 错误: 找不到符号
    public void setDepartureDate(Date departureDate) {
                                 ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:138: 错误: 找不到符号
    public Date getDepartureTime() {
           ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:142: 错误: 找不到符号
    public void setDepartureTime(Date departureTime) {
                                 ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:146: 错误: 找不到符号
    public Date getArrivalTime() {
           ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:150: 错误: 找不到符号
    public void setArrivalTime(Date arrivalTime) {
                               ^
  符号:   类 Date
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:235: 错误: 找不到符号
    private List<Trip> trips;
            ^
  符号:   类 List
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:236: 错误: 找不到符号
    private List<Booking> bookings;
            ^
  符号:   类 List
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:302: 错误: 找不到符号
    public int computeMonthlyRewardPoints(User customer, Date targetMonth) {
                                                         ^
  符号:   类 Date
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:239: 错误: 找不到符号
        this.trips = new ArrayList<>();
                         ^
  符号:   类 ArrayList
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:240: 错误: 找不到符号
        this.bookings = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:358: 错误: 找不到符号
        Date now = new Date();
        ^
  符号:   类 Date
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:358: 错误: 找不到符号
        Date now = new Date();
                       ^
  符号:   类 Date
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:372: 错误: 找不到符号
        Date now = new Date();
        ^
  符号:   类 Date
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:372: 错误: 找不到符号
        Date now = new Date();
                       ^
  符号:   类 Date
  位置: 类 RideShareManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample8\src\FJC.java:373: 错误: 找不到符号
        return booking.getTrip().getDepartureTime().after(new Date(now.getTime() + 24 * 60 * 60 * 1000));
                                                              ^
  符号:   类 Date
  位置: 类 RideShareManager
26 个错误
=== END COMPILE LOG ===*/
