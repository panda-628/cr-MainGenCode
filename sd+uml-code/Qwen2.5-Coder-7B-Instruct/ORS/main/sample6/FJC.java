import java.util.*;

public abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public User(String ID, String email, String phoneNumber) {
        this.ID = ID;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and setters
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
    private List<Trip> trips;

    public Driver(String ID, String email, String phoneNumber) {
        super(ID, email, phoneNumber);
        this.trips = new ArrayList<>();
    }

    /**
     * Checks if two trips share any common stops.
     * @param trip1 The first trip.
     * @param trip2 The second trip.
     * @return true if there is any stop station shared, false otherwise.
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStopStations();
        Set<String> stops2 = trip2.getStopStations();
        return stops1.stream().anyMatch(stops2::contains);
    }

    /**
     * Validates if a driver can post a new trip.
     * @param newTrip The new trip to post.
     * @return true if the trip can be posted, false otherwise.
     */
    public boolean canPostTrip(Trip newTrip) {
        for (Trip trip : trips) {
            if (trip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    // Getters and setters
    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(String ID, String email, String phoneNumber, MembershipPackage membershipPackage) {
        super(ID, email, phoneNumber);
        this.membershipPackage = membershipPackage;
    }

    /**
     * Computes the total reward points earned by the customer in the given month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        for (Trip trip : getBookings()) {
            if (trip.getDepartureDate().getMonth() == Integer.parseInt(currentMonth.split("-")[1]) &&
                    trip.getDepartureDate().getYear() == Integer.parseInt(currentMonth.split("-")[0])) {
                totalPoints += trip.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    /**
     * Books a trip for the customer with the given number of seats.
     * @param trip The trip to book.
     * @param numberOfSeats The number of seats to book.
     */
    public void bookTrip(Trip trip, int numberOfSeats) {
        trip.bookSeats(numberOfSeats);
        Booking booking = new Booking(numberOfSeats, this, trip, new Date());
        trip.getBookings().add(booking);
    }

    // Getters and setters
    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    private List<Booking> getBookings() {
        List<Booking> bookings = new ArrayList<>();
        for (Trip trip : getTrips()) {
            bookings.addAll(trip.getBookings());
        }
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
    private List<Booking> bookings;
    private List<Stop> stops;

    public Trip(String departureStation, String arrivalStation, int numberOfSeats, Date departureDate, String departureTime, String arrivalTime, double price) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookings = new ArrayList<>();
        this.stops = new ArrayList<>();
    }

    /**
     * Calculates the discounted price for a booking.
     * @param customer The customer making the booking.
     * @param bookingTime The time of the booking in "yyyy-MM-dd HH:mm" format.
     * @return The discounted price if eligible, otherwise the original price.
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage().getAwards().length > 0 && 
                bookingTime.compareTo(departureTime) >= 24 * 60) {
            return price * 0.8;
        }
        return price;
    }

    /**
     * Calculates the total reward points for a booking in the given month.
     * @param customer The customer making the booking.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return The total reward points.
     */
    public int calculateMonthlyPoints(Customer customer, String currentMonth) {
        if (customer.getMembershipPackage().getAwards().length > 0) {
            return getNumberOfSeats() * 5;
        }
        return 0;
    }

    /**
     * Books seats on the trip.
     * @param num The number of seats to book.
     * @return true if the seats are successfully booked, false otherwise.
     */
    public boolean bookSeats(int num) {
        if (num <= getNumberOfSeats()) {
            setNumberOfSeats(getNumberOfSeats() - num);
            return true;
        }
        return false;
    }

    /**
     * Confirms the booking and updates the number of seats.
     * @param seats The number of seats confirmed.
     * @return true if the booking is confirmed, false otherwise.
     */
    public boolean confirmBooking(int seats) {
        if (seats <= getNumberOfSeats()) {
            setNumberOfSeats(getNumberOfSeats() - seats);
            return true;
        }
        return false;
    }

    /**
     * Checks if the new trip time conflicts with existing trips.
     * @param newDepartureTime The new departure time in "yyyy-MM-dd HH:mm" format.
     * @param newArrivalTime The new arrival time in "yyyy-MM-dd HH:mm" format.
     * @return true if there is a conflict, false otherwise.
     */
    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        return newDepartureTime.compareTo(departureTime) <= 0 && newArrivalTime.compareTo(arrivalTime) >= 0;
    }

    /**
     * Returns the set of stop stations for the trip.
     * @return The set of stop stations.
     */
    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    // Getters and setters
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
}

class Stop {
    private String stopStation;

    public Stop(String stopStation) {
        this.stopStation = stopStation;
    }

    // Getters and setters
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

    /**
     * Checks if the booking is eligible.
     * @return true if the booking is eligible, false otherwise.
     */
    public boolean isBookingEligible() {
        return trip.getNumberOfSeats() >= numberOfSeats &&
                bookingDate.compareTo(trip.getDepartureDate()) >= 2 * 60 &&
                !overlapsWith(trip);
    }

    /**
     * Updates the number of seats on the trip.
     */
    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
    }

    /**
     * Checks if the booking overlaps with another trip.
     * @param trip The trip to check.
     * @return true if there is an overlap, false otherwise.
     */
    public boolean overlapsWith(Trip trip) {
        return (this.bookingDate.compareTo(trip.getDepartureDate()) >= 0 && this.bookingDate.compareTo(trip.getArrivalDate()) <= 0) ||
                (trip.getDepartureDate().compareTo(this.bookingDate) >= 0 && trip.getDepartureDate().compareTo(this.bookingDate) <= 0);
    }

    // Getters and setters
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
}

class MembershipPackage {
    private Award[] awards;

    public MembershipPackage(Award[] awards) {
        this.awards = awards;
    }

    // Getters and setters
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