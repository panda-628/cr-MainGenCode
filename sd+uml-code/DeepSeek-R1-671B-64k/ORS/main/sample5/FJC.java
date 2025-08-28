import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.stream.Collectors;

public abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

 class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }

    /**
     * Add a trip to the driver's list and set the trip's driver.
     * @param trip Trip to add
     */
    public void addTrip(Trip trip) {
        if (!trips.contains(trip)) {
            trips.add(trip);
            trip.setDriver(this);
        }
    }

    /**
     * Check if two indirect trips share any common stops.
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if any stop station is shared between trips
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        return stops1.stream().anyMatch(stops2::contains);
    }

    /**
     * Validate if a new trip can be posted without time conflicts.
     * @param newTrip Trip to validate
     * @return true if no time conflicts exist
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip.getDepartureDateTime().isAfter(newTrip.getArrivalDateTime())) {
            return false;
        }
        return trips.stream().noneMatch(existingTrip -> newTrip.overlapsWith(existingTrip));
    }
}

 class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public MembershipPackage getMembershipPackage() { return membershipPackage; }
    public void setMembershipPackage(MembershipPackage membershipPackage) { this.membershipPackage = membershipPackage; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Add a booking to the customer's list and set the booking's customer.
     * @param booking Booking to add
     */
    public void addBooking(Booking booking) {
        if (!bookings.contains(booking)) {
            bookings.add(booking);
            booking.setCustomer(this);
        }
    }

    /**
     * Book a trip if eligible, updating seats and customer's bookings.
     * @param trip Trip to book
     * @param numberOfSeats Seats to book
     * @param bookingTime Booking time (yyyy-MM-dd HH:mm)
     * @return true if booking succeeded
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, String bookingTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, formatter);
        if (!trip.canBook(numberOfSeats, this, bookingDateTime)) {
            return false;
        }
        Booking booking = new Booking();
        booking.setBookingDate(Date.from(bookingDateTime.atZone(ZoneId.systemDefault()).toInstant()));
        booking.setNumberOfSeats(numberOfSeats);
        booking.setTrip(trip);
        booking.setCustomer(this);
        return true;
    }

    /**
     * Calculate monthly reward points for the customer.
     * @param currentMonth Target month (yyyy-MM)
     * @return Total points earned in the month
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || 
            !Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            return 0;
        }
        YearMonth targetMonth = YearMonth.parse(currentMonth);
        return bookings.stream()
            .filter(booking -> {
                LocalDate bookingDate = booking.getBookingDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                return YearMonth.from(bookingDate).equals(targetMonth);
            })
            .mapToInt(booking -> booking.getNumberOfSeats() * 5)
            .sum();
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;

    // Getters and setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) {
        if (this.driver != null) {
            this.driver.getTrips().remove(this);
        }
        this.driver = driver;
        if (driver != null && !driver.getTrips().contains(this)) {
            driver.getTrips().add(this);
        }
    }

    /**
     * Get available seats by subtracting booked seats.
     * @return Available seats
     */
    public int getAvailableSeats() {
        return numberOfSeats - bookings.stream().mapToInt(Booking::getNumberOfSeats).sum();
    }

    /**
     * Convert departure date and time to LocalDateTime.
     * @return Departure as LocalDateTime
     */
    public LocalDateTime getDepartureDateTime() {
        LocalDate date = departureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalTime time = LocalTime.parse(departureTime, DateTimeFormatter.ofPattern("HH:mm"));
        return LocalDateTime.of(date, time);
    }

    /**
     * Convert arrival date and time to LocalDateTime.
     * @return Arrival as LocalDateTime
     */
    public LocalDateTime getArrivalDateTime() {
        LocalDate date = departureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalTime time = LocalTime.parse(arrivalTime, DateTimeFormatter.ofPattern("HH:mm"));
        return LocalDateTime.of(date, time);
    }

    /**
     * Check time overlap with another trip.
     * @param other Other trip
     * @return true if time periods overlap
     */
    public boolean overlapsWith(Trip other) {
        LocalDateTime thisStart = getDepartureDateTime();
        LocalDateTime thisEnd = getArrivalDateTime();
        LocalDateTime otherStart = other.getDepartureDateTime();
        LocalDateTime otherEnd = other.getArrivalDateTime();
        return thisStart.isBefore(otherEnd) && otherStart.isBefore(thisEnd);
    }

    /**
     * Get unique stop station names.
     * @return Set of stop stations
     */
    public Set<String> getStopStations() {
        return stops.stream().map(Stop::getStopStation).collect(Collectors.toSet());
    }

    /**
     * Validate if a booking can be made.
     * @param numberOfSeats Seats to book
     * @param customer Booking customer
     * @param bookingTime Booking time
     * @return true if eligible
     */
    public boolean canBook(int numberOfSeats, Customer customer, LocalDateTime bookingTime) {
        if (getAvailableSeats() < numberOfSeats) {
            return false;
        }
        Duration duration = Duration.between(bookingTime, getDepartureDateTime());
        if (duration.compareTo(Duration.ofHours(2)) <= 0) {
            return false;
        }
        return customer.getBookings().stream()
            .filter(booking -> !booking.getTrip().equals(this))
            .map(Booking::getTrip)
            .filter(trip -> trip.getDepartureDateTime().toLocalDate().equals(getDepartureDateTime().toLocalDate()))
            .noneMatch(this::overlapsWith);
    }

    /**
     * Calculate discounted price for a customer.
     * @param customer Customer making the booking
     * @param bookingTimeStr Booking time (yyyy-MM-dd HH:mm)
     * @return Discounted price or original price
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTimeStr) {
        if (customer.getMembershipPackage() == null) {
            return price;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingTime = LocalDateTime.parse(bookingTimeStr, formatter);
        Duration duration = Duration.between(bookingTime, getDepartureDateTime());
        if (duration.toHours() < 24) {
            return price;
        }
        double discounted = price * 0.8;
        return Math.round(discounted * 10) / 10.0;
    }
}

 class Stop {
    private String stopStation;

    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

 class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.getBookings().remove(this);
        }
        this.customer = customer;
        if (customer != null && !customer.getBookings().contains(this)) {
            customer.getBookings().add(this);
        }
    }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.getBookings().remove(this);
        }
        this.trip = trip;
        if (trip != null && !trip.getBookings().contains(this)) {
            trip.getBookings().add(this);
        }
    }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
}

 class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() { return awards; }
    public void setAwards(Award[] awards) { this.awards = awards; }
}

 enum Award {
    CASHBACK, DISCOUNTS, POINTS
}