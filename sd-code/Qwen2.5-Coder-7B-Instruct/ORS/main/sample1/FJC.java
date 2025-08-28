import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

abstract class User {
    private String userID;
    private String email;
    private String phoneNumber;

public User() {
    }
    public User(String userID, String email, String phoneNumber) {
        this.userID = userID;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getUserID() {
        return userID;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String userID, String email, String phoneNumber) {
        super(userID, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public void postTrip(Trip trip) {
        trips.add(trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }
}

class Customer extends User {
    private List<Booking> bookings;
    private MembershipPackage membershipPackage;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String userID, String email, String phoneNumber, MembershipPackage membershipPackage) {
        super(userID, email, phoneNumber);
        this.bookings = new ArrayList<>();
        this.membershipPackage = membershipPackage;
    }

    public boolean bookSeat(Trip trip, int numSeats) {
        if (trip.isBookingEligible(this, numSeats)) {
            Booking booking = new Booking(trip, numSeats);
            bookings.add(booking);
            trip.updateAvailableSeats(-numSeats);
            return true;
        }
        return false;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, LocalDateTime departureTime, LocalDateTime arrivalTime, int availableSeats, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = new ArrayList<>();
        this.availableSeats = availableSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    public boolean isAvailableSeat(int numSeats) {
        return availableSeats >= numSeats;
    }

    public boolean isTimeConflict(Trip newTrip) {
        boolean isConflict = false;
        if (newTrip.getDepartureTime().isAfter(departureTime) && newTrip.getDepartureTime().isBefore(arrivalTime)) {
            isConflict = true;
        }
        if (newTrip.getArrivalTime().isAfter(departureTime) && newTrip.getArrivalTime().isBefore(arrivalTime)) {
            isConflict = true;
        }
        if (newTrip.getDepartureTime().isBefore(departureTime) && newTrip.getArrivalTime().isAfter(departureTime)) {
            isConflict = true;
        }
        return isConflict;
    }

    public boolean isStopOverlap(Stop stop) {
        for (Stop s : stops) {
            if (s.getStopStation().equals(stop.getStopStation())) {
                return true;
            }
        }
        return false;
    }

    public boolean isBookingEligible(Customer customer, int numSeats) {
        if (isAvailableSeat(numSeats) && departureTime.isAfter(LocalDateTime.now().plusHours(2))) {
            for (Booking booking : customer.getBookings()) {
                if (booking.getTrip().getDepartureTime().toLocalDate().equals(departureTime.toLocalDate()) && booking.getNumSeats() > 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public double calculateDiscountedPrice(int numSeats) {
        if (customer.isPointsReward()) {
            return Math.round((price * (1 - 0.2)) * 10) / 10.0;
        }
        return price;
    }

    public void updateAvailableSeats(int numSeats) {
        this.availableSeats += numSeats;
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public String getArrivalStation() {
        return arrivalStation;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public double getPrice() {
        return price;
    }
}

class Stop {
    private String stopStation;

public Stop() {
    }
    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }
}

class MembershipPackage {
    private boolean pointsReward;

public MembershipPackage() {
    }
    public MembershipPackage(boolean pointsReward) {
        this.pointsReward = pointsReward;
    }

    public boolean isPointsReward() {
        return pointsReward;
    }

    public int calculateRewardPoints(int numSeats) {
        return numSeats * 5;
    }
}

class Booking {
    private Trip trip;
    private int numSeats;
    private LocalDateTime bookingDate;

public Booking() {
        this.bookingDate = LocalDateTime.now();
    }
    public Booking(Trip trip, int numSeats) {
        this.trip = trip;
        this.numSeats = numSeats;
        this.bookingDate = LocalDateTime.now();
    }

    public Trip getTrip() {
        return trip;
    }

    public int getNumSeats() {
        return numSeats;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:00:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_120029_Qwen\Qwen2.5-Coder-7B-Instruct\ORS_sample1\src\FJC.java:135: 错误: 找不到符号
        if (customer.isPointsReward()) {
            ^
  符号:   变量 customer
  位置: 类 Trip
1 个错误
=== END COMPILE LOG ===*/
