package ors;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.utilTime Zone;

public abstract class User {
    private final String id;
    private final String email;
    private final String phoneNumber;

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
        // Check if two trips have any common stops
        for (Stop stop : trip1.getStops()) {
            if (trip2.getStops().contains(stop.getStopStation())) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        // Check if the new trip is valid and doesn't conflict with existing trips
        for (Trip existingTrip : getTrips()) {
            if (isTimeConflicting(newTrip.getDepartureTime(), existingTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }

    public void canPostTrip(Trip newTrip) {
        // Check if the new trip is valid and doesn't conflict with existing trips
        for (Trip existingTrip : getTrips()) {
            if (isTimeConflicting(newTrip.getDepartureTime(), existingTrip.getDepartureTime())) {
                return false;
            }
        }
        return true;
    }
}

 class Customer extends User {
    private final MembershipPackage membershipPackage;

    public Customer(User user, MembershipPackage package) {
        super(user.getId(), user.getEmail(), user.getPhone());
        this.membershipPackage = package;
    }

    public void computeMonthlyRewardPoints(String currentDate) {
        // Calculate total points for bookings in the current month
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (booking.getTrip().getDepartureDate() isWithinCurrentMonth(currentDate)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        // Book a seat on the trip if eligible
        if (trip.isTimeValid() && trip.hasAvailableSeats() >= numberOfSeats) {
            // Check for time conflicts
            for (Trip existingTrip : getTrips()) {
                if (isTimeConflicting(trip.getDepartureTime(), existingTrip.getDepartureTime())) {
                    throw new IllegalStateException("Time conflict with existing trip");
                }
            }
            trip.updateSeats(numberOfSeats);
            // Add the booking to the trip
            Booking booking = new Booking(numberOfSeats, this, trip, new Date());
            trip.addBooking(booking);
            // Update the customer's bookings
            addBooking(booking);
        }
        // Additional logic for time constraints
    }
}

 class Trip {
    public boolean isTimeValid() {
        // Check if departure time is after midnight and before the end of the day
        return departureTime != null && departureTime >= "00:00:00" && departureTime < "23:59:59";
    }

    public boolean hasAvailableSeats() {
        return numberOfSeats > 0;
    }

    public boolean isTimeConflicting(String newDepartureTime, String arrivalTime) {
        // Check if two trips' time periods overlap
        if (trip.isTimeValid() && newDepartureTime != null) {
            String[] currentTime = trip.getDepartureTime().split(" ");
            String[] newTime = newDepartureTime.split(" ");
            String currentStart = currentTime[0] + ":" + currentTime[1];
            String newStart = newTime[0] + ":" + newTime[1];
            
            String currentEnd = trip.getArrivalTime().split(" ")[0] + ":" + (trip.getArrivalTime().split(" ")[1].substring(0, 2));
            String newEnd = newTime[0] + ":" + newTime[1];
            
            // Check for overlap
            if (newStart >= currentStart && newStart < currentEnd) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void calculateDiscountedPrice(Customer customer, int seats) {
        // Calculate discounted price if conditions are met
        if (customer.getMembershipPackage().getAwards().contains(Award.DISCOUNTS)) {
            double discountedPrice = getPrice() * 0.8;
            return Math.round(discountedPrice * 10) / 10;
        }
        return getPrice();
    }

    public void calculateMonthlyPoints(Customer customer, String currentDate) {
        // Calculate points for the month
        int points = 0;
        for (Booking booking : getBookings()) {
            if (booking.getTrip().getDepartureDate() isWithinCurrentMonth(currentDate)) {
                points += booking.getNumberOfSeats() * 5;
            }
        }
        return points;
    }

    public boolean overlapsWith(Trip trip) {
        // Check if trips share any stops
        for (Stop stop : getStops()) {
            if (trip.getStops().contains(stop.getStopStation())) {
                return true;
            }
        }
        return false;
    }

    public void updateTripSeats(int newSeats) {
        // Update the number of seats on the trip
        numberOfSeats = newSeats;
        for (Booking booking : getBookings()) {
            booking.setNumberOfSeats(newSeats);
        }
    }

    public void confirmBooking(int seats) {
        // Confirm the booking
        if (trip.hasAvailableSeats() >= seats) {
            trip.updateSeats(seats);
            addBooking(new Booking(seats, this, trip, new Date()));
        }
    }
}

 class Stop {
    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

 class Booking {
    public boolean isBookingEligible(Customer customer, int seats) {
        // Check if booking is eligible
        if (!trip.isTimeValid() || trip.getNumberOfSeats() < seats) {
            return false;
        }
        if (!trip.hasAvailableSeats()) {
            return false;
        }
        if (!trip.isTimeConflicting(trip.getDepartureTime(), new Date())) {
            return false;
        }
        // Check if booking is at least 2 hours before departure
        String bookingTime = new Date().toLocaleTimeString();
        String departure = trip.getDepartureTime().toLocaleTimeString();
        int departureHours = Integer.parseInt(departure.substring(0, 3));
        int bookingHours = Integer.parseInt(bookingTime.substring(0, 3));
        if ((bookingHours - departureHours) * 60 < 120) {
            return false;
        }
        return true;
    }

    public void addBooking(Booking booking) {
        // Add booking to the trip
        trips.add(booking);
    }

    public void overlapsWith(Trip trip) {
        // Check if trips overlap
        return trip.getStops().stream().anyMatch(stop -> trip.getStops().contains(stop));
    }

    public void updateTripSeats(int newSeats) {
        // Update the number of seats on the trip
        numberOfSeats = newSeats;
    }

    public void setNumberOfSeats(int newSeats) {
        numberOfSeats = newSeats;
    }
}

 class MembershipPackage {
    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK
    DISCOUNTS
    POINTS
}

Customer *-- "0..1" MembershipPackage : membership