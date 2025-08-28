import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    /**
     * Gets the ID of the user.
     * @return The user's ID.
     */
    public String getId() {
        return ID;
    }

    /**
     * Sets the ID of the user.
     * @param ID The new ID.
     */
    public void setId(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the email of the user.
     * @return The user's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the user.
     * @param email The new email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the phone number of the user.
     * @return The user's phone number.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number of the user.
     * @param phoneNumber The new phone number.
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

class Driver extends User {
    private List<Trip> trips = new ArrayList<>();

    /**
     * Checks if two trips overlap.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return True if the trips overlap, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        for (Stop stop1 : trip1.getStops()) {
            for (Stop stop2 : trip2.getStops()) {
                if (stop1.getStopStation().equals(stop2.getStopStation())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Validates if a driver can post a new trip.
     * @param newTrip The new trip to post.
     * @return True if the trip can be posted, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a trip to the driver's list of trips.
     * @param trip The trip to add.
     */
    public void addTrip(Trip trip) {
        trips.add(trip);
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    /**
     * Computes the monthly reward points for a customer.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getBookingDate().getMonth() == new SimpleDateFormat("MM").parse(currentMonth).getMonth()) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books a trip for the customer.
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
            trip.confirmBooking(numberOfSeats);
        }
    }

    /**
     * Adds a booking to the customer's list of bookings.
     * @param booking The booking to add.
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Checks if two indirect trips overlap.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return True if the trips overlap, false otherwise.
     */
    public boolean checkStopOverlapForIndirectTrips(Trip trip1, Trip trip2) {
        return checkStopOverlap(trip1, trip2);
    }

    private List<Booking> bookings = new ArrayList<>();

    /**
     * Gets the customer's list of bookings.
     * @return The list of bookings.
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Sets the customer's membership package.
     * @param membershipPackage The new membership package.
     */
    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Gets the customer's membership package.
     * @return The membership package.
     */
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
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
     * Calculates the discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking.
     * @return The discounted price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().length > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            try {
                Date bookingDate = sdf.parse(bookingTime);
                if (bookingDate.before(departureDate) && (departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60) >= 24) {
                    return price * 0.8;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return price;
    }

    /**
     * Calculates the monthly reward points for a booking.
     * @param customer The customer making the booking.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        return numberOfSeats * 5;
    }

    /**
     * Books seats on the trip.
     * @param num The number of seats to book.
     * @return True if the seats were booked, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirms the booking on the trip.
     * @param seats The number of seats to confirm.
     */
    public void confirmBooking(int seats) {
        Booking booking = new Booking();
        booking.setNumberOfSeats(seats);
        booking.setTrip(this);
        bookings.add(booking);
    }

    /**
     * Gets the set of stop stations on the trip.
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
     * Checks if the new trip time conflicts with existing trips.
     * @param newDepartureTime The departure time of the new trip.
     * @param newArrivalTime The arrival time of the new trip.
     * @return True if there is a conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date newDeparture = sdf.parse(newDepartureTime);
            Date newArrival = sdf.parse(newArrivalTime);
            for (Booking booking : bookings) {
                Date bookingDeparture = sdf.parse(booking.getTrip().getDepartureTime());
                Date bookingArrival = sdf.parse(booking.getTrip().getArrivalTime());
                if ((bookingDeparture.before(newDeparture) && bookingArrival.after(newDeparture)) ||
                    (bookingDeparture.before(newArrival) && bookingArrival.after(newArrival))) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Gets the departure station of the trip.
     * @return The departure station.
     */
    public String getDepartureStation() {
        return departureStation;
    }

    /**
     * Sets the departure station of the trip.
     * @param departureStation The new departure station.
     */
    public void setDepartureStation(String departureStation) {
        this.departureStation = departureStation;
    }

    /**
     * Gets the arrival station of the trip.
     * @return The arrival station.
     */
    public String getArrivalStation() {
        return arrivalStation;
    }

    /**
     * Sets the arrival station of the trip.
     * @param arrivalStation The new arrival station.
     */
    public void setArrivalStation(String arrivalStation) {
        this.arrivalStation = arrivalStation;
    }

    /**
     * Gets the number of seats on the trip.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Sets the number of seats on the trip.
     * @param numberOfSeats The new number of seats.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Gets the departure date of the trip.
     * @return The departure date.
     */
    public Date getDepartureDate() {
        return departureDate;
    }

    /**
     * Sets the departure date of the trip.
     * @param departureDate The new departure date.
     */
    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    /**
     * Gets the departure time of the trip.
     * @return The departure time.
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time of the trip.
     * @param departureTime The new departure time.
     */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Gets the arrival time of the trip.
     * @return The arrival time.
     */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Sets the arrival time of the trip.
     * @param arrivalTime The new arrival time.
     */
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Gets the price of the trip.
     * @return The price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the trip.
     * @param price The new price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Adds a stop to the trip.
     * @param stop The stop to add.
     */
    public void addStop(Stop stop) {
        stops.add(stop);
    }

    /**
     * Gets the list of stops on the trip.
     * @return The list of stops.
     */
    public List<Stop> getStops() {
        return stops;
    }
}

class Stop {
    private String stopStation;

    /**
     * Gets the stop station.
     * @return The stop station.
     */
    public String getStopStation() {
        return stopStation;
    }

    /**
     * Sets the stop station.
     * @param stopStation The new stop station.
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
     * Checks if the booking is eligible.
     * @return True if the booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats);
    }

    /**
     * Updates the seats on the trip.
     */
    public void updateTripSeats() {
        trip.confirmBooking(numberOfSeats);
    }

    /**
     * Checks if the booking overlaps with another trip.
     * @param trip The trip to check.
     * @return True if the bookings overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        return trip.isTimeConflicting(getTrip().getDepartureTime(), getTrip().getArrivalTime());
    }

    /**
     * Gets the number of seats in the booking.
     * @return The number of seats.
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Sets the number of seats in the booking.
     * @param numberOfSeats The new number of seats.
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Gets the customer making the booking.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer making the booking.
     * @param customer The new customer.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Gets the trip being booked.
     * @return The trip.
     */
    public Trip getTrip() {
        return trip;
    }

    /**
     * Sets the trip being booked.
     * @param trip The new trip.
     */
    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    /**
     * Gets the booking date.
     * @return The booking date.
     */
    public Date getBookingDate() {
        return bookingDate;
    }

    /**
     * Sets the booking date.
     * @param bookingDate The new booking date.
     */
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
}

class MembershipPackage {
    private Award[] awards;

    /**
     * Gets the awards of the membership package.
     * @return The awards.
     */
    public Award[] getAwards() {
        return awards;
    }

    /**
     * Sets the awards of the membership package.
     * @param awards The new awards.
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