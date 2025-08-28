import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

/**
 * Represents a user in the system, which can be a driver or a customer.
 */
class User {
    private int id;
    private String email;
    private String phone;
    private boolean isDriver;
    private Membership membership;
    private List<Booking> bookings;

public User() {
        this.bookings = new ArrayList<>();
    }
    public User(int id, String email, String phone, boolean isDriver) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
        this.bookings = new ArrayList<>();
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { this.isDriver = driver; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
}

/**
 * Represents a membership with a reward type.
 */
class Membership {
    private User customer;
    private String rewardType;

public Membership() {
    }
    public Membership(User customer, String rewardType) {
        this.customer = customer;
        this.rewardType = rewardType;
    }

    // Getters and setters
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public String getRewardType() { return rewardType; }
    public void setRewardType(String rewardType) { this.rewardType = rewardType; }
}

/**
 * Represents a trip with stops, departure and arrival details.
 */
class Trip {
    private int id;
    private User driver;
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private int seats;
    private int availableSeats;

    public Trip(int id, User driver, String departureStation, String arrivalStation,
                List<Stop> stops, LocalDateTime departureTime, LocalDateTime arrivalTime,
                double price, int seats) {
        this.id = id;
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.seats = seats;
        this.availableSeats = seats;
    }

    // Getters and setters
public Trip() {
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    /**
     * Validates if a customer can book the trip.
     * @param customer The customer attempting to book.
     * @param seats Number of seats to book.
     * @param bookingTime Time of booking.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(User customer, int seats, LocalDateTime bookingTime) {
        if (seats <= 0 || seats > this.availableSeats) {
            return false;
        }

        if (bookingTime.plusHours(2).isAfter(this.departureTime)) {
            return false;
        }

        List<Booking> sameDayBookings = customer.getBookings().stream()
                .filter(b -> b.getBookingTime().toLocalDate().equals(bookingTime.toLocalDate()))
                .collect(Collectors.toList());

        for (Booking booking : sameDayBookings) {
            if (booking.getBookingTime().isBefore(this.departureTime) &&
                booking.getBookingTime().plusHours(2).isAfter(this.departureTime)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Checks for stop overlaps with another trip.
     * @param otherTrip The trip to compare with.
     * @return True if stops overlap, false otherwise.
     */
    public boolean checkStopOverlap(Trip otherTrip) {
        if (this.getDriver().getId() != otherTrip.getDriver().getId()) {
            return false;
        }

        Set<String> thisStops = this.stops.stream()
                .map(Stop::getStation)
                .collect(Collectors.toSet());
        Set<String> otherStops = otherTrip.stops.stream()
                .map(Stop::getStation)
                .collect(Collectors.toSet());

        thisStops.retainAll(otherStops);
        return !thisStops.isEmpty();
    }

    /**
     * Validates if posting this trip is feasible without time conflicts.
     * @param existingTrips List of existing trips by the same driver.
     * @return True if feasible, false otherwise.
     */
    public boolean validateTripPostingFeasibility(List<Trip> existingTrips) {
        if (this.departureTime.isAfter(this.arrivalTime)) {
            return false;
        }

        for (Trip existingTrip : existingTrips) {
            if (existingTrip.getDriver().getId() != this.driver.getId()) {
                continue;
            }

            LocalDateTime existingStart = existingTrip.getDepartureTime();
            LocalDateTime existingEnd = existingTrip.getArrivalTime();
            LocalDateTime newStart = this.getDepartureTime();
            LocalDateTime newEnd = this.getArrivalTime();

            if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
                return false;
            }
        }

        return true;
    }
}

/**
 * Represents a stop in a trip.
 */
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
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private int id;
    private Trip trip;
    private User customer;
    private int seats;
    private LocalDateTime bookingTime;
    private LocalDate bookingDate;

public Booking() {
    }
    public Booking(int id, Trip trip, User customer, int seats, LocalDateTime bookingTime) {
        this.id = id;
        this.trip = trip;
        this.customer = customer;
        this.seats = seats;
        this.bookingTime = bookingTime;
        this.bookingDate = bookingTime.toLocalDate();
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }

    /**
     * Calculates the discounted price if applicable.
     * @return The discounted price or original price.
     */
    public double calculateDiscountedTripPrice() {
        if (this.customer.getMembership() != null &&
            this.bookingTime.plusHours(24).isBefore(this.trip.getDepartureTime())) {
            double discountedPrice = this.trip.getPrice() * 0.8;
            return Math.round(discountedPrice * 10) / 10.0;
        } else {
            return this.trip.getPrice();
        }
    }

    /**
     * Computes the monthly reward points for the customer.
     * @return Total reward points for the current month.
     */
    public int computeMonthlyRewardPoints() {
        if (this.customer.getMembership() != null &&
            this.customer.getMembership().getRewardType().equals("points")) {
            int totalPoints = 0;
            for (Booking booking : this.customer.getBookings()) {
                if (booking.getBookingDate().getMonth() == LocalDate.now().getMonth() &&
                    booking.getBookingDate().getYear() == LocalDate.now().getYear()) {
                    totalPoints += booking.getSeats() * 5;
                }
            }
            return totalPoints;
        } else {
            return 0;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:59:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
