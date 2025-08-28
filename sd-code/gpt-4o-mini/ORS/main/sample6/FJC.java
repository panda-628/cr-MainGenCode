import java.util.ArrayList;
import java.util.Date;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

/**
 * Represents a user in the rideshare system.
 */
class User {
    private String id;
    private String email;
    private String phone;
    private boolean isDriver;
    private String membershipType; // e.g., "None", "Cashback", "Discount", "Points"
    private List<Booking> bookingList;

public User() {
        this.membershipType = "None";
        this.bookingList = new ArrayList<>();
    }
    public User(String id, String email, String phone, boolean isDriver) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
        this.membershipType = "None";
        this.bookingList = new ArrayList<>();
    }

    // Getters and Setters
    // ... (omitted for brevity)

    /**
     * Validates if a customer can book seats on a trip.
     * @param trip The trip to book seats on.
     * @param numSeats The number of seats to book.
     * @return true if booking is valid and seats are updated; otherwise false.
     */
    public boolean validateBookingEligibility(Trip trip, int numSeats) {
        if (trip == null || trip.getAvailableSeats() < numSeats) {
            return false;
        }

        // Check for overlapping bookings
        for (Booking booking : bookingList) {
            if (booking.getBookingDate().equals(new Date())) {
                return false; // Overlapping booking on the same day
            }
        }

        // Check if booking time is at least 2 hours before departure
        Calendar departureTime = Calendar.getInstance();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date tripDeparture = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());
            departureTime.setTime(tripDeparture);
            departureTime.add(Calendar.HOUR, -2);
            if (new Date().after(departureTime.getTime())) {
                return false; // Booking too close to departure
            }
        } catch (ParseException e) {
            return false; // Invalid date format
        }

        // Update trip seats
        trip.setNumSeats(trip.getAvailableSeats() - numSeats);
        return true;
    }
}

/**
 * Represents a trip in the rideshare system.
 */
class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numSeats;
    private String departureDate;
    private String departureTime; // "yyyy-MM-dd HH:mm"
    private String arrivalTime; // "yyyy-MM-dd HH:mm"
    private double price;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int numSeats, String departureDate,
                String departureTime, String arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numSeats = numSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.stops = new ArrayList<>();
    }

    // Getters and Setters
    // ... (omitted for brevity)

    /**
     * Calculates the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time when the booking is made.
     * @return The final price after discount, or original price if conditions not met.
     */
public Trip() {
        this.stops = new ArrayList<>();
    }
    public double calculateDiscountedTripPrice(User customer, Date bookingTime) {
        if (customer.getMembershipType().equals("Points") &&
                bookingTime.before(getDepartureDateMinus24Hours())) {
            return roundToOneDecimal(price * 0.8); // 20% discount
        }
        return price;
    }

    private Date getDepartureDateMinus24Hours() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date departureDateTime = sdf.parse(departureDate + " " + departureTime);
            cal.setTime(departureDateTime);
            cal.add(Calendar.HOUR, -24);
            return cal.getTime();
        } catch (ParseException e) {
            return new Date(); // Return current date if parsing fails
        }
    }

    private double roundToOneDecimal(double value) {
        DecimalFormat df = new DecimalFormat("#.#");
        return Double.parseDouble(df.format(value));
    }

    /**
     * Validates the posting feasibility of a new trip against existing trips.
     * @param existingTrips List of existing trips.
     * @return true if no time conflict exists.
     */
    public boolean validateTripPostingFeasibility(List<Trip> existingTrips) {
        for (Trip existingTrip : existingTrips) {
            if (isTimeConflict(existingTrip)) {
                return false;
            }
        }
        return true;
    }

    private boolean isTimeConflict(Trip existingTrip) {
        // Logic to check if this trip's time overlaps with existingTrip
        // (e.g., compare departure and arrival times)
        return false; // Placeholder for actual conflict logic
    }
}

/**
 * Represents a booking in the rideshare system.
 */
class Booking {
    private User customer;
    private Trip trip;
    private int numSeats;
    private Date bookingDate;

public Booking() {
    }
    public Booking(User customer, Trip trip, int numSeats, Date bookingDate) {
        this.customer = customer;
        this.trip = trip;
        this.numSeats = numSeats;
        this.bookingDate = bookingDate;
    }

    // Getters and Setters
    // ... (omitted for brevity)
}

/**
 * Represents a stop in an indirect trip.
 */
class Stop {
    private String stationName;

public Stop() {
    }
    public Stop(String stationName) {
        this.stationName = stationName;
    }

    // Getters and Setters
    // ... (omitted for brevity)
}
/*=== COMPILE LOG ===
2025-06-30 08:42:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:39: 错误: 找不到符号
        if (trip == null || trip.getAvailableSeats() < numSeats) {
                                ^
  符号:   方法 getAvailableSeats()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:45: 错误: 找不到符号
            if (booking.getBookingDate().equals(new Date())) {
                       ^
  符号:   方法 getBookingDate()
  位置: 类型为Booking的变量 booking
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:54: 错误: 找不到符号
            Date tripDeparture = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());
                                               ^
  符号:   方法 getDepartureDate()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:54: 错误: 找不到符号
            Date tripDeparture = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());
                                                                               ^
  符号:   方法 getDepartureTime()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:65: 错误: 找不到符号
        trip.setNumSeats(trip.getAvailableSeats() - numSeats);
                             ^
  符号:   方法 getAvailableSeats()
  位置: 类型为Trip的变量 trip
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\ORS_sample6\src\FJC.java:105: 错误: 找不到符号
        if (customer.getMembershipType().equals("Points") &&
                    ^
  符号:   方法 getMembershipType()
  位置: 类型为User的变量 customer
6 个错误
=== END COMPILE LOG ===*/
