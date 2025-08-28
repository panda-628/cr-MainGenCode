import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.time.YearMonth;

enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getId() { return ID; }
    public void setId(String ID) { this.ID = ID; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

class MembershipPackage {
    private List<Award> awards;

    public List<Award> getAwards() { return awards; }
    public void setAwards(List<Award> awards) { this.awards = awards; }
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    public List<Booking> getBookings() { return bookings; }

    /**
     * Calculate total reward points earned in a given month.
     * Precondition: Customer must have a membership with POINTS reward
     * 
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total points earned (5 points per seat per eligible booking)
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || 
            !membershipPackage.getAwards().contains(Award.POINTS)) {
            return 0;
        }

        return bookings.stream()
            .filter(b -> b.getBookingTime() != null && 
                         b.getBookingTime().startsWith(currentMonth))
            .mapToInt(Booking::getNumberOfSeats)
            .map(seats -> seats * 5)
            .sum();
    }

    public MembershipPackage getMembershipPackage() { return membershipPackage; }
    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

class Stop {
    private String stopStation;

    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

class Trip {
    private String departure;
    private String arrival;
    private int numberOfSeats;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
        booking.getCustomer().addBooking(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setTrip(null);
        booking.getCustomer().removeBooking(booking);
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    /**
     * Calculate discounted price based on membership and booking time
     * 
     * @param customer Booking customer
     * @param bookingTime Booking time (yyyy-MM-dd HH:mm)
     * @return Discounted price (20% off) if eligible, otherwise original price
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() == null ||
            !customer.getMembershipPackage().getAwards().contains(Award.DISCOUNTS)) {
            return price;
        }

        LocalDateTime departureTime = parseDateTime(departure);
        LocalDateTime bookTime = parseDateTime(bookingTime);
        Duration duration = Duration.between(bookTime, departureTime);
        
        if (duration.toHours() >= 24) {
            return Math.round(price * 0.8 * 10) / 10.0;
        }
        return price;
    }

    /**
     * Check if new trip time conflicts with existing trips
     * 
     * @param newDeparture New departure time (yyyy-MM-dd HH:mm)
     * @param newArrival New arrival time (yyyy-MM-dd HH:mm)
     * @return true if time conflict exists, false otherwise
     */
    public boolean isTimeConflicting(String newDeparture, String newArrival) {
        LocalDateTime newDep = parseDateTime(newDeparture);
        LocalDateTime newArr = parseDateTime(newArrival);
        
        for (Trip existing : driver.getTrips()) {
            if (existing == this) continue;
            
            LocalDateTime eDep = parseDateTime(existing.getDeparture());
            LocalDateTime eArr = parseDateTime(existing.getArrival());
            
            if (newDep.isBefore(eArr) && eDep.isBefore(newArr)) {
                return true;
            }
        }
        return false;
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    private LocalDateTime parseDateTime(String datetime) {
        return LocalDateTime.parse(datetime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    // Getters and Setters
    public String getDeparture() { return departure; }
    public void setDeparture(String departure) { this.departure = departure; }
    public String getArrival() { return arrival; }
    public void setArrival(String arrival) { this.arrival = arrival; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Booking> getBookings() { return bookings; }
    public List<Stop> getStops() { return stops; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private String bookingTime;

    /**
     * Validate booking eligibility
     * Eligibility:
     * - Trip exists and has enough seats
     * - Booking time >= 2 hours before departure
     * - No time conflicts with existing bookings
     * 
     * @return true if eligible (seats updated), false otherwise
     */
    public boolean validateBookingEligibility() {
        // Trip existence and seat check
        if (trip == null || 
            trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }

        // Booking time validation
        LocalDateTime departureTime = parseDateTime(trip.getDeparture());
        LocalDateTime bookTime = parseDateTime(bookingTime);
        Duration duration = Duration.between(bookTime, departureTime);
        if (duration.toHours() <= 2) { // Excludes exactly 2 hours
            return false;
        }

        // Time conflict check
        for (Booking existing : customer.getBookings()) {
            if (existing == this) continue;
            
            Trip existingTrip = existing.getTrip();
            if (existingTrip.getDeparture().substring(0, 10).equals(trip.getDeparture().substring(0, 10)) &&
                existing.overlapsWith(trip)) {
                return false;
            }
        }

        // Update available seats
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
        return true;
    }

    /**
     * Check if booking overlaps with another trip
     * 
     * @param otherTrip Trip to compare with
     * @return true if time periods overlap, false otherwise
     */
    public boolean overlapsWith(Trip otherTrip) {
        LocalDateTime thisDep = parseDateTime(trip.getDeparture());
        LocalDateTime thisArr = parseDateTime(trip.getArrival());
        LocalDateTime otherDep = parseDateTime(otherTrip.getDeparture());
        LocalDateTime otherArr = parseDateTime(otherTrip.getArrival());
        
        return thisDep.isBefore(otherArr) && otherDep.isBefore(thisArr);
    }

    private LocalDateTime parseDateTime(String datetime) {
        return LocalDateTime.parse(datetime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    // Getters and Setters
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Check if two indirect trips share any stops
     * 
     * @param trip1 First trip (must have stops)
     * @param trip2 Second trip (must have stops)
     * @return true if common stop exists, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }

        Set<String> stops1 = trip1.getStopStations();
        return trip2.getStopStations().stream().anyMatch(stops1::contains);
    }

    /**
     * Validate new trip posting feasibility
     * Preconditions:
     * - Driver exists
     * - Departure time < arrival time
     * 
     * @param newTrip Trip to validate
     * @return true if no time conflicts, false otherwise
     */
    public boolean canPostTrip(Trip newTrip) {
        LocalDateTime dep = newTrip.parseDateTime(newTrip.getDeparture());
        LocalDateTime arr = newTrip.parseDateTime(newTrip.getArrival());
        if (!dep.isBefore(arr)) {
            return false;
        }
        return !newTrip.isTimeConflicting(newTrip.getDeparture(), newTrip.getArrival());
    }

    public List<Trip> getTrips() { return trips; }
}