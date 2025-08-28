// User class
public abstract class User {
    private String id;
    private String email;
    private String phone;
    
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phone; }
    public void setPhoneNumber(String phone) { this.phone = phone; }
}

// Driver class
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
        if (!newTrip.getDepartureDate().isBefore(newTrip.getArrivalDate())) {
            return false;
        }
        
        for (Trip trip : getTrips()) {
            if (isTimeConflicting(newTrip.getDepartureDate(), newTrip.getArrivalDate(), trip.getDepartureDate(), trip.getArrivalDate())) {
                return false;
            }
        }
        return true;
    }
}

// Customer class
class Customer extends User {
    private MembershipPackage membershipPackage;
    
    public Customer(User user, MembershipPackage package) {
        super(user.getId(), user.getEmail(), user.getPhone());
        this.membershipPackage = package;
    }
    
    public MembershipPackage getMembershipPackage() { return membershipPackage; }
    public void setMembershipPackage(MembershipPackage package) { this.membershipPackage = package; }
    
    public int computeMonthlyRewardPoints(String currentMonth) {
        int points = 0;
        for (Booking booking : getBookings()) {
            if (booking.isBookingEligible()) {
                points += booking.getNumberOfSeats() * 5;
            }
        }
        return points;
    }
    
    public void bookTrip(Trip trip, int seats) {
        if (!isEligibleToBook(trip, seats)) {
            return;
        }
        
        // Apply discount if applicable
        if (hasMembership() && isEligibleForDiscount(trip, seats)) {
            double discountedPrice = calculateDiscountedPrice(trip, seats);
            updateTripSeats(discountedPrice);
        } else {
            double price = trip.getPrice();
            updateTripSeats(price);
        }
    }
    
    private boolean isEligibleToBook(Trip trip, int seats) {
        return trip.hasAvailableSeats() >= seats;
    }
    
    private boolean hasMembership() {
        return getMembershipPackage() != null;
    }
    
    private boolean isEligibleForDiscount(Trip trip, int seats) {
        return getMembershipPackage().getAwards().contains(Award.DISCOUNTS) &&
               isBookingAtLeast24HoursBefore(trip.getDepartureDate(), seats);
    }
    
    private double calculateDiscountedPrice(Trip trip, int seats) {
        double price = trip.getPrice();
        return price * 0.8;
    }
    
    private boolean isBookingAtLeast24HoursBefore(Date departureDate, int seats) {
        return isBookingAtLeast24HoursBefore(departureDate, seats, getBookingDate());
    }
    
    private boolean isBookingAtLeast24HoursBefore(Date departure, int seats, Date bookingDate) {
        return (departure - bookingDate).days() >= -1;
    }
}

// Trip class
class Trip extends Object {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private Set<Stop> stops;
    
    public Trip(String departure, String arrival, int seats, Date dep, String depTime, String arrTime, double price, List<Booking> bookings, Set<Stop> stops) {
        super();
        this.departureStation = departure;
        this.arrivalStation = arrival;
        this.numberOfSeats = seats;
        this.departureDate = dep;
        this.departureTime = depTime;
        this.arrivalTime = arrTime;
        this.price = price;
        this.bookings = bookings;
        this.stops = stops;
    }
    
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departure) { this.departureStation = departure; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrival) { this.arrivalStation = arrival; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int seats) { this.numberOfSeats = seats; }
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departure) { this.departureDate = departure; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public boolean checkStopOverlap(Trip trip) {
        for (Stop stop : getStops()) {
            if (trip.getStops().contains(stop)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isTimeConflicting(String newDep, String newArr) {
        if (!isBefore(newDep, newArr)) {
            return false;
        }
        
        for (Trip trip : getTrips()) {
            if (trip.isTimeConflicting(newDep, newArr)) {
                return true;
            }
        }
        return false;
    }
    
    public void overlapsWith(Trip trip) {
        for (Trip t : getTrips()) {
            if (t.getStops().contains(getFirstStop())) {
                return true;
            }
        }
        return false;
    }
    
    public void updateTripSeats(double newPrice) {
        this.price = newPrice;
        for (Booking booking : getBookings()) {
            booking.updateTrip(newPrice);
        }
    }
}

// Stop class
class Stop extends Object {
    private String stopStation;
    
    public Stop(String stopStation) { this.stopStation = stopStation; }
    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

// Booking class
class Booking extends Object {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;
    
    public Booking(int seats, Customer customer, Trip trip, Date bookingDate) {
        super();
        this.numberOfSeats = seats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }
    
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int seats) { this.numberOfSeats = seats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    
    public boolean overlapsWith(Trip trip) {
        return getDepartureStation().equals(trip.getDepartureStation()) &&
               getArrivalStation().equals(trip.getArrivalStation());
    }
    
    public boolean isBookingEligible() {
        return trip.hasAvailableSeats() >= numberOfSeats &&
               (trip.isTimeConflicting(newBookingTime) ? false : true);
    }
}

// MembershipPackage class
class MembershipPackage {
    private Award[] awards;
    
    public MembershipPackage(Award[] awards) { this.awards = awards; }
    public void setAwards(Award[] awards) { this.awards = awards; }
}

// enum Award
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}

// Customer methods
public Customer computeMonthlyRewardPoints(String currentMonth) {
    int points = 0;
    for (Booking booking : getBookings()) {
        if (booking.isBookingEligible() && booking.getNumberOfSeats() > 0) {
            points += booking.getNumberOfSeats() * 5;
        }
    }
    return points;
}

// Customer bookTrip method
public void bookTrip(Trip trip, int seats) {
    if (!isEligibleToBook(trip, seats)) {
        return;
    }
    
    if (hasValidBookingTime(trip, seats)) {
        double price = calculateDiscountedPrice(trip, seats);
        updateTripSeats(price);
    } else {
        int price = trip.getNumberOfSeats() * 5;
        updateTripSeats(price);
    }
}

// Helper methods
private boolean isEligibleToBook(Trip trip, int seats) {
    return trip.getNumberOfSeats() >= seats;
}

private boolean hasValidBookingTime(Trip trip, int seats) {
    return hasMembership() &&
           isEligibleForDiscount(trip, seats);
}

private boolean isEligibleForDiscount(Trip trip, int seats) {
    return getMembershipPackage().getAwards().contains(Award.DISCOUNTS) &&
           isBookingAtLeast24HoursBefore(trip.getDepartureDate(), seats);
}

private boolean isBookingAtLeast24HoursBefore(Date departureDate, int seats) {
    return (trip.getDepartureDate() - getBookingDate()).days() >= -1;
}