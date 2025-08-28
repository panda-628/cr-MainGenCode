import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a user in the rideshare system, which can be a driver or a
 * customer.
 */
class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;
    private Membership membership;

    // Constructors, Getters and Setters
public User() {
    }
    public User(String id, String email, String phone, boolean isDriver) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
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

    public boolean isDriver() {
        return isDriver;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

/**
 * Represents a trip in the rideshare system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int seats;
    private Date departureDate;
    private String departureTime; // format: yyyy-MM-dd HH:MM
    private String arrivalTime; // format: yyyy-MM-dd HH:MM
    private double price;
    private List<Stop> stops = new ArrayList<>();

    // Constructors, Getters and Setters
    public Trip(String departureStation, String arrivalStation, int seats, Date departureDate, String departureTime,
            String arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.seats = seats;
        this.departureDate = departureDate;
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

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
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

    /**
     * Adds a stop to the trip.
     * 
     * @param stop the stop to add
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Validates if the trip can be posted based on existing trips.
     * 
     * @param existingTrips list of existing trips to check against
     * @return true if the trip can be posted without conflicts, false otherwise
     */
    public boolean validateTripPostingFeasibility(List<Trip> existingTrips) {
        for (Trip existingTrip : existingTrips) {
            if (this.departureDate.equals(existingTrip.departureDate) &&
                    this.departureTime.equals(existingTrip.departureTime) &&
                    this.arrivalTime.equals(existingTrip.arrivalTime) &&
                    this.departureStation.equals(existingTrip.departureStation) &&
                    this.arrivalStation.equals(existingTrip.arrivalStation)) {
                return false; // exact conflict
            }
        }
        return true; // no conflicts
    }
}

/**
 * Represents a stop in a trip.
 */
class Stop {
    private String stopStation;

    // Constructors, Getters and Setters
public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private User customer;
    private Trip trip;
    private int seatsBooked;
    private Date bookingDate;

    // Constructors, Getters and Setters
public Booking() {
    }
    public Booking(User customer, Trip trip, int seatsBooked, Date bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.seatsBooked = seatsBooked;
        this.bookingDate = bookingDate;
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

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Validates if booking is eligible based on trip and existing bookings.
     * 
     * @param existingBookings list of existing bookings for the customer
     * @return true if booking is allowed, false otherwise
     */
    public boolean validateBookingEligibility(List<Booking> existingBookings) {
        if (trip.getSeats() < seatsBooked)
            return false; // Not enough seats
        // Check for overlapping bookings
        for (Booking existingBooking : existingBookings) {
            if (existingBooking.getCustomer().equals(this.customer) &&
                    existingBooking.getTrip().getDepartureDate().equals(this.trip.getDepartureDate()) &&
                    // Further checks for time overlap can be added here
                    existingBooking.getTrip().getDepartureTime().equals(this.trip.getDepartureTime())) {
                return false; // Overlap found
            }
        }
        // Check if booking is at least 2 hours before departure
        // Placeholder for actual time comparison logic
        return true; // No issues found
    }

    /**
     * Calculates total reward points for the booking.
     * 
     * @param month the month to calculate points for
     * @return total points earned
     */
    public int calculateRewardPoints(String month) {
        if (customer.getMembership() != null && customer.getMembership().isPointsReward()) {
            // Assume that the booking date is within the specified month
            return seatsBooked * 5; // 5 points per seat
        }
        return 0;
    }
}

/**
 * Represents a membership that a user can have.
 */
class Membership {
    private boolean pointsReward;

    // Constructors, Getters and Setters
public Membership() {
    }
    public Membership(boolean pointsReward) {
        this.pointsReward = pointsReward;
    }

    public boolean isPointsReward() {
        return pointsReward;
    }

    public void setPointsReward(boolean pointsReward) {
        this.pointsReward = pointsReward;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 09:13:06
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
