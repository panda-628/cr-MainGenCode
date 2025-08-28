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
        Set<String> stopsTrip1 = trip1.getStopStations();
        Set<String> stopsTrip2 = trip2.getStopStations();
        for (String stop : stopsTrip1) {
            if (stopsTrip2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        trips.add(newTrip);
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || membershipPackage.getAwards()[0] != Award.POINTS) {
            return 0;
        }
        int totalPoints = 0;
        for (Trip trip : Trip.getAllTrips()) {
            if (trip.getBookingDate().toString().startsWith(currentMonth)) {
                totalPoints += trip.getBookings().size() * 5; // 5 points per seat
            }
        }
        return totalPoints;
    }

    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            return "Booking confirmed for " + numberOfSeats + " seats.";
        } else {
            return "Booking not eligible.";
        }
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime; // format: yyyy-MM-dd HH:mm
    private String arrivalTime; // format: yyyy-MM-dd HH:mm
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        // Check eligibility for discount
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(departureTime) <= 0) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% discount
        }
        return price;
    }

    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Logic to check time conflicts
        // This will depend on the time format and comparison logic
        return false;
    }

    public Set<String> getStopStations() {
        Set<String> stopNames = new HashSet<>();
        for (Stop stop : stops) {
            stopNames.add(stop.getStopStation());
        }
        return stopNames;
    }

    // Getters and setters omitted for brevity.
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

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = new Date(); // current date
        trip.getBookings().add(this);
    }

    public boolean isBookingEligible() {
        // Implement eligibility logic
        return true;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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
    CASHBACK,
    DISCOUNTS,
    POINTS
}