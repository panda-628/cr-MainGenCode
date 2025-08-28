import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * Represents a user in the rideshare system, which can be either a driver or a customer.
 */
abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

public User() {
    }
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

/**
 * Represents a driver in the rideshare system.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() { return trips; }
    
    /**
     * Adds a trip to the driver's list of trips.
     * @param trip The trip to be added.
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this); // Set back-reference
    }

    // Other driver-specific methods can be added here.
}

/**
 * Represents a customer in the rideshare system.
 */
class Customer extends User {
    private boolean hasMembership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber, boolean hasMembership) {
        super(id, email, phoneNumber);
        this.hasMembership = hasMembership;
        this.bookings = new ArrayList<>();
    }

    public boolean hasMembership() { return hasMembership; }
    public void setMembership(boolean hasMembership) { this.hasMembership = hasMembership; }

    public List<Booking> getBookings() { return bookings; }

    /**
     * Adds a booking to the customer's list of bookings.
     * @param booking The booking to be added.
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
}

/**
 * Represents a trip in the rideshare system.
 */
class Trip {
    private Driver driver;
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int bookedSeats;
    private Date departureDateTime;
    private Date arrivalDateTime;
    private double price;
    private List<Stop> stops;

    public Trip(Driver driver, String departureStation, String arrivalStation, int totalSeats, 
                Date departureDateTime, Date arrivalDateTime, double price) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

    // Getters and Setters
public Trip() {
        this.bookedSeats = 0;
        this.stops = new ArrayList<>();
    }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }

    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }

    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }

    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return totalSeats - bookedSeats; }

    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public Date getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(Date departureDateTime) { this.departureDateTime = departureDateTime; }

    public Date getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(Date arrivalDateTime) { this.arrivalDateTime = arrivalDateTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public List<Stop> getStops() { return stops; }

    /**
     * Adds a stop to the trip.
     * @param stop The stop to be added.
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Books seats for a customer on this trip.
     * @param seats The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int seats) {
        if (seats <= getAvailableSeats()) {
            bookedSeats += seats;
            return true;
        }
        return false;
    }
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

/**
 * Represents a booking made by a customer for a trip.
 */
class Booking {
    private Trip trip;
    private int bookedSeats;
    private Date bookingDateTime;

public Booking() {
    }
    public Booking(Trip trip, int bookedSeats) {
        this.trip = trip;
        this.bookedSeats = bookedSeats;
        this.bookingDateTime = new Date(); // Current time
    }

    public Trip getTrip() { return trip; }
    public int getBookedSeats() { return bookedSeats; }
    public Date getBookingDateTime() { return bookingDateTime; }
}

/**
 * This class implements the business logic for the rideshare system.
 */
class RideshareSystem {
    /**
     * Validates if a customer can book seats on a trip.
     * @param customer The customer trying to book seats.
     * @param trip The trip for which seats are being booked.
     * @param seats The number of seats to book.
     * @return true if booking is eligible, false otherwise.
     * @throws IllegalArgumentException if the trip does not exist or has insufficient seats.
     */
public RideshareSystem() {
    }
    public boolean validateBookingEligibility(Customer customer, Trip trip, int seats) {
        if (trip == null) {
            throw new IllegalArgumentException("Trip must exist.");
        }
        if (trip.getAvailableSeats() < seats) {
            return false;
        }

        // Check for overlapping bookings on the same day
        Calendar cal = Calendar.getInstance();
        cal.setTime(trip.getDepartureDateTime());
        cal.add(Calendar.HOUR, -2); // Must book at least 2 hours in advance
        Date earliestBookingTime = cal.getTime();

        for (Booking booking : customer.getBookings()) {
            if (isSameDay(booking.getBookingDateTime(), trip.getDepartureDateTime())) {
                if (booking.getTrip().getDepartureDateTime().before(earliestBookingTime)) {
                    continue;
                }
                return false; // Overlap detected
            }
        }

        // If eligible, book the seats
        return trip.bookSeats(seats);
    }

    /**
     * Calculates the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param trip The trip for which the price is calculated.
     * @return The final price after discount, rounded to 1 decimal place.
     */
    public double calculateDiscountedTripPrice(Customer customer, Trip trip) {
        if (customer.hasMembership() && 
            new Date().getTime() < trip.getDepartureDateTime().getTime() - 24 * 3600 * 1000) {
            return Math.round(trip.getPrice() * 0.8 * 10.0) / 10.0; // Apply 20% discount
        }
        return trip.getPrice();
    }

    /**
     * Checks if two indirect trips share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is any common stop, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true; // Overlap found
                }
            }
        }
        return false;
    }

    /**
     * Computes the total reward points earned by a customer in the given month.
     * @param customer The customer whose points are to be calculated.
     * @param month The month for which to calculate the points (1-12).
     * @param year The year for which to calculate the points.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(Customer customer, int month, int year) {
        int totalPoints = 0;

        for (Booking booking : customer.getBookings()) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(booking.getBookingDateTime());

            if (cal.get(Calendar.MONTH) + 1 == month && cal.get(Calendar.YEAR) == year) {
                totalPoints += booking.getBookedSeats() * 5; // 5 points per seat
            }
        }
        return totalPoints;
    }

    /**
     * Validates the feasibility of posting a new trip.
     * @param driver The driver who is posting the trip.
     * @param newTrip The new trip to be posted.
     * @return true if posting the trip is feasible, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        if (driver == null) {
            return false; // Driver must exist
        }
        if (newTrip.getDepartureDateTime().after(newTrip.getArrivalDateTime())) {
            return false; // Invalid trip time
        }

        for (Trip existingTrip : driver.getTrips()) {
            if (isConflict(existingTrip, newTrip)) {
                return false; // Time conflict
            }
        }
        return true;
    }

    /**
     * Checks if two trips have conflicting time periods.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is a time conflict, false otherwise.
     */
    private boolean isConflict(Trip trip1, Trip trip2) {
        return !(trip1.getArrivalDateTime().before(trip2.getDepartureDateTime()) || 
                 trip2.getArrivalDateTime().before(trip1.getDepartureDateTime()));
    }

    /**
     * Checks if two dates are on the same day.
     * @param date1 The first date.
     * @param date2 The second date.
     * @return true if both dates are on the same day, false otherwise.
     */
    private boolean isSameDay(Date date1, Date date2) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date1).equals(sdf.format(date2));
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:01:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
