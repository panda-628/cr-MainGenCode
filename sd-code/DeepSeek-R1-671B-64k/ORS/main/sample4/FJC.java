import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class User {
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

    // Getters and setters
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

 class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

public Driver() {
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Add a trip to the driver's list of trips and set the back-reference.
     * @param trip The trip to be added
     */
    public void addTrip(Trip trip) {
        if (trip != null && !trips.contains(trip)) {
            trips.add(trip);
            trip.setDriver(this);
        }
    }

    /**
     * Remove a trip from the driver's list and clear the back-reference.
     * @param trip The trip to be removed
     */
    public void removeTrip(Trip trip) {
        if (trip != null && trips.contains(trip)) {
            trips.remove(trip);
            trip.setDriver(null);
        }
    }

    /**
     * Determine if two indirect trips by this driver share any common stops.
     * @param trip1 The first indirect trip
     * @param trip2 The second indirect trip
     * @return true if any stop station is shared between the two trips, false otherwise
     * @throws IllegalArgumentException if either trip is not an IndirectTrip
     */
    public boolean hasCommonStops(IndirectTrip trip1, IndirectTrip trip2) {
        if (trip1 == null || trip2 == null) {
            return false;
        }
        if (!(trip1 instanceof IndirectTrip) || !(trip2 instanceof IndirectTrip)) {
            throw new IllegalArgumentException("Both trips must be indirect");
        }
        if (!this.equals(trip1.getDriver()) || !this.equals(trip2.getDriver())) {
            return false;
        }

        Set<String> stops1 = new HashSet<>();
        for (Stop stop : trip1.getStops()) {
            stops1.add(stop.getStationName());
        }

        for (Stop stop : trip2.getStops()) {
            if (stops1.contains(stop.getStationName())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate if a new trip can be posted by this driver without time conflicts.
     * @param newTrip The trip to be validated
     * @return true if the new trip has valid times and no time conflicts with existing trips, false otherwise
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) {
            return false;
        }
        if (newTrip.getDepartureDateTime().isAfter(newTrip.getArrivalDateTime()) || 
            newTrip.getDepartureDateTime().equals(newTrip.getArrivalDateTime())) {
            return false;
        }

        for (Trip existingTrip : trips) {
            if (isTimeConflict(existingTrip, newTrip)) {
                return false;
            }
        }
        return true;
    }

    private boolean isTimeConflict(Trip trip1, Trip trip2) {
        LocalDateTime s1 = trip1.getDepartureDateTime();
        LocalDateTime e1 = trip1.getArrivalDateTime();
        LocalDateTime s2 = trip2.getDepartureDateTime();
        LocalDateTime e2 = trip2.getArrivalDateTime();

        return s1.isBefore(e2) && s2.isBefore(e1);
    }
}

 class Customer extends User {
    private List<Booking> bookings = new ArrayList<>();
    private Membership membership;

public Customer() {
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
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

    /**
     * Set the membership for this customer and update back-references.
     * @param membership The membership to be associated
     */
    public void setMembership(Membership membership) {
        if (this.membership != null) {
            this.membership.setCustomer(null);
        }
        this.membership = membership;
        if (membership != null) {
            membership.setCustomer(this);
        }
    }

    /**
     * Attempt to book seats on a trip, performing eligibility checks and updating trip availability.
     * @param trip The trip to book
     * @param numSeats The number of seats to book
     * @param bookingTime The time when the booking is being made
     * @return true if booking is successful, false otherwise
     */
    public boolean bookTrip(Trip trip, int numSeats, LocalDateTime bookingTime) {
        if (trip == null || numSeats <= 0) {
            return false;
        }
        if (trip.getAvailableSeats() < numSeats) {
            return false;
        }
        if (bookingTime.plusHours(2).isAfter(trip.getDepartureDateTime()) || 
            bookingTime.plusHours(2).equals(trip.getDepartureDateTime())) {
            return false;
        }

        LocalDate tripDay = trip.getDepartureDateTime().toLocalDate();
        for (Booking existingBooking : bookings) {
            Trip existingTrip = existingBooking.getTrip();
            LocalDate existingDay = existingTrip.getDepartureDateTime().toLocalDate();
            if (tripDay.equals(existingDay)) {
                if (isOverlapping(existingTrip, trip)) {
                    return false;
                }
            }
        }

        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - numSeats);

        // Create and add booking
        Booking booking = new Booking(this, trip, numSeats, bookingTime);
        bookings.add(booking);
        trip.getBookings().add(booking);

        return true;
    }

    private boolean isOverlapping(Trip trip1, Trip trip2) {
        LocalDateTime s1 = trip1.getDepartureDateTime();
        LocalDateTime e1 = trip1.getArrivalDateTime();
        LocalDateTime s2 = trip2.getDepartureDateTime();
        LocalDateTime e2 = trip2.getArrivalDateTime();

        return s1.isBefore(e2) && s2.isBefore(e1);
    }

    /**
     * Calculate total reward points earned by this customer in the specified month.
     * @param year The target year
     * @param month The target month (1-12)
     * @return Total points earned (5 points per seat per booking in the target month)
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (membership == null || !membership.hasPoints()) {
            return 0;
        }

        int totalPoints = 0;
        for (Booking booking : bookings) {
            LocalDateTime bookingTime = booking.getBookingTime();
            if (bookingTime.getYear() == year && bookingTime.getMonthValue() == month) {
                totalPoints += booking.getBookedSeats() * 5;
            }
        }
        return totalPoints;
    }
}

public abstract class Trip {
    private String id;
    private Driver driver;
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();

    public Trip(String id, String departureStation, String arrivalStation, int totalSeats, 
                LocalDateTime departureDateTime, LocalDateTime arrivalDateTime, double price) {
        this.id = id;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
    }

    // Getters and setters
public Trip() {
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Add a booking to the trip's list and update back-references.
     * @param booking The booking to be added
     */
    public void addBooking(Booking booking) {
        if (booking != null && !bookings.contains(booking)) {
            bookings.add(booking);
            booking.setTrip(this);
        }
    }

    /**
     * Remove a booking from the trip's list and clear back-references.
     * @param booking The booking to be removed
     */
    public void removeBooking(Booking booking) {
        if (booking != null && bookings.contains(booking)) {
            bookings.remove(booking);
            booking.setTrip(null);
        }
    }
}

 class DirectTrip extends Trip {
    public DirectTrip(String id, String departureStation, String arrivalStation, int totalSeats, 
                      LocalDateTime departureDateTime, LocalDateTime arrivalDateTime, double price) {
        super(id, departureStation, arrivalStation, totalSeats, departureDateTime, arrivalDateTime, price);
public DirectTrip() {
        }
    }
}

 class IndirectTrip extends Trip {
    private List<Stop> stops = new ArrayList<>();

    public IndirectTrip(String id, String departureStation, String arrivalStation, int totalSeats, 
                        LocalDateTime departureDateTime, LocalDateTime arrivalDateTime, double price) {
        super(id, departureStation, arrivalStation, totalSeats, departureDateTime, arrivalDateTime, price);
    }

public IndirectTrip() {
    }
    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Add a stop to the trip's list and set the back-reference.
     * @param stop The stop to be added
     */
    public void addStop(Stop stop) {
        if (stop != null && !stops.contains(stop)) {
            stops.add(stop);
            stop.setTrip(this);
        }
    }

    /**
     * Remove a stop from the trip's list and clear the back-reference.
     * @param stop The stop to be removed
     */
    public void removeStop(Stop stop) {
        if (stop != null && stops.contains(stop)) {
            stops.remove(stop);
            stop.setTrip(null);
        }
    }
}

 class Stop {
    private String stationName;
    private IndirectTrip trip;

public Stop() {
    }
    public Stop(String stationName) {
        this.stationName = stationName;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public IndirectTrip getTrip() {
        return trip;
    }

    public void setTrip(IndirectTrip trip) {
        this.trip = trip;
    }
}

 class Booking {
    private String id;
    private Customer customer;
    private Trip trip;
    private int bookedSeats;
    private LocalDateTime bookingTime;

public Booking() {
    }
    public Booking(Customer customer, Trip trip, int bookedSeats, LocalDateTime bookingTime) {
        this.customer = customer;
        this.trip = trip;
        this.bookedSeats = bookedSeats;
        this.bookingTime = bookingTime;
    }

    // Getters and setters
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

    public int getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(int bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    /**
     * Compute the final price for this booking after applying discounts if eligible.
     * @return The final price (original if no discount, discounted price if eligible) rounded to 1 decimal place
     */
    public double getDiscountedPrice() {
        double totalPrice = trip.getPrice() * bookedSeats;
        if (customer.getMembership() != null && customer.getMembership().hasDiscount()) {
            Duration duration = Duration.between(bookingTime, trip.getDepartureDateTime());
            if (duration.toHours() >= 24) {
                double discounted = totalPrice * 0.8;
                return Math.round(discounted * 10) / 10.0;
            }
        }
        return totalPrice;
    }
}

 class Membership {
    private Customer customer;
    private Set<RewardType> benefits = new HashSet<>();

public Membership() {
    }
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer for this membership and update back-references.
     * @param customer The customer to be associated
     */
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.setMembership(null);
        }
        this.customer = customer;
        if (customer != null) {
            customer.setMembership(this);
        }
    }

    public Set<RewardType> getBenefits() {
        return benefits;
    }

    public void setBenefits(Set<RewardType> benefits) {
        this.benefits = benefits;
    }

    public boolean hasDiscount() {
        return benefits.contains(RewardType.DISCOUNT);
    }

    public boolean hasPoints() {
        return benefits.contains(RewardType.POINTS);
    }
}

 enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}
/*=== COMPILE LOG ===
2025-06-30 20:54:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\ORS_sample4\src\FJC.java:9: 错误: 类 User 是公共的, 应在名为 User.java 的文件中声明
public abstract class User {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\ORS_sample4\src\FJC.java:252: 错误: 类 Trip 是公共的, 应在名为 Trip.java 的文件中声明
public abstract class Trip {
                ^
2 个错误
=== END COMPILE LOG ===*/
public User() {
}
public Trip() {
}
