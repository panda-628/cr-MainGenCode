import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phoneNumber;

public User() {
    }
    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}

class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    /**
     * Posts a new trip if no time conflicts occur.
     * @param trip The trip to be posted.
     * @return A message indicating success or failure.
     */
    public String postTrip(Trip trip) {
        if (validateTripPostingFeasibility(trip)) {
            trips.add(trip);
            return "Trip posted successfully!";
        }
        return "Trip posting failed due to time conflicts.";
    }

    /**
     * Validates whether the trip can be posted without time conflicts.
     * @param trip The trip to validate.
     * @return True if the trip can be posted, false otherwise.
     */
    private boolean validateTripPostingFeasibility(Trip trip) {
        for (Trip existingTrip : trips) {
            if (trip.overlapsWith(existingTrip)) {
                return false;
            }
        }
        return true;
    }
}

class Customer extends User {
    private boolean hasMembership;
    private List<Booking> bookings;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phoneNumber, boolean hasMembership) {
        super(id, email, phoneNumber);
        this.hasMembership = hasMembership;
        this.bookings = new ArrayList<>();
    }

    /**
     * Validates if the customer can book seats on a trip.
     * @param trip The trip to book seats on.
     * @param seats The number of seats to book.
     * @return True if booking is successful, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int seats) {
        if (trip.getAvailableSeats() < seats) {
            return false;
        }

        for (Booking booking : bookings) {
            if (booking.getTrip().equals(trip) && booking.overlapsWith(trip)) {
                return false;
            }
        }

        LocalDateTime now = LocalDateTime.now();
        if (trip.getDepartureTime().minusHours(2).isBefore(now)) {
            return false;
        }

        trip.bookSeats(seats);
        bookings.add(new Booking(this, trip, seats));
        return true;
    }

    /**
     * Calculates the final price after applying discounts based on membership.
     * @param trip The trip for which the price is calculated.
     * @param bookingTime The time of the booking.
     * @return The final price after discount.
     */
    public double calculateDiscountedTripPrice(Trip trip, LocalDateTime bookingTime) {
        if (hasMembership && bookingTime.plusDays(1).isBefore(trip.getDepartureTime())) {
            return Math.round(trip.getPrice() * 0.8 * 10.0) / 10.0;
        }
        return trip.getPrice();
    }

    // Getters and Setters
    public boolean hasMembership() { return hasMembership; }
    public void setHasMembership(boolean hasMembership) { this.hasMembership = hasMembership; }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int totalSeats, LocalDateTime departureTime,
                LocalDateTime arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

public Trip() {
        this.stops = new ArrayList<>();
    }
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public boolean overlapsWith(Trip other) {
        return this.departureTime.isBefore(other.arrivalTime) && this.arrivalTime.isAfter(other.departureTime);
    }

    public void bookSeats(int seats) {
        if (availableSeats >= seats) {
            availableSeats -= seats;
        }
    }

    // Getters and Setters
    public int getAvailableSeats() { return availableSeats; }
    public double getPrice() { return price; }
    public LocalDateTime getDepartureTime() { return departureTime; }
}

class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    // Getter and Setter
    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }
}

class Booking {
    private Customer customer;
    private Trip trip;
    private int seats;
    private LocalDateTime bookingTime;

public Booking() {
        this.bookingTime = LocalDateTime.now();
    }
    public Booking(Customer customer, Trip trip, int seats) {
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.bookingTime = LocalDateTime.now();
    }

    public Trip getTrip() { return trip; }

    public boolean overlapsWith(Trip trip) {
        // Check if the booking is for the same day and overlaps in time
        return this.trip.getDepartureTime().toLocalDate().equals(trip.getDepartureTime().toLocalDate()) &&
               this.bookingTime.isBefore(trip.getArrivalTime()) && this.bookingTime.isAfter(trip.getDepartureTime());
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:42:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample3\src\FJC.java:191: 错误: 找不到符号
               this.bookingTime.isBefore(trip.getArrivalTime()) && this.bookingTime.isAfter(trip.getDepartureTime());
                                             ^
  符号:   方法 getArrivalTime()
  位置: 类型为Trip的变量 trip
1 个错误
=== END COMPILE LOG ===*/
