import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.lang3.time.DateUtils;

public abstract class User {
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
        return !Collections.disjoint(stops1, stops2);
    }

    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            Date bookingDate = booking.getBookingDate();
            String bookingMonth = sdf.format(bookingDate);
            if (bookingMonth.equals(currentMonth) && membershipPackage != null && 
                Arrays.stream(membershipPackage.getAwards()).anyMatch(award -> award == Award.POINTS)) {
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
        booking.setBookingDate(new Date());
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            this.bookings.add(booking);
            trip.addBooking(booking);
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
        if (customer.getMembershipPackage() != null && 
            isBookingTimeEligibleForDiscount(bookingTime)) {
            return price * 0.8;
        }
        return price;
    }

    private boolean isBookingTimeEligibleForDiscount(String bookingTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDate = sdf.parse(bookingTime);
            Date twoHoursBeforeDeparture = DateUtils.addHours(sdf.parse(departureTime), -2);
            return bookingDate.before(twoHoursBeforeDeparture);
        } catch (ParseException e) {
            return false;
        }
    }

    public boolean bookSeats(int num) {
        if (num > 0 && num <= this.numberOfSeats) {
            this.numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDep = sdf.parse(newDepartureTime);
            Date newArr = sdf.parse(newArrivalTime);
            
            Date tripDep = sdf.parse(this.departureTime);
            Date tripArr = sdf.parse(this.arrivalTime);
            
            return DateUtils.isSameDay(newDep, tripDep) && 
                   (newDep.before(tripArr) || newArr.after(tripDep));
        } catch (ParseException e) {
            return false;
        }
    }

    public Set<String> getStopStations() {
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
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
    public List<Booking> getBookings() { return bookings; }
    public void addBooking(Booking booking) { this.bookings.add(booking); }
    public List<Stop> getStops() { return stops; }
    public void addStop(Stop stop) { this.stops.add(stop); }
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
        // Check if booking time is at least 2 hours before departure
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingTime = sdf.parse(sdf.format(this.bookingDate));
            Date departureTime = sdf.parse(trip.getDepartureTime());
            
            long diff = departureTime.getTime() - bookingTime.getTime();
            long twoHours = 2 * 60 * 60 * 1000;
            
            if (diff > twoHours) {
                // Check for time overlaps with other bookings
                for (Booking existing : customer.getBookings()) {
                    if (existing.overlapsWith(trip)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ParseException e) {
            return false;
        }
        return false;
    }

    public void updateTripSeats() {
        trip.bookSeats(this.numberOfSeats);
    }

    public boolean overlapsWith(Trip otherTrip) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date thisDep = sdf.parse(this.trip.getDepartureTime());
            Date thisArr = sdf.parse(this.trip.getArrivalTime());
            Date otherDep = sdf.parse(otherTrip.getDepartureTime());
            Date otherArr = sdf.parse(otherTrip.getArrivalTime());
            
            return !(thisArr.before(otherDep) || thisDep.after(otherArr));
        } catch (ParseException e) {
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

class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() { return awards; }
    public void setAwards(Award[] awards) { this.awards = awards; }
}

enum Award {
    CASHBACK, DISCOUNTS, POINTS
}