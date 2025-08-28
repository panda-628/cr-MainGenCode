import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a User in the system, which can be either a driver or a customer.
 */
abstract class User {
    private String userId;
    private String email;
    private String phoneNumber;

public User() {
    }
    public User(String userId, String email, String phoneNumber) {
        this.userId = userId;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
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
}

/**
 * Represents a Driver in the system.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String userId, String email, String phoneNumber) {
        super(userId, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Adds a trip to the driver's list of trips.
     * @param trip The trip to add.
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this); // Set the back-reference
    }
}

/**
 * Represents a Customer in the system.
 */
class Customer extends User {
    private boolean hasMembership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String userId, String email, String phoneNumber, boolean hasMembership) {
        super(userId, email, phoneNumber);
        this.hasMembership = hasMembership;
        this.bookings = new ArrayList<>();
    }

    public boolean hasMembership() {
        return hasMembership;
    }

    public void setMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Validates if the customer can book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats the customer wants to book.
     * @return true if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int numberOfSeats) {
        // Check if trip exists and has available seats
        if (trip == null || trip.getAvailableSeats() < numberOfSeats) {
            return false;
        }

        // Check existing bookings for time overlap
        LocalDateTime currentTime = LocalDateTime.now();
        for (Booking booking : bookings) {
            if (booking.getTrip().getDepartureDate().isEqual(trip.getDepartureDate()) &&
                booking.getTrip().getDepartureTime().isBefore(trip.getDepartureTime()) &&
                booking.getTrip().getArrivalTime().isAfter(trip.getDepartureTime())) {
                return false;
            }
        }

        // Check if booking is made at least 2 hours before departure
        if (currentTime.plusHours(2).isAfter(trip.getDepartureTime())) {
            return false;
        }

        // If eligible, update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - numberOfSeats);
        return true;
    }

    /**
     * Books seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating success or failure.
     */
    public String bookSeats(Trip trip, int numberOfSeats) {
        if (validateBookingEligibility(trip, numberOfSeats)) {
            Booking booking = new Booking(trip, numberOfSeats);
            bookings.add(booking);
            return "Booking successful.";
        }
        return "Booking failed. Check eligibility.";
    }

    /**
     * Calculates the total reward points earned by the customer in the current month.
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints() {
        if (!hasMembership) return 0;

        int totalPoints = 0;
        LocalDateTime now = LocalDateTime.now();
        
        for (Booking booking : bookings) {
            if (booking.getBookingDate().getMonth() == now.getMonth() &&
                booking.getBookingDate().getYear() == now.getYear()) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }
}

/**
 * Represents a Trip in the system.
 */
class Trip {
    private Driver driver;
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops;

    public Trip(Driver driver, String departureStation, String arrivalStation, int totalSeats,
                LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats; // Initially all seats are available
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Calculates the final price for a booking after applying discount.
     * @param isMember Whether the customer has a membership.
     * @param bookingTime The time of booking.
     * @return Final price after discount if applicable, otherwise original price.
     */
    public double calculateDiscountedTripPrice(boolean isMember, LocalDateTime bookingTime) {
        if (isMember && bookingTime.plusDays(1).isBefore(departureTime)) {
            return Math.round(price * 0.8 * 10) / 10.0; // 20% discount
        }
        return price;
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param otherTrip The other trip to check against.
     * @return true if there is a shared stop, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip otherTrip) {
        for (Stop stop : this.stops) {
            for (Stop otherStop : otherTrip.getStops()) {
                if (stop.getStation().equals(otherStop.getStation())) {
                    return true; // Shared stop found
                }
            }
        }
        return false;
    }
}

/**
 * Represents a Stop in the trip.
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
 * Represents a Booking in the system.
 */
class Booking {
    private Trip trip;
    private LocalDateTime bookingDate;
    private int numberOfSeats;

public Booking() {
        this.bookingDate = LocalDateTime.now();
    }
    public Booking(Trip trip, int numberOfSeats) {
        this.trip = trip;
        this.bookingDate = LocalDateTime.now();
        this.numberOfSeats = numberOfSeats;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:43:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample2\src\FJC.java:118: 错误: 找不到符号
            if (booking.getTrip().getDepartureDate().isEqual(trip.getDepartureDate()) &&
                                 ^
  符号:   方法 getDepartureDate()
  位置: 类 Trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample2\src\FJC.java:118: 错误: 找不到符号
            if (booking.getTrip().getDepartureDate().isEqual(trip.getDepartureDate()) &&
                                                                 ^
  符号:   方法 getDepartureDate()
  位置: 类型为Trip的变量 trip
2 个错误
=== END COMPILE LOG ===*/
