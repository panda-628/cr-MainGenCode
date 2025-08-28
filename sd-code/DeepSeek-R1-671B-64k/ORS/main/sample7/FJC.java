import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

class Membership {
    private String id;
    private User user;
    private Set<RewardType> rewardTypes = new HashSet<>();

    public Membership() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Set<RewardType> getRewardTypes() { return rewardTypes; }
    public void setRewardTypes(Set<RewardType> rewardTypes) { this.rewardTypes = rewardTypes; }
}

class Stop {
    private String id;
    private String station;

    public Stop() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }
}

class Trip {
    private String id;
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int bookedSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private User driver;

    public Trip() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { 
        if (this.driver != null) {
            this.driver.getTripsPosted().remove(this);
        }
        this.driver = driver;
        if (driver != null) {
            driver.getTripsPosted().add(this);
        }
    }

    public void addStop(Stop stop) {
        if (!stops.contains(stop)) {
            stops.add(stop);
        }
    }

    /**
     * Books seats on this trip for a customer after validating eligibility.
     * Eligibility conditions:
     *   1. Sufficient available seats (totalSeats - bookedSeats >= numSeats)
     *   2. Booking occurs at least 2 hours before departure (bookingTime < departureTime - 2 hours)
     *   3. No time overlap with customer's existing bookings on the same day
     * If eligible, updates bookedSeats and returns true.
     *
     * @param numSeats Number of seats to book
     * @param customer Customer making the booking
     * @param bookingTime Time of booking attempt
     * @return true if booking is eligible and seats are booked, false otherwise
     * @throws IllegalArgumentException if numSeats <= 0
     */
    public boolean bookSeats(int numSeats, User customer, LocalDateTime bookingTime) {
        if (numSeats <= 0) {
            throw new IllegalArgumentException("Number of seats must be positive");
        }
        if (totalSeats - bookedSeats < numSeats) {
            return false;
        }
        if (!bookingTime.isBefore(departureTime.minusHours(2))) {
            return false;
        }
        LocalDate bookingDay = departureTime.toLocalDate();
        for (Booking existingBooking : customer.getBookings()) {
            Trip existingTrip = existingBooking.getTrip();
            if (existingTrip.getDepartureTime().toLocalDate().equals(bookingDay) 
                && doTimeIntervalsOverlap(
                    departureTime, arrivalTime, 
                    existingTrip.getDepartureTime(), existingTrip.getArrivalTime()
                )) {
                return false;
            }
        }
        bookedSeats += numSeats;
        return true;
    }

    private static boolean doTimeIntervalsOverlap(
        LocalDateTime start1, LocalDateTime end1, 
        LocalDateTime start2, LocalDateTime end2
    ) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }

    /**
     * Checks if two indirect trips (≥1 stop) by the same driver share common stops.
     * Returns true if any stop station appears in both trips.
     *
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if trips share any common stop stations, false otherwise
     */
    public static boolean haveStopOverlap(Trip trip1, Trip trip2) {
        if (!trip1.getDriver().equals(trip2.getDriver())) return false;
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) return false;
        
        Set<String> stops1 = trip1.getStops().stream()
            .map(Stop::getStation)
            .collect(Collectors.toSet());
        Set<String> stops2 = trip2.getStops().stream()
            .map(Stop::getStation)
            .collect(Collectors.toSet());
        
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
    }
}

class Booking {
    private String id;
    private User customer;
    private Trip trip;
    private int numSeats;
    private LocalDateTime bookingTime;

    public Booking() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) {
        if (this.customer != null) {
            this.customer.getBookings().remove(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.getBookings().add(this);
        }
    }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getNumSeats() { return numSeats; }
    public void setNumSeats(int numSeats) { this.numSeats = numSeats; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    /**
     * Calculates final price after applying 20% discount if eligible.
     * Eligibility:
     *   - Customer has active membership
     *   - Booking made ≥24 hours before departure
     * Returns original price if conditions unmet.
     *
     * @return Final price (discounted if applicable), rounded to 1 decimal place
     */
    public double getDiscountedPrice() {
        double totalPrice = trip.getPrice() * numSeats;
        if (customer.getMembership() != null && 
            !bookingTime.isAfter(trip.getDepartureTime().minusHours(24))) {
            double discounted = totalPrice * 0.8;
            return Math.round(discounted * 10) / 10.0;
        }
        return totalPrice;
    }
}

class User {
    private String id;
    private String email;
    private String phone;
    private boolean driver;
    private Membership membership;
    private List<Trip> tripsPosted = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public User() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isDriver() { return driver; }
    public void setDriver(boolean driver) { this.driver = driver; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Trip> getTripsPosted() { return tripsPosted; }
    public void setTripsPosted(List<Trip> tripsPosted) { this.tripsPosted = tripsPosted; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    public void addTrip(Trip trip) {
        if (!tripsPosted.contains(trip)) {
            tripsPosted.add(trip);
            trip.setDriver(this);
        }
    }

    public void addBooking(Booking booking) {
        if (!bookings.contains(booking)) {
            bookings.add(booking);
            booking.setCustomer(this);
        }
    }

    /**
     * Calculates total reward points earned in a month from bookings.
     * Preconditions:
     *   - Customer has membership with POINTS reward
     * Points calculated as: (seats per booking) * 5 for bookings in target month
     *
     * @param year Target year for calculation
     * @param month Target month (1-12) for calculation
     * @return Total points earned in specified month
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (membership == null || !membership.getRewardTypes().contains(RewardType.POINTS)) {
            return 0;
        }
        return bookings.stream()
            .filter(b -> b.getBookingTime().getYear() == year && 
                         b.getBookingTime().getMonthValue() == month)
            .mapToInt(Booking::getNumSeats)
            .map(seats -> seats * 5)
            .sum();
    }

    /**
     * Validates feasibility of posting a new trip.
     * Preconditions:
     *   - User is a valid driver
     *   - Departure time < arrival time
     * Checks for time conflicts with driver's existing trips (adjacent allowed).
     *
     * @param newTrip Trip to validate
     * @return true if trip can be posted without conflicts, false otherwise
     */
    public boolean canPostTrip(Trip newTrip) {
        if (!driver) return false;
        if (!newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) return false;
        for (Trip existingTrip : tripsPosted) {
            if (Trip.doTimeIntervalsOverlap(
                existingTrip.getDepartureTime(), existingTrip.getArrivalTime(),
                newTrip.getDepartureTime(), newTrip.getArrivalTime()
            )) return false;
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:55:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\ORS_sample7\src\FJC.java:279: 错误: doTimeIntervalsOverlap(LocalDateTime,LocalDateTime,LocalDateTime,LocalDateTime) 在 Trip 中是 private 访问控制
            if (Trip.doTimeIntervalsOverlap(
                    ^
1 个错误
=== END COMPILE LOG ===*/
