import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a user in the Online Rideshare System.
 */
public abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

/**
 * Represents a driver in the system.
 */
 class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Adds a trip to the driver's list and sets the driver of the trip.
     * @param trip The trip to be added.
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    /**
     * Removes a trip from the driver's list and clears the driver of the trip.
     * @param trip The trip to be removed.
     */
    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Checks if two trips share any common stops.
     * @param trip1 The first trip to check.
     * @param trip2 The second trip to check.
     * @return true if any stop station is shared between the two trips, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
    }

    /**
     * Validates if a new trip can be posted without time conflicts.
     * @param newTrip The trip to validate.
     * @return true if the trip can be posted without conflicts, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        // Validate trip times
        if (newTrip.getDepartureDateTime().isAfter(newTrip.getArrivalDateTime()) || 
            newTrip.getDepartureDateTime().equals(newTrip.getArrivalDateTime())) {
            return false;
        }
        
        // Check for time conflicts with existing trips
        for (Trip existingTrip : trips) {
            if (existingTrip.overlapsWith(newTrip)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a customer in the system.
 */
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

    /**
     * Adds a booking to the customer's list and sets the customer of the booking.
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Removes a booking from the customer's list and clears the customer of the booking.
     * @param booking The booking to remove.
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Calculates total reward points earned in a given month.
     * @param currentMonth The target month in "yyyy-MM" format.
     * @return Total reward points earned in the month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !membershipPackage.hasPointsReward()) {
            return 0;
        }
        
        YearMonth targetMonth = YearMonth.parse(currentMonth, DateTimeFormatter.ofPattern("yyyy-MM"));
        int totalPoints = 0;
        
        for (Booking booking : bookings) {
            YearMonth bookingMonth = YearMonth.from(booking.getBookingDateTime());
            if (bookingMonth.equals(targetMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }
}

/**
 * Represents a trip in the system.
 */
 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private Driver driver;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    // Getters and Setters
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

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Adds a stop to the trip.
     * @param stop The stop to add.
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Removes a stop from the trip.
     * @param stop The stop to remove.
     */
    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    /**
     * Adds a booking to the trip.
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
    }

    /**
     * Removes a booking from the trip.
     * @param booking The booking to remove.
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setTrip(null);
    }

    /**
     * Calculates the number of available seats on the trip.
     * @return The number of available seats.
     */
    public int getAvailableSeats() {
        int bookedSeats = bookings.stream().mapToInt(Booking::getNumberOfSeats).sum();
        return numberOfSeats - bookedSeats;
    }

    /**
     * Gets the set of stop stations for the trip.
     * @return Set of stop station names.
     */
    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Checks if the trip overlaps with another trip in time.
     * @param other The other trip to check against.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip other) {
        return this.departureDateTime.isBefore(other.arrivalDateTime) &&
               other.departureDateTime.isBefore(this.arrivalDateTime);
    }

    /**
     * Computes the discounted price for the trip based on customer membership and booking time.
     * @param customer The customer making the booking.
     * @param bookingTime The time the booking is made.
     * @return The discounted price if eligible, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, LocalDateTime bookingTime) {
        if (customer.getMembershipPackage() != null && 
            customer.getMembershipPackage().hasDiscountReward() &&
            bookingTime.isBefore(departureDateTime.minusHours(24))) {
            double discounted = price * 0.8;
            return Math.round(discounted * 10) / 10.0;
        }
        return price;
    }
}

/**
 * Represents a stop in a trip.
 */
 class Stop {
    private String stopStation;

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
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private LocalDateTime bookingDateTime;

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public LocalDateTime getBookingDateTime() {
        return bookingDateTime;
    }

    public void setBookingDateTime(LocalDateTime bookingDateTime) {
        this.bookingDateTime = bookingDateTime;
    }

    /**
     * Validates booking eligibility and updates trip if valid.
     * @return true if eligible and booked, false otherwise.
     */
    public boolean validateAndBook() {
        if (!isEligible()) {
            return false;
        }
        trip.addBooking(this);
        customer.addBooking(this);
        return true;
    }

    /**
     * Checks booking eligibility.
     * @return true if booking is eligible, false otherwise.
     */
    private boolean isEligible() {
        if (trip == null) {
            return false;
        }
        if (trip.getAvailableSeats() < numberOfSeats) {
            return false;
        }
        if (bookingDateTime.isAfter(trip.getDepartureDateTime().minusHours(2)) || 
            bookingDateTime.equals(trip.getDepartureDateTime().minusHours(2))) {
            return false;
        }
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking != this && 
                existingBooking.getTrip().getDepartureDateTime().toLocalDate().equals(trip.getDepartureDateTime().toLocalDate()) &&
                existingBooking.getTrip().overlapsWith(trip)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a membership package with rewards.
 */
 class MembershipPackage {
    private List<Award> awards = new ArrayList<>();

    public List<Award> getAwards() {
        return awards;
    }

    public void setAwards(List<Award> awards) {
        this.awards = awards;
    }

    /**
     * Checks if the membership includes a points reward.
     * @return true if points reward is included, false otherwise.
     */
    public boolean hasPointsReward() {
        return awards.contains(Award.POINTS);
    }

    /**
     * Checks if the membership includes a discount reward.
     * @return true if discount reward is included, false otherwise.
     */
    public boolean hasDiscountReward() {
        return awards.contains(Award.DISCOUNTS);
    }
}

/**
 * Represents the types of rewards available.
 */
 enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}