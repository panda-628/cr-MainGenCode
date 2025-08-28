import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Helper class for date and time utilities
class DateTimeUtil {
    public static boolean isAtLeastTwoHoursBeforeDeparture(String bookingTime, String departureTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime booking = LocalDateTime.parse(bookingTime, formatter);
        LocalDateTime departure = LocalDateTime.parse(departureTime, formatter);
        return departure.minusHours(2).isAfter(booking);
    }

    public static boolean isAtLeastTwentyFourHoursBeforeDeparture(String bookingTime, String departureTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime booking = LocalDateTime.parse(bookingTime, formatter);
        LocalDateTime departure = LocalDateTime.parse(departureTime, formatter);
        return departure.minusHours(24).isAfter(booking);
    }

    public static boolean isSameMonth(String currentMonth, String bookingDate) {
        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
        DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate current = LocalDate.parse(currentMonth, monthFormatter);
        LocalDate booking = LocalDate.parse(bookingDate, dayFormatter);
        return booking.getMonth() == current.getMonth() && booking.getYear() == current.getYear();
    }
}

class Award {
    // Enum for different types of awards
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

abstract class User {
    protected String id;
    protected String email;
    protected String phoneNumber;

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
    private List<Trip> trips = new ArrayList<>();

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !trip1Stops.isEmpty() && !trip2Stops.isEmpty() && trip1Stops.stream().anyMatch(trip2Stops::contains);
    }

    public boolean validateTripPosting(Trip newTrip) {
        if (this.trips.isEmpty()) {
            return true;
        }
        for (Trip existingTrip : this.trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (DateTimeUtil.isSameMonth(currentMonth, booking.getBookingDate().toString())) {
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
            trip.bookSeats(numberOfSeats);
        }
    }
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

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;

    public void setDriver(Driver driver) {
        this.driver = driver;
        driver.addTrip(this);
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

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime newDeparture = LocalDateTime.parse(newDepartureTime, formatter);
        LocalDateTime newArrival = LocalDateTime.parse(newArrivalTime, formatter);

        LocalDateTime thisDeparture = LocalDateTime.parse(this.departureTime, formatter);
        LocalDateTime thisArrival = LocalDateTime.parse(this.arrivalTime, formatter);

        return !(newArrival.isBefore(thisDeparture) || newDeparture.isAfter(thisArrival));
    }

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards() != null) {
            if (DateTimeUtil.isAtLeastTwentyFourHoursBeforeDeparture(bookingTime, this.departureTime)) {
                return Math.round((this.price * 0.8) * 10) / 10.0;
            }
        }
        return this.price;
    }

    public boolean bookSeats(int num) {
        if (num > this.numberOfSeats) {
            return false;
        }
        this.numberOfSeats -= num;
        return true;
    }

    public boolean confirmBooking(int seats) {
        // Additional confirmation logic
        return true;
    }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private String bookingDate;

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isBookingEligible() {
        // Check if booking time is at least 2 hours before departure
        if (!DateTimeUtil.isAtLeastTwoHoursBeforeDeparture(this.bookingDate, this.trip.getDepartureTime())) {
            return false;
        }
        // Check for time overlaps with existing bookings
        for (Booking existing : this.customer.bookings) {
            if (existing.overlapsWith(this.trip)) {
                return false;
            }
        }
        return true;
    }

    public boolean overlapsWith(Trip trip) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime thisDeparture = LocalDateTime.parse(this.trip.getDepartureTime(), formatter);
        LocalDateTime thisArrival = LocalDateTime.parse(this.trip.getArrivalTime(), formatter);
        LocalDateTime otherDeparture = LocalDateTime.parse(trip.getDepartureTime(), formatter);
        LocalDateTime otherArrival = LocalDateTime.parse(trip.getArrivalTime(), formatter);

        return !(thisArrival.isBefore(otherDeparture) || thisDeparture.isAfter(otherArrival));
    }
}