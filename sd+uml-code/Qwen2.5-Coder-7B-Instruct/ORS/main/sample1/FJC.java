import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public abstract class User {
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

abstract class MembershipPackage {
    private Award[] awards;

    public Award[] getAwards() {
        return awards;
    }

    public void setAwards(Award[] awards) {
        this.awards = awards;
    }
}

enum Award {
    CASHBACK, DISCOUNTS, POINTS
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public Customer(String ID, String email, String phoneNumber, MembershipPackage membershipPackage) {
        super.setId(ID);
        super.setEmail(email);
        super.setPhoneNumber(phoneNumber);
        this.membershipPackage = membershipPackage;
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    /**
     * Compute monthly reward points earned by a customer in the given current month.
     * @param currentMonth The current month in "yyyy-MM" format.
     * @return Total reward points earned.
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            if (dateFormat.format(booking.getBookingDate()).equals(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    private List<Booking> bookings = new ArrayList<>();

    /**
     * Book seats on a trip.
     * @param trip The trip to book on.
     * @param numberOfSeats The number of seats to book.
     */
    public void bookTrip(Trip trip, int numberOfSeats) {
        if (trip.bookSeats(numberOfSeats)) {
            Booking booking = new Booking(numberOfSeats, this, trip, new Date());
            if (booking.isBookingEligible()) {
                trip.confirmBooking(numberOfSeats);
                bookings.add(booking);
            }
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

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> stopStations1 = trip1.getStopStations();
        Set<String> stopStations2 = trip2.getStopStations();
        for (String station : stopStations1) {
            if (stopStations2.contains(station)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPostTrip(Trip newTrip) {
        return !isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime());
    }

    public boolean calculateDiscountedPrice(Customer customer, String bookingTime) throws ParseException {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards() != null &&
                Arrays.asList(customer.getMembershipPackage().getAwards()).contains(Award.POINTS) &&
                bookingTime.compareTo(getDepartureTime()) >= 24 * 60) {
            double discountedPrice = price * 0.8;
            return discountedPrice;
        }
        return price;
    }

    public boolean calculateMonthlyPoints(Customer customer, String currentMonth) {
        int totalPoints = 0;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        for (Booking booking : bookings) {
            if (dateFormat.format(booking.getBookingDate()).equals(currentMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }

    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean confirmBooking(int seats) {
        // Assuming this method confirms the booking
        return true;
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date newDeparture = timeFormat.parse(newDepartureTime);
            Date newArrival = timeFormat.parse(newArrivalTime);
            for (Booking booking : bookings) {
                Date bookingDeparture = timeFormat.parse(booking.getTrip().getDepartureTime());
                Date bookingArrival = timeFormat.parse(booking.getTrip().getArrivalTime());
                if (newDeparture.before(bookingArrival) && newArrival.after(bookingDeparture)) {
                    return true;
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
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

    public boolean isBookingEligible() {
        return trip.bookSeats(numberOfSeats) && !overlapsWith(trip);
    }

    public void updateTripSeats() {
        trip.setNumberOfSeats(trip.getNumberOfSeats() + numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        return trip.getDepartureTime().equals(this.trip.getDepartureTime()) &&
                trip.getArrivalTime().equals(this.trip.getArrivalTime());
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}