import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

 class Station {
    private String id;
    private String name;

public Station() {
    }
    public Station(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Station)) return false;
        Station station = (Station) o;
        return id.equals(station.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

 class Stop {
    private Station station;

public Stop() {
    }
    public Stop(Station station) {
        this.station = station;
    }

    // Getters and setters
    public Station getStation() { return station; }
    public void setStation(Station station) { this.station = station; }
}

 class Membership {
    private String id;
    private User user;
    private boolean hasPointsReward;

public Membership() {
    }
    public Membership(String id, boolean hasPointsReward) {
        this.id = id;
        this.hasPointsReward = hasPointsReward;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public boolean hasPointsReward() { return hasPointsReward; }
    public void setHasPointsReward(boolean hasPointsReward) { 
        this.hasPointsReward = hasPointsReward; 
    }
}

 class Trip {
    private String id;
    private Station departureStation;
    private Station arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private User driver;

    public Trip(String id, Station departureStation, Station arrivalStation, 
                int totalSeats, LocalDateTime departureTime, 
                LocalDateTime arrivalTime, double price) {
        this.id = id;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    // Getters and setters
public Trip() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Station getDepartureStation() { return departureStation; }
    public void setDepartureStation(Station departureStation) { this.departureStation = departureStation; }
    public Station getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(Station arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }

    /**
     * Adds a stop to the trip and maintains bidirectional relationship
     * @param stop Stop to add to the trip
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Removes a stop from the trip
     * @param stop Stop to remove from the trip
     */
    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    /**
     * Checks if this trip overlaps in time with another trip
     * @param other The other trip to check against
     * @return true if time periods overlap (excluding adjacent boundaries)
     */
    public boolean overlapsWith(Trip other) {
        return this.departureTime.isBefore(other.arrivalTime) && 
               other.departureTime.isBefore(this.arrivalTime);
    }

    /**
     * Checks if two indirect trips share any common stops
     * @param otherTrip The other trip to compare
     * @return true if any stop station is shared between trips
     * @throws IllegalArgumentException if either trip has no stops
     */
    public boolean hasCommonStopWith(Trip otherTrip) {
        if (this.stops.isEmpty() || otherTrip.stops.isEmpty()) {
            throw new IllegalArgumentException("Both trips must have at least one stop");
        }
        
        if (!this.driver.equals(otherTrip.driver)) {
            return false;
        }
        
        Set<Station> thisStations = this.stops.stream()
            .map(Stop::getStation)
            .collect(Collectors.toSet());
            
        Set<Station> otherStations = otherTrip.stops.stream()
            .map(Stop::getStation)
            .collect(Collectors.toSet());
            
        return thisStations.stream().anyMatch(otherStations::contains);
    }
}

 class Booking {
    private String id;
    private Trip trip;
    private User customer;
    private int seatsBooked;
    private LocalDateTime bookingTime;
    private double bookedPricePerSeat;
    private boolean hadMembershipAtBooking;

    public Booking(String id, Trip trip, User customer, int seatsBooked, 
                   LocalDateTime bookingTime) {
        this.id = id;
        this.trip = trip;
        this.customer = customer;
        this.seatsBooked = seatsBooked;
        this.bookingTime = bookingTime;
        this.bookedPricePerSeat = trip.getPrice();
        this.hadMembershipAtBooking = (customer.getMembership() != null);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public double getBookedPricePerSeat() { return bookedPricePerSeat; }
    public void setBookedPricePerSeat(double bookedPricePerSeat) { this.bookedPricePerSeat = bookedPricePerSeat; }
    public boolean hadMembershipAtBooking() { return hadMembershipAtBooking; }
    public void setHadMembershipAtBooking(boolean hadMembershipAtBooking) { this.hadMembershipAtBooking = hadMembershipAtBooking; }

    /**
     * Computes final price after applying discount if eligible
     * @return Final price (1 decimal place) or original price if not eligible
     */
    public double computeFinalPrice() {
        double originalPrice = bookedPricePerSeat * seatsBooked;
        
        if (hadMembershipAtBooking) {
            LocalDateTime discountDeadline = trip.getDepartureTime().minusHours(24);
            if (bookingTime.isBefore(discountDeadline) || bookingTime.equals(discountDeadline)) {
                double discount = 0.2 * originalPrice;
                double finalPrice = originalPrice - discount;
                return Math.round(finalPrice * 10) / 10.0;
            }
        }
        return originalPrice;
    }
}

 class User {
    private String id;
    private String email;
    private String phone;
    private Membership membership;
    private List<Trip> tripsAsDriver = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Trip> getTripsAsDriver() { return tripsAsDriver; }
    public void setTripsAsDriver(List<Trip> tripsAsDriver) { this.tripsAsDriver = tripsAsDriver; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }

    /**
     * Adds a trip and maintains bidirectional relationship
     * @param trip Trip to add as driver
     */
    public void addTripAsDriver(Trip trip) {
        tripsAsDriver.add(trip);
        trip.setDriver(this);
    }

    /**
     * Removes a trip and maintains bidirectional relationship
     * @param trip Trip to remove
     */
    public void removeTripAsDriver(Trip trip) {
        tripsAsDriver.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Adds a booking and maintains bidirectional relationship
     * @param booking Booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setCustomer(this);
    }

    /**
     * Removes a booking and maintains bidirectional relationship
     * @param booking Booking to remove
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setCustomer(null);
    }

    /**
     * Validates booking eligibility and updates available seats
     * @param trip Trip to book
     * @param numSeats Number of seats to book
     * @param bookingTime Booking creation time
     * @return true if booking is valid and seats are updated
     */
    public boolean validateBookingEligibility(Trip trip, int numSeats, LocalDateTime bookingTime) {
        // Check seat availability
        if (trip.getAvailableSeats() < numSeats) {
            return false;
        }
        
        // Check booking time constraint (must be >2 hours before departure)
        LocalDateTime minBookingTime = trip.getDepartureTime().minusHours(2);
        if (!bookingTime.isBefore(minBookingTime)) {
            return false;
        }
        
        // Check for overlapping trips
        for (Booking existingBooking : bookings) {
            Trip existingTrip = existingBooking.getTrip();
            if (existingTrip.equals(trip)) continue;
            
            if (existingTrip.overlapsWith(trip)) {
                return false;
            }
        }
        
        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - numSeats);
        return true;
    }

    /**
     * Calculates monthly reward points
     * @param year Target year
     * @param month Target month (1-12)
     * @return Total points earned (5 points per booked seat)
     * @throws IllegalStateException if user doesn't have points reward membership
     */
    public int computeMonthlyRewardPoints(int year, int month) {
        if (membership == null || !membership.hasPointsReward()) {
            throw new IllegalStateException("User doesn't have points reward membership");
        }
        
        return bookings.stream()
            .filter(b -> isInTargetMonth(b.getBookingTime(), year, month))
            .mapToInt(Booking::getSeatsBooked)
            .map(seats -> seats * 5)
            .sum();
    }
    
    private boolean isInTargetMonth(LocalDateTime date, int year, int month) {
        return date.getYear() == year && date.getMonthValue() == month;
    }

    /**
     * Validates new trip posting feasibility
     * @param newTrip Trip to validate
     * @return true if no time conflicts exist
     * @throws IllegalArgumentException if trip times are invalid
     */
    public boolean validateTripPostingFeasibility(Trip newTrip) {
        // Validate trip times
        if (!newTrip.getDepartureTime().isBefore(newTrip.getArrivalTime())) {
            throw new IllegalArgumentException("Departure must be before arrival");
        }
        
        // Check for overlapping trips
        return tripsAsDriver.stream()
            .noneMatch(existingTrip -> newTrip.overlapsWith(existingTrip));
    }
}
/*=== COMPILE LOG ===
2025-06-30 21:16:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
