import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getId() {
        return ID;
    }

    public void setId(String ID) {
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
     * Check if two indirect trips share any common stops.
     * @param trip1 The first trip to compare
     * @param trip2 The second trip to compare
     * @return true if any stop station is shared between trips, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) return false;
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) return false;
        
        Set<String> trip1Stops = trip1.getStopStations();
        return trip2.getStops().stream()
                     .map(Stop::getStopStation)
                     .anyMatch(trip1Stops::contains);
    }

    /**
     * Validate feasibility of posting a new trip for this driver.
     * @param newTrip The new trip to be posted
     * @return true if no time conflicts exist with existing trips, false otherwise
     * @throws IllegalArgumentException if trip timing is invalid (departure >= arrival)
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) return false;
        if (!newTrip.getDepartureDateTime().isBefore(newTrip.getArrivalDateTime())) {
            throw new IllegalArgumentException("Departure time must be before arrival time");
        }

        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(
                newTrip.getDepartureDateTime(), 
                newTrip.getArrivalDateTime()
            )) {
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
     * Book a trip for this customer after validating eligibility.
     * @param trip The trip to book
     * @param numberOfSeats Number of seats to book
     * @param bookingTime Booking time in "yyyy-MM-dd HH:mm" format
     * @return true if booking was successful, false otherwise
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, String bookingTime) {
        Booking booking = new Booking(this, trip, numberOfSeats, bookingTime);
        if (booking.isBookingEligible()) {
            trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
            addBooking(booking);
            trip.addBooking(booking);
            return true;
        }
        return false;
    }

    /**
     * Compute total reward points earned in the specified month.
     * @param targetMonth Target month in "yyyy-MM" format
     * @return Total points earned (5 points per seat per eligible booking)
     */
    public int computeMonthlyRewardPoints(String targetMonth) {
        if (membershipPackage == null || 
            !membershipPackage.hasAward(Award.POINTS)) {
            return 0;
        }

        return bookings.stream()
                .filter(b -> b.isInMonth(targetMonth))
                .mapToInt(Booking::getNumberOfSeats)
                .map(seats -> seats * 5)
                .sum();
    }

    /**
     * Check if customer has time-overlapping trips on the same day as a new trip.
     * @param newTrip The trip to check for conflicts
     * @return true if overlapping trip exists, false otherwise
     */
    private boolean hasOverlappingTripOnSameDay(Trip newTrip) {
        LocalDate newTripDate = newTrip.getDepartureDateTime().toLocalDate();
        return bookings.stream()
                .map(Booking::getTrip)
                .filter(t -> !t.equals(newTrip)) // Skip same trip
                .filter(t -> t.getDepartureDateTime().toLocalDate().equals(newTripDate))
                .anyMatch(t -> t.isTimeConflicting(
                        newTrip.getDepartureDateTime(),
                        newTrip.getArrivalDateTime()
                ));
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

    // Getters and Setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(LocalDateTime departureDateTime) { 
        this.departureDateTime = departureDateTime; 
    }
    
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) { 
        this.arrivalDateTime = arrivalDateTime; 
    }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    /**
     * Check if a time period conflicts with this trip's schedule.
     * @param newDeparture Start of time period
     * @param newArrival End of time period
     * @return true if time periods overlap (adjacent times allowed), false otherwise
     */
    public boolean isTimeConflicting(LocalDateTime newDeparture, LocalDateTime newArrival) {
        return newDeparture.isBefore(arrivalDateTime) && 
               newArrival.isAfter(departureDateTime);
    }

    /**
     * Get all unique stop stations in this trip.
     * @return Set of stop station names
     */
    public Set<String> getStopStations() {
        return stops.stream()
                    .map(Stop::getStopStation)
                    .collect(Collectors.toSet());
    }

    /**
     * Calculate discounted price for a customer's booking.
     * @param customer Customer making the booking
     * @param bookingTime Booking time in "yyyy-MM-dd HH:mm" format
     * @return Final price after discount (rounded to 1 decimal) or original price
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer == null || customer.getMembershipPackage() == null || 
            !customer.getMembershipPackage().hasAward(Award.DISCOUNTS)) {
            return price;
        }

        LocalDateTime bookingDateTime = LocalDateTime.parse(
            bookingTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );
        long hoursBefore = ChronoUnit.HOURS.between(
            bookingDateTime, departureDateTime
        );

        if (hoursBefore < 24) {
            return price;
        }

        double discountedPrice = price * 0.8;
        return Math.round(discountedPrice * 10) / 10.0;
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

    public Booking(Customer customer, Trip trip, int numberOfSeats, String bookingTime) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDateTime = LocalDateTime.parse(
            bookingTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );
    }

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
     * Check if booking date falls within a specific month.
     * @param targetMonth Target month in "yyyy-MM" format
     * @return true if booking is in target month, false otherwise
     */
    public boolean isInMonth(String targetMonth) {
        String bookingMonth = bookingDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM"));
        return bookingMonth.equals(targetMonth);
    }

    /**
     * Validate booking eligibility based on system requirements.
     * @return true if booking is eligible, false otherwise
     */
    public boolean isBookingEligible() {
        if (trip == null) return false;
        if (trip.getNumberOfSeats() < numberOfSeats) return false;
        
        long minutesBefore = ChronoUnit.MINUTES.between(
            bookingDateTime, trip.getDepartureDateTime()
        );
        if (minutesBefore <= 120) return false; // Must be >2 hours before
        
        return !customer.hasOverlappingTripOnSameDay(trip);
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

    public void addAward(Award award) {
        awards.add(award);
    }

    public void removeAward(Award award) {
        awards.remove(award);
    }

    public boolean hasAward(Award target) {
        return awards.contains(target);
    }
}

 enum Award {
    CASHBACK, DISCOUNTS, POINTS
}