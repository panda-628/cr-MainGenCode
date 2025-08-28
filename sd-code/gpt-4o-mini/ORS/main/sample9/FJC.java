import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phone;

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public String postTrip(Trip trip) {
        if (validateTripPostingFeasibility(trip)) {
            trips.add(trip);
            return "Trip posted successfully.";
        } else {
            return "Failed to post trip due to time conflicts.";
        }
    }

    /**
     * Validate the feasibility of posting a trip.
     * @param trip The trip to validate.
     * @return true if no time conflicts exist, false otherwise.
     */
    public boolean validateTripPostingFeasibility(Trip trip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.overlapsWith(trip)) {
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
    public Customer(String id, String email, String phone, boolean hasMembership) {
        super(id, email, phone);
        this.hasMembership = hasMembership;
        this.bookings = new ArrayList<>();
    }

    public boolean isHasMembership() {
        return hasMembership;
    }

    public void setHasMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Validate if a customer can book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is valid, false otherwise.
     */
    public boolean validateBookingEligibility(Trip trip, int numberOfSeats) {
        if (!trip.hasAvailableSeats(numberOfSeats)) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.plusHours(2).isAfter(trip.getDepartureTime())) {
            return false;
        }

        for (Booking booking : bookings) {
            if (booking.getDate().toLocalDate().isEqual(now.toLocalDate()) &&
                booking.getTrip().overlapsWith(trip)) {
                return false;
            }
        }
        
        bookings.add(new Booking(trip, numberOfSeats));
        trip.decreaseAvailableSeats(numberOfSeats);
        return true;
    }

    /**
     * Calculate the discounted price for a booking.
     * @param originalPrice The original price of the trip.
     * @param bookingTime The time of the booking.
     * @return The final price after applying discounts.
     */
    public double calculateDiscountedTripPrice(double originalPrice, LocalDateTime bookingTime) {
        if (hasMembership && bookingTime.plusHours(24).isBefore(LocalDateTime.now())) {
            return Math.round(originalPrice * 0.8 * 10.0) / 10.0; // 20% discount
        }
        return originalPrice;
    }

    /**
     * Compute the total reward points earned by the customer in the current month.
     * @return Total reward points for eligible bookings.
     */
    public int computeMonthlyRewardPoints() {
        int totalPoints = 0;
        LocalDateTime now = LocalDateTime.now();
        
        for (Booking booking : bookings) {
            if (booking.getDate().getMonth() == now.getMonth()) {
                totalPoints += booking.getSeats() * 5;
            }
        }
        
        return totalPoints;
    }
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

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, int totalSeats, LocalDateTime departureTime, LocalDateTime arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats; // Initially, all seats are available
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public boolean hasAvailableSeats(int numberOfSeats) {
        return availableSeats >= numberOfSeats;
    }

    public void decreaseAvailableSeats(int numberOfSeats) {
        if (hasAvailableSeats(numberOfSeats)) {
            availableSeats -= numberOfSeats;
        }
    }

    public boolean overlapsWith(Trip other) {
        return (this.departureTime.isBefore(other.arrivalTime) &&
                this.arrivalTime.isAfter(other.departureTime);
    }

    // Getters and Setters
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

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }
}

class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    // Getters and Setters
    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }
}

class Booking {
    private Trip trip;
    private int seats;
    private LocalDateTime date;

public Booking() {
        this.date = LocalDateTime.now();
    }
    public Booking(Trip trip, int seats) {
        this.trip = trip;
        this.seats = seats;
        this.date = LocalDateTime.now();
    }

    // Getters and Setters
    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:43:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample9\src\FJC.java:205: 错误: 需要')'
                this.arrivalTime.isAfter(other.departureTime);
                                                             ^
1 个错误
=== END COMPILE LOG ===*/
