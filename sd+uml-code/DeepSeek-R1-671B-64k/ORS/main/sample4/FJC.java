import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.stream.Collectors;

abstract class User {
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
     * Check if two indirect trips by this driver share any common stops.
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if any stop station is shared between the two trips
     * @throws IllegalArgumentException if either trip is null
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) {
            throw new IllegalArgumentException("Trips cannot be null");
        }
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
        Set<String> stopStations1 = trip1.getStopStations();
        Set<String> stopStations2 = trip2.getStopStations();
        return stopStations1.stream().anyMatch(stopStations2::contains);
    }

    /**
     * Validate if a new trip can be posted by this driver without time conflicts.
     * @param newTrip The new trip to be validated
     * @return true if there are no time conflicts with existing trips
     * @throws IllegalArgumentException if newTrip is null or time is invalid
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }
        if (newTrip.getDepartureDateTime().isAfter(newTrip.getArrivalDateTime()) ||
            newTrip.getDepartureDateTime().equals(newTrip.getArrivalDateTime())) {
            return false;
        }
        return trips.stream().noneMatch(existingTrip -> 
            existingTrip.isTimeConflicting(
                newTrip.getDepartureDateTime(), 
                newTrip.getArrivalDateTime()
            )
        );
    }

    // Helper method to add trip maintaining bidirectional relationship
    public void addTrip(Trip trip) {
        if (trip != null && !trips.contains(trip)) {
            trips.add(trip);
            trip.setDriver(this);
        }
    }

    // Helper method to remove trip maintaining bidirectional relationship
    public void removeTrip(Trip trip) {
        if (trip != null && trips.contains(trip)) {
            trips.remove(trip);
            trip.setDriver(null);
        }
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
     * Calculate total reward points earned by this customer in the given month.
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total points earned (5 points per seat per eligible booking)
     * @throws DateTimeException if currentMonth format is invalid
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        YearMonth targetMonth;
        try {
            targetMonth = YearMonth.parse(currentMonth);
        } catch (DateTimeParseException e) {
            throw new DateTimeException("Invalid month format. Use yyyy-MM.");
        }
        
        if (membershipPackage == null || !Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            return 0;
        }
        
        return bookings.stream()
            .filter(booking -> {
                LocalDateTime bookingDate = booking.getBookingDateTime();
                YearMonth bookingMonth = YearMonth.from(bookingDate);
                return bookingMonth.equals(targetMonth);
            })
            .mapToInt(Booking::getNumberOfSeats)
            .map(seats -> seats * 5)
            .sum();
    }

    /**
     * Book a trip for this customer if eligible.
     * @param trip Trip to book
     * @param numberOfSeats Number of seats to book
     * @param bookingTime Time of booking (yyyy-MM-dd HH:mm format)
     * @return true if booking was successful
     * @throws IllegalArgumentException if parameters are invalid
     */
    public boolean bookTrip(Trip trip, int numberOfSeats, LocalDateTime bookingTime) {
        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }
        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Invalid number of seats");
        }
        if (bookingTime == null) {
            throw new IllegalArgumentException("Booking time cannot be null");
        }
        
        // Check eligibility
        if (trip.getAvailableSeats() < numberOfSeats) {
            return false;
        }
        
        if (!bookingTime.isBefore(trip.getDepartureDateTime().minusHours(2))) {
            return false;
        }
        
        LocalDate tripDate = trip.getDepartureDateTime().toLocalDate();
        boolean hasConflict = bookings.stream()
            .map(Booking::getTrip)
            .filter(t -> t.getDepartureDateTime().toLocalDate().equals(tripDate))
            .anyMatch(existingTrip -> existingTrip.overlapsWith(trip));
        
        if (hasConflict) {
            return false;
        }
        
        // Create and add booking
        Booking newBooking = new Booking();
        newBooking.setCustomer(this);
        newBooking.setTrip(trip);
        newBooking.setNumberOfSeats(numberOfSeats);
        newBooking.setBookingDateTime(bookingTime);
        
        bookings.add(newBooking);
        trip.getBookings().add(newBooking);
        return true;
    }

    // Helper method to add booking
    public void addBooking(Booking booking) {
        if (booking != null && !bookings.contains(booking)) {
            bookings.add(booking);
            booking.setCustomer(this);
        }
    }

    // Helper method to remove booking
    public void removeBooking(Booking booking) {
        if (booking != null && bookings.contains(booking)) {
            bookings.remove(booking);
            booking.setCustomer(null);
        }
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Driver driver;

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

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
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

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Calculate available seats in this trip.
     * @return Number of available seats
     */
    public int getAvailableSeats() {
        int bookedSeats = bookings.stream()
            .mapToInt(Booking::getNumberOfSeats)
            .sum();
        return totalSeats - bookedSeats;
    }

    /**
     * Compute discounted price for a booking.
     * @param customer Customer making booking
     * @param bookingTime Time of booking
     * @return Final price after discount (if applicable), rounded to 1 decimal
     */
    public double calculateDiscountedPrice(Customer customer, LocalDateTime bookingTime) {
        boolean isEligible = customer.getMembershipPackage() != null && 
                            Duration.between(bookingTime, departureDateTime).toHours() >= 24;
        
        if (isEligible) {
            double discountedPrice = price * 0.8;
            return Math.round(discountedPrice * 10) / 10.0;
        }
        return price;
    }

    /**
     * Check if this trip overlaps with another trip.
     * @param other Other trip to check
     * @return true if time periods overlap (excluding adjacent boundaries)
     */
    public boolean overlapsWith(Trip other) {
        return this.departureDateTime.isBefore(other.arrivalDateTime) && 
               other.departureDateTime.isBefore(this.arrivalDateTime);
    }

    /**
     * Check time conflict between this trip and given time range.
     * @param newDeparture Start of new time period
     * @param newArrival End of new time period
     * @return true if time periods conflict
     */
    public boolean isTimeConflicting(LocalDateTime newDeparture, LocalDateTime newArrival) {
        return this.departureDateTime.isBefore(newArrival) && 
               newDeparture.isBefore(this.arrivalDateTime);
    }

    /**
     * Get unique stop stations in this trip.
     * @return Set of stop station names
     */
    public Set<String> getStopStations() {
        return stops.stream()
            .map(Stop::getStopStation)
            .collect(Collectors.toSet());
    }

    // Helper methods for bidirectional relationships
    public void addStop(Stop stop) {
        if (stop != null && !stops.contains(stop)) {
            stops.add(stop);
            stop.setTrip(this);
        }
    }

    public void removeStop(Stop stop) {
        if (stop != null && stops.contains(stop)) {
            stops.remove(stop);
            stop.setTrip(null);
        }
    }

    public void addBooking(Booking booking) {
        if (booking != null && !bookings.contains(booking)) {
            bookings.add(booking);
            booking.setTrip(this);
        }
    }

    public void removeBooking(Booking booking) {
        if (booking != null && bookings.contains(booking)) {
            bookings.remove(booking);
            booking.setTrip(null);
        }
    }
}

class Stop {
    private String stopStation;
    private Trip trip;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }
}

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
}

class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK, DISCOUNTS, POINTS
}