import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.utilenumeration;
import java.utilenvelope;

 class User {
    private final String id;
    private final String email;
    private final String phoneNumber;

    @Override
 interface WithGettersAndSetters<T> {
        T getId() throws NullPointerException;
        T setEmail(String email) throws NullPointerException;
        T setPhone(String phone) throws NullPointerException;
    }

    public User() {
        super();
    }

    public abstract class User implements WithGettersAndSetters<User> {
        public abstract String getId();
        public abstract String getEmail();
        public abstract String getPhoneNumber();
    }
}

 class Driver extends User {
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stops1 = trip1.getStops().getStopStations();
        Set<String> stops2 = trip2.getStops().getStopStations();
        for (String stop : stops1) {
            if (stops2.contains(stop)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        if (!super().getId().equals(newTrip.getDepartureStation())) {
            return false;
        }
        if (!newTrip.getArrivalStation().equals(super().getPhoneNumber())) {
            return false;
        }
        return true;
    }
}

 class Customer extends User {
    private final MembershipPackage membershipPackage;

    public Customer() {
        super();
    }

    public abstract class Customer implements WithGettersAndSetters<Customer> {
        public abstract MembershipPackage getMembershipPackage();
    }

    public void computeMonthlyRewardPoints(String currentMonth) {
        int points = 0;
        for (Booking booking : getBookings()) {
            if (booking.getCustomer().getMembershipPackage() == null) {
                continue;
            }
            if (booking.getBookingDate().get(Calendar.MONTH) == currentMonth) {
                points += 5 * booking.getNumberOfSeats();
            }
        }
        setMonthlyRewardPoints(points);
    }

    public void bookTrip(Trip trip, int numberOfSeats) {
        Trip newTrip = new Trip();
        newTrip.setNumberOfSeats(numberOfSeats);
        newTrip.setCustomer(getCustomer());
        newTrip.setTrip(trip);
        newTrip.setBookingDate(new Date());
        getCustomer().addBooking(newTrip);
        updateTripSeats(trip, numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        if (trip.getDepartureDate() > getDepartureDate() || trip.getArrivalDate() < getArrivalDate()) {
            return false;
        }
        return true;
    }

    @Override
    public void getCustomer() {
        return this;
    }

    @Override
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

 class Trip {
    private final String departureStation;
    private final String arrivalStation;
    private final int numberOfSeats;
    private final Date departureDate;
    private final String departureTime;
    private final String arrivalTime;
    private final double price;
    private final List<Booking> bookings;
    private final Set<String> stops;

    public Trip(String departureStation, String arrivalStation, int numberOfSeats, Date departureDate, String departureTime, String arrivalTime, double price, List<Booking> bookings, Set<String> stops) {
        super();
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.numberOfSeats = numberOfSeats;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.bookings = bookings;
        this.stops = stops;
    }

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

    public abstract void calculateDiscountedPrice(Customer customer, String bookingTime);
    public abstract void calculateMonthlyPoints(Customer customer, String currentMonth);
    public abstract void updateTripSeats(Trip trip);
}

 interface Booking {
    public final int numberOfSeats;
    public final Customer customer;
    public final Trip trip;
    public final Date bookingDate;

    public abstract boolean isBookingEligible();
    public abstract void updateTripSeats();
    public abstract boolean overlapsWith(Trip trip);
}

 class Booking implements Booking {
    private final int numberOfSeats;
    private final Customer customer;
    private final Trip trip;
    private final Date bookingDate;

    public Booking(int numberOfSeats, Customer customer, Trip trip, Date bookingDate) {
        super();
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

    public boolean isBookingEligible() {
        return trip.getDepartureDate() > getBookingDate() &&
               (trip.getArrivalDate() >= getBookingDate() ||
                (trip.getArrivalDate() < getBookingDate() && 
                 Math.abs(trip.getArrivalDate().getTime() - getBookingDate().getTime()) < 7200000)); // 2 hours
    }

    public void updateTripSeats(Trip trip) {
        trip.setNumberOfSeats(numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        if (trip.getDepartureDate() > getDepartureDate() || trip.getArrivalDate() < getArrivalDate()) {
            return false;
        }
        return true;
    }
}

 class Stop {
    private final String stopStation;

    public Stop(String stopStation) {
        super();
        this.stopStation = stopStation;
    }

    public String getStopStation() {
        return stopStation;
    }

    public void setStopStation(String stopStation) {
        this.stopStation = stopStation;
    }
}

 class MembershipPackage {
    private final Award[] awards;

    public MembershipPackage(Award[] awards) {
        super();
        this.awards = awards;
    }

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

 class Customer implements WithGettersAndSetters<Customer> {
    public abstract MembershipPackage getMembershipPackage();

    @Override
    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }
}