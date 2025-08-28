import java.util.*;

abstract class User {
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

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true; // Overlapping stops found
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        if (newTrip.getDepartureDate().after(newTrip.getArrivalDate())) {
            return false; // Invalid time
        }
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false; // Time conflict
            }
        }
        trips.add(newTrip); // Add new trip if valid
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards().length == 0) {
            return 0; // No membership or awards
        }
        int totalPoints = 0;
        for (Booking booking : getBookings()) {
            if (isBookingInCurrentMonth(booking, currentMonth)) {
                totalPoints += (booking.getNumberOfSeats() * 5); // 5 points per seat
            }
        }
        return totalPoints;
    }

    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking();
        booking.setCustomer(this);
        booking.setTrip(trip);
        booking.setNumberOfSeats(numberOfSeats);
        if (booking.isBookingEligible()) {
            booking.updateTripSeats();
            return "Booking successful!";
        }
        return "Booking failed: Eligibility check failed.";
    }

    private List<Booking> getBookings() {
        // This method should return the list of bookings for this customer.
        return new ArrayList<>(); // Placeholder
    }

    private boolean isBookingInCurrentMonth(Booking booking, String currentMonth) {
        // Logic to check if booking date is within currentMonth
        return true; // Placeholder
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
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(departureTime) < 0) {
            long hoursBeforeDeparture = (departureDate.getTime() - System.currentTimeMillis()) / (1000 * 60 * 60);
            if (hoursBeforeDeparture >= 24) {
                return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
            }
        }
        return price; // No discount
    }

    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false; // Not enough seats
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check if the new trip times conflict with this trip
        return false; // Placeholder
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    // Getters and Setters for all fields...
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
    private Date bookingDate;

    public boolean isBookingEligible() {
        // Check if trip exists and has available seats
        if (trip != null && trip.bookSeats(numberOfSeats)) {
            // More checks for overlapping bookings...
            return true; // Eligible for booking
        }
        return false; // Not eligible
    }

    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats); // Update trip seats
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    // More methods...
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
    CASHBACK,
    DISCOUNTS,
    POINTS
}