import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

 class User {
    private String id;
    private String email;
    private String phoneNumber;
    
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phonenumber = phoneNumber;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phonenumber; }
    public void setPhoneNumber(String phonenumber) { this.phonenumber = phonenumber; }
}

 class Driver extends User {
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean canPostTrip(Trip newTrip) {
        // Simple check for now: newTrip must have valid time
        if (newTrip.getDepartureDate() == null || newTrip.getArrivalDate() == null) {
            return false;
        }
        if (newTrip.getDepartureTime().compareTo(newTrip.getArrivalTime()) < 0) {
            return false;
        }
        return true;
    }
}

 class Customer extends User {
    private MembershipPackage membershipPackage;
    
    public Customer(String id, String email, String phoneNumber, MembershipPackage membershipPackage) {
        super(id, email, phoneNumber);
        this.membershipPackage = membershipPackage;
    }
    
    public void computeMonthlyRewardPoints(String currentDate) {
        List<Booking> eligibleBookings = new ArrayList<>();
        for (Booking booking : getBookings()) {
            if (booking.isEligible() && isBookingInMonth(currentDate, booking.getBookingDate())) {
                eligibleBookings.add(booking);
            }
        }
        int totalPoints = 0;
        for (Booking booking : eligibleBookings) {
            totalPoints += 5 * booking.getNumberOfSeats();
        }
        setPoints(totalPoints);
    }
    
    public void bookTrip(Trip trip, int numberOfSeats) {
        Trip newTrip = new Trip();
        newTrip.setTrip(trip);
        newTrip.setNumberOfSeats(numberOfSeats);
        newTrip.setDepartureStation(trip.getDepartureStation());
        newTrip.setArrivalStation(trip.getArrivalStation());
        // Add booking logic here
    }
    
    @Override
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (!isMember() || !isBookingEligible(customer, bookingTime)) {
            return getPrice();
        }
        double price = getPrice();
        double discount = price * 0.2;
        return Math.round(price - discount);
    }
    
    public int computeMonthlyPoints(String currentDate, String currentMonth) {
        // Implementation for points calculation
        return 0;
    }
}

 class Trip {
    private Stop[] stops;
    
    public Trip(String departureStation, String arrivalStation, int numberOfSeats, Date departureDate, String departureTime, String arrivalTime, double price, Date bookingDate, List<Booking> bookings) {
        super();
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookingDate = bookingDate;
        this.stops = new Stop[]{};
        if (stops != null) {
            this.stops = stops.toArray(new Stop[0]);
        }
    }
    
    @Override
    public boolean calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (!isMember() || !isBookingEligible(customer, bookingTime)) {
            return price;
        }
        double price = price * 0.8;
        return Math.round(price);
    }
    
    @Override
    public int calculateMonthlyPoints(Customer customer, String currentDate) {
        // Implementation for points calculation
        return 0;
    }
    
    public void bookSeats(int seats) {
        // Update seat availability
    }
    
    public boolean overlapsWith(Trip trip) {
        // Check for overlapping time periods
        return false;
    }
    
    // Other methods...
}

 class Stop {
    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

 class Booking {
    private int numberOfSeats;
    
    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        super();
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }
    
    @Override
    public boolean isBookingEligible() {
        // Check if customer can book
        return true;
    }
    
    public boolean overlapsWith(Trip trip) {
        // Check if trips share any stops
        return false;
    }
    
    public void updateTripSeats() {
        // Update seat availability
    }
}

 class MembershipPackage {
    private Award[] awards;
    
    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }
    
    public void setAwards(Award[] awards) { this.awards = awards; }
}

// Example method implementations for time comparison
 class Trip {
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Implementation
        return false;
    }
    
    // Other helper methods...
}