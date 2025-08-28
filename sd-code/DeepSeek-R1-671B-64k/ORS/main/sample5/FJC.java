import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the Online Rideshare System.
 */
 class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;
    private boolean isCustomer;
    private Membership membership;
    private List<Trip> tripsAsDriver = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

public User() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { isDriver = driver; }
    public boolean isCustomer() { return isCustomer; }
    public void setCustomer(boolean customer) { isCustomer = customer; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Trip> getTripsAsDriver() { return tripsAsDriver; }
    public void setTripsAsDriver(List<Trip> tripsAsDriver) { this.tripsAsDriver = tripsAsDriver; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Adds a trip to the driver's list of trips and sets the driver for the trip.
     * @param trip The trip to be added
     */
    public void addTripAsDriver(Trip trip) {
        tripsAsDriver.add(trip);
        trip.setDriver(this);
    }

    /**
     * Adds a booking to the user's list of bookings and sets the customer for the booking.
     * @param booking The booking to be added
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Computes the monthly reward points for this customer for the given year and month.
     * Precondition: The customer must have an active membership that includes points reward.
     * Calculation: Sum of (seats * 5) for every booking made in the target month.
     * 
     * @param year The target year
     * @param month The target month (1-based: 1 for January, 12 for December)
     * @return The total reward points earned in the given month. Returns 0 if the customer does not have an active membership with points.
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (membership == null || !membership.isActive() || !membership.isIncludesPoints()) {
            return 0;
        }
        int totalPoints = 0;
        for (Booking booking : bookings) {
            LocalDateTime bookingTime = booking.getBookingTime();
            if (bookingTime.getYear() == year && bookingTime.getMonthValue() == month) {
                totalPoints += booking.getSeatsBooked() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Validate the feasibility of posting a new trip by this driver.
     * Conditions: 
     *   - The driver must be valid (is a driver)
     *   - The new trip's departure time must be before arrival time.
     *   - There must be no time conflict with any existing trip posted by this driver (the time periods must not intersect, adjacent is allowed).
     * 
     * @param newTrip The new trip to be posted
     * @return true if the new trip can be posted without conflicts and with valid times, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (!isDriver) {
            return false;
        }
        if (!newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) {
            return false;
        }
        for (Trip existingTrip : tripsAsDriver) {
            if (newTrip.getDepartureTime().isBefore(existingTrip.getArrivalTime()) && 
                newTrip.getArrivalTime().isAfter(existingTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a membership package for a user.
 */
 class Membership {
    private boolean active;
    private boolean includesDiscount;
    private boolean includesPoints;
    private boolean includesCashback;

public Membership() {
    }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public boolean isIncludesDiscount() { return includesDiscount; }
    public void setIncludesDiscount(boolean includesDiscount) { this.includesDiscount = includesDiscount; }
    public boolean isIncludesPoints() { return includesPoints; }
    public void setIncludesPoints(boolean includesPoints) { this.includesPoints = includesPoints; }
    public boolean isIncludesCashback() { return includesCashback; }
    public void setIncludesCashback(boolean includesCashback) { this.includesCashback = includesCashback; }
}

/**
 * Represents a trip in the system.
 */
 class Trip {
    private String id;
    private User driver;
    private String departureStation;
    private String arrivalStation;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

public Trip() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Adds a stop to the trip and sets the trip for the stop.
     * @param stop The stop to be added
     */
    public void addStop(Stop stop) {
        stops.add(stop);
        stop.setTrip(this);
    }

    /**
     * Adds a booking to the trip and sets the trip for the booking.
     * @param booking The booking to be added
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
    }

    /**
     * Validates the eligibility of a booking request and updates the available seats if eligible.
     * Conditions: 
     *   - availableSeats >= requested seats
     *   - currentBookingTime is at least 2 hours before the departure time (excludes exactly 2 hours)
     *   - no overlapping time periods between existing bookings (trips) of the customer on the same day as this trip
     * If eligible, the availableSeats are reduced by the number of seats.
     *
     * @param customer The customer making the booking
     * @param seats The number of seats to book
     * @param currentBookingTime The date and time when the booking is being made
     * @return true if the booking is eligible and the seats are updated, false otherwise
     */
    public boolean validateBookingEligibilityAndUpdateSeats(User customer, int seats, LocalDateTime currentBookingTime) {
        if (availableSeats < seats) {
            return false;
        }
        LocalDateTime twoHoursBeforeDeparture = departureTime.minusHours(2);
        if (!currentBookingTime.isBefore(twoHoursBeforeDeparture)) { 
            return false;
        }
        LocalDate currentTripDate = departureTime.toLocalDate();
        for (Booking existingBooking : customer.getBookings()) {
            Trip existingTrip = existingBooking.getTrip();
            LocalDate existingTripDate = existingTrip.getDepartureTime().toLocalDate();
            if (currentTripDate.equals(existingTripDate)) {
                if (existingTrip.getDepartureTime().isBefore(this.arrivalTime) && 
                    existingTrip.getArrivalTime().isAfter(this.departureTime)) {
                    return false;
                }
            }
        }
        availableSeats -= seats;
        return true;
    }

    /**
     * Check if two indirect trips share any common stop stations.
     * Precondition: both trips must be indirect (have at least one stop).
     * 
     * @param trip1 The first trip
     * @param trip2 The second trip
     * @return true if there is at least one common stop station between the two trips, false otherwise.
     */
    public static boolean haveCommonStop(Trip trip1, Trip trip2) {
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStationName().equals(stop2.getStationName())) {
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a stop in an indirect trip.
 */
 class Stop {
    private String id;
    private String stationName;
    private Trip trip;

public Stop() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
}

/**
 * Represents a booking made by a customer for a trip.
 */
 class Booking {
    private String id;
    private User customer;
    private Trip trip;
    private int seatsBooked;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    /**
     * Calculate the discounted price for the booking if conditions are met: 
     *   - the customer has an active membership that includes discount, and 
     *   - the booking was made at least 24 hours before the trip's departure.
     * Otherwise, return the original trip price.
     * The discount is 20% off the original price.
     * 
     * @return The final price (with 1 decimal place) after discount if applicable, or the original price.
     */
    public double getDiscountedPrice() {
        if (customer.getMembership() != null && 
            customer.getMembership().isActive() && 
            customer.getMembership().isIncludesDiscount()) {
            if (bookingTime.isBefore(trip.getDepartureTime().minusHours(24))) {
                double discounted = trip.getPrice() * 0.8;
                discounted = Math.round(discounted * 10) / 10.0;
                return discounted;
            }
        }
        return trip.getPrice();
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:12:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
