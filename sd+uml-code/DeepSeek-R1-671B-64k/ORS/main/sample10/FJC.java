import java.time.Duration;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

 class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Check if two indirect trips by this driver share any common stops.
     * Preconditions: Both trips must have at least one stop and belong to this driver.
     * 
     * @param trip1 The first trip to compare
     * @param trip2 The second trip to compare
     * @return true if the trips share at least one common stop station, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (!trips.contains(trip1) || !trips.contains(trip2) || 
            trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }

        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
    }

    /**
     * Validate if a new trip can be posted without time conflicts and with valid timing.
     * Preconditions: Driver exists; new trip has valid times (departure before arrival).
     * 
     * @param newTrip The trip to be validated
     * @return true if the new trip has no time conflicts with existing trips and valid timing, false otherwise
     * @throws IllegalArgumentException if departure time is not before arrival time
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip.getDepartureDateTime().isAfter(newTrip.getArrivalDateTime()) || 
            newTrip.getDepartureDateTime().equals(newTrip.getArrivalDateTime())) {
            throw new IllegalArgumentException("Departure time must be before arrival time");
        }

        for (Trip existingTrip : trips) {
            if (newTrip.overlapsWith(existingTrip)) {
                return false;
            }
        }
        return true;
    }
}

 class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Book seats on a trip after validating eligibility.
     * 
     * @param trip The trip to book
     * @param numberOfSeats Number of seats to book
     * @param bookingTime Booking timestamp (yyyy-MM-dd HH:mm format)
     * @return true if booking was successful, false otherwise
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, LocalDateTime bookingTime) {
        if (trip.bookSeats(this, numberOfSeats, bookingTime)) {
            Booking booking = new Booking(numberOfSeats, this, trip, bookingTime);
            this.addBooking(booking);
            trip.addBooking(booking);
            return true;
        }
        return false;
    }

    /**
     * Compute total reward points earned in a month.
     * Preconditions: Customer must have a membership with POINTS reward.
     * 
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total points earned from bookings in the target month
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !membershipPackage.containsAward(Award.POINTS)) {
            return 0;
        }

        YearMonth targetMonth = YearMonth.parse(currentMonth, DateTimeFormatter.ofPattern("yyyy-MM"));
        return bookings.stream()
            .filter(b -> YearMonth.from(b.getBookingDateTime()).equals(targetMonth))
            .mapToInt(Booking::getNumberOfSeats)
            .map(seats -> seats * 5)
            .sum();
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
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
    
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(LocalDateTime departureDateTime) { this.departureDateTime = departureDateTime; }
    
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) { this.arrivalDateTime = arrivalDateTime; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setTrip(null);
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Check if this trip's time period overlaps with another trip.
     * 
     * @param other The other trip to compare with
     * @return true if time periods overlap (excluding adjacent boundaries), false otherwise
     */
    public boolean overlapsWith(Trip other) {
        return this.departureDateTime.isBefore(other.arrivalDateTime) && 
               other.departureDateTime.isBefore(this.arrivalDateTime);
    }

    /**
     * Calculate final price after applying 20% discount if eligible.
     * Eligibility: Customer must have membership and book ≥24 hours before departure.
     * 
     * @param customer Customer making the booking
     * @param bookingTime Booking timestamp
     * @return Discounted price (rounded to 1 decimal) or original price
     */
    public double calculateDiscountedPrice(Customer customer, LocalDateTime bookingTime) {
        if (customer.getMembershipPackage() != null && 
            Duration.between(bookingTime, departureDateTime).toHours() >= 24) {
            double discounted = price * 0.8;
            return Math.round(discounted * 10) / 10.0; // Round to 1 decimal
        }
        return price;
    }

    /**
     * Validate booking eligibility and update available seats.
     * Eligibility: 
     *   - Enough available seats
     *   - Booking time ≥2 hours before departure
     *   - No overlapping trips on the same day
     * 
     * @param customer Customer making the booking
     * @param numSeats Number of seats requested
     * @param bookingTime Booking timestamp
     * @return true if eligible and seats updated, false otherwise
     */
    public boolean bookSeats(Customer customer, int numSeats, LocalDateTime bookingTime) {
        // Check seat availability
        if (numSeats > numberOfSeats || numSeats <= 0) {
            return false;
        }

        // Check booking time vs departure (≥2 hours)
        if (Duration.between(bookingTime, departureDateTime).toHours() < 2) {
            return false;
        }

        // Check for overlapping trips on the same day
        LocalDate tripDate = departureDateTime.toLocalDate();
        for (Booking existingBooking : customer.getBookings()) {
            Trip existingTrip = existingBooking.getTrip();
            if (existingTrip.getDepartureDateTime().toLocalDate().equals(tripDate) && 
                this.overlapsWith(existingTrip)) {
                return false;
            }
        }

        // Update available seats
        numberOfSeats -= numSeats;
        return true;
    }
}

 class Stop {
    private String stopStation;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

 class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private LocalDateTime bookingDateTime;

    public Booking(int numberOfSeats, Customer customer, Trip trip, LocalDateTime bookingDateTime) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDateTime = bookingDateTime;
    }

    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public LocalDateTime getBookingDateTime() { return bookingDateTime; }
    public void setBookingDateTime(LocalDateTime bookingDateTime) { this.bookingDateTime = bookingDateTime; }
}

 class MembershipPackage {
    private List<Award> awards = new ArrayList<>();

    public List<Award> getAwards() { return awards; }
    public void setAwards(List<Award> awards) { this.awards = awards; }

    public boolean containsAward(Award award) {
        return awards.contains(award);
    }
}

 enum Award {
    CASHBACK, DISCOUNTS, POINTS
}