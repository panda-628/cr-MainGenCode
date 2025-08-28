import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;

// Enum for Award types
enum Award {
    CASHBACK, DISCOUNTS, POINTS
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

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        stops1.retainAll(stops2);
        return !stops1.isEmpty();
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
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        for (Booking booking : bookings) {
            String bookingMonth = booking.getBookingDate().format(formatter);
            if (bookingMonth.equals(currentMonth) && membershipPackage != null) {
                Award[] awards = membershipPackage.getAwards();
                for (Award award : awards) {
                    if (award == Award.POINTS) {
                        totalPoints += booking.getNumberOfSeats() * 5;
                        break;
                    }
                }
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking();
        booking.setNumberOfSeats(numberOfSeats);
        booking.setCustomer(this);
        booking.setTrip(trip);
        Calendar calendar = Calendar.getInstance();
        booking.setBookingDate(calendar.getTime());
        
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
        if (customer.getMembershipPackage() != null && isBookingTimeEligible(bookingTime)) {
            return getPrice() * 0.8;
        }
        return getPrice();
    }

    private boolean isBookingTimeEligible(String bookingTime) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, formatter);
            LocalDateTime departureDateTime = LocalDateTime.parse(departureTime, formatter);
            
            return departureDateTime.minusHours(24).isAfter(bookingDateTime);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean bookSeats(int num) {
        if (num > 0 && num <= getNumberOfSeats()) {
            setNumberOfSeats(getNumberOfSeats() - num);
            return true;
        }
        return false;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime thisDeparture = LocalDateTime.parse(this.departureTime, formatter);
            LocalDateTime thisArrival = LocalDateTime.parse(this.arrivalTime, formatter);
            
            LocalDateTime newDeparture = LocalDateTime.parse(newDepartureTime, formatter);
            LocalDateTime newArrival = LocalDateTime.parse(newArrivalTime, formatter);
            
            return !(newArrival.isBefore(thisDeparture) || newDeparture.isAfter(thisArrival));
        } catch (Exception e) {
            return false;
        }
    }

    // Getters and Setters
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
}

class Stop {
    private String stopStation;

    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public boolean isBookingEligible() {
        // Implement eligibility checks here
        return true;
    }

    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - this.numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime thisDeparture = LocalDateTime.parse(this.trip.getDepartureTime(), formatter);
            LocalDateTime thisArrival = LocalDateTime.parse(this.trip.getArrivalTime(), formatter);
            
            LocalDateTime otherDeparture = LocalDateTime.parse(trip.getDepartureTime(), formatter);
            LocalDateTime otherArrival = LocalDateTime.parse(trip.getArrivalTime(), formatter);
            
            return !(thisArrival.isBefore(otherDeparture) || thisDeparture.isAfter(otherArrival));
        } catch (Exception e) {
            return false;
        }
    }

    // Getters and Setters
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
}