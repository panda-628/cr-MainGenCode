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
    }

    public void removeTrip(Trip trip) {
        trips.remove(trip);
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
     * @param newTrip The new trip to be posted.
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
    private List<Booking> bookings = new ArrayList<>();

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Compute the total reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null || !Arrays.asList(membershipPackage.getAwards()).contains(Award.POINTS)) {
            return 0;
        }
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getTrip().getDepartureDate().toString().startsWith(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip for the customer.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return True if booking is successful, otherwise false.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
        if (trip.bookSeats(numberOfSeats)) {
            Booking booking = new Booking(numberOfSeats, this, trip, new Date());
            if (booking.isBookingEligible()) {
                bookings.add(booking);
                trip.confirmBooking(numberOfSeats);
                return true;
            }
        }
        return false;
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

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public void removeStop(Stop stop) {
        stops.remove(stop);
    }

    /**
     * Calculate the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The booking time in "yyyy-MM-dd HH:mm" format.
     * @return The final price after discount (1 decimal place) if conditions are met, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && Arrays.asList(customer.getMembershipPackage().getAwards()).contains(Award.DISCOUNTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDate = sdf.parse(bookingTime);
                Date departureDate = sdf.parse(sdf.format(this.departureDate) + " " + this.departureTime);
                long diffInMinutes = (departureDate.getTime() - bookingDate.getTime()) / (60 * 1000);
                if (diffInMinutes >= 1440) {
                    return Math.round((this.price * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return this.price;
    }

    /**
     * Book seats on the trip.
     * @param num The number of seats to book.
     * @return True if booking is successful, otherwise false.
     */
    public boolean bookSeats(int num) {
        if (num <= this.numberOfSeats) {
            this.numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm booking and update the number of seats.
     * @param seats The number of seats to confirm.
     * @return True if confirmation is successful, otherwise false.
     */
    public boolean confirmBooking(int seats) {
        if (seats <= this.numberOfSeats) {
            this.numberOfSeats -= seats;
            return true;
        }
        return false;
    }

    /**
     * Get a set of stop stations for the trip.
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
            Date newDepartureDate = sdf.parse(newDepartureTime);
            Date newArrivalDate = sdf.parse(newArrivalTime);
            Date currentDepartureDate = sdf.parse(sdf.format(this.departureDate) + " " + this.departureTime);
            Date currentArrivalDate = sdf.parse(sdf.format(this.departureDate) + " " + this.arrivalTime);

            return (newDepartureDate.before(currentArrivalDate) && newArrivalDate.after(currentDepartureDate)) ||
                   (newDepartureDate.equals(currentDepartureDate) && newArrivalDate.equals(currentArrivalDate));
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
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

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        this.numberOfSeats = numberOfSeats;
        this.customer = customer;
        this.trip = trip;
        this.bookingDate = bookingDate;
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
        if (trip == null) {
            return false;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDate = sdf.parse(sdf.format(this.bookingDate) + " " + trip.getDepartureTime());
            Date departureDate = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getDepartureTime());
            long diffInMinutes = (departureDate.getTime() - bookingDate.getTime()) / (60 * 1000);
            if (diffInMinutes < 120) {
                return false;
            }
            for (Booking existingBooking : customer.getBookings()) {
                if (existingBooking.getTrip().getDepartureDate().equals(trip.getDepartureDate()) &&
                    existingBooking.overlapsWith(trip)) {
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
     * Update the number of seats on the trip.
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.confirmBooking(numberOfSeats);
        }
    }

    /**
     * Check if the booking overlaps with another trip.
     * @param trip The trip to check overlap with.
     * @return True if there is an overlap, otherwise false.
     */
    public boolean overlapsWith(Trip trip) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingStart = sdf.parse(sdf.format(this.bookingDate) + " " + this.trip.getDepartureTime());
            Date bookingEnd = sdf.parse(sdf.format(this.bookingDate) + " " + this.trip.getArrivalTime());
            Date tripStart = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getDepartureTime());
            Date tripEnd = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getArrivalTime());

            return (bookingStart.before(tripEnd) && bookingEnd.after(tripStart)) ||
                   (bookingStart.equals(tripStart) && bookingEnd.equals(tripEnd));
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