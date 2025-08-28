import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * User class representing both drivers and customers.
 */
abstract class User {
    private String id;
    private String email;
    private String phone;

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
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
}

/**
 * Driver class extending User.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Checks if posting a new trip is feasible without time conflicts.
     *
     * @param newTrip The new trip to be posted.
     * @return True if no time conflict exists, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        if (newTrip.getDepartureTime().isAfter(newTrip.getArrivalTime())) {
            return false;
        }

        for (Trip existingTrip : this.trips) {
            if (isTimeConflict(existingTrip.getDepartureTime(), existingTrip.getArrivalTime(),
                    newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }

        return true;
    }

    private boolean isTimeConflict(LocalDateTime start1, LocalDateTime end1,
                                   LocalDateTime start2, LocalDateTime end2) {
        return !(end1.isBefore(start2) || end2.isBefore(start1));
    }

    /**
     * Checks if any of the driver's trips share stops with the given trip.
     *
     * @param trip The trip to check against.
     * @return True if any stops are shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip) {
        if (trip.getStops().isEmpty()) {
            return false;
        }

        Set<String> tripStops = new HashSet<>();
        for (Stop stop : trip.getStops()) {
            tripStops.add(stop.getStation());
        }

        for (Trip existingTrip : this.trips) {
            if (existingTrip.getStops().isEmpty()) {
                continue;
            }

            for (Stop stop : existingTrip.getStops()) {
                if (tripStops.contains(stop.getStation())) {
                    return true;
                }
            }
        }

        return false;
    }
}

/**
 * Customer class extending User.
 */
class Customer extends User {
    private List<Booking> bookings;
    private Membership membership;

public Customer() {
        this.bookings = new ArrayList<>();
        this.membership = null;
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
        this.membership = null;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Computes the total reward points for the current month.
     *
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints() {
        int totalPoints = 0;
        LocalDateTime now = LocalDateTime.now();
        int currentMonth = now.getMonthValue();
        int currentYear = now.getYear();

        for (Booking booking : this.bookings) {
            LocalDateTime bookingDate = booking.getBookingTime();
            if (bookingDate.getYear() == currentYear && bookingDate.getMonthValue() == currentMonth) {
                totalPoints += booking.getSeats() * 5;
            }
        }

        return totalPoints;
    }
}

/**
 * Trip class representing a trip with stops and other details.
 */
class Trip {
    private Driver driver;
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;

    public Trip(Driver driver, String departureStation, String arrivalStation,
                List<Stop> stops, int availableSeats, String departureTime, String arrivalTime, double price) {
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = stops;
        this.availableSeats = availableSeats;
        this.departureTime = parseTime(departureTime);
        this.arrivalTime = parseTime(arrivalTime);
        this.price = price;
    }

public Trip() {
    }
    private LocalDateTime parseTime(String timeString) {
        return LocalDateTime.parse(timeString, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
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

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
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

    public void setDepartureTime(String departureTime) {
        this.departureTime = parseTime(departureTime);
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = parseTime(arrivalTime);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Validates if a customer can book seats on this trip.
     *
     * @param customer   The customer attempting to book.
     * @param seats      Number of seats to book.
     * @param bookingTime The time of booking.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Customer customer, int seats, LocalDateTime bookingTime) {
        if (seats > this.availableSeats) {
            return false;
        }

        if (bookingTime.plusHours(2).isAfter(this.departureTime)) {
            return false;
        }

        for (Booking booking : customer.getBookings()) {
            Trip existingTrip = booking.getTrip();
            if (existingTrip.getDepartureTime().toLocalDate().equals(this.getDepartureTime().toLocalDate())) {
                if (isTimeOverlap(existingTrip.getDepartureTime(), existingTrip.getArrivalTime(),
                        this.getDepartureTime(), this.getArrivalTime())) {
                    return false;
                }
            }
        }

        this.availableSeats -= seats;
        return true;
    }

    private boolean isTimeOverlap(LocalDateTime start1, LocalDateTime end1,
                                  LocalDateTime start2, LocalDateTime end2) {
        return !(end1.isBefore(start2) || end2.isBefore(start1));
    }
}

/**
 * Stop class representing a stop in a trip.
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
 * Booking class representing a customer's booking of a trip.
 */
class Booking {
    private Customer customer;
    private Trip trip;
    private int seats;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Customer customer, Trip trip, int seats, String bookingTime) {
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.bookingTime = LocalDateTime.parse(bookingTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = LocalDateTime.parse(bookingTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    /**
     * Calculates the discounted price for this booking.
     *
     * @return The discounted price or original price if conditions aren't met.
     */
    public double calculateDiscountedPrice() {
        Customer customer = this.getCustomer();
        if (customer.getMembership() == null) {
            return this.getTrip().getPrice();
        }

        LocalDateTime bookingTime = this.getBookingTime();
        Trip trip = this.getTrip();
        LocalDateTime departureTime = trip.getDepartureTime();

        if (bookingTime.plusHours(24).isBefore(departureTime)) {
            double originalPrice = trip.getPrice();
            return Math.round((originalPrice * 0.8) * 10.0) / 10.0;
        } else {
            return trip.getPrice();
        }
    }
}

/**
 * Membership class representing a customer's membership details.
 */
class Membership {
    private String type;
    private int points;

public Membership() {
    }
    public Membership(String type, int points) {
        this.type = type;
        this.points = points;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:51:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
