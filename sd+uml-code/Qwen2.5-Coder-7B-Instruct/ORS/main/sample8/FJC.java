import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    /**
     * Get the user ID.
     * @return The user ID.
     */
    public String getId() {
        return ID;
    }

    /**
     * Set the user ID.
     * @param ID The user ID to set.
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
     * @param email The user's email to set.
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
     * @param phoneNumber The user's phone number to set.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips;

    public Driver() {
        this.trips = new ArrayList<>();
    }

    /**
     * Check if two indirect trips share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> set1 = trip1.getStopStations();
        Set<String> set2 = trip2.getStopStations();
        for (String station : set1) {
            if (set2.contains(station)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if a trip can be posted by the driver.
     * @param newTrip The trip to be posted.
     * @return true if posting is feasible, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer() {
        this.membershipPackage = null;
    }

    /**
     * Compute total reward points earned by the customer in a given month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        MembershipPackage membership = this.membershipPackage;
        if (membership != null && Arrays.asList(membership.getAwards()).contains(Award.POINTS)) {
            List<Booking> bookings = this.getBookings();
            for (Booking booking : bookings) {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM");
                if (format.format(booking.getBookingDate()).equals(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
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
        if (trip.bookSeats(numberOfSeats)) {
            trip.confirmBooking(numberOfSeats);
        }
    }

    private List<Booking> getBookings() {
        // Assume this method is implemented to fetch a list of bookings for the customer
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
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip() {
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }

    /**
     * Calculate the discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking.
     * @return The discounted price if eligible, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        MembershipPackage membership = customer.getMembershipPackage();
        if (membership != null && Arrays.asList(membership.getAwards()).contains(Award.DISCOUNTS)) {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            try {
                Date bookingDate = format.parse(bookingTime);
                Date departureDate = format.parse(this.departureTime);
                if ((departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60 * 24) >= 24) {
                    return this.price * 0.8;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.price;
    }

    /**
     * Calculate monthly reward points for a customer.
     * @param customer The customer.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        int totalPoints = 0;
        MembershipPackage membership = customer.getMembershipPackage();
        if (membership != null && Arrays.asList(membership.getAwards()).contains(Award.POINTS)) {
            List<Booking> bookings = customer.getBookings();
            for (Booking booking : bookings) {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM");
                if (format.format(booking.getBookingDate()).equals(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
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
        if (this.numberOfSeats >= num) {
            this.numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm a booking and update the trip's details.
     * @param seats The number of seats confirmed.
     */
    public void confirmBooking(int seats) {
        Booking booking = new Booking();
        booking.setNumberOfSeats(seats);
        booking.setCustomer(this);
        booking.setTrip(this);
        booking.setBookingDate(new Date());
        this.bookings.add(booking);
    }

    /**
     * Get the set of stop stations for the trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Check if the new trip time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date newDeparture = null;
        Date newArrival = null;
        try {
            newDeparture = format.parse(newDepartureTime);
            newArrival = format.parse(newArrivalTime);
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Trip trip : this.getDriver().getTrips()) {
            Date tripDeparture = format.parse(trip.getDepartureTime());
            Date tripArrival = format.parse(trip.getArrivalTime());
            if ((newDeparture.before(tripDeparture) && newArrival.after(tripDeparture) && newArrival.before(tripArrival)) ||
                (newDeparture.after(tripDeparture) && newDeparture.before(tripArrival) && newArrival.after(tripArrival)) ||
                (newDeparture.before(tripDeparture) && newArrival.after(tripArrival))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get the departure station.
     * @return The departure station.
     */
    public String getDepartureStation() {
        return departureStation;
    }

    /**
     * Set the departure station.
     * @param departureStation The departure station to set.
     */
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    /**
     * Get the arrival station.
     * @return The arrival station.
     */
    public String getArrivalStation() {
        return arrivalStation;
    }

    /**
     * Set the arrival station.
     * @param arrivalStation The arrival station to set.
     */
    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    /**
     * Get the number of seats.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats.
     * @param numberOfSeats The number of seats to set.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the departure date.
     * @return The departure date.
     */
    public Date getDepartureDate() {
        return departureDate;
    }

    /**
     * Set the departure date.
     * @param departureDate The departure date to set.
     */
    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    /**
     * Get the departure time.
     * @return The departure time.
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time.
     * @param departureTime The departure time to set.
     */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Get the arrival time.
     * @return The arrival time.
     */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time.
     * @param arrivalTime The arrival time to set.
     */
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Get the price.
     * @return The price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price.
     * @param price The price to set.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    private Driver getDriver() {
        // Assume this method is implemented to fetch the driver associated with the trip
        return new Driver();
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
     * @param stopStation The stop station to set.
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
     * Check if the booking is eligible.
     * @return true if eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() >= numberOfSeats && !trip.isTimeConflicting(trip.getDepartureTime(), trip.getArrivalTime())) {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingTime = new Date();
            if ((trip.getDepartureDate().getTime() - bookingTime.getTime()) / (1000 * 60 * 60) >= 2) {
                return true;
            }
        }
        return false;
    }

    /**
     * Update the trip's seats after booking.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with another trip.
     * @param trip The trip to compare with.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingTime = this.bookingDate;
        Date tripDeparture = format.parse(trip.getDepartureTime());
        Date tripArrival = format.parse(trip.getArrivalTime());
        return bookingTime.after(tripDeparture) && bookingTime.before(tripArrival);
    }

    /**
     * Get the number of seats booked.
     * @return The number of seats booked.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats booked.
     * @param numberOfSeats The number of seats to set.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the customer associated with the booking.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer associated with the booking.
     * @param customer The customer to set.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the trip associated with the booking.
     * @return The trip.
     */
    public Trip getTrip() {
        return trip;
    }

    /**
     * Set the trip associated with the booking.
     * @param trip The trip to set.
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
     * @param bookingDate The booking date to set.
     */
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

class MembershipPackage {
    private Award[] awards;

    /**
     * Get the awards in the membership package.
     * @return An array of awards.
     */
    public Award[] getAwards() {
        return awards;
    }

    /**
     * Set the awards in the membership package.
     * @param awards The awards to set.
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