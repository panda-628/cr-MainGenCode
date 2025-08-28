// User class with necessary getters and setters
public abstract class User {
    private final String id;
    private final String email;
    private final String phone;

    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getPhone() {
        return phone;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void setPhone(String phone) {
        this.phone = phone;
    }
}

// Driver class extending User with methods for trips
 class Driver extends User {
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
    }

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = new HashSet<>(trip1.getStops());
        Set<String> trip2Stops = new HashSet<>(trip2.getStops());
        return trip1Stops.containsAny(trip2Stops);
    }
}

// Customer class with membership and booking methods
 class Customer extends User {
    private final MembershipPackage membershipPackage;

    public Customer(String id, String email, String phone, MembershipPackage membershipPackage) {
        super(id, email, phone);
        this.membershipPackage = membershipPackage;
    }

    @Override
    public Customer getCustomer() {
        return this;
    }

    @Override
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void computeMonthlyRewardPoints(String currentMonth) {
        // Implementation for calculating monthly reward points
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (isBookingEligible(booking) && hasMembership("points")) {
                int eligibleSeats = booking.getNumberOfSeats();
                totalPoints += eligibleSeats * 5;
            }
        }
        setMonthlyRewardPoints(totalPoints);
    }

    public int getMonthlyRewardPoints() {
        return getMonthlyRewardPoints; // Assuming this is a field
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        // Implementation for booking a trip
        if (isBookingEligible(trip, numberOfSeats)) {
            trip.bookSeats(numberOfSeats);
            updateTripSeats(trip);
        }
    }

    // Helper methods for Customer
    public boolean hasMembership(String packageType) {
        return membershipPackage.getAwards().contains(packageType);
    }

    public void setMembership(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

// Trip class with various booking-related methods
 class Trip {
    public Trip(String departureStation, String arrivalStation, int numberOfSeats, Date departureDate, String departureTime, String arrivalTime, double price, List<Booking> bookings, List<Stop> stops) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this bookings = bookings;
        this.stops = stops;
    }

    @Override
    public String getDepartureStation() {
        return departureStation;
    }

    @Override
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    // Similar for other getters and setters

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Calculate discounted price
        double price = price;
        if (customer.hasMembership("discounts") && isBookingEligible(trip, bookingTime)) {
            price *= 0.8;
            return Math.round(price * 10) / 10.0;
        }
        return price;
    }

    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        // Calculate monthly reward points
        int points = 0;
        for (Booking booking : getBookings()) {
            if (isBookingEligible(booking, currentMonth)) {
                points += 5 * booking.getNumberOfSeats();
            }
        }
        return points;
    }

    public void bookSeats(int num) {
        // Book seats on the trip
        if (num > 0 && num <= numberOfSeats()) {
            numberOfSeats -= num;
            updatePrice();
        }
    }

    public void confirmBooking(int seats) {
        // Confirm the booking
        if (seats > 0) {
            bookingSeats(seats);
        }
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Check for time conflicts
        for (Trip trip : getTrips()) {
            if (trip.isTimeConflicting(newDepartureTime, newArrivalTime)) {
                return true;
            }
        }
        return false;
    }

    // Helper methods
}

// Stop class with getter and setter
 class Stop {
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    @Override
    public String getStopStation() {
        return stopStation;
    }

    @Override
    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

// Booking class with methods for managing bookings
 class Booking {
    public Booking(String tripStation, Customer customer, Trip trip, Date bookingDate) {
        this.tripStation = tripStation;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
        this.numberOfSeats = trip.getNumberOfSeats();
    }

    @Override
    public String getNumberOfSeats() {
        return numberOfSeats;
    }

    @Override
    public void setNumberOfSeats(int numberOfSeats) {
        trip.setNumberOfSeats(numberOfSeats);
    }

    public boolean isBookingEligible() {
        // Check booking eligibility
        if (!trip.isExists()) {
            return false;
        }

        int availableSeats = trip.getNumberOfSeats();
        if (trip.isTimeConflicting(newBooking)) {
            return false;
        }

        return availableSeats >= numberOfSeats && !trip.isOverlappingTime(newBooking);
    }

    public boolean overlapsWith(Trip trip) {
        // Check if two trips overlap
        return trip.isTimeConflicting(this.booking);
    }

    public void updateTripSeats() {
        // Update trip seats
        trip.bookSeats(this.numberOfSeats);
    }
}

// MembershipPackage class with awards
 class MembershipPackage {
    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }

    @Override
    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

// Example Javadoc comments for methods
/**
 * Calculate the discounted price for a booking.
 * @param customer The customer making the booking.
 * @param bookingTime The time when the booking is being made.
 * @return The discounted price.
 */
public double calculateDiscountedPrice(Customer customer, String bookingTime) {
    // Implementation
}

/**
 * Calculate the monthly reward points for a customer.
 * @param customer The customer.
 * @param currentMonth The target month.
 * @return Total points.
 */
public int calculateMonthlyPoints(Customer customer, String currentMonth) {
    // Implementation
}

/**
 * Check if a booking is eligible based on trip and seat availability.
 * @param booking The booking.
 * @param seats The number of seats to book.
 * @return True if eligible.
 */
public boolean isBookingEligible(Trip trip, int seats) {
    // Implementation
}