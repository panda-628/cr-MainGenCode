import java.util.*;

public abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getId() {
        return ID;
    }

    public void setId(String id) {
        this.ID = id;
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
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        // Implement logic to check if two indirect trips share any common stops
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        // Implement logic to validate trip posting feasibility
        return false;
    }
}

 class Customer extends User {
    private MembershipPackage membershipPackage;

    public int computeMonthlyRewardPoints(String currentMonth) {
        // Implement logic to calculate total reward points earned by a customer in the given current month
        return 0;
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        // Implement logic to book seats on a trip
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
        // Implement logic to compute the final price for a booking after applying reward discounts
        return price;
    }

    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        // Implement logic to calculate total reward points earned by a customer for a specific trip
        return 0;
    }

    public boolean bookSeats(int num) {
        // Implement logic to book seats on the trip
        return false;
    }

    public boolean confirmBooking(int seats) {
        // Implement logic to confirm the booking
        return false;
    }

    public Set<String> getStopStations() {
        // Implement logic to get all stop stations for the trip
        return new HashSet<>();
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        // Implement logic to check if there are time conflicts between the new trip and existing trips
        return false;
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

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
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

    public boolean isBookingEligible() {
        // Implement logic to validate booking eligibility
        return false;
    }

    public void updateTripSeats() {
        // Implement logic to update the number of seats on the trip
    }

    public boolean overlapsWith(Trip trip) {
        // Implement logic to check if the booking overlaps with another trip
        return false;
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
    CASHBACK, DISCOUNTS, POINTS
}