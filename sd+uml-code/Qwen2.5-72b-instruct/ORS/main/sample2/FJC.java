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

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    /**
     * Check if two indirect trips by the same driver share any common stops.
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
     * Validate if the driver can post a new trip by checking for time conflicts with existing trips.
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

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Calculate total reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return totalPoints The total reward points earned.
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
     * Book seats on a trip.
     * @param trip The trip to book seats on.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        if (booking.isBookingEligible()) {
            bookings.add(booking);
            trip.confirmBooking(numberOfSeats);
            return true;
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

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    /**
     * Compute the final price for a booking after applying reward discounts.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking.
     * @return The final price after applying discounts.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && Arrays.asList(customer.getMembershipPackage().getAwards()).contains(Award.DISCOUNTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDate = sdf.parse(bookingTime);
                Date departureDate = sdf.parse(departureDate.toString() + " " + departureTime);
                long diffInMillies = departureDate.getTime() - bookingDate.getTime();
                long hours = diffInMillies / (1000 * 60 * 60);
                if (hours >= 24) {
                    return Math.round((price * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return price;
    }

    /**
     * Check if the number of seats can be booked and update the trip's available seats.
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
     * @return true if booking is successful, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (bookSeats(seats)) {
            bookings.add(new Booking(seats, null, this, new Date()));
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
     * Check if the new trip time conflicts with any existing trip times.
     * @param newDepartureTime The new departure time.
     * @param newArrivalTime The new arrival time.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDeparture = sdf.parse(newDepartureTime);
            Date new Arrival = sdf.parse(newArrivalTime);
            for (Booking booking : bookings) {
                Date existingDeparture = sdf.parse(booking.getTrip().getDepartureDate().toString() + " " + booking.getTrip().getDepartureTime());
                Date existingArrival = sdf.parse(booking.getTrip().getArrivalDate().toString() + " " + booking.getTrip().getArrivalTime());
                if (newDeparture.before(existingArrival) && newArrival.after(existingDeparture)) {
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
     * Check if the booking is eligible based on the trip's available seats and the booking time.
     * @return true if booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingTime = sdf.parse(bookingDate.toString() + " " + sdf.format(bookingDate));
            Date departureTime = sdf.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            long diffInMillies = departureTime.getTime() - bookingTime.getTime();
            long hours = diffInMillies / (1000 * 60 * 60);
            if (hours < 2) {
                return false;
            }
            for (Booking existingBooking : customer.getBookings()) {
                if (existingBooking.getTrip().getDepartureDate().toString().equals(bookingDate.toString())) {
                    if (existingBooking.overlapsWith(trip)) {
                        return false;
                    }
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return true;
    }

    /**
     * Update the trip's available seats after a booking is confirmed.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with any existing bookings on the same day.
     * @param trip The trip to compare with.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDeparture = sdf.parse(bookingDate.toString() + " " + trip.getDepartureTime());
            Date bookingArrival = sdf.parse(bookingDate.toString() + " " + trip.getArrivalTime());
            Date tripDeparture = sdf.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            Date tripArrival = sdf.parse(trip.getArrivalDate().toString() + " " + trip.getArrivalTime());
            return bookingDeparture.before(tripArrival) && bookingArrival.after(tripDeparture);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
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