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
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        return !stops1.isDisjoint(stops2);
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
        trips.add(trip);
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(String ID, String email, String phoneNumber) {
        setId(ID);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        this.membershipPackage = new MembershipPackage();
    }

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Trip trip : getTrips()) {
            if (trip.getDepartureDate().getMonth() == Integer.parseInt(currentMonth) && trip.getDepartureDate().getYear() == new Date().getYear()) {
                totalPoints += trip.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        if (trip.bookSeats(numberOfSeats)) {
            Booking booking = new Booking(numberOfSeats, this, trip, new Date());
            trip.confirmBooking(numberOfSeats);
        }
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    private List<Trip> getTrips() {
        // Assuming trips are managed by a higher-level class
        return new ArrayList<>();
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

    public boolean calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage().getAwards().length > 0 && 
            (new Date(bookingTime).getTime() - departureDate.getTime()) / (24 * 60 * 60 * 1000) >= 24) {
            price *= 0.8;
            return true;
        }
        return false;
    }

    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        return customer.computeMonthlyRewardPoints(currentMonth);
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
        bookings.add(booking);
        return true;
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        return (new Date(newDepartureTime).getTime() < departureDate.getTime() && new Date(newArrivalTime).getTime() > departureDate.getTime()) ||
               (new Date(newDepartureTime).getTime() > departureDate.getTime() && new Date(newDepartureTime).getTime() < arrivalDate.getTime()) ||
               (new Date(newArrivalTime).getTime() > departureDate.getTime() && new Date(newArrivalTime).getTime() < arrivalDate.getTime());
    }

    // Getters and Setters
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

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
    }

    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats);
    }

    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        return trip.getDepartureDate().before(this.bookingDate) && trip.getArrivalDate().after(this.bookingDate);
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