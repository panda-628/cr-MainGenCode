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

    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        Set<String> trip1Stops = trip1.getStopStations();
        Set<String> trip2Stops = trip2.getStopStations();
        return !Collections.disjoint(trip1Stops, trip2Stops);
    }

    public boolean canPostTrip(Trip newTrip) {
        for (Trip existingTrip : trips) {
            if (existingTrip.isTimeConflicting(newTrip.getDepartureTime(), newTrip.getArrivalTime())) {
                return false;
            }
        }
        return true;
    }

    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    public List<Trip> getTrips() {
        return trips;
    }
}

class Customer extends User {
    private MembershipPackage membershipPackage;

    public int computeMonthlyRewardPoints(String currentMonth) {
        int totalPoints = 0;
        if (membershipPackage != null && membershipPackage.getAwards() != null) {
            for (Award award : membershipPackage.getAwards()) {
                if (award == Award.POINTS) {
                    for (Booking booking : getBookings()) {
                        if (isBookingInMonth(booking, currentMonth)) {
                            totalPoints += booking.getNumberOfSeats() * 5;
                        }
                    }
                }
            }
        }
        return totalPoints;
    }

    public boolean bookTrip(Trip trip, int numberOfSeats) {
        Booking newBooking = new Booking(this, trip, numberOfSeats);
        if (newBooking.isBookingEligible()) {
            trip.bookSeats(numberOfSeats);
            trip.addBooking(newBooking);
            return true;
        }
        return false;
    }

    public void setMembershipPackage(MembershipPackage membershipPackage) {
        this.membershipPackage = membershipPackage;
    }

    public MembershipPackage getMembershipPackage() {
        return membershipPackage;
    }

    private List<Booking> getBookings() {
        List<Booking> bookings = new ArrayList<>();
        for (Trip trip : trip.getTrips()) {
            for (Booking booking : trip.getBookings()) {
                if (booking.getCustomer().getId().equals(this.getId())) {
                    bookings.add(booking);
                }
            }
        }
        return bookings;
    }

    private boolean isBookingInMonth(Booking booking, String currentMonth) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        try {
            Date bookingMonth = dateFormat.parse(dateFormat.format(booking.getBookingDate()));
            Date targetMonth = dateFormat.parse(currentMonth);
            return bookingMonth.equals(targetMonth);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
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

    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        if (customer.getMembershipPackage() != null && customer.getMembershipPackage().getAwards() != null) {
            for (Award award : customer.getMembershipPackage().getAwards()) {
                if (award == Award.DISCOUNTS) {
                    try {
                        SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                        Date bookingDateTime = dateTimeFormat.parse(bookingTime);
                        Date departureDateTime = dateTimeFormat.parse(departureDate.toString() + " " + departureTime);
                        long diffInHours = (departureDateTime.getTime() - bookingDateTime.getTime()) / (1000 * 60 * 60);
                        if (diffInHours >= 24) {
                            return Math.round(price * 0.8 * 10) / 10.0;
                        }
                    } catch (ParseException e) {
                        throw new RuntimeException("Invalid date format", e);
                    }
                }
            }
        }
        return Math.round(price * 10) / 10.0;
    }

    public boolean bookSeats(int num) {
        if (numberOfSeats >= num) {
            numberOfSeats -= num;
            return true;
        }
        return false;
    }

    public boolean confirmBooking(int seats) {
        return bookSeats(seats);
    }

    public Set<String> getStopStations() {
        Set<String> stopStations = new HashSet<>();
        for (Stop stop : stops) {
            stopStations.add(stop.getStopStation());
        }
        return stopStations;
    }

    public boolean isTimeConflicting(String newDepartureTime, String newArrivalTime) {
        try {
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date newDepartureDateTime = dateTimeFormat.parse(newDepartureTime);
            Date newArrivalDateTime = dateTimeFormat.parse(newArrivalTime);
            Date existingDepartureDateTime = dateTimeFormat.parse(departureDate.toString() + " " + departureTime);
            Date existingArrivalDateTime = dateTimeFormat.parse(departureDate.toString() + " " + arrivalTime);

            return (newDepartureDateTime.before(existingArrivalDateTime) && newDepartureDateTime.after(existingDepartureDateTime)) ||
                   (newArrivalDateTime.before(existingArrivalDateTime) && newArrivalDateTime.after(existingDepartureDateTime)) ||
                   (newDepartureDateTime.before(existingDepartureDateTime) && newArrivalDateTime.after(existingArrivalDateTime));
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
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

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addStop(Stop stop) {
        stops.add(stop);
    }

    public List<Stop> getStops() {
        return stops;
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

    public boolean isBookingEligible() {
        if (trip == null || customer == null) {
            return false;
        }
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        try {
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDateTime = dateTimeFormat.parse(bookingDate.toString());
            Date departureDateTime = dateTimeFormat.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            long diffInHours = (departureDateTime.getTime() - bookingDateTime.getTime()) / (1000 * 60 * 60);
            if (diffInHours <= 2) {
                return false;
            }
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }

        for (Booking existingBooking : customer.getBookings()) {
            if (overlapsWith(existingBooking.getTrip())) {
                return false;
            }
        }

        return true;
    }

    public void updateTripSeats() {
        trip.confirmBooking(numberOfSeats);
    }

    public boolean overlapsWith(Trip trip) {
        try {
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date bookingDepartureDateTime = dateTimeFormat.parse(bookingDate.toString() + " " + trip.getDepartureTime());
            Date bookingArrivalDateTime = dateTimeFormat.parse(bookingDate.toString() + " " + trip.getArrivalTime());
            Date tripDepartureDateTime = dateTimeFormat.parse(trip.getDepartureDate().toString() + " " + trip.getDepartureTime());
            Date tripArrivalDateTime = dateTimeFormat.parse(trip.getDepartureDate().toString() + " " + trip.getArrivalTime());

            return (bookingDepartureDateTime.before(tripArrivalDateTime) && bookingDepartureDateTime.after(tripDepartureDateTime)) ||
                   (bookingArrivalDateTime.before(tripArrivalDateTime) && bookingArrivalDateTime.after(tripDepartureDateTime)) ||
                   (bookingDepartureDateTime.before(tripDepartureDateTime) && bookingArrivalDateTime.after(tripArrivalDateTime));
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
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