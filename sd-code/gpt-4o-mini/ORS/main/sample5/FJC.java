import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phoneNumber;
    private boolean isDriver;
    private Membership membership;
    private List<Booking> bookings;

public User() {
        this.bookings = new ArrayList<>();
    }
    public User(String id, String email, String phoneNumber, boolean isDriver) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isDriver = isDriver;
        this.bookings = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { isDriver = driver; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }

    /**
     * Validate if the user can book seats on a trip.
     * @param trip The trip to check booking eligibility against.
     * @param seats The number of seats to book.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int seats) {
        if (!trip.hasAvailableSeats(seats)) return false;

        Date currentDate = new Date();
        long currentTimeMillis = currentDate.getTime();
        long departureTimeMillis = trip.getDepartureTime().getTime();
        long twoHoursInMillis = 2 * 60 * 60 * 1000;

        if ((departureTimeMillis - currentTimeMillis) <= twoHoursInMillis) return false;

        for (Booking booking : bookings) {
            if (booking.getBookingDate().getDate() == currentDate.getDate() &&
                booking.getTrip().overlapsWith(trip)) {
                return false;
            }
        }
        return true;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureTime;
    private Date arrivalTime;
    private double price;
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int numberOfSeats, 
                Date departureTime, Date arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }

    // Getters and setters
public Trip() {
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }

    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }

    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }

    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }

    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }

    /**
     * Check if the trip has enough available seats.
     * @param seats The number of seats to check.
     * @return True if there are enough available seats, false otherwise.
     */
    public boolean hasAvailableSeats(int seats) {
        return numberOfSeats - bookings.size() >= seats;
    }

    /**
     * Calculate the final price for a booking after applying discounts.
     * @param user The user making the booking.
     * @return The final price after discount if applicable, otherwise the original price.
     */
    public double calculateDiscountedTripPrice(User user, int seats) {
        if (user.getMembership() != null && 
            user.getMembership().getType().equals("points") && 
            (departureTime.getTime() - new Date().getTime()) >= 24 * 60 * 60 * 1000) {
            return Math.round((price * 0.8) * 10.0) / 10.0; // 20% discount
        }
        return price;
    }

    /**
     * Check if this trip overlaps with another trip.
     * @param otherTrip The other trip to check against.
     * @return True if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip otherTrip) {
        return this.departureTime.before(otherTrip.arrivalTime) &&
               otherTrip.departureTime.before(this.arrivalTime;
    }

    /**
     * Validate if a trip can be posted without conflicts.
     * @return True if no time conflicts, false otherwise.
     */
    public boolean validateTripPostingFeasibility(List<Trip> existingTrips) {
        for (Trip existingTrip : existingTrips) {
            if (this.overlapsWith(existingTrip)) {
                return false;
            }
        }
        return true;
    }
}

class Booking {
    private Trip trip;
    private User customer;
    private int seats;
    private Date bookingDate;

public Booking() {
        this.bookingDate = new Date();
    }
    public Booking(Trip trip, User customer, int seats) {
        this.trip = trip;
        this.customer = customer;
        this.seats = seats;
        this.bookingDate = new Date();
    }

    // Getters and setters
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public Date getBookingDate() { return bookingDate; }
}

class Membership {
    private String type; // "cashback", "discount", "points"
    private int pointsReward;

public Membership() {
    }
    public Membership(String type, int pointsReward) {
        this.type = type;
        this.pointsReward = pointsReward;
    }

    // Getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getPointsReward() { return pointsReward; }
    public void setPointsReward(int pointsReward) { this.pointsReward = pointsReward; }
}

class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    // Getters and setters
    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }

    /**
     * Check if this stop overlaps with another stop.
     * @param otherStop The other stop to check against.
     * @return True if there is an overlap, false otherwise.
     */
    public boolean checkOverlap(Stop otherStop) {
        return this.station.equals(otherStop.station);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:43:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample5\src\FJC.java:140: 错误: 需要')'或','
               otherTrip.departureTime.before(this.arrivalTime;
                                                              ^
1 个错误
=== END COMPILE LOG ===*/
