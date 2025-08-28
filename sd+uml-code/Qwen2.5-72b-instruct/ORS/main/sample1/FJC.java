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
     * Validate if a new trip can be posted by the driver.
     * @param newTrip The new trip to be posted.
     * @return true if no time conflict, false otherwise.
     * @throws IllegalArgumentException if the new trip time is invalid.
     */
    public boolean canPostTrip(Trip newTrip) throws IllegalArgumentException {
        if (newTrip.getDepartureDate().after(newTrip.getArrivalDate())) {
            throw new IllegalArgumentException("Invalid trip time: departure must be before arrival.");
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
     * @return The total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Trip trip : getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().getId().equals(this.getId()) && booking.getBookingDate().toString().startsWith(currentMonth)) {
                    totalPoints += booking.getNumberOfSeats() * 5;
                }
            }
        }
        return totalPoints;
    }

    private List<Trip> getTrips() {
        List<Trip> trips = new ArrayList<>();
        for (Trip trip : Driver.getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().getId().equals(this.getId())) {
                    trips.add(trip);
                }
            }
        }
        return trips;
    }

    /**
     * Book seats on a trip if eligible.
     * @param trip The trip to book.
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
            return "Booking failed.";
        }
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
     * @return The final price with 1 decimal place.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().contains(Award.DISCOUNTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDate = sdf.parse(bookingTime);
                Date departureDate = sdf.parse(sdf.format(this.getDepartureDate()) + " " + this.getDepartureTime());
                long diffInHours = (departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60);
                if (diffInHours >= 24) {
                    return Math.round((this.getPrice() * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return Math.round(this.getPrice() * 10) / 10.0;
    }

    /**
     * Book the specified number of seats if available.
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
     * Confirm the booking and update the number of seats.
     * @param seats The number of seats to confirm.
     * @return true if booking is confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (this.numberOfSeats >= seats) {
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
     * Check if the new trip time conflicts with any existing trip times.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return true if there is a conflict, false otherwise.
     * @throws ParseException if the time format is invalid.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date newDepartureDate = sdf.parse(newDepartureTime);
        Date newArrivalDate = sdf.parse(newArrivalTime);

        for (Booking booking : bookings) {
            Date bookingDepartureDate = sdf.parse(sdf.format(booking.getTrip().getDepartureDate()) + " " + booking.getTrip().getDepartureTime());
            Date bookingArrivalDate = sdf.parse(sdf.format(booking.getTrip().getArrivalDate()) + " " + booking.getTrip().getArrivalTime());

            if (newDepartureDate.before(bookingArrivalDate) && newDepartureDate.after(bookingDepartureDate) ||
                newArrivalDate.before(bookingArrivalDate) && newArrivalDate.after(bookingDepartureDate) ||
                newDepartureDate.equals(bookingDepartureDate) || newArrivalDate.equals(bookingArrivalDate)) {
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
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDate = sdf.parse(sdf.format(new Date()) + " " + sdf.format(new Date()));
            Date departureDate = sdf.parse(sdf.format(this.getTrip().getDepartureDate()) + " " + this.getTrip().getDepartureTime());

            long diffInHours = (departureDate.getTime() - bookingDate.getTime()) / (1000 * 60 * 60);
            if (diffInHours < 2) {
                return false;
            }

            for (Booking existingBooking : this.getTrip().getBookings()) {
                if (existingBooking.getCustomer().getId().equals(this.getCustomer().getId()) &&
                    existingBooking.overlapsWith(this.getTrip())) {
                    return false;
                }
            }

            return this.getTrip().getNumberOfSeats() >= this.getNumberOfSeats();
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Update the number of seats in the trip.
     */
    public void updateTripSeats() {
        this.getTrip().confirmBooking(this.getNumberOfSeats());
    }

    /**
     * Check if the booking overlaps with the given trip.
     * @param trip The trip to check for overlap.
     * @return true if there is an overlap, false otherwise.
     * @throws ParseException if the time format is invalid.
     */
    public boolean overlapsWith(Trip trip) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date bookingDepartureDate = sdf.parse(sdf.format(this.getTrip().getDepartureDate()) + " " + this.getTrip().getDepartureTime());
        Date bookingArrivalDate = sdf.parse(sdf.format(this.getTrip().getArrivalDate()) + " " + this.getTrip().getArrivalTime());
        Date tripDepartureDate = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getDepartureTime());
        Date tripArrivalDate = sdf.parse(sdf.format(trip.getArrivalDate()) + " " + trip.getArrivalTime());

        return bookingDepartureDate.before(tripArrivalDate) && bookingArrivalDate.after(tripDepartureDate);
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