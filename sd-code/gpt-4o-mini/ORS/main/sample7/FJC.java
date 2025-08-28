import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class User {
    private String id;
    private String email;
    private String phoneNumber;
    private Membership membership;
    private List<Trip> bookedTrips = new ArrayList<>();
    private List<Trip> postedTrips = new ArrayList<>();

    // Getters and Setters
public User() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public List<Trip> getBookedTrips() { return bookedTrips; }
    public List<Trip> getPostedTrips() { return postedTrips; }

    // Method to book a trip
    public String bookTrip(Trip trip, int seats) {
        if (trip.validateBookingEligibility(this, seats)) {
            bookedTrips.add(trip);
            trip.setAvailableSeats(trip.getAvailableSeats() - seats);
            return "Booking successful.";
        }
        return "Booking failed due to eligibility issues.";
    }
}

class Trip {
    private String departureStation;
    private String arrivalStation;
    private int totalSeats;
    private int availableSeats;
    private Date departureTime;
    private Date arrivalTime;
    private double price;
    private List<Stop> stops = new ArrayList<>();

    // Getters and Setters
public Trip() {
    }
    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }
    
    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }
    
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    
    public Date getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public List<Stop> getStops() { return stops; }

    /**
     * Validate booking eligibility for a trip.
     * @param customer The customer trying to book the trip
     * @param seats The number of seats the customer wants to book
     * @return true if booking is eligible, false otherwise
     */
    public boolean validateBookingEligibility(User customer, int seats) {
        // Check if there are available seats
        if (availableSeats < seats) return false;

        // Check booking time
        Date currentBookingTime = new Date();
        long twoHoursBeforeDeparture = departureTime.getTime() - 2 * 60 * 60 * 1000;
        if (currentBookingTime.getTime() >= twoHoursBeforeDeparture) return false;

        // Check for overlapping bookings
        for (Trip bookedTrip : customer.getBookedTrips()) {
            if (bookedTrip.getDepartureTime().getDay() == this.departureTime.getDay()) {
                if (bookedTrip.getDepartureTime().before(this.arrivalTime) && this.departureTime.before(bookedTrip.getArrivalTime())) {
                    return false; // Overlap found
                }
            }
        }
        return true;
    }

    /**
     * Calculate discounted trip price based on customer membership and booking time.
     * @param customer The customer making the booking
     * @return The final price after discount if applicable, otherwise the original price
     */
    public double calculateDiscountedTripPrice(User customer) {
        if (customer.getMembership() != null && customer.getMembership().isPointsReward() &&
            (new Date().getTime() + 24 * 60 * 60 * 1000) < departureTime.getTime()) {
            return Math.round(price * 0.8 * 10.0) / 10.0; // 20% off
        }
        return price; // No discount
    }
}

class Stop {
    private String stopStation;

    // Getters and Setters
public Stop() {
    }
    public String getStopStation() { return stopStation; }
    public void setStopStation(String stopStation) { this.stopStation = stopStation; }
}

class Membership {
    private boolean pointsReward;

    // Getters and Setters
public Membership() {
    }
    public boolean isPointsReward() { return pointsReward; }
    public void setPointsReward(boolean pointsReward) { this.pointsReward = pointsReward; }
}

 class RideshareSystem {
public RideshareSystem() {
    }
    public static void main(String[] args) {
        // Example usage would go here
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:23
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample7\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
=== END COMPILE LOG ===*/
