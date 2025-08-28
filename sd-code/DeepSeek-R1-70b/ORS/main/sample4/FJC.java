import java.time.Duration;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

// Enum for membership reward types
enum RewardType {
    POINTS,
    CASHBACK,
    DISCOUNT
}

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

class Membership {
    private RewardType rewardType;

public Membership() {
    }
    public Membership(RewardType rewardType) {
        this.rewardType = rewardType;
    }

    public RewardType getRewardType() {
        return rewardType;
    }

    public void setRewardType(RewardType rewardType) {
        this.rewardType = rewardType;
    }
}

class User {
    protected String id;
    protected String email;
    protected String phone;
    protected Membership membership;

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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}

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

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }

    public void removeTrip(Trip trip) {
        this.trips.remove(trip);
    }

    /**
     * Checks if the new trip can be posted without conflicting with existing trips.
     * @param newTrip The trip to be validated.
     * @return True if no time conflict exists, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        // Check if new trip's departure is before arrival
        if (newTrip.getDepartureTime().isAfter(newTrip.getArrivalTime())) {
            return false;
        }

        // Check each existing trip for time conflicts
        for (Trip existingTrip : this.trips) {
            LocalDateTime existingDeparture = existingTrip.getDepartureTime();
            LocalDateTime existingArrival = existingTrip.getArrivalTime();
            LocalDateTime newDeparture = newTrip.getDepartureTime();
            LocalDateTime newArrival = newTrip.getArrivalTime();

            if (newDeparture.isBefore(existingArrival) && newArrival.isAfter(existingDeparture)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if any indirect trips by this driver share common stops with the given trip.
     * @param otherTrip The trip to check against.
     * @return True if any common stops exist, false otherwise.
     */
    public boolean checkStopOverlap(Trip otherTrip) {
        // Check if other trip is by the same driver and is indirect
        if (otherTrip.getDriver() == null || otherTrip.getDriver() != this || otherTrip.getStops().isEmpty()) {
            return false;
        }

        // Collect all stops from this driver's indirect trips
        List<Stop> thisStops = new ArrayList<>();
        for (Trip trip : this.trips) {
            if (!trip.getStops().isEmpty()) {
                thisStops.addAll(trip.getStops());
            }
        }
        if (thisStops.isEmpty()) {
            return false;
        }

        // Check for common stops with the other trip
        for (Stop thisStop : thisStops) {
            for (Stop otherStop : otherTrip.getStops()) {
                if (thisStop.getStation().equals(otherStop.getStation())) {
                    return true;
                }
            }
        }
        return false;
    }
}

class Customer extends User {
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        this.bookings.remove(booking);
    }

    /**
     * Computes the total reward points for the current month based on bookings.
     * @return The total reward points.
     */
    public int computeMonthlyRewardPoints() {
        if (this.getMembership() == null || this.getMembership().getRewardType() != RewardType.POINTS) {
            return 0;
        }

        YearMonth currentMonth = YearMonth.now();
        int totalPoints = 0;

        for (Booking booking : this.bookings) {
            LocalDateTime bookingDate = booking.getBookingDate();
            YearMonth bookingMonth = YearMonth.from(bookingDate);
            if (bookingMonth.equals(currentMonth)) {
                totalPoints += booking.getSeats() * 5;
            }
        }
        return totalPoints;
    }
}

class Trip {
    private String id;
    private Driver driver;
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private int seats;
    private int availableSeats;
    private double price;
    private List<Booking> bookings;

    public Trip(String id, Driver driver, String departureStation, String arrivalStation,
                LocalDateTime departureTime, LocalDateTime arrivalTime, int seats, double price) {
        this.id = id;
        this.driver = driver;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = new ArrayList<>();
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seats = seats;
        this.availableSeats = seats;
        this.price = price;
        this.bookings = new ArrayList<>();
    }

public Trip() {
        this.stops = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void addStop(Stop stop) {
        this.stops.add(stop);
    }

    public void removeStop(Stop stop) {
        this.stops.remove(stop);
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

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        this.bookings.remove(booking);
    }

    /**
     * Validates if a customer can book seats on this trip.
     * @param customer The customer attempting to book.
     * @param seats The number of seats to book.
     * @return True if booking is eligible, false otherwise.
     */
    public boolean validateBookingEligibility(Customer customer, int seats) {
        // Check if there are enough available seats
        if (this.availableSeats < seats) {
            return false;
        }

        // Calculate current time
        LocalDateTime now = LocalDateTime.now();

        // Check if booking time is at least 2 hours before departure
        if (now.plusHours(2).isAfter(this.departureTime)) {
            return false;
        }

        // Check for overlapping bookings on the same day
        for (Booking booking : customer.getBookings()) {
            Trip bookedTrip = booking.getTrip();
            if (bookedTrip.getDepartureTime().toLocalDate().equals(this.departureTime.toLocalDate())) {
                if (!(bookedTrip.getArrivalTime().isBefore(this.departureTime) ||
                        this.arrivalTime.isBefore(bookedTrip.getDepartureTime()))) {
                    return false;
                }
            }
        }

        // All conditions met, update available seats
        this.availableSeats -= seats;
        return true;
    }
}

class Booking {
    private String id;
    private Customer customer;
    private Trip trip;
    private int seats;
    private LocalDateTime bookingTime;
    private LocalDateTime bookingDate;

public Booking() {
        this.bookingTime = LocalDateTime.now();
        this.bookingDate = this.bookingTime.toLocalDate().atStartOfDay();
    }
    public Booking(String id, Customer customer, Trip trip, int seats) {
        this.id = id;
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.bookingTime = LocalDateTime.now();
        this.bookingDate = this.bookingTime.toLocalDate().atStartOfDay();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Calculates the discounted price for this booking if applicable.
     * @return The final price after discount.
     */
    public double calculateDiscountedPrice() {
        // Check if customer has a membership
        if (this.customer.getMembership() == null) {
            return this.trip.getPrice();
        }

        // Check if booking was made at least 24 hours before departure
        Duration diff = Duration.between(this.bookingTime, this.trip.getDepartureTime());
        if (diff.toHours() < 24) {
            return this.trip.getPrice();
        }

        // Apply 20% discount
        double originalPrice = this.trip.getPrice();
        double discountedPrice = originalPrice * 0.8;

        // Round to one decimal place
        return Math.round(discountedPrice * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:57:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
