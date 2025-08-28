package ORS;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Enumeration;
import java.util.Enum;

 enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS;
}

class User {
    private String id;
    private String email;
    private String phoneNumber;
    
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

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

class Driver extends User {
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        // Check if any stop in trip1 is present in trip2
        Set<String> stops1 = trip1.getStops();
        Set<String> stops2 = trip2.getStops();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        // Check if the driver can post a trip
        // This is a simplified check; more business logic can be added
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(User user, MembershipPackage package) {
        super(user.getId(), user.getEmail(), user.getPhone());
        this.membershipPackage = package;
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void computeMonthlyRewardPoints(String currentMonth) {
        // Calculate total points based on eligible bookings
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (booking.isBookingEligible() && isBookingDateWithinMonth(booking.bookingDate, currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        // Book seats on a trip
        // Additional logic can be added to check availability
        trip.bookSeats(numberOfSeats);
    }

    public boolean isBookingEligible() {
        // Check if booking is eligible
        // This is a simplified check; more business logic can be added
        return true;
    }

    public void updateTripSeats() {
        // Update seats on the trip
        // Additional logic can be added
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private Set<String> stops;

    public Trip(String departureStation, String arrivalStation, int numberOfSeats, Date departureDate, String departureTime, String arrivalTime, double price, Set<String> stops) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = stops;
        this.bookings = new ArrayList<>();
    }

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

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Set<String> getStops() {
        return stops;
    }

    public void addStop(String stop) {
        stops.add(stop);
    }

    public boolean overlapsWith(Trip trip) {
        // Check if trips have overlapping time periods
        // Simplified check: if any part of the time periods overlap
        // More precise logic can be added
        return isTimeConflicting(this, trip);
    }

    public void bookSeats(int num) {
        // Book seats on the trip
        if (num <= getNumberOfSeats()) {
            // Additional logic can be added to check availability
            getNumberOfSeats() -= num;
            addBooking(new Booking(num, this, this, new Date(), num));
        }
    }

    public void confirmBooking(int seats) {
        // Confirm a booking
        // Additional logic can be added
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Check if new trip's time conflicts with existing trips
        // Simplified check: if any existing trip's time overlaps
        // More precise logic can be added
        for (Trip existingTrip : getTrips()) {
            if (isTimeOverlapping(existingTrip, newDepartureTime, newArrivalTime)) {
                return true;
            }
        }
        return false;
    }

    public void getStops() {
        return stops;
    }

    public void isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Check if new trip's time conflicts with existing trips
        // More precise implementation needed
    }
}

class Stop {
    private String stopStation;

    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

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
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    public boolean isBookingEligible() {
        // Check if booking is eligible
        // Conditions: trip exists, has seats, no overlapping bookings
        return trip.isTimeConflicting(bookingDate) ? false : true;
    }

    public void overlapsWith(Trip trip) {
        // Check if booking overlaps with another trip
        return trip.isTimeConflicting(bookingDate, getBookingTime());
    }

    public void updateTripSeats() {
        // Update seats on the trip
        // Additional logic can be added
    }

    public boolean isBookingEligible() {
        // Check if booking is eligible
        // Conditions: trip exists, has seats, no overlapping bookings
        return trip.isTimeConflicting(bookingDate) ? false : true;
    }

    public void updateTripSeats() {
        // Update seats on the trip
        // Additional logic can be added
    }

    public void isBookingEligible() {
        // Check if booking is eligible
        // Conditions: trip exists, has seats, no overlapping bookings
        return trip.isTimeConflicting(bookingDate) ? false : true;
    }

    public void updateTripSeats() {
        // Update seats on the trip
        // Additional logic can be added
    }
}

class MembershipPackage {
    private Award[] awards;

    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}

Customer *-- "*" Trip : trips

class Stop < extends "*" > : stops

Trip *-- "*" Stop : stops

Booking --> "1" Customer : customer

class MembershipPackage < extends "*" > : membership