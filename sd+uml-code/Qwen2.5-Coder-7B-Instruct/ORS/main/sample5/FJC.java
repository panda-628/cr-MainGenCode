import java.util.*;
import java.text.SimpleDateFormat;

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    // Getters and Setters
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

    // Method to check if two indirect trips share any common stops
    /**
     * Check if two indirect trips (have ≥1 stop) by the same driver share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        return !Collections.disjoint(stops1, stops2);
    }

    // Method to validate if a driver can post a trip
    /**
     * Validate if a driver can post a trip.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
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

    // Method to compute monthly reward points
    /**
     * Compute total reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return totalPoints = sum(seats * 5) for eligible bookings.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().getMonth() == Integer.parseInt(currentMonth.substring(5))
                    && booking.getBookingDate().getYear() == Integer.parseInt(currentMonth.substring(0, 4))) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    // Method to book a trip
    /**
     * Book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     */
    public void bookTrip(Trip trip, int numberOfSeats) {
        if (trip.bookSeats(numberOfSeats)) {
            Booking booking = new Booking();
            booking.setNumberOfSeats(numberOfSeats);
            booking.setCustomer(this);
            booking.setTrip(trip);
            booking.setBookingDate(new Date());
            bookings.add(booking);
        }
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

    // Method to calculate discounted trip price
    /**
     * Calculate the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The booking time in "yyyy-MM-dd HH:mm" format.
     * @return The final price if conditions are met, otherwise, the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && bookingTime.compareTo(getDepartureTime()) >= 24) {
            return price * 0.8;
        }
        return price;
    }

    // Method to check stop overlap for indirect trips
    /**
     * Check stop overlap for indirect trips.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points earned.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        return computeMonthlyRewardPoints(currentMonth);
    }

    // Method to book seats on a trip
    /**
     * Book seats on a trip.
     * @param num The number of seats to book.
     * @return true if seats are booked successfully, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    // Method to confirm booking
    /**
     * Confirm booking by updating trip seats.
     * @param seats The number of seats to confirm.
     * @return true if booking is confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (bookSeats(seats)) {
            for (Booking booking : bookings) {
                if (booking.getNumberOfSeats() == seats) {
                    booking.updateTripSeats();
                    return true;
                }
            }
        }
        return false;
    }

    // Method to get stop stations
    /**
     * Get the stop stations of the trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    // Method to check if there are time conflicts
    /**
     * Check if there are time conflicts between the new trip and existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there are time conflicts, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        for (Booking booking : bookings) {
            if (booking.getTrip().getDepartureTime().equals(newDepartureTime) 
                    && booking.getTrip().getArrivalTime().equals(newArrivalTime)) {
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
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

    // Getters and Setters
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

    // Method to check booking eligibility
    /**
     * Check if the booking is eligible based on the trip availability.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats);
    }

    // Method to update trip seats
    /**
     * Update trip seats after booking.
     */
    public void updateTripSeats() {
        trip.confirmBooking(numberOfSeats);
    }

    // Method to check if a booking overlaps with another trip
    /**
     * Check if the booking overlaps with another trip.
     * @param trip The other trip.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        return trip.getDepartureStation().equals(getTrip().getDepartureStation())
                && trip.getArrivalStation().equals(getTrip().getArrivalStation())
                && trip.getDepartureTime().equals(getTrip().getDepartureTime())
                && trip.getArrivalTime().equals(getTrip().getArrivalTime());
    }

    // Getters and Setters
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

class MembershipPackage {
    private Award[] awards;

    // Getters and Setters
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