// User class
public abstract class User {
    private String id;
    private String email;
    private String phoneNumber;
    
    public void setId(String id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phoneNumber = phone; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getPhone() { return phoneNumber; }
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
        for (Trip trip : this.getTrips()) {
            if (isTimeConflicting(newTrip, trip)) {
                return false;
            }
        }
        return true;
    }
}

// Customer class
 class Customer extends User {
    private MembershipPackage membershipPackage;
    
    public void setMembershipPackage(MembershipPackage package) { this.membershipPackage = package; }
    public MembershipPackage getMembershipPackage() { return membershipPackage; }
    
    public int computeMonthlyRewardPoints(String currentMonth) {
        int points = 0;
        for (Booking booking : this.getBookings()) {
            if (booking.getBookingDate().isSameMonth(currentMonth)) {
                points += 5 * booking.getNumberOfSeats();
            }
        }
        return points;
    }
    
    public void bookTrip(Trip trip, int numberOfSeats) {
        if (canBook(trip) && isAtLeastTwoHoursBefore(trip.getDepartureTime(), trip.getDepartureTime())) {
            trip.setNumberOfSeats(numberOfSeats);
            // Add booking logic here
        }
    }
}

// Trip class
 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private List<Stop> stops;
    
    public void setDepartureStation(String station) { this.departureStation = station; }
    public void setArrivalStation(String station) { this.arrivalStation = station; }
    public void setNumberOfSeats(int seats) { this.numberOfSeats = seats; }
    public void setDepartureDate(Date date) { this.departureDate = date; }
    public void setDepartureTime(String time) { this.departureTime = time; }
    public void setArrivalTime(String time) { this.arrivalTime = time; }
    public void setPrice(double price) { this.price = price; }
    public void setBookings(List<Booking> booklets) { this.bookings = booklets; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    
    public String getDepartureStation() { return departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public Date getDepartureDate() { return departureDate; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public double getPrice() { return price; }
    
    public boolean calculateDiscountedPrice(Customer customer, int seats) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().contains(AWARD.DISCOUNTS) 
                && isBookingEligible(customer, new Booking(trip, seats))) {
            double discountedPrice = price * 0.8;
            trip.setPrice(discountedPrice);
            return discountedPrice;
        }
        return price;
    }
    
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        int points = 0;
        for (Booking booking : this.getBookings()) {
            if (booking.getBookingDate().isSameMonth(currentMonth)) {
                points += 5 * booking.getNumberOfSeats();
            }
        }
        return points;
    }
    
    public void bookSeats(int num) {
        if (num > 0 && this.getNumberOfSeats() < num) {
            int remainingSeats = this.getNumberOfSeats();
            remainingSeats -= num;
            this.setNumberOfSeats(num);
            if (remainingSeats > 0) {
                throw new IllegalStateException("Not enough seats available");
            }
        }
    }
    
    public void confirmBooking(int seats) {
        if (this.getNumberOfSeats() >= seats) {
            this.setNumberOfSeats(seats);
            // Add booking logic here
        }
    }
    
    public boolean isTimeConflicting(Trip newTrip) {
        if (this == newTrip) {
            return false;
        }
        for (Trip trip : this.getTrips()) {
            if (isTimeConflicting(newTrip, trip)) {
                return true;
            }
        }
        return false;
    }
    
    public Set<Stop> getStops() { return stops; }
}

// Stop class
 class Stop {
    private String stopStation;
    
    public void setStopStation(String station) { this.stopStation = station; }
    public String getStopStation() { return stopStation; }
}

// Booking class
 class Booking {
    private Customer customer;
    private Trip trip;
    private int numberOfSeats;
    private Date bookingDate;
    
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public void setNumberOfSeats(int seats) { this.numberOfSeats = seats; }
    public void setBookingDate(Date date) { this.bookingDate = date; }
    
    public boolean isBookingEligible() {
        return this.customer != null && this.trip != null && this.numberOfSeats > 0 
                && this.bookingDate.isBefore(this.trip.getDepartureDate());
    }
    
    public void overlapsWith(Trip trip) {
        if (this.bookingDate.isBefore(trip.getDepartureDate())) {
            return false;
        }
        if (this.bookingDate.isAfter(trip.getArrivalDate())) {
            return false;
        }
        return true;
    }
}

// MembershipPackage class
 class MembershipPackage {
    private Award[] awards;
    
    public void setAwards(Award[] awards) { this.awards = awards; }
    public Award[] getAwards() { return awards; }
}

// enum Award
enum Award {
    CASHBACK
    DISCOUNTS
    POINTS
}