import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    /**
     * Get the user ID
     * @return The user ID
     */
    public String getId() {
        return ID;
    }

    /**
     * Set the user ID
     * @param ID The user ID
     */
    public void setId(String ID) {
        this.ID = ID;
    }

    /**
     * Get the user email
     * @return The user email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the user email
     * @param email The user email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the user phone number
     * @return The user phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set the user phone number
     * @param phoneNumber The user phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Check if two indirect trips share any common stops
     * @param trip1 The first trip
     * @param trip2 The second trip
     * @return true if any stop station is shared, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        return !Collections.disjoint(trip1.getStopStations(), trip2.getStopStations());
    }

    /**
     * Check if a driver can post a new trip
     * @param newTrip The new trip to be posted
     * @return true if no time conflict, false otherwise
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (newTrip.isTimeConflicting(existingTrip.getDepartureTime(), existingTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Add a trip to the driver's list of trips
     * @param trip The trip to be added
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    /**
     * Remove a trip from the driver's list of trips
     * @param trip The trip to be removed
     */
    public void removeTrip(Trip trip) {
        trips.remove(trip);
    }

    /**
     * Get the list of trips posted by the driver
     * @return The list of trips
     */
    public List<Trip> getTrips() {
        return trips;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Compute monthly reward points earned by a customer
     * @param currentMonth The current month in "yyyy-MM" format
     * @return The total reward points
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().getMonth() == Integer.parseInt(currentMonth.substring(5, 7)) &&
                booking.getBookingDate().getYear() == Integer.parseInt(currentMonth.substring(0, 4))) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip
     * @param trip The trip to book seats on
     * @param numberOfSeats The number of seats to book
     */
    public void bookTrip(Trip trip, int numberOfSeats) {
        if (trip.bookSeats(numberOfSeats)) {
            Booking booking = new Booking();
            booking.setNumberOfSeats(numberOfSeats);
            booking.setCustomer(this);
            booking.setTrip(trip);
            booking.setBookingDate(new Date());
            bookings.add(booking);
            trip.confirmBooking(numberOfSeats);
        }
    }

    /**
     * Get the customer's membership package
     * @return The membership package
     */
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    /**
     * Set the customer's membership package
     * @param membershipPackage The membership package
     */
    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Get the list of bookings made by the customer
     * @return The list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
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

    /**
     * Calculate the discounted price for a booking
     * @param customer The customer making the booking
     * @param bookingTime The time of the booking in "yyyy-MM-dd HH:mm" format
     * @return The discounted price if applicable, otherwise the original price
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && isDiscountApplicable(bookingTime)) {
            return Math.round((price * 0.8) * 10.0) / 10.0;
        }
        return price;
    }

    /**
     * Calculate monthly points for a customer
     * @param customer The customer
     * @param currentMonth The current month in "yyyy-MM" format
     * @return The total points
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        return customer.computeMonthlyRewardPoints(currentMonth);
    }

    /**
     * Book seats on the trip
     * @param num The number of seats to book
     * @return true if the seats were successfully booked, false otherwise
     */
    public boolean bookSeats(int num) {
        if (num <= numberOfSeats) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm a booking and update the number of seats
     * @param seats The number of seats confirmed
     */
    public void confirmBooking(int seats) {
        bookSeats(seats);
    }

    /**
     * Get the set of stop stations for the trip
     * @return The set of stop stations
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    /**
     * Check if there is a time conflict with an existing trip
     * @param newDepartureTime The departure time of the new trip in "yyyy-MM-dd HH:mm" format
     * @param newArrivalTime The arrival time of the new trip in "yyyy-MM-dd HH:mm" format
     * @return true if there is a conflict, false otherwise
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date newDeparture = formatter.parse(newDepartureTime);
            Date newArrival = formatter.parse(newArrivalTime);
            for (Trip existingTrip : bookings) {
                Date existingDeparture = formatter.parse(existingTrip.getDepartureTime());
                Date existingArrival = formatter.parse(existingTrip.getArrivalTime());
                if ((newDeparture.before(existingArrival) && newArrival.after(existingDeparture)) ||
                    (newDeparture.equals(existingArrival) || newArrival.equals(existingDeparture))) {
                    return true;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Get the departure station
     * @return The departure station
     */
    public String getDepartureStation() {
        return departureStation;
    }

    /**
     * Set the departure station
     * @param departureStation The departure station
     */
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    /**
     * Get the arrival station
     * @return The arrival station
     */
    public String getArrivalStation() {
        return arrivalStation;
    }

    /**
     * Set the arrival station
     * @param arrivalStation The arrival station
     */
    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    /**
     * Get the number of seats
     * @return The number of seats
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats
     * @param numberOfSeats The number of seats
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the departure date
     * @return The departure date
     */
    public Date getDepartureDate() {
        return departureDate;
    }

    /**
     * Set the departure date
     * @param departureDate The departure date
     */
    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    /**
     * Get the departure time
     * @return The departure time
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Set the departure time
     * @param departureTime The departure time
     */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Get the arrival time
     * @return The arrival time
     */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Set the arrival time
     * @param arrivalTime The arrival time
     */
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Get the price
     * @return The price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set the price
     * @param price The price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Get the list of bookings
     * @return The list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Add a booking to the trip
     * @param booking The booking to be added
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Remove a booking from the trip
     * @param booking The booking to be removed
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Get the list of stops
     * @return The list of stops
     */
    public List<Stop> getStops() {
        return stops;
    }

    /**
     * Add a stop to the trip
     * @param stop The stop to be added
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Remove a stop from the trip
     * @param stop The stop to be removed
     */
    public void removeStop(Stop stop) {
        stops.remove(stop);
    }
}

class Stop {
    private String stopStation;

    /**
     * Get the stop station
     * @return The stop station
     */
    public String getStopStation() {
        return stopStation;
    }

    /**
     * Set the stop station
     * @param stopStation The stop station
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
     * Check if the booking is eligible
     * @return true if the booking is eligible, false otherwise
     */
    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats) && !overlapsWith(trip);
    }

    /**
     * Update the number of seats on the trip
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with an existing trip
     * @param trip The trip to compare
     * @return true if there is an overlap, false otherwise
     */
    public boolean overlapsWith(Trip trip) {
        return this.trip.getDepartureTime().equals(trip.getDepartureTime()) &&
               this.trip.getArrivalTime().equals(trip.getArrivalTime());
    }

    /**
     * Get the number of seats
     * @return The number of seats
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Set the number of seats
     * @param numberOfSeats The number of seats
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Get the customer
     * @return The customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Set the customer
     * @param customer The customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Get the trip
     * @return The trip
     */
    public Trip getTrip() {
        return trip;
    }

    /**
     * Set the trip
     * @param trip The trip
     */
    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    /**
     * Get the booking date
     * @return The booking date
     */
    public Date getBookingDate() {
        return bookingDate;
    }

    /**
     * Set the booking date
     * @param bookingDate The booking date
     */
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

class MembershipPackage {
    private Award[] awards;

    /**
     * Get the awards
     * @return The awards
     */
    public Award[] getAwards() {
        return awards;
    }

    /**
     * Set the awards
     * @param awards The awards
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