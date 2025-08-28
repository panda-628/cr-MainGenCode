import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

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

    public List<Trip> getTrips() {
        return trips;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setDriver(this);
    }

    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setDriver(null);
    }

    /**
     * Check if two indirect trips by the same driver share any common stops.
     * @param trip1 The first trip to compare.
     * @param trip2 The second trip to compare.
     * @return True if any stop station is shared, otherwise false.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    /**
     * Validate if a new trip can be posted by the driver.
     * @param newTrip The new trip to validate.
     * @return True if no time conflict, otherwise false.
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

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Compute the total reward points earned by a customer in the given current month.
     * @param currentMonth The target month in "yyyy-MM" format.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            return 0;
        }
        int totalPoints = 0;
        for (Trip trip : getBookedTrips()) {
            if (trip.getDepartureDate().toString().startsWith(currentMonth)) {
                totalPoints += trip.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return True if booking is successful, otherwise false.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
        if (trip == null || !trip.bookSeats(numberOfSeats)) {
            return false;
        }
        Booking booking = new Booking(numberOfSeats, this, trip);
        if (booking.isBookingEligible()) {
            trip.addBooking(booking);
            return true;
        }
        return false;
    }

    private List<Trip> getBookedTrips() {
        List<Trip> bookedTrips = new ArrayList<>();
        for (Trip trip : ((Driver) getDriver()).getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().equals(this)) {
                    bookedTrips.add(trip);
                }
            }
        }
        return bookedTrips;
    }

    private Driver getDriver() {
        // This method is a placeholder and should be implemented based on the actual system's logic
        // to find the driver associated with the customer.
        return null;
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
    private Driver driver;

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

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Calculate the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking in "yyyy-MM-dd HH:mm" format.
     * @return The final price with discount applied if conditions are met, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && Arrays.asList(customer.getMembershipPackage().getAwards()).contains(Award.DISCOUNTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDateTime = sdf.parse(bookingTime);
                Date departureDateTime = sdf.parse(departureDate.toString() + " " + departureTime);
                long diffInMilliseconds = departureDateTime.getTime() - bookingDateTime.getTime();
                long diffInHours = diffInMilliseconds / (1000 * 60 * 60);
                if (diffInHours > 24) {
                    return Math.round((price * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return price;
    }

    /**
     * Book seats on the trip.
     * @param num The number of seats to book.
     * @return True if booking is successful, otherwise false.
     */
    public boolean bookSeats(int num) {
        if (num <= 0 || num > numberOfSeats) {
            return false;
        }
        numberOfSeats -= num;
        return true;
    }

    /**
     * Confirm a booking on the trip.
     * @param seats The number of seats to confirm.
     * @return True if confirmation is successful, otherwise false.
     */
    public boolean confirmBooking(int seats) {
        if (seats <= 0 || seats > numberOfSeats) {
            return false;
        }
        numberOfSeats -= seats;
        return true;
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
     * Check if the new trip time conflicts with any existing trip.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return True if there is a time conflict, otherwise false.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDepartureDateTime = sdf.parse(newDepartureTime);
            Date newArrivalDateTime = sdf.parse(newArrivalTime);
            Date currentDepartureDateTime = sdf.parse(departureDate.toString() + " " + departureTime);
            Date currentArrivalDateTime = sdf.parse(departureDate.toString() + " " + arrivalTime);

            return (newDepartureDateTime.before(currentArrivalDateTime) && newArrivalDateTime.after(currentDepartureDateTime)) ||
                   (newDepartureDateTime.before(currentDepartureDateTime) && newArrivalDateTime.after(currentArrivalDateTime)) ||
                   (newDepartureDateTime.equals(currentDepartureDateTime) && newArrivalDateTime.equals(currentArrivalDateTime));
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTrip(this);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setTrip(null);
    }

    public void addStop(Stop stop) {
        stops.add(stop);
        stop.setTrip(this);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
        stop.setTrip(null);
    }
}

class Stop {
    private String stopStation;
    private Trip trip;

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }
}

class Booking {
    private int numberOfSeats;
    private Customer customer;
    private Trip trip;
    private Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = new Date();
    }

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

    /**
     * Check if the booking is eligible.
     * @return True if the booking is eligible, otherwise false.
     */
    public boolean isBookingEligible() {
        if (trip == null || customer == null) {
            return false;
        }
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDateTime = sdf.parse(bookingDate.toString());
            Date departureDateTime = sdf.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            long diffInMilliseconds = departureDateTime.getTime() - bookingDateTime.getTime();
            long diffInHours = diffInMilliseconds / (1000 * 60 * 60);
            if (diffInHours <= 2) {
                return false;
            }
            for (Booking existingBooking : customer.getBookedTrips()) {
                if (existingBooking.overlapsWith(trip)) {
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Update the number of seats in the trip.
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.bookSeats(numberOfSeats);
        }
    }

    /**
     * Check if the booking overlaps with another trip.
     * @param trip The trip to check for overlap.
     * @return True if there is an overlap, otherwise false.
     */
    public boolean overlapsWith(Trip trip) {
        if (trip == null) {
            return false;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDepartureDateTime = sdf.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            Date bookingArrivalDateTime = sdf.parse(trip.getDepartureDate().toString() + " " + trip.getArrivalTime());
            Date currentDepartureDateTime = sdf.parse(this.trip.getDepartureDate().toString() + " " + this.trip.getDepartureTime());
            Date currentArrivalDateTime = sdf.parse(this.trip.getDepartureDate().toString() + " " + this.trip.getArrivalTime());

            return (bookingDepartureDateTime.before(currentArrivalDateTime) && bookingArrivalDateTime.after(currentDepartureDateTime)) ||
                   (bookingDepartureDateTime.before(currentDepartureDateTime) && bookingArrivalDateTime.after(currentArrivalDateTime)) ||
                   (bookingDepartureDateTime.equals(currentDepartureDateTime) && bookingArrivalDateTime.equals(currentArrivalDateTime));
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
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