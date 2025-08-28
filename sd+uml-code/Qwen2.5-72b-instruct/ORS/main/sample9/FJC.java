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
     * @param trip1 The first trip to check.
     * @param trip2 The second trip to check.
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    /**
     * Validate if the driver can post a new trip based on time conflicts with existing trips.
     * @param newTrip The new trip to validate.
     * @return true if no time conflict, false otherwise.
     * @throws ParseException If the date format is invalid.
     */
    public boolean canPostTrip(Trip newTrip) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date newDepartureTime = sdf.parse(newTrip.getDepartureDate() + " " + newTrip.getDepartureTime());
        Date newArrivalTime = sdf.parse(newTrip.getDepartureDate() + " " + newTrip.getArrivalTime());

        for (Trip trip : trips) {
            Date tripDepartureTime = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());
            Date tripArrivalTime = sdf.parse(trip.getDepartureDate() + " " + trip.getArrivalTime());

            if (newDepartureTime.before(tripArrivalTime) && newDepartureTime.after(tripDepartureTime) ||
                newArrivalTime.before(tripArrivalTime) && newArrivalTime.after(tripDepartureTime) ||
                newDepartureTime.equals(tripDepartureTime) || newArrivalTime.equals(tripArrivalTime)) {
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
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        if (membershipPackage != null && membershipPackage.getAwards().length > 0) {
            for (Award award : membershipPackage.getAwards()) {
                if (award == Award.POINTS) {
                    for (Trip trip : getTrips()) {
                        for (Booking booking : trip.getBookings()) {
                            if (booking.getCustomer().getId().equals(this.getId()) &&
                                currentMonth.equals(new SimpleDateFormat("yyyy-MM").format(booking.getBookingDate()))) {
                                totalPoints += booking.getNumberOfSeats() * 5;
                            }
                        }
                    }
                }
            }
        }
        return totalPoints;
    }

    /**
     * Book seats on a trip if the customer is eligible.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is successful, false otherwise.
     * @throws ParseException If the date format is invalid.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) throws ParseException {
        Booking booking = new Booking(numberOfSeats, this, trip);
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            trip.addBooking(booking);
            return true;
        }
        return false;
    }

    private List<Trip> getTrips() {
        List<Trip> trips = new ArrayList<>();
        for (Trip trip : ((Driver) this).getTrips()) {
            trips.add(trip);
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
     * @return The final price (1 decimal place) if conditions are met, otherwise the original price.
     * @throws ParseException If the date format is invalid.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingDate = sdf.parse(bookingTime);
        Date departureDate = sdf.parse(getDepartureDate() + " " + getDepartureTime());

        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().length > 0) {
            for (Award award : customer.getMembershipPackage().getAwards()) {
                if (award == Award.DISCOUNTS && bookingDate.before(sdf.parse(sdf.format(departureDate).substring(0, 11) + "00:00"))) {
                    return Math.round((getPrice() * 0.8) * 10) / 10.0;
                }
            }
        }
        return Math.round(getPrice() * 10) / 10.0;
    }

    /**
     * Check if the trip has enough available seats and update the number of seats if the booking is successful.
     * @param num The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    /**
     * Confirm the booking and update the trip's available seats.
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
     * @throws ParseException If the date format is invalid.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date newDeparture = sdf.parse(newDepartureTime);
        Date newArrival = sdf.parse(newArrivalTime);

        for (Booking booking : bookings) {
            Date bookingDeparture = sdf.parse(booking.getTrip().getDepartureDate() + " " + booking.getTrip().getDepartureTime());
            Date bookingArrival = sdf.parse(booking.getTrip().getDepartureDate() + " " + booking.getTrip().getArrivalTime());

            if (newDeparture.before(bookingArrival) && newDeparture.after(bookingDeparture) ||
                newArrival.before(bookingArrival) && newArrival.after(bookingDeparture) ||
                newDeparture.equals(bookingDeparture) || newArrival.equals(bookingArrival)) {
                return true;
            }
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
     * Check if the booking is eligible based on the trip's available seats and the booking time.
     * @return true if booking is eligible, false otherwise.
     * @throws ParseException If the date format is invalid.
     */
    public boolean isBookingEligible() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingTime = sdf.parse(sdf.format(bookingDate));
        Date departureTime = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());

        if (trip.getNumberOfSeats() >= numberOfSeats && bookingTime.before(sdf.parse(sdf.format(departureTime).substring(0, 11) + "02:00"))) {
            for (Booking existingBooking : customer.getTrips()) {
                if (existingBooking.getTrip().getDepartureDate().equals(trip.getDepartureDate()) &&
                    existingBooking.overlapsWith(trip)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Update the trip's available seats after a booking is made.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with another trip on the same day.
     * @param trip The trip to check overlap with.
     * @return true if there is an overlap, false otherwise.
     * @throws ParseException If the date format is invalid.
     */
    public boolean overlapsWith(Trip trip) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingDeparture = sdf.parse(sdf.format(bookingDate));
        Date bookingArrival = sdf.parse(sdf.format(bookingDate).substring(0, 11) + "23:59");

        Date tripDeparture = sdf.parse(trip.getDepartureDate() + " " + trip.getDepartureTime());
        Date tripArrival = sdf.parse(trip.getDepartureDate() + " " + trip.getArrivalTime());

        return (bookingDeparture.before(tripArrival) && bookingDeparture.after(tripDeparture)) ||
               (bookingArrival.before(tripArrival) && bookingArrival.after(tripDeparture)) ||
               bookingDeparture.equals(tripDeparture) || bookingArrival.equals(tripArrival);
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