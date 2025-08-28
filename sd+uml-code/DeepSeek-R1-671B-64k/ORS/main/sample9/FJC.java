import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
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

    /**
     * Add a trip to driver's list maintaining bidirectional relationship
     * @param trip Trip to add
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    /**
     * Check if two indirect trips share common stops
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if trips share any common stops, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) return false;
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) return false;
        
        return trip1.getStopStations().stream()
            .anyMatch(stop -> trip2.getStopStations().contains(stop));
    }

    /**
     * Validate if a new trip can be posted without time conflicts
     * @param newTrip Trip to validate
     * @return true if new trip has valid times and no conflicts with existing trips
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) return false;
        
        LocalDateTime departure = newTrip.getDepartureDateTime();
        LocalDateTime arrival = newTrip.getArrivalDateTime();
        
        // Validate trip times
        if (departure == null || arrival == null || !departure.isBefore(arrival)) {
            return false;
        }
        
        // Check conflicts with existing trips
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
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

    /**
     * Add a booking maintaining bidirectional relationships
     * @param booking Booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Book seats on a trip after validating eligibility
     * @param trip Trip to book
     * @param numberOfSeats Number of seats to reserve
     * @param bookingTimeStr Booking time (yyyy-MM-dd HH:mm)
     * @return true if booking was successful, false otherwise
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, String bookingTimeStr) {
        // Validate booking eligibility
        Booking booking = new Booking();
        booking.setTrip(trip);
        booking.setNumberOfSeats(numberOfSeats);
        booking.setBookingTime(bookingTimeStr);
        booking.setCustomer(this);
        
        if (!booking.isBookingEligible()) {
            return false;
        }
        
        // Update trip seats
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
        
        // Add booking to customer and trip
        this.addBooking(booking);
        trip.addBooking(booking);
        return true;
    }

    /**
     * Calculate monthly reward points for eligible bookings
     * @param currentMonth Target month in yyyy-MM format
     * @return Total reward points earned in the month
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || 
            !membershipPackage.hasAward(Award.POINTS)) {
            return 0;
        }
        
        return bookings.stream()
            .filter(booking -> booking.getBookingMonth().equals(currentMonth))
            .mapToInt(booking -> booking.getNumberOfSeats() * 5)
            .sum();
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private String departureTime; // yyyy-MM-dd HH:mm
    private String arrivalTime;   // yyyy-MM-dd HH:mm
    private double price;
    private Driver driver;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    // Getters and setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { 
        this.departureStation = departureStation; 
    }
    
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { 
        this.arrivalStation = arrivalStation; 
    }
    
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { 
        this.numberOfSeats = numberOfSeats; 
    }
    
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { 
        this.departureTime = departureTime; 
    }
    
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { 
        this.arrivalTime = arrivalTime; 
    }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { 
        this.price = price; 
    }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { 
        this.driver = driver; 
    }
    
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { 
        this.stops = stops; 
    }
    
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { 
        this.bookings = bookings; 
    }

    /**
     * Add stop maintaining bidirectional relationship
     * @param stop Stop to add
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Add booking maintaining bidirectional relationship
     * @param booking Booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Get all unique stop stations
     * @return Set of stop station names
     */
    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Check if new time conflicts with existing trip period
     * @param newDeparture New departure time (yyyy-MM-dd HH:mm)
     * @param newArrival New arrival time (yyyy-MM-dd HH:mm)
     * @return true if time periods conflict, false otherwise
     */
    public boolean isTimeConflicting(String newDeparture, String newArrival) {
        try {
            LocalDateTime existingStart = getDepartureDateTime();
            LocalDateTime existingEnd = getArrivalDateTime();
            LocalDateTime newStart = parseDateTime(newDeparture);
            LocalDateTime newEnd = parseDateTime(newArrival);
            
            return newStart.isBefore(existingEnd) && 
                   existingStart.isBefore(newEnd);
        } catch (Exception e) {
            return true; // Invalid times are considered conflicting
        }
    }

    /**
     * Calculate discounted price for customers with valid membership
     * @param customer Customer making booking
     * @param bookingTimeStr Booking time (yyyy-MM-dd HH:mm)
     * @return Final price after discount (1 decimal) or original price
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTimeStr) {
        LocalDateTime bookingTime = parseDateTime(bookingTimeStr);
        LocalDateTime departure = getDepartureDateTime();
        
        // Validate discount conditions
        if (customer == null || 
            customer.getMembershipPackage() == null ||
            ChronoUnit.HOURS.between(bookingTime, departure) < 24) {
            return price;
        }
        
        double discounted = price * 0.8;
        return Math.round(discounted * 10) / 10.0;
    }

    // Helper method to parse datetime
    private LocalDateTime parseDateTime(String dateTimeStr) {
        return LocalDateTime.parse(dateTimeStr, 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
    
    // Get departure as LocalDateTime
    private LocalDateTime getDepartureDateTime() {
        return parseDateTime(departureTime);
    }
    
    // Get arrival as LocalDateTime
    private LocalDateTime getArrivalDateTime() {
        return parseDateTime(arrivalTime);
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
    private String bookingTime; // yyyy-MM-dd HH:mm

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

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }
    
    /**
     * Get booking month in yyyy-MM format
     * @return Month string representation
     */
    public String getBookingMonth() {
        return bookingTime.substring(0, 7);
    }

    /**
     * Validate booking eligibility based on system rules
     * @return true if booking meets all criteria, false otherwise
     */
    public boolean isBookingEligible() {
        if (trip == null || customer == null) return false;
        
        // Check seat availability
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        
        // Parse booking and departure times
        LocalDateTime bookingTime = parseDateTime(this.bookingTime);
        LocalDateTime departure = trip.getDepartureDateTime();
        
        // Check booking time constraint
        if (!bookingTime.isBefore(departure.minusHours(2))) {
            return false;
        }
        
        // Check for overlapping bookings
        return customer.getBookings().stream()
            .filter(b -> !b.equals(this)) // Exclude current booking
            .filter(b -> b.getTrip() != null)
            .noneMatch(b -> hasTimeConflict(b.getTrip()));
    }
    
    /**
     * Check if booking has time conflict with another trip
     * @param otherTrip Trip to compare against
     * @return true if time periods overlap on same day
     */
    private boolean hasTimeConflict(Trip otherTrip) {
        if (otherTrip == null) return false;
        
        LocalDateTime thisDeparture = trip.getDepartureDateTime();
        LocalDateTime otherDeparture = otherTrip.getDepartureDateTime();
        
        // Check same day
        if (!thisDeparture.toLocalDate().equals(otherDeparture.toLocalDate())) {
            return false;
        }
        
        // Check time overlap
        return trip.isTimeConflicting(
            otherTrip.getDepartureTime(), 
            otherTrip.getArrivalTime()
        );
    }
    
    // Helper to parse datetime
    private LocalDateTime parseDateTime(String dateTimeStr) {
        return LocalDateTime.parse(dateTimeStr, 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}

 class MembershipPackage {
    private List<Award> awards = new ArrayList<>();

    public List<Award> getAwards() {
        return awards;
    }

    public void setAwards(List<Award> awards) {
        this.awards = awards;
    }
    
    /**
     * Check if package contains specific award type
     * @param award Award type to check
     * @return true if package includes award
     */
    public boolean hasAward(Award award) {
        return awards.contains(award);
    }
}

 enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}