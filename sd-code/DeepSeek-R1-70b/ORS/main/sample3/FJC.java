import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the system.
 */
class User {
    private String id;
    private String email;
    private String phone;
    private Membership membership;

public User() {
    }
    public User(String id, String email, String phone) {
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

/**
 * Represents a driver who can post trips.
 */
class Driver extends User {
    private List<Trip> trips;

public Driver() {
        this.trips = new ArrayList<>();
    }
    public Driver(String id, String email, String phone) {
        super(id, email, phone);
        this.trips = new ArrayList<>();
    }

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    public void addTrip(Trip trip) { this.trips.add(trip); }
}

/**
 * Represents a customer who can book trips.
 */
class Customer extends User {
    private List<Booking> bookings;
    private Membership membership;

public Customer() {
        this.bookings = new ArrayList<>();
    }
    public Customer(String id, String email, String phone) {
        super(id, email, phone);
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}

/**
 * Represents a trip that a driver can post.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private List<Stop> stops;
    private String departureTime;
    private String arrivalTime;
    private int seats;
    private double price;
    private int availableSeats;

public Trip() {
        this.stops = new ArrayList<>();
    }
    public Trip(String departureStation, String arrivalStation, String departureTime, String arrivalTime, int seats, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.stops = new ArrayList<>();
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seats = seats;
        this.price = price;
        this.availableSeats = seats;
    }

    // Getters and Setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public List<Stop> getStops() { return stops; }
    public void setStops(List<Stop> stops) { this.stops = stops; }
    public void addStop(Stop stop) { this.stops.add(stop); }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String station;

public Stop() {
    }
    public Stop(String station) {
        this.station = station;
    }

    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }
}

/**
 * Represents a booking made by a customer.
 */
class Booking {
    private Customer customer;
    private Trip trip;
    private int seats;
    private String bookingTime;
    private String bookingDate;

public Booking() {
    }
    public Booking(Customer customer, Trip trip, int seats, String bookingTime, String bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.seats = seats;
        this.bookingTime = bookingTime;
        this.bookingDate = bookingDate;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
}

/**
 * Represents a membership with rewards.
 */
class Membership {
    private boolean active;
    private RewardType rewardType;

public Membership() {
    }
    public Membership(boolean active, RewardType rewardType) {
        this.active = active;
        this.rewardType = rewardType;
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public RewardType getRewardType() { return rewardType; }
    public void setRewardType(RewardType rewardType) { this.rewardType = rewardType; }
}

/**
 * Enum for different reward types.
 */
enum RewardType {
    CASHBACK, DISCOUNT, POINTS
}

 class OnlineRideshareSystem {

    // Computational Methods Implementation

public OnlineRideshareSystem() {
    }
    public boolean validateBookingEligibility(Booking booking) {
        Trip trip = booking.getTrip();
        Customer customer = booking.getCustomer();
        int seats = booking.getSeats();

        // Check if trip exists and has enough seats
        if (trip == null || trip.getAvailableSeats() < seats) {
            return false;
        }

        // Check if booking time is at least 2 hours before departure
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingTime = LocalDateTime.parse(booking.getBookingTime(), formatter);
        LocalDateTime departureTime = LocalDateTime.parse(trip.getDepartureTime(), formatter);

        if (bookingTime.plusHours(2).isAfter(departureTime) || bookingTime.plusHours(2).equals(departureTime)) {
            return false;
        }

        // Check for overlapping bookings on the same day
        String[]bookingDateArr = booking.getBookingDate().split("-");
        for (Booking existingBooking : customer.getBookings()) {
            String[]existingDateArr = existingBooking.getBookingDate().split("-");
            if (bookingDateArr[0].equals(existingDateArr[0]) &&
                bookingDateArr[1].equals(existingDateArr[1]) &&
                bookingDateArr[2].equals(existingDateArr[2])) {

                LocalDateTime existingDeparture = LocalDateTime.parse(existingBooking.getTrip().getDepartureTime(), formatter);
                LocalDateTime existingArrival = LocalDateTime.parse(existingBooking.getTrip().getArrivalTime(), formatter);
                LocalDateTime newDeparture = LocalDateTime.parse(trip.getDepartureTime(), formatter);
                LocalDateTime newArrival = LocalDateTime.parse(trip.getArrivalTime(), formatter);

                if (!(newArrival.isBefore(existingDeparture) || newDeparture.isAfter(existingArrival))) {
                    return false;
                }
            }
        }

        // Update available seats
        trip.setAvailableSeats(trip.getAvailableSeats() - seats);
        return true;
    }

    public double calculateDiscountedTripPrice(Booking booking) {
        Customer customer = booking.getCustomer();
        Trip trip = booking.getTrip();

        if (customer.getMembership() != null && customer.getMembership().isActive()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime bookingTime = LocalDateTime.parse(booking.getBookingTime(), formatter);
            LocalDateTime departureTime = LocalDateTime.parse(trip.getDepartureTime(), formatter);

            if (bookingTime.plusHours(24).isBefore(departureTime)) {
                double discount = trip.getPrice() * 0.20;
                return Math.round((trip.getPrice() - discount) * 10.0) / 10.0;
            }
        }
        return trip.getPrice();
    }

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) {
            return false;
        }
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStation().equals(stop2.getStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int computeMonthlyRewardPoints(Customer customer, String currentMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Booking booking : customer.getBookings()) {
            String bookingDate = booking.getBookingDate();
            LocalDateTime date = LocalDateTime.parse(bookingDate, formatter);
            String month = date.getMonth().toString();

            if (month.equals(currentMonth)) {
                totalPoints += booking.getSeats() * 5;
            }
        }
        return totalPoints;
    }

    public boolean validateTripPostingFeasibility(Driver driver, Trip newTrip) {
        if (driver == null || newTrip == null) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime newDeparture = LocalDateTime.parse(newTrip.getDepartureTime(), formatter);
        LocalDateTime newArrival = LocalDateTime.parse(newTrip.getArrivalTime(), formatter);

        if (newDeparture.isAfter(newArrival)) {
            return false;
        }

        for (Trip existingTrip : driver.getTrips()) {
            LocalDateTime existingDeparture = LocalDateTime.parse(existingTrip.getDepartureTime(), formatter);
            LocalDateTime existingArrival = LocalDateTime.parse(existingTrip.getArrivalTime(), formatter);

            if (!(newArrival.isBefore(existingDeparture) || newDeparture.isAfter(existingArrival))) {
                return false;
            }
        }
        return true;
    }

    // Main method for example usage
    public static void main(String[] args) {
        OnlineRideshareSystem ors = new OnlineRideshareSystem();

        // Example usage of Validate Booking Eligibility
        Driver driver = new Driver("D1", "driver@example.com", "1234567890");
        Trip trip = new Trip("A", "B", "2023-10-01 10:00", "2023-10-01 12:00", 5, 50.0);
        Customer customer = new Customer("C1", "customer@example.com", "9876543210");
        Booking booking = new Booking(customer, trip, 2, "2023-10-01 08:00", "2023-10-01");

        boolean eligibility = ors.validateBookingEligibility(booking);
        System.out.println("Booking Eligibility: " + eligibility);
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:43:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
