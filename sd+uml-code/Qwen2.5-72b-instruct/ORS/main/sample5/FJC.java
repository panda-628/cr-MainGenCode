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
     * Determine if two indirect trips by the same driver share any common stops.
     * @param trip1 The first trip to compare.
     * @param trip2 The second trip to compare.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    /**
     * Validate if a new trip can be posted by the driver without time conflicts.
     * @param newTrip The new trip to be posted.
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
     * Calculate total reward points earned by the customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points earned in the given month.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Trip trip : getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().equals(this) && isWithinMonth(booking.getBookingDate(), currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip if the customer is eligible.
     * @param trip The trip to book seats on.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(this, trip, numberOfSeats);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            trip.addBooking(booking);
            return "Booking successful.";
        } else {
            return "Booking failed. Please check eligibility.";
        }
    }

    private boolean isWithinMonth(Date date, String currentMonth) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        return sdf.format(date).equals(currentMonth);
    }

    private List<Trip> getTrips() {
        List<Trip> trips = new ArrayList<>();
        for (Trip trip : getBookings()) {
            trips.add(trip);
        }
        return trips;
    }

    private List<Trip> getBookings() {
        List<Trip> trips = new ArrayList<>();
        for (Trip trip : Driver.getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().equals(this)) {
                    trips.add(trip);
                }
            }
        }
        return trips;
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
     * Compute the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The booking time in "yyyy-MM-dd HH:mm" format.
     * @return The final price after applying discounts, or the original price if conditions are not met.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().length > 0) {
            try {
                Date bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(bookingTime);
                Date departureDate = getDepartureDate();
                long hoursBeforeDeparture = (departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60);
                if (hoursBeforeDeparture >= 24) {
                    return Math.round((getPrice() * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return getPrice();
    }

    /**
     * Book seats on the trip if available.
     * @param num The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (getNumberOfSeats() >= num) {
            setNumberOfSeats(getNumberOfSeats() - num);
            return true;
        }
        return false;
    }

    /**
     * Confirm the booking and update the number of seats.
     * @param seats The number of seats to confirm.
     * @return true if booking is confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (bookSeats(seats)) {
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
     * Check if the new trip time conflicts with any existing trips.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            Date newDepartureDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(newDepartureTime);
            Date newArrivalDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(newArrivalTime);
            for (Trip trip : Driver.getTrips()) {
                if (trip.getDriver().equals(getDriver()) && (newDepartureDate.before(trip.getArrivalDate()) && newDepartureDate.after(trip.getDepartureDate()) ||
                        newArrivalDate.before(trip.getArrivalDate()) && newArrivalDate.after(trip.getDepartureDate()) ||
                        newDepartureDate.equals(trip.getDepartureDate()) || newArrivalDate.equals(trip.getArrivalDate()))) {
                    return true;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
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

    public Booking(Customer customer, Trip trip, int numberOfSeats) {
        this.customer = customer;
        this.trip = trip;
        this.numberOfSeats = numberOfSeats;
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

    public Trip getTrip() {
        return trip;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    /**
     * Check if the booking is eligible.
     * @return true if the booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip == null || customer == null) {
            return false;
        }
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        try {
            Date bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(bookingDate));
            Date departureDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            long hoursBeforeDeparture = (departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60);
            if (hoursBeforeDeparture < 2) {
                return false;
            }
            for (Booking existingBooking : customer.getBookings()) {
                if (existingBooking.getTrip().getDepartureDate().equals(trip.getDepartureDate()) &&
                    existingBooking.overlapsWith(trip)) {
                    return false;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * Update the number of seats on the trip.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with another trip.
     * @param trip The trip to check for overlap.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        try {
            Date bookingStart = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(this.trip.getDepartureDate().toString() + " " + this.trip.getDepartureTime());
            Date bookingEnd = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(this.trip.getDepartureDate().toString() + " " + this.trip.getArrivalTime());
            Date tripStart = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            Date tripEnd = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(trip.getDepartureDate().toString() + " " + trip.getArrivalTime());
            return (bookingStart.before(tripEnd) && bookingEnd.after(tripStart));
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