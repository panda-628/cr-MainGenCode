import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a user with unique ID, email, and phone number.
 */
 class User {
    private String id;
    private String email;
    private String phoneNumber;
    private Membership membership;
    private List<Trip> trips;

public User() {
        this.trips = new ArrayList<>();
    }
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.trips = new ArrayList<>();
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

    /**
     * Validates if a customer can book seats on a trip.
     * @param trip The trip to book.
     * @param bookingSeats The number of seats to book.
     * @return True if the booking is eligible, otherwise false.
     */
    public boolean validateBookingEligibility(Trip trip, int bookingSeats) {
        if (trip.getAvailableSeats() >= bookingSeats) {
            for (Trip existingTrip : trips) {
                if (existingTrip.getDepartureDate().equals(trip.getDepartureDate()) &&
                    existingTrip.getDepartureTime().isBefore(trip.getDepartureTime().plusHours(2))) {
                    return false;
                }
            }
            trip.updateSeats(trip.getAvailableSeats() - bookingSeats);
            trips.add(trip);
            return true;
        }
        return false;
    }

    /**
     * Calculates the discounted trip price if the user is a member.
     * @param trip The trip to calculate the price for.
     * @return The discounted price if eligible, otherwise the original price.
     */
    public double calculateDiscountedTripPrice(Trip trip) {
        if (membership != null && membership.isEligibleForDiscount(trip)) {
            double originalPrice = trip.getPrice();
            return Math.round((originalPrice - (originalPrice * 0.2)) * 10.0) / 10.0;
        }
        return trip.getPrice();
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param trip1 The first indirect trip.
     * @param trip2 The second indirect trip.
     * @return True if any stop station is shared, otherwise false.
     */
    public boolean checkStopOverlapForIndirectTrips(IndirectTrip trip1, IndirectTrip trip2) {
        Set<Stop> stops1 = trip1.getStops();
        Set<Stop> stops2 = trip2.getStops();
        return !Collections.disjoint(stops1, stops2);
    }

    /**
     * Computes the total reward points earned by a customer in the given current month.
     * @param year The year.
     * @param month The month.
     * @return The total reward points.
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        return trips.stream()
                .filter(trip -> trip.getDepartureDate().getYear() == year && trip.getDepartureDate().getMonthValue() == month)
                .mapToInt(trip -> trip.getSeats() * 5)
                .sum();
    }
}

/**
 * Represents a driver with unique ID, email, and phone number.
 */
 class Driver {
    private String id;
    private String email;
    private String phoneNumber;
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.trips = new ArrayList<>();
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

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Validates if a new trip posting is feasible.
     * @param trip The new trip to post.
     * @return True if the posting is feasible, otherwise false.
     */
    public boolean validateTripPostingFeasibility(Trip trip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.getDepartureDate().equals(trip.getDepartureDate()) &&
                existingTrip.getDepartureTime().isBefore(trip.getArrivalTime()) &&
                existingTrip.getArrivalTime().isAfter(trip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a trip with departure, arrival, seats, and price.
 */
 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private double price;
    private LocalDateTime departureDate;
    private LocalDateTime arrivalTime;
    private int availableSeats;

public Trip() {
    }
    public Trip(String departureStation, String arrivalStation, int seats, double price, LocalDateTime departureDate, LocalDateTime arrivalTime) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.price = price;
        this.departureDate = departureDate;
        this.arrivalTime = arrivalTime;
        this.availableSeats = seats;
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

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDateTime departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    /**
     * Updates the number of available seats.
     * @param seats The number of seats to update.
     */
    public void updateSeats(int seats) {
        this.availableSeats = seats;
    }
}

/**
 * Represents an indirect trip with multiple stops.
 */
 class IndirectTrip extends Trip {
    private Set<Stop> stops;

public IndirectTrip() {
        this.stops = new HashSet<>();
    }
    public IndirectTrip(String departureStation, String arrivalStation, int seats, double price, LocalDateTime departureDate, LocalDateTime arrivalTime) {
        super(departureStation, arrivalStation, seats, price, departureDate, arrivalTime);
        this.stops = new HashSet<>();
    }

    // Getters and Setters
    public Set<Stop> getStops() {
        return stops;
    }

    public void setStops(Set<Stop> stops) {
        this.stops = stops;
    }

    public void updateStops(Set<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Adds a stop to the trip.
     * @param stop The stop to add.
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }
}

/**
 * Represents a stop with a station.
 */
 class Stop {
    private String station;
    private Set<IndirectTrip> trips;

public Stop() {
        this.trips = new HashSet<>();
    }
    public Stop(String station) {
        this.station = station;
        this.trips = new HashSet<>();
    }

    // Getters and Setters
    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public Set<IndirectTrip> getTrips() {
        return trips;
    }

    public void setTrips(Set<IndirectTrip> trips) {
        this.trips = trips;
    }

    /**
     * Adds a trip to the stop.
     * @param trip The trip to add.
     */
    public void addTrip(IndirectTrip trip) {
        trips.add(trip);
    }
}

/**
 * Represents a membership with reward type.
 */
 class Membership {
    private String type;

public Membership() {
    }
    public Membership(String type) {
        this.type = type;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    /**
     * Checks if the membership is eligible for discount.
     * @param trip The trip to check.
     * @return True if the membership is eligible for discount, otherwise false.
     */
    public boolean isEligibleForDiscount(Trip trip) {
        return type.equals("MEMBER") && trip.getDepartureTime().isBefore(LocalDateTime.now().plusHours(24));
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample7\src\FJC.java:76: 错误: 找不到符号
                    existingTrip.getDepartureTime().isBefore(trip.getDepartureTime().plusHours(2))) {
                                ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 existingTrip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample7\src\FJC.java:76: 错误: 找不到符号
                    existingTrip.getDepartureTime().isBefore(trip.getDepartureTime().plusHours(2))) {
                                                                 ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample7\src\FJC.java:376: 错误: 找不到符号
        return type.equals("MEMBER") && trip.getDepartureTime().isBefore(LocalDateTime.now().plusHours(24));
                                            ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample7\src\FJC.java:183: 错误: 找不到符号
                existingTrip.getDepartureTime().isBefore(trip.getArrivalTime()) &&
                            ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 existingTrip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample7\src\FJC.java:184: 错误: 找不到符号
                existingTrip.getArrivalTime().isAfter(trip.getDepartureTime())) {
                                                          ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
5 个错误
=== END COMPILE LOG ===*/
