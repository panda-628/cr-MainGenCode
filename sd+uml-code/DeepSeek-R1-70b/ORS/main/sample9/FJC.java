package com.ors;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * This class represents an abstract User in the system.
 */
abstract class User {
    private String id;
    private String email;
    private String phoneNumber;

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

/**
 * This class represents a Driver who can post trips.
 */
class Driver extends User {
    private List<Trip> trips;

    public Driver() {
        this.trips = new ArrayList<>();
    }

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = new HashSet<>();
        for (Stop stop : trip1.getStops()) {
            stops1.add(stop.getStopStation());
        }
        Set<String> stops2 = new HashSet<>();
        for (Stop stop : trip2.getStops()) {
            stops2.add(stop.getStopStation());
        }
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
    }

    public boolean canPostTrip(Trip newTrip) {
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }
}

/**
 * This class represents a Customer who can book trips.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings;

    public Customer() {
        this.bookings = new ArrayList<>();
    }

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().getMonth().toString().equals(currentMonth) &&
                this.membershipPackage != null) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking();
        booking.setCustomer(this);
        booking.setTrip(trip);
        booking.setNumberOfSeats(numberOfSeats);
        if (booking.isBookingEligible()) {
            this.bookings.add(booking);
            booking.updateTripSeats();
        }
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}

/**
 * This class represents a Trip which can be direct or have multiple stops.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip() {
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null &&
            ChronoUnit.HOURS.between(LocalDateTime.parse(bookingTime),
                                     LocalDateTime.parse(this.getDepartureTime())) >= 24) {
            return Math.round(this.price * 0.8 * 10.0) / 10.0;
        }
        return this.price;
    }

    public boolean bookSeats(int num) {
        if (this.numberOfSeats >= num) {
            this.numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean confirmBooking(int seats) {
        return this.bookSeats(seats);
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : this.stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        LocalDateTime newStart = LocalDateTime.parse(newDepartureTime);
        LocalDateTime newEnd = LocalDateTime.parse(newArrivalTime);
        LocalDateTime thisStart = LocalDateTime.parse(this.getDepartureTime());
        LocalDateTime thisEnd = LocalDateTime.parse(this.getArrivalTime());

        if ((newStart.isBefore(thisEnd) && newEnd.isAfter(thisStart)) ||
            newStart.equals(thisStart) || newEnd.equals(thisEnd)) {
            return true;
        }
        return false;
    }

    // Getters and setters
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void addStop(Stop stop) {
        this.stops.add(stop);
    }
}

/**
 * This class represents a Stop in a Trip.
 */
class Stop {
    private String stopStation;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

/**
 * This class represents a Booking made by a Customer.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private java.util.Date bookingDate;

    public boolean isBookingEligible() {
        // Check if trip exists and has available seats
        if (trip.getNumberOfSeats() < this.numberOfSeats) {
            return false;
        }

        // Check booking time is at least 2 hours before departure
        LocalDateTime bookingTime = LocalDateTime.parse(this.bookingDate.toString());
        LocalDateTime departureTime = LocalDateTime.parse(trip.getDepartureTime());
        long difference = ChronoUnit.HOURS.between(bookingTime, departureTime);
        if (difference < 2) {
            return false;
        }

        // Check for overlapping bookings on the same day
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking.overlapsWith(trip)) {
                return false;
            }
        }

        return true;
    }

    public void updateTripSeats() {
        trip.confirmBooking(this.numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        LocalDateTime thisStart = LocalDateTime.parse(this.trip.getDepartureTime());
        LocalDateTime thisEnd = LocalDateTime.parse(this.trip.getArrivalTime());
        LocalDateTime otherStart = LocalDateTime.parse(trip.getDepartureTime());
        LocalDateTime otherEnd = LocalDateTime.parse(trip.getArrivalTime());

        if ((thisStart.isBefore(otherEnd) && thisEnd.isAfter(otherStart)) ||
            thisStart.equals(otherStart) || thisEnd.equals(otherEnd)) {
            return true;
        }
        return false;
    }

    // Getters and setters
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

    public java.util.Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(java.util.Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

/**
 * This class represents a Membership Package with rewards.
 */
class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

/**
 * Enum representing different types of Awards.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}