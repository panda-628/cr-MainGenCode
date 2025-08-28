import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class User {
    private String ID;
    private String email;
    private String phoneNumber;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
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
     * Check if two indirect trips share common stops.
     * @param trip1 First trip to compare
     * @param trip2 Second trip to compare
     * @return true if both trips are indirect and share at least one common stop station, false otherwise
     */
    public boolean checkStopOverlap(Trip trip1, Trip trip2) {
        if (trip1 == null || trip2 == null) {
            return false;
        }
        if (trip1.getStops().isEmpty() || trip2.getStops().isEmpty()) {
            return false;
        }
        
        Set<String> trip1Stops = trip1.getStopStations();
        for (Stop stop : trip2.getStops()) {
            if (trip1Stops.contains(stop.getStopStation())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate if a new trip can be posted by this driver without time conflicts.
     * @param newTrip The trip to be posted
     * @return true if driver exists, new trip time is valid (departure < arrival), and no time conflict with existing trips
     */
    public boolean canPostTrip(Trip newTrip) {
        if (newTrip == null) {
            return false;
        }
        if (!newTrip.getDepartureDateTime().isBefore(newTrip.getArrivalDateTime())) {
            return false;
        }
        for (Trip existingTrip : trips) {
            if (existingTrip.overlapsWith(newTrip)) {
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
     * Compute monthly reward points for this customer.
     * @param currentMonth Target month in "yyyy-MM" format
     * @return Total points earned from bookings in target month (5 points per seat) if customer has membership with points reward
     */
    public int computeMonthlyRewardPoints(String currentMonth) {
        if (membershipPackage == null) {
            return 0;
        }
        boolean hasPointsReward = false;
        for (Award award : membershipPackage.getAwards()) {
            if (award == Award.POINTS) {
                hasPointsReward = true;
                break;
            }
        }
        if (!hasPointsReward) {
            return 0;
        }

        YearMonth targetYearMonth = YearMonth.parse(currentMonth);
        int totalPoints = 0;
        for (Booking booking : bookings) {
            YearMonth bookingYearMonth = YearMonth.from(booking.getBookingDateTime());
            if (bookingYearMonth.equals(targetYearMonth)) {
                totalPoints += booking.getNumberOfSeats() * 5;
            }
        }
        return totalPoints;
    }
}

 class Trip {
    private String departureStation;
    private String arrivalStation;
    private int numberOfSeats;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private double price;
    private List<Booking> bookings = new ArrayList<>();
    private List<Stop> stops = new ArrayList<>();
    private Driver driver;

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

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(LocalDateTime departureDateTime) {
        this.departureDateTime = departureDateTime;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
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

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Calculate discounted price for a customer booking.
     * @param customer Customer making the booking
     * @param bookingTime Booking time in "yyyy-MM-dd HH:mm" format
     * @return Final price (20% discount applied) if customer has membership and books ≥24 hours before departure, original price otherwise
     */
    public double calculateDiscountedPrice(Customer customer, String bookingTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime bookingDateTime = LocalDateTime.parse(bookingTime, formatter);
        
        if (customer != null && customer.getMembershipPackage() != null) {
            boolean hasDiscount = false;
            for (Award award : customer.getMembershipPackage().getAwards()) {
                if (award == Award.DISCOUNTS) {
                    hasDiscount = true;
                    break;
                }
            }
            if (hasDiscount) {
                LocalDateTime twentyFourHoursBefore = departureDateTime.minusHours(24);
                if (bookingDateTime.isBefore(twentyFourHoursBefore) || bookingDateTime.isEqual(twentyFourHoursBefore)) {
                    double discountedPrice = price * 0.8;
                    return Math.round(discountedPrice * 10) / 10.0;
                }
            }
        }
        return price;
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
        Set<String> stations = new HashSet<>();
        for (Stop stop : stops) {
            stations.add(stop.getStopStation());
        }
        return stations;
    }

    /**
     * Check if this trip's time period overlaps with another trip.
     * @param other The other trip to compare with
     * @return true if time periods overlap (excluding adjacent boundaries), false otherwise
     */
    public boolean overlapsWith(Trip other) {
        return this.departureDateTime.isBefore(other.arrivalDateTime) &&
               other.departureDateTime.isBefore(this.arrivalDateTime);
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
    private LocalDateTime bookingDateTime;

    // Getters and setters with back-reference maintenance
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
        if (this.customer != null) {
            this.customer.getBookings().remove(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.getBookings().add(this);
        }
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        if (this.trip != null) {
            this.trip.getBookings().remove(this);
        }
        this.trip = trip;
        if (trip != null) {
            trip.getBookings().add(this);
        }
    }

    public LocalDateTime getBookingDateTime() {
        return bookingDateTime;
    }

    public void setBookingDateTime(LocalDateTime bookingDateTime) {
        this.bookingDateTime = bookingDateTime;
    }

    /**
     * Validate booking eligibility and reserve seats if eligible.
     * @return true if booking is eligible (trip exists, seats available, time constraints met, no schedule conflicts), false otherwise
     */
    public boolean validateBookingEligibility() {
        if (trip == null || customer == null) {
            return false;
        }
        if (trip.getNumberOfSeats() < numberOfSeats) {
            return false;
        }
        if (!bookingDateTime.isBefore(trip.getDepartureDateTime().minusHours(2))) {
            return false;
        }
        for (Booking existingBooking : customer.getBookings()) {
            if (existingBooking != this && 
                existingBooking.getTrip() != null &&
                existingBooking.getTrip().getDepartureDateTime().toLocalDate().equals(trip.getDepartureDateTime().toLocalDate()) &&
                existingBooking.getTrip().overlapsWith(trip)) {
                return false;
            }
        }
        trip.setNumberOfSeats(trip.getNumberOfSeats() - numberOfSeats);
        return true;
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