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
     * @return true if any stop station is shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    /**
     * Validate if the driver can post a new trip based on time conflicts with existing trips.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict, false otherwise.
     * @throws IllegalArgumentException if the new trip's departure time is not before the arrival time.
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip.getDepartureDate().compareTo(newTrip.getArrivalDate()) >= 0) {
            throw new IllegalArgumentException("Departure time must be before arrival time.");
        }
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
     * Calculate total reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return totalPoints The total reward points earned.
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
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return true if booking is successful, false otherwise.
     */
    public boolean bookTrip(Trip trip, int numberOfSeats) {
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
            trips.addAll(trip.getBookings().stream().map(Booking::getTrip).collect(Collectors.toList()));
        }
        return trips;
    }

    private boolean isWithinMonth(Date date, String currentMonth) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        return sdf.format(date).equals(currentMonth);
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
     * @param bookingTime The time of the booking.
     * @return The final price after applying discounts.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().contains(Award.POINTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDate = sdf.parse(bookingTime);
                Date departureDate = sdf.parse(departureTime);
                long diff = departureDate.getTime() - bookingDate.getTime();
                if (diff >= 24 * 60 * 60 * 1000) {
                    return Math.round((price * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return price;
    }

    /**
     * Check if the trip has enough available seats and update the number of seats if booking is successful.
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
     * Confirm the booking and update the trip's seats.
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
     * Return a set of stop stations for the trip.
     * @return A set of stop stations.
     */
    public Set<String> getStopStations() {
        return stops.stream().map(Stop::getStopStation).collect(Collectors.toSet());
    }

    /**
     * Check if the new trip time conflicts with any existing trips.
     * @param newDepartureTime The new departure time.
     * @param newArrivalTime The new arrival time.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDeparture = sdf.parse(newDepartureTime);
            Date newArrival = sdf.parse(newArrivalTime);
            for (Booking booking : bookings) {
                Date bookingDeparture = sdf.parse(booking.getTrip().getDepartureTime());
                Date bookingArrival = sdf.parse(booking.getTrip().getArrivalTime());
                if (newDeparture.before(bookingArrival) && newDeparture.after(bookingDeparture) ||
                    newArrival.before(bookingArrival) && newArrival.after(bookingDeparture) ||
                    newDeparture.equals(bookingDeparture) || newArrival.equals(bookingArrival)) {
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
     * Check if the booking is eligible based on the trip's available seats and time constraints.
     * @return true if booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingTime = sdf.parse(sdf.format(bookingDate));
            Date tripDepartureTime = sdf.parse(trip.getDepartureTime());
            long diff = tripDepartureTime.getTime() - bookingTime.getTime();
            if (diff < 2 * 60 * 60 * 1000) {
                return false;
            }
            for (Booking existingBooking : customer.getTrips()) {
                if (existingBooking.getTrip().getDepartureDate().equals(trip.getDepartureDate()) &&
                    existingBooking.overlapsWith(trip)) {
                    return false;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return true;
    }

    /**
     * Update the number of seats in the trip after a booking is made.
     */
    public void updateTripSeats() {
        trip.bookSeats(numberOfSeats);
    }

    /**
     * Check if the booking overlaps with another trip on the same day.
     * @param trip The trip to compare.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDeparture = sdf.parse(this.trip.getDepartureTime());
            Date bookingArrival = sdf.parse(this.trip.getArrivalTime());
            Date tripDeparture = sdf.parse(trip.getDepartureTime());
            Date tripArrival = sdf.parse(trip.getArrivalTime());
            return (bookingDeparture.before(tripArrival) && bookingDeparture.after(tripDeparture)) ||
                   (bookingArrival.before(tripArrival) && bookingArrival.after(tripDeparture)) ||
                   (bookingDeparture.equals(tripDeparture) || bookingArrival.equals(tripArrival));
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