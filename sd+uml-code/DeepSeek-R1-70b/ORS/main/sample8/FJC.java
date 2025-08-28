import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Abstract User class with common attributes and methods for Driver and Customer.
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
 * Driver class extending User with specific methods for managing trips.
 */
class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = new HashSet<>(trip1.getStopStations());
        Set<String> stops2 = new HashSet<>(trip2.getStopStations());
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
 * Customer class extending User with methods for booking trips and calculating rewards.
 */
class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : bookings) {
            String bookingMonth = booking.getBookingDate().format(formatter);
            if (bookingMonth.equals(currentMonth) && membershipPackage != null && 
                membershipPackage.getAwards()[0] == Award.POINTS) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking();
        booking.setNumberOfSeats(numberOfSeats);
        booking.setCustomer(this);
        booking.setTrip(trip);
        booking.setBookingDate(LocalDate.now());
        if (trip.bookSeats(numberOfSeats)) {
            trip.addBooking(booking);
            this.bookings.add(booking);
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
 * Trip class representing a trip with its details and associated bookings and stops.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && 
            isBookingTimeEligibleForDiscount(bookingTime)) {
            return price * 0.8;
        }
        return price;
    }

    private boolean isBookingTimeEligibleForDiscount(String bookingTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, formatter);
        LocalDateTime departureDateTime = LocalDateTime.parse(departureTime, formatter);
        return departureDateTime.minusHours(24).isAfter(bookingDateTime);
    }

    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime thisDeparture = LocalDateTime.parse(departureTime, formatter);
        LocalDateTime thisArrival = LocalDateTime.parse(arrivalTime, formatter);
        LocalDateTime newDep = LocalDateTime.parse(newDepartureTime, formatter);
        LocalDateTime newArr = LocalDateTime.parse(newArrivalTime, formatter);

        return !(newArr.isBefore(thisDeparture) || newDep.isAfter(thisArrival));
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    // Getters and Setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

/**
 * Stop class representing a stop in a trip.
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
 * Booking class representing a customer's booking for a trip.
 */
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private LocalDate bookingDate;

    public boolean isBookingEligible() {
        // Implement eligibility logic here
        return true;
    }

    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        // Implement overlap logic here
        return false;
    }

    // Getters and Setters
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
}

/**
 * MembershipPackage class holding different types of awards.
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
 * Enum representing different types of awards.
 */
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}