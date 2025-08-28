import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class User {
    private String id;
    private String email;
    private String phoneNumber;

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
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

public Driver() {
    }
    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Posts a new trip if it is valid.
     * @param trip The trip to be posted.
     * @return A message indicating success or failure of trip posting.
     */
    public String postTrip(Trip trip) {
        if (validateTripPostingFeasibility(trip)) {
            trips.add(trip);
            return "Trip posted successfully.";
        }
        return "Trip posting failed due to time conflicts or invalid driver.";
    }

    /**
     * Validates if the new trip can be posted without time conflicts.
     * @param newTrip The trip to validate.
     * @return true if the trip can be posted, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.conflictsWith(newTrip)) {
                return false;
            }
        }
        return true;
    }
}

class Customer extends User {
    private boolean hasMembership;
    private int rewardPoints;

public Customer() {
    }
    public boolean isHasMembership() {
        return hasMembership;
    }

    public void setHasMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    /**
     * Validates if the customer can book seats on a trip.
     * @param trip The trip to book.
     * @param seatsToBook The number of seats to book.
     * @param bookingTime The time of booking.
     * @return true if booking is possible, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int seatsToBook, LocalDateTime bookingTime) {
        if (trip.getAvailableSeats() < seatsToBook || !trip.isBookingWithinTimeLimit(bookingTime)) {
            return false;
        }
        return true;
    }

    /**
     * Computes the total reward points for the customer for the current month.
     * @param bookings The list of bookings made by the customer.
     * @return The total reward points earned in the month.
     */
    public int computeMonthlyRewardPoints(List<Trip> bookings) {
        int totalPoints = 0;
        LocalDateTime now = LocalDateTime.now();
        for (Trip trip : bookings) {
            if (trip.isBookingInCurrentMonth(now)) {
                totalPoints += trip.getSeatsBooked() * 5; // 5 points per seat
            }
        }
        return totalPoints;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();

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

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Checks if the trip conflicts with another trip.
     * @param other The other trip to check against.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean conflictsWith(Trip other) {
        return !this.departureDateTime.isAfter(other.arrivalDateTime) && 
               !this.arrivalDateTime.isBefore(other.departureDateTime);
    }

    /**
     * Checks if the customer can book seats within the allowed time.
     * @param bookingTime The time the booking is made.
     * @return true if booking is allowed, false otherwise.
     */
    public boolean isBookingWithinTimeLimit(LocalDateTime bookingTime) {
        return bookingTime.isBefore(departureDateTime.minusHours(2));
    }

    /**
     * Returns the available seats on the trip.
     * @return The number of available seats.
     */
    public int getAvailableSeats() {
        return numberOfSeats; // Assuming seats are reduced with bookings
    }

    /**
     * Calculates the final price after applying any rewards discounts.
     * @param customer The customer making the booking.
     * @param seatsToBook The number of seats being booked.
     * @param bookingTime The time of the booking.
     * @return The final price for the booking.
     */
    public double calculateDiscountedTripPrice(Customer customer, int seatsToBook, LocalDateTime bookingTime) {
        if (customer.isHasMembership() && bookingTime.isBefore(departureDateTime.minusHours(24))) {
            return Math.round(price * 0.8 * seatsToBook * 10.0) / 10.0; // 20% discount
        }
        return price * seatsToBook; // Regular price
    }
}

class Stop {
    private String stopStation;

public Stop() {
    }
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:42:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample1\src\FJC.java:118: 错误: 找不到符号
            if (trip.isBookingInCurrentMonth(now)) {
                    ^
  符号:   方法 isBookingInCurrentMonth(LocalDateTime)
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample1\src\FJC.java:119: 错误: 找不到符号
                totalPoints += trip.getSeatsBooked() * 5; // 5 points per seat
                                   ^
  符号:   方法 getSeatsBooked()
  位置: 类型为Trip的变量 trip
2 个错误
=== END COMPILE LOG ===*/
