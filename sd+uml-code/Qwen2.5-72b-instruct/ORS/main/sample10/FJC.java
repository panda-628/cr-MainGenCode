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
     * Validate if a driver can post a new trip based on time conflicts with existing trips.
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

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Calculate total reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Booking booking : bookings) {
            if (booking.getTrip().calculateMonthlyPoints(this, currentMonth) > 0) {
                totalPoints += booking.getTrip().calculateMonthlyPoints(this, currentMonth);
            }
        }
        return totalPoints;
    }

    /**
     * Book seats for a trip if the customer is eligible.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     * @return A message indicating the result of the booking.
     */
    public String bookTrip(Trip trip, int numberOfSeats) {
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        if (booking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            addBooking(booking);
            return "Booking successful";
        } else {
            return "Booking failed: eligibility criteria not met";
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
     * @return The final price after applying discounts.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().contains(Award.DISCOUNTS)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date bookingDate = sdf.parse(bookingTime);
                Date departureDate = sdf.parse(sdf.format(getDepartureDate()) + " " + getDepartureTime());
                long diffInMinutes = (departureDate.getTime() - bookingDate.getTime()) / (60 * 1000);
                if (diffInMinutes >= 1440) {
                    return Math.round((getPrice() * 0.8) * 10) / 10.0;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return Math.round(getPrice() * 10) / 10.0;
    }

    /**
     * Calculate the reward points for a trip booking in the given month.
     * @param customer The customer making the booking.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The reward points earned.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards().contains(Award.POINTS)) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
            try {
                Date bookingMonth = sdf.parse(currentMonth);
                Date tripMonth = sdf.parse(sdf.format(getDepartureDate()));
                if (bookingMonth.equals(tripMonth)) {
                    return getNumberOfSeats() * 5;
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    /**
     * Book seats if available.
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
     * Check if the new trip time conflicts with existing trips.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return true if there is a time conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date newDeparture = sdf.parse(newDepartureTime);
            Date newArrival = sdf.parse(newArrivalTime);
            Date tripDeparture = sdf.parse(sdf.format(getDepartureDate()) + " " + getDepartureTime());
            Date tripArrival = sdf.parse(sdf.format(getDepartureDate()) + " " + getArrivalTime());

            return (newDeparture.before(tripArrival) && newDeparture.after(tripDeparture)) ||
                   (newArrival.before(tripArrival) && newArrival.after(tripDeparture)) ||
                   (newDeparture.before(tripDeparture) && newArrival.after(tripArrival));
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
     * Check if the booking is eligible based on the rules.
     * @return true if the booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        if (trip == null || customer == null) {
            return false;
        }
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date bookingTime = sdf.parse(sdf.format(bookingDate) + " " + sdf.format(bookingDate));
            Date tripDepartureTime = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getDepartureTime());
            long diffInMinutes = (tripDepartureTime.getTime() - bookingTime.getTime()) / (60 * 1000);
            if (diffInMinutes <= 120) {
                return false;
            }
            for (Booking existingBooking : customer.getBookings()) {
                if (existingBooking.getTrip().isTimeConflicting(sdf.format(bookingDate) + " " + sdf.format(bookingDate), sdf.format(trip.getDepartureDate()) + " " + trip.getArrivalTime())) {
                    return false;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return true;
    }

    /**
     * Update the number of seats on the trip.
     */
    public void updateTripSeats() {
        if (trip != null) {
            trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
        }
    }

    /**
     * Check if the booking overlaps with another trip.
     * @param trip The trip to check overlap with.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date bookingStart = sdf.parse(sdf.format(bookingDate) + " " + sdf.format(bookingDate));
            Date bookingEnd = sdf.parse(sdf.format(bookingDate) + " " + sdf.format(bookingDate));
            Date tripStart = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getDepartureTime());
            Date tripEnd = sdf.parse(sdf.format(trip.getDepartureDate()) + " " + trip.getArrivalTime());

            return (bookingStart.before(tripEnd) && bookingStart.after(tripStart)) ||
                   (bookingEnd.before(tripEnd) && bookingEnd.after(tripStart)) ||
                   (bookingStart.before(tripStart) && bookingEnd.after(tripEnd));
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