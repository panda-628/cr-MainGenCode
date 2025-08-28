import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// Define the Award enum
enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}

// MembershipPackage class
class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

// Stop class
class Stop {
    private String stopStation;

    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

// Booking class
class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    public boolean isBookingEligible() {
        // Check if booking time is at least 2 hours before departure
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingTime = LocalDateTime.from(formatter.format(bookingDate));
        LocalDateTime departureTime = LocalDateTime.from(formatter.format(trip.getDepartureTime()));
        
        long hours = ChronoUnit.HOURS.between(bookingTime, departureTime);
        if (hours < 2) {
            return false;
        }
        
        // Check for overlapping bookings on the same day
        List<Booking> customerBookings = customer.getBookings();
        for (Booking existingBooking : customerBookings) {
            if (existingBooking.overlapsWith(trip)) {
                return false;
            }
        }
        
        return true;
    }

    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    public boolean overlapsWith(Trip otherTrip) {
        // Check if time periods overlap
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime thisDeparture = LocalDateTime.from(formatter.format(trip.getDepartureTime()));
        LocalDateTime thisArrival = LocalDateTime.from(formatter.format(trip.getArrivalTime()));
        LocalDateTime otherDeparture = LocalDateTime.from(formatter.format(otherTrip.getDepartureTime()));
        LocalDateTime otherArrival = LocalDateTime.from(formatter.format(otherTrip.getArrivalTime()));
        
        return !(thisArrival.isBefore(otherDeparture) || thisDeparture.isAfter(otherArrival));
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public Date getBookingDate() {
        return bookingDate;
    }
}

// Trip class
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private Date departureDate;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int numberOfSeats,
                Date departureDate, String departureTime, String arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime bookingDateTime = LocalDateTime.from(formatter.format(bookingTime));
            LocalDateTime departureDateTime = LocalDateTime.from(formatter.format(departureTime));
            
            long hours = ChronoUnit.HOURS.between(bookingDateTime, departureDateTime);
            if (hours >= 24) {
                return price * 0.8;
            }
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

    public boolean confirmBooking(int seats) {
        Booking booking = new Booking(seats, null, this, new Date());
        if (booking.isBookingEligible()) {
            bookings.add(booking);
            booking.updateTripSeats();
            return true;
        }
        return false;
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
        LocalDateTime newDep = LocalDateTime.from(formatter.format(newDepartureTime));
        LocalDateTime newArr = LocalDateTime.from(formatter.format(newArrivalTime));
        LocalDateTime thisDep = LocalDateTime.from(formatter.format(departureTime));
        LocalDateTime thisArr = LocalDateTime.from(formatter.format(arrivalTime));
        
        return !(thisArr.isBefore(newDep) || thisDep.isAfter(newArr));
    }

    // Getters and setters
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Date getDepartureDate() { return departureDate; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Booking> getBookings() { return bookings; }
    public void addStop(Stop stop) { stops.add(stop); }
}

// Customer class
class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings;

    public Customer(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.bookings = new ArrayList<>();
    }

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : bookings) {
            String bookingMonth = formatter.format(booking.getBookingDate());
            if (bookingMonth.equals(currentMonth) && getMembershipPackage() != null) {
                Award[] awards = getMembershipPackage().getAwards();
                if (Arrays.stream(awards).anyMatch(award -> award == Award.POINTS)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        if (booking.isBookingEligible()) {
            trip.confirmBooking(numberOfSeats);
            bookings.add(booking);
        }
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}

// Driver class
class Driver extends User {
    private List<Trip> trips;

    public Driver(String id, String email, String phoneNumber) {
        super(id, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        trip1Stops.retainAll(trip2Stops);
        return !trip1Stops.isEmpty();
    }

    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }
}

// Abstract User class
abstract class User {
    protected String id;
    protected String email;
    protected String phoneNumber;

    public User(String id, String email, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}