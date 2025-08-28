import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    /**
     * Get the user's ID.
     * @return The user's ID.
     */
    public String getId() {
        return ID;
    }

    /**
     * Set the user's ID.
     * @param ID The user's ID.
     */
    public void setId(String ID) {
        this.ID = ID;
    }

    /**
     * Get the user's email.
     * @return The user's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the user's email.
     * @param email The user's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the user's phone number.
     * @return The user's phone number.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set the user's phone number.
     * @param phoneNumber The user's phone number.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips;

    /**
     * Check if two indirect trips share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        return !Collections.disjoint(stops1, stops2);
    }

    /**
     * Check if a driver can post a new trip.
     * @param newTrip The new trip to post.
     * @return true if no time conflict, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Get the list of trips posted by the driver.
     * @return The list of trips.
     */
    public List<Trip> getTrips() {
        return trips;
    }

    /**
     * Set the list of trips posted by the driver.
     * @param trips The list of trips.
     */
    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Calculate total reward points earned by a customer in the given current month.
     * @param currentMonth The target month in yyyy-MM format.
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            if (monthFormat.format(booking.getBookingDate()).equals(currentMonth) && booking.getCustomer().getMembershipPackage().getAwards()[0] == Award.POINTS) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     */
    public void bookTrip(Trip trip, int numberOfSeats) {
        if (trip.isBookingEligible(numberOfSeats)) {
            trip.bookSeats(numberOfSeats);
        }
    }

    /**
     * Get the customer's membership package.
     * @return The customer's membership package.
     */
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    /**
     * Set the customer's membership package.
     * @param membershipPackage The customer's membership package.
     */
    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    private List<Booking> bookings;

    /**
     * Get the list of bookings made by the customer.
     * @return The list of bookings.
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Set the list of bookings made by the customer.
     * @param bookings The list of bookings.
     */
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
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
    private List<Booking> bookings;
    private List<Stop> stops;

    /**
     * Calculate the discounted price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The booking time in yyyy-MM-dd HH:mm format.
     * @return The final price (keep 1 decimal place).
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage().getAwards()[0] == Award.DISCOUNTS && isBookingEligible(bookingTime)) {
            return Math.round((price * 0.8) * 10) / 10.0;
        }
        return price;
    }

    /**
     * Calculate total reward points earned by a customer in the given current month.
     * @param customer The customer making the booking.
     * @param currentMonth The target month in yyyy-MM format.
     * @return Total reward points.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            if (monthFormat.format(booking.getBookingDate()).equals(currentMonth) && booking.getCustomer().getMembershipPackage().getAwards()[0] == Award.POINTS) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on the trip.
     * @param num The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm a booking by updating the trip's available seats.
     * @param seats The number of seats to confirm.
     * @return true if confirmation is successful, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (seats <= numberOfSeats) {
            numberOfSeats -= seats;
            return true;
        }
        return false;
    }

    /**
     * Get the set of stop stations for the trip.
     * @return The set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Check if there is a time conflict between the new trip and existing trips.
     * @param newDepartureTime The departure time of the new trip in yyyy-MM-dd HH:mm format.
     * @param newArrivalTime The arrival time of the new trip in yyyy-MM-dd HH:mm format.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        for (Booking booking : bookings) {
            String bookingDepartureTime = booking.getTrip().getDepartureTime();
            String bookingArrivalTime = booking.getTrip().getArrivalTime();
            if (newDepartureTime.compareTo(bookingDepartureTime) < 0 && newArrivalTime.compareTo(bookingArrivalTime) > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get the departure station of the trip.
     * @return The departure station.
     */
    public String getDepartureStation() {
        return departureStation;
    }

    /**
     * Set the departure station of the trip.
     * @param departureStation The departure station.
     */
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    /**
     * Get the arrival station of the trip.
     * @return The arrival station.
     */
    public String getArrivalStation() {
        return arrivalStation;
    }

    /**
     * Set the arrival station of the trip.
     * @param arrivalStation The arrival station.
     */
    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    /**
     * Get the number of seats available on the trip.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats available on the trip.
     * @param numberOfSeats The number of seats.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the departure date of the trip.
     * @return The departure date.
     */
    public Date getDepartureDate() {
        return departureDate;
    }

    /**
     * Set the departure date of the trip.
     * @param departureDate The departure date.
     */
    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    /**
     * Get the departure time of the trip in yyyy-MM-dd HH:mm format.
     * @return The departure time.
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time of the trip in yyyy-MM-dd HH:mm format.
     * @param departureTime The departure time.
     */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Get the arrival time of the trip in yyyy-MM-dd HH:mm format.
     * @return The arrival time.
     */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time of the trip in yyyy-MM-dd HH:mm format.
     * @param arrivalTime The arrival time.
     */
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Get the price of the trip.
     * @return The price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price of the trip.
     * @param price The price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Get the list of bookings on the trip.
     * @return The list of bookings.
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Set the list of bookings on the trip.
     * @param bookings The list of bookings.
     */
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Get the list of stops for the trip.
     * @return The list of stops.
     */
    public List<Stop> getStops() {
        return stops;
    }

    /**
     * Set the list of stops for the trip.
     * @param stops The list of stops.
     */
    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }
}

class Stop {
    private String stopStation;

    /**
     * Get the stop station.
     * @return The stop station.
     */
    public String getStopStation() {
        return stopStation;
    }

    /**
     * Set the stop station.
     * @param stopStation The stop station.
     */
    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    /**
     * Check if a booking is eligible based on trip availability and booking time.
     * @param bookingTime The booking time in yyyy-MM-dd HH:mm format.
     * @return true if booking is eligible, false otherwise.
     */
    public boolean isBookingEligible(String bookingTime) {
        Date bookingDateTime = new Date(Long.parseLong(bookingTime.replace(" ", "T") + ":00Z") * 1000);
        return trip.confirmBooking(numberOfSeats) && bookingDateTime.before(trip.getDepartureDate()) && bookingDateTime.after(Date.from(trip.getDepartureDate().toInstant().minus(72, ChronoUnit.HOURS)));
    }

    /**
     * Update the trip's available seats after a booking.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if a booking overlaps with another trip.
     * @param trip The trip to check against.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        return this.trip == trip;
    }

    /**
     * Get the number of seats booked in the booking.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats booked in the booking.
     * @param numberOfSeats The number of seats.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the customer who made the booking.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer who made the booking.
     * @param customer The customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the trip on which the booking was made.
     * @return The trip.
     */
    public Trip getTrip() {
        return trip;
    }

    /**
     * Set the trip on which the booking was made.
     * @param trip The trip.
     */
    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    /**
     * Get the booking date.
     * @return The booking date.
     */
    public Date getBookingDate() {
        return bookingDate;
    }

    /**
     * Set the booking date.
     * @param bookingDate The booking date.
     */
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

class MembershipPackage {
    private Award[] awards;

    /**
     * Get the awards associated with the membership package.
     * @return The awards.
     */
    public Award[] getAwards() {
        return awards;
    }

    /**
     * Set the awards associated with the membership package.
     * @param awards The awards.
     */
    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK,
    DISCOUNTS,
    POINTS
}